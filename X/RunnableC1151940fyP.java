package X;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.view.JumpKllkActivity;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0fyP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1151940fyP implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final InterfaceC1152010fyW b;
    public final String c = "fe";

    @Override // java.lang.Runnable
    public final void run() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GetOpenUrlRequest_run_handler");
        try {
            String strExecutePost = LuckyCatConfigManager.getInstance().executePost(20480, LuckyCatConfigManager.getInstance().addCommonParams(this.a, true), new JSONObject());
            if (TextUtils.isEmpty(strExecutePost)) {
                transmitHandler.post(new Runnable() { // from class: X.0fyS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1152010fyW interfaceC1152010fyW = this.a.b;
                        if (interfaceC1152010fyW != null) {
                            ((C1152000fyV) interfaceC1152010fyW).LIZ.LIZIZ(false);
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObject = new JSONObject(strExecutePost);
            if (!C1142800fjf.LIZ(jSONObject)) {
                transmitHandler.post(new Runnable() { // from class: X.0fyQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        jSONObject.optInt("err_no");
                        jSONObject.optString("err_tips");
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        if (this.b.b != null) {
                            if (jSONObjectOptJSONObject != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                            }
                            ((C1152000fyV) this.b.b).LIZ.LIZIZ(false);
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                transmitHandler.post(new Runnable() { // from class: X.0fyO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1151990fyU c1151990fyU;
                        InterfaceC1152010fyW interfaceC1152010fyW;
                        if (jSONObjectOptJSONObject == null && (interfaceC1152010fyW = this.b.b) != null) {
                            ((C1152000fyV) interfaceC1152010fyW).LIZ.LIZIZ(false);
                        }
                        JSONObject jSONObject2 = jSONObjectOptJSONObject;
                        if (jSONObject2 != null) {
                            try {
                                c1151990fyU = new C1151990fyU();
                                c1151990fyU.LIZ = jSONObject2.optString("p", "");
                                c1151990fyU.LIZIZ = jSONObject2.optString("i", "");
                                c1151990fyU.LIZJ = jSONObject2.optString("e", "");
                                c1151990fyU.LIZLLL = jSONObject2.optString("b", "");
                                c1151990fyU.LJ = jSONObject2.optString("bn", "");
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.mo.DaoLiangModel", "ext", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        } else {
                            c1151990fyU = null;
                        }
                        RunnableC1151940fyP runnableC1151940fyP = this.b;
                        InterfaceC1152010fyW interfaceC1152010fyW2 = runnableC1151940fyP.b;
                        if (interfaceC1152010fyW2 != null) {
                            String str = runnableC1151940fyP.c;
                            C1151880fyJ c1151880fyJ = ((C1152000fyV) interfaceC1152010fyW2).LIZ;
                            if (c1151990fyU == null) {
                                c1151880fyJ.LIZIZ(false);
                                return;
                            }
                            c1151880fyJ.getClass();
                            String str2 = c1151990fyU.LIZ;
                            String strLIZ = c1151990fyU.LIZIZ;
                            String strLIZ2 = c1151990fyU.LIZJ;
                            String strLIZ3 = c1151990fyU.LIZLLL;
                            String strLIZ4 = c1151990fyU.LJ;
                            if (!TextUtils.isEmpty(str2)) {
                                try {
                                    String strLIZ5 = C443640HLb.LIZ(str2.getBytes("UTF-8"));
                                    if (!TextUtils.isEmpty(strLIZ) && !strLIZ.equalsIgnoreCase("null")) {
                                        strLIZ = C443640HLb.LIZ(strLIZ.getBytes("UTF-8"));
                                    }
                                    if (!TextUtils.isEmpty(strLIZ2)) {
                                        strLIZ2 = C443640HLb.LIZ(strLIZ2.getBytes("UTF-8"));
                                    }
                                    if (!TextUtils.isEmpty(strLIZ3)) {
                                        strLIZ3 = C443640HLb.LIZ(strLIZ3.getBytes("UTF-8"));
                                    }
                                    if (!TextUtils.isEmpty(strLIZ4)) {
                                        strLIZ4 = C443640HLb.LIZ(strLIZ4.getBytes("UTF-8"));
                                    }
                                    if (!TextUtils.isEmpty(strLIZ5)) {
                                        Activity activity = c1151880fyJ.LIZ.get();
                                        Intent intent = new Intent(activity, (Class<?>) JumpKllkActivity.class);
                                        intent.putExtra("p", strLIZ5);
                                        intent.putExtra("i", strLIZ);
                                        intent.putExtra("e", strLIZ2);
                                        intent.putExtra("b", strLIZ3);
                                        intent.putExtra("bn", strLIZ4);
                                        try {
                                            JSONObject jSONObject3 = new JSONObject();
                                            jSONObject3.put("enter_from", str);
                                            jSONObject3.put("is_auto", true);
                                            C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_go_to_market", jSONObject3);
                                        } catch (Throwable th2) {
                                            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.im.ut.AutoDownloadUtil", "sendGoToMarketEvent", "java/lang/Throwable", ProfileManager.VERSION);
                                            th2.getMessage();
                                        }
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                                        c1151880fyJ.LIZIZ(true);
                                        return;
                                    }
                                    c1151880fyJ.LIZIZ(false);
                                    return;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.man.AutoDownloadManager", "handleOnSuccess", "java/lang/Exception", ProfileManager.VERSION);
                                    c1151880fyJ.LIZIZ(false);
                                    return;
                                }
                            }
                            c1151880fyJ.LIZIZ(false);
                        }
                    }
                });
            } else {
                transmitHandler.post(new Runnable() { // from class: X.0fyT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1152010fyW interfaceC1152010fyW = this.a.b;
                        if (interfaceC1152010fyW != null) {
                            ((C1152000fyV) interfaceC1152010fyW).LIZ.LIZIZ(false);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.n.req1.GetOpenUrlRequest", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            transmitHandler.post(new Runnable() { // from class: X.0fyR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1152010fyW interfaceC1152010fyW = this.b.b;
                    if (interfaceC1152010fyW != null) {
                        th.toString();
                        ((C1152000fyV) interfaceC1152010fyW).LIZ.LIZIZ(false);
                    }
                }
            });
        }
    }

    public RunnableC1151940fyP(String str, C1152000fyV c1152000fyV) {
        this.b = c1152000fyV;
        this.a = str;
    }
}
