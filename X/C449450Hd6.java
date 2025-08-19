package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.common.wschannel.ChannelInfo;
import com.bytedance.common.wschannel.WsChannel;
import com.bytedance.common.wschannel.WsChannelSdk2;
import com.bytedance.common.wschannel.app.OnMessageReceiveListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.frontier.setting.FrontierLocalSetting;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hd6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449450Hd6 {
    public final synchronized void LIZJ(Context context, InterfaceC449550HdG interfaceC449550HdG) {
        boolean z;
        FrontierLocalSetting frontierLocalSetting = (FrontierLocalSetting) C0HTK.LIZ(context, FrontierLocalSetting.class);
        PushOnlineSettings pushOnlineSettings = (PushOnlineSettings) C0HTK.LIZ(context, PushOnlineSettings.class);
        long jLJFF = ToolUtils.LJFF();
        if (Math.abs(jLJFF - frontierLocalSetting.LL()) / 60000 < pushOnlineSettings.LLF()) {
            z = true;
        } else {
            z = false;
        }
        C449460Hd7 c449460Hd7LLIZLLLIL = frontierLocalSetting.LLIZLLLIL();
        if (c449460Hd7LLIZLLLIL == null || !c449460Hd7LLIZLLLIL.LIZ() || !z) {
            String strLIZJ = ToolUtils.LIZJ(C441060HBd.LIZ("/cloudpush/update_frontier_setting/"), C0HZ3.LJIJJLI.LIZIZ());
            NetworkClient.ReqContext reqContext = new NetworkClient.ReqContext();
            reqContext.addCommonParams = false;
            try {
                if (LIZIZ(NetworkClient.getDefault().post(strLIZJ, new ArrayList(), ToolUtils.LIZ(null), reqContext), jLJFF, frontierLocalSetting, interfaceC449550HdG)) {
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.fro.set.UpdateSettingTask", "runTasks", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                LIZ(th.getLocalizedMessage(), 301, jLJFF);
            }
        }
        C449500HdB c449500HdB = (C449500HdB) interfaceC449550HdG;
        C449470Hd8 c449470Hd8 = c449500HdB.LIZIZ;
        OnMessageReceiveListener onMessageReceiveListener = c449500HdB.LIZ;
        ChannelInfo channelInfoLIZJ = c449470Hd8.LIZJ(c449460Hd7LLIZLLLIL);
        if (channelInfoLIZJ != null) {
            WsChannel wsChannel = c449470Hd8.LIZJ;
            if (wsChannel != null) {
                wsChannel.onParamChanged(channelInfoLIZJ);
            } else {
                c449470Hd8.LIZJ = WsChannelSdk2.registerChannel(c449470Hd8.LIZIZ, channelInfoLIZJ, onMessageReceiveListener);
            }
        }
    }

    public static void LIZ(String str, int i, long j) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request frontier setting failed, errorCode: ");
        sb.append(i);
        sb.append(" response: ");
        sb.append(str);
        C0HZA.LIZLLL(StringBuilderCache.release(sb));
        C449510HdC c449510HdCLIZ = C449510HdC.LIZ();
        if (c449510HdCLIZ.LIZIZ == null) {
            synchronized (c449510HdCLIZ) {
                if (c449510HdCLIZ.LIZIZ == null) {
                    c449510HdCLIZ.LIZIZ = new C0HIJ();
                }
            }
        }
        C0HIJ c0hij = c449510HdCLIZ.LIZIZ;
        long jLJFF = ToolUtils.LJFF() - j;
        c0hij.getClass();
        JSONObject jSONObject = new JSONObject();
        C0HIJ.LIZ(jSONObject, "status", i);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("log", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.fro.FrontierMonitor", "a", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        JSONObject jSONObject3 = new JSONObject();
        C0HIJ.LIZ(jSONObject3, "time_consuming", jLJFF);
        c0hij.LIZIZ(jSONObject, jSONObject3, jSONObject2);
    }

    public static boolean LIZIZ(String str, long j, FrontierLocalSetting frontierLocalSetting, InterfaceC449550HdG interfaceC449550HdG) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            LIZ(str, 304, j);
            return false;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (!TextUtils.equals("success", jSONObject.optString("message"))) {
            LIZ(str, 302, j);
            return false;
        }
        C449460Hd7 c449460Hd7LIZIZ = C449460Hd7.LIZIZ(jSONObject.optJSONObject("frontier_setting"));
        if (c449460Hd7LIZIZ != null && c449460Hd7LIZIZ.LIZ()) {
            frontierLocalSetting.LLLLZ(ToolUtils.LJFF());
            frontierLocalSetting.LJJIIJ(c449460Hd7LIZIZ);
            C449510HdC c449510HdCLIZ = C449510HdC.LIZ();
            if (c449510HdCLIZ.LIZIZ == null) {
                synchronized (c449510HdCLIZ) {
                    if (c449510HdCLIZ.LIZIZ == null) {
                        c449510HdCLIZ.LIZIZ = new C0HIJ();
                    }
                }
            }
            C0HIJ c0hij = c449510HdCLIZ.LIZIZ;
            long jLJFF = ToolUtils.LJFF() - j;
            c0hij.getClass();
            JSONObject jSONObject2 = new JSONObject();
            C0HIJ.LIZ(jSONObject2, "status", 0L);
            JSONObject jSONObject3 = new JSONObject();
            C0HIJ.LIZ(jSONObject3, "time_consuming", jLJFF);
            c0hij.LIZIZ(jSONObject2, jSONObject3, null);
            C449500HdB c449500HdB = (C449500HdB) interfaceC449550HdG;
            C449470Hd8 c449470Hd8 = c449500HdB.LIZIZ;
            OnMessageReceiveListener onMessageReceiveListener = c449500HdB.LIZ;
            ChannelInfo channelInfoLIZJ = c449470Hd8.LIZJ(c449460Hd7LIZIZ);
            if (channelInfoLIZJ != null) {
                WsChannel wsChannel = c449470Hd8.LIZJ;
                if (wsChannel != null) {
                    wsChannel.onParamChanged(channelInfoLIZJ);
                    return true;
                }
                c449470Hd8.LIZJ = WsChannelSdk2.registerChannel(c449470Hd8.LIZIZ, channelInfoLIZJ, onMessageReceiveListener);
                return true;
            }
            return true;
        }
        LIZ(str, 303, j);
        return false;
    }
}
