package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.BdpMediaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1799440wol {
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0wom] */
    public static void LIZ(final BdpAppContext bdpAppContext, String str, final C1799470woo c1799470woo) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shareVideo - videoPath: ");
        sb.append(str);
        BdpLogger.d("ShareVideoHelper", StringBuilderCache.release(sb));
        if (bdpAppContext == null) {
            BdpLogger.e("ShareVideoHelper", "activity is null");
            if (c1799470woo != null) {
                c1799470woo.LIZ("Activity is null");
                return;
            }
            return;
        }
        if (str != null && !"".equals(str)) {
            if (!C1267430iyg.LIZ(str)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(" not exists");
                BdpLogger.e("ShareVideoHelper", StringBuilderCache.release(sb2));
                if (c1799470woo != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str);
                    sb3.append(" not exists");
                    c1799470woo.LIZ(StringBuilderCache.release(sb3));
                    return;
                }
                return;
            }
            if (BdpMediaUtil.getMediaDuration(str) < 3000) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("video is too short, path: ");
                sb4.append(str);
                BdpLogger.e("ShareVideoHelper", StringBuilderCache.release(sb4));
                if (c1799470woo != null) {
                    c1799470woo.LIZ("video is too short");
                    return;
                }
                return;
            }
            final ?? r4 = new InterfaceC1805750wyw() { // from class: X.0wom
                @Override // X.InterfaceC1805750wyw
                public final void onCancel() {
                    BdpLogger.d("ShareVideoHelper", "onSuccess - onCancel");
                    InterfaceC1799460won interfaceC1799460won = c1799470woo;
                    if (interfaceC1799460won != null) {
                        C1799540wov c1799540wov = ((C1799470woo) interfaceC1799460won).LIZ;
                        C1799500wor c1799500wor = C1799500wor.LJIIIZ;
                        c1799540wov.getClass();
                        C1799540wov.LJIIIIZZ(c1799500wor);
                    }
                }

                @Override // X.InterfaceC1805750wyw
                public final void onSuccess(JSONObject jSONObject) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("onSuccess - resultJsonStr: ");
                    sb5.append("success");
                    BdpLogger.d("ShareVideoHelper", StringBuilderCache.release(sb5));
                    InterfaceC1799460won interfaceC1799460won = c1799470woo;
                    if (interfaceC1799460won != null) {
                        C1799540wov c1799540wov = ((C1799470woo) interfaceC1799460won).LIZ;
                        C1799500wor c1799500wor = C1799500wor.LIZJ;
                        c1799540wov.getClass();
                        C1799540wov.LJIIIIZZ(c1799500wor);
                    }
                }

                @Override // X.InterfaceC1805750wyw
                public final void onFail(int i, String str2) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("onFail - onCancel: ");
                    sb5.append(str2);
                    BdpLogger.e("ShareVideoHelper", StringBuilderCache.release(sb5));
                    InterfaceC1799460won interfaceC1799460won = c1799470woo;
                    if (interfaceC1799460won != null) {
                        ((C1799470woo) interfaceC1799460won).LIZ(str2);
                    }
                }
            };
            final JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("channel", UGCMonitor.TYPE_VIDEO);
            jSONObject.putOpt("withShareTicket", Boolean.FALSE);
            final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObjectOptJSONObject.putOpt("videoPath", str);
            BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: X.0woe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final BdpAppContext bdpAppContext2 = bdpAppContext;
                    final JSONObject jSONObject2 = jSONObjectOptJSONObject;
                    final JSONObject jSONObject3 = jSONObject;
                    final InterfaceC1805750wyw interfaceC1805750wyw = r4;
                    C2228691C4q.LIZ(bdpAppContext2, new InterfaceC494580JKz() { // from class: X.0wod
                        @Override // X.InterfaceC494580JKz
                        public final void LIZ(String videoID) throws JSONException {
                            Intrinsics.checkNotNullParameter(videoID, "videoID");
                            if (!TextUtils.isEmpty(videoID)) {
                                jSONObject2.putOpt("alias_id", videoID);
                            }
                            jSONObject3.put(MiPushMessage.KEY_EXTRA, jSONObject2);
                            BdpThreadUtil.runOnWorkThread(new RunnableC1805730wyu(bdpAppContext2, interfaceC1805750wyw, jSONObject3));
                        }
                    }, null);
                }
            });
            return;
        }
        BdpLogger.e("ShareVideoHelper", "videoPath is empty");
        if (c1799470woo != null) {
            c1799470woo.LIZ("videoPath is empty");
        }
    }
}
