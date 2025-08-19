package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.jsb.bridge.LuckyDogBridgeUtilsKt;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.link.LongLinkManager;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Collections;
import org.json.JSONObject;

/* renamed from: X.153i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204999153i implements OnMessageListener {
    public C1DHJ a;
    public long b;
    public Context c;
    public String d;
    public String e;
    public String f;

    public final synchronized void LIZ() {
        LuckyDogLogger.i("long_link_LongLinkConnector", "reconnect() 账号切换，重新连接。");
        long j = this.b;
        Context context = this.c;
        String str = this.d;
        String str2 = this.e;
        LIZJ();
        LIZIZ(context, j, str, str2);
    }

    public final synchronized void LIZJ() {
        LuckyDogLogger.i("long_link_LongLinkConnector", "stopConnect() called; ");
        C1DHJ c1dhj = this.a;
        if (c1dhj == null) {
            return;
        }
        c1dhj.release();
        this.a = null;
        this.b = -1L;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = "";
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        LuckyDogLogger.i("long_link_LongLinkConnector", "onMessage() called; 收到消息");
        if (iMessage instanceof C155O) {
            String str = ((C155O) iMessage).b;
            if (str == null) {
                str = "";
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("data", new JSONObject(str));
                    jSONObject.put("type", iMessage.getMessageMethod());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onMessage() 进行消息发送，data = ");
                    sb.append(str);
                    LuckyDogLogger.i("long_link_LongLinkConnector", StringBuilderCache.release(sb));
                    LuckyDogBridgeUtilsKt.LIZ(jSONObject);
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.lin.LongLinkConnector", "ome", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onMessage() e: ");
                    sb2.append(th.getLocalizedMessage());
                    LuckyDogLogger.i("long_link_LongLinkConnector", StringBuilderCache.release(sb2));
                    return;
                }
            }
            LuckyDogLogger.i("long_link_LongLinkConnector", "onMessage() data 为空了");
        }
    }

    public final synchronized void LIZIZ(Context context, long j, String str, String str2) {
        long j2;
        C1DHJ c1dhj;
        String shortLinkUrl = str2;
        String longLinkUrl = str;
        synchronized (this) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startConnect() called; roomId = ");
            sb.append(j);
            LuckyDogLogger.i("long_link_LongLinkConnector", StringBuilderCache.release(sb));
            if (context == null) {
                LuckyDogLogger.i("long_link_LongLinkConnector", "startConnect() context 为空，return");
                return;
            }
            if (j == this.b && (c1dhj = this.a) != null && c1dhj.isRunning()) {
                LuckyDogLogger.i("long_link_LongLinkConnector", "startConnect() 已经存在链接，且roomId相同，return");
                return;
            }
            LIZJ();
            try {
                j2 = Long.parseLong(LuckyDogApiConfigManager.INSTANCE.getUserId());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.lin.LongLinkConnector", "startConnect", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.i("long_link_LongLinkConnector", th.getLocalizedMessage());
                j2 = 0;
            }
            this.b = j;
            if (TextUtils.isEmpty(longLinkUrl)) {
                longLinkUrl = LongLinkManager.getInstance().getLongLinkUrl();
            }
            if (TextUtils.isEmpty(shortLinkUrl)) {
                shortLinkUrl = LongLinkManager.getInstance().getShortLinkUrl();
            }
            this.d = longLinkUrl;
            this.e = shortLinkUrl;
            this.c = context;
            this.f = context.getClass().getName();
            C1DHJ c1dhjLIZIZ = C1408970mey.LIZIZ(new C2257151DGc(this.c, j, j2, longLinkUrl, shortLinkUrl, ((int) (System.currentTimeMillis() % ImSdkSlowDbOpCostLimitSettings.DEFAULT)) + 10990), Collections.emptyList());
            this.a = c1dhjLIZIZ;
            c1dhjLIZIZ.startMessage();
            this.a.addMessageListener(100099, this);
            LuckyDogLogger.i("long_link_LongLinkConnector", "startConnect() 链接完成");
        }
    }
}
