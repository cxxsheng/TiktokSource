package X;

import android.app.Activity;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.model.ProfitRemindModel;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fmE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1144390fmE implements Runnable {
    public CallbackRunnable _d_p;
    public final InterfaceC1144360fmB a;

    @Override // java.lang.Runnable
    public final void run() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ProfitRemindRequest_run_handler");
        try {
            String strExecuteGet = LuckyCatConfigManager.getInstance().executeGet(20480, LuckyCatConfigManager.getInstance().addCommonParams(LuckyCatConfigManager.getInstance().getProfitRemindUrl(), true));
            if (TextUtils.isEmpty(strExecuteGet)) {
                transmitHandler.post(new Runnable() { // from class: X.0fmG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1144360fmB interfaceC1144360fmB = this.a.a;
                        if (interfaceC1144360fmB != null) {
                            ((C1144430fmI) interfaceC1144360fmB).LIZ.LIZIZ = false;
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObject = new JSONObject(strExecuteGet);
            if (!C1142800fjf.LIZ(jSONObject)) {
                transmitHandler.post(new Runnable() { // from class: X.0fmC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        jSONObject.optInt("err_no");
                        jSONObject.optString("err_tips");
                        InterfaceC1144360fmB interfaceC1144360fmB = this.b.a;
                        if (interfaceC1144360fmB != null) {
                            ((C1144430fmI) interfaceC1144360fmB).LIZ.LIZIZ = false;
                        }
                    }
                });
                return;
            }
            final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                transmitHandler.post(new Runnable() { // from class: X.0fmH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1144360fmB interfaceC1144360fmB = this.a.a;
                        if (interfaceC1144360fmB != null) {
                            ((C1144430fmI) interfaceC1144360fmB).LIZ.LIZIZ = false;
                        }
                    }
                });
            } else {
                transmitHandler.post(new Runnable() { // from class: X.0fm5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        JSONObject jSONObject2 = jSONObjectOptJSONObject;
                        final ProfitRemindModel profitRemindModel = null;
                        if (jSONObject2 != null) {
                            try {
                                ProfitRemindModel profitRemindModel2 = new ProfitRemindModel();
                                profitRemindModel2.LIZ = jSONObject2.optBoolean("should_pop_up", false);
                                profitRemindModel2.LIZIZ = jSONObject2.optString("first_line", "");
                                profitRemindModel2.LIZJ = jSONObject2.optString("second_line", "");
                                profitRemindModel2.LIZLLL = jSONObject2.optLong("next_ts", 0L);
                                profitRemindModel2.LJ = jSONObject2.optString("friend_url", "");
                                profitRemindModel2.LJFF = jSONObject2.optDouble("cash", 0.0d);
                                profitRemindModel2.LJI = jSONObject2.optString("button_text", "");
                                jSONObject2.optString("bg_img_url", "");
                                String strOptString = jSONObject2.optString("key", "");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                                ProfitRemindModel.ProfitType profitType = ProfitRemindModel.ProfitType.APPRENTICE;
                                if (profitType.key.equals(strOptString)) {
                                    profitRemindModel2.LJII = profitType;
                                } else {
                                    ProfitRemindModel.ProfitType profitType2 = ProfitRemindModel.ProfitType.INVITE_BONUS;
                                    if (profitType2.key.equals(strOptString)) {
                                        profitRemindModel2.LJII = profitType2;
                                    } else {
                                        profitRemindModel2.LJII = null;
                                    }
                                }
                                profitRemindModel = profitRemindModel2;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.mo.ProfitRemindModel", "ext", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                        InterfaceC1144360fmB interfaceC1144360fmB = this.b.a;
                        if (interfaceC1144360fmB != null) {
                            C1144430fmI c1144430fmI = (C1144430fmI) interfaceC1144360fmB;
                            c1144430fmI.LIZ.LIZ = profitRemindModel.LIZLLL;
                            C1150310fvm c1150310fvmLIZ = C1150310fvm.LIZ();
                            long j = c1144430fmI.LIZ.LIZ;
                            c1150310fvmLIZ.LJ("key_next_profit_remind_time");
                            SharedPreferences.Editor editorEdit = c1150310fvmLIZ.LIZ.edit();
                            editorEdit.putLong("key_next_profit_remind_time", j);
                            editorEdit.apply();
                            c1144430fmI.LIZ.LIZIZ = false;
                            if (profitRemindModel.LIZ) {
                                c1144430fmI.LIZ.getClass();
                                final Activity topActivity = LifecycleSDK.getTopActivity();
                                if (topActivity != null) {
                                    final InterfaceC1144290fm4 profitRemindDialog = LuckyCatConfigManager.getInstance().getProfitRemindDialog(topActivity);
                                    new Object(topActivity, profitRemindModel, profitRemindDialog) { // from class: X.0fm6
                                        {
                                            if (profitRemindDialog != null) {
                                                profitRemindDialog.initDialog(profitRemindModel, new C1144320fm7(this, profitRemindDialog, topActivity));
                                            }
                                        }
                                    };
                                    if (profitRemindDialog != null) {
                                        profitRemindDialog.show();
                                    }
                                    C1156380g5Z.LJIIJJI("profit_remind");
                                }
                            }
                        }
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.n.req1.ProfitRemindRequest", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            transmitHandler.post(new Runnable() { // from class: X.0fmF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1144360fmB interfaceC1144360fmB = this.b.a;
                    if (interfaceC1144360fmB != null) {
                        th.toString();
                        ((C1144430fmI) interfaceC1144360fmB).LIZ.LIZIZ = false;
                    }
                }
            });
        }
    }

    public RunnableC1144390fmE(C1144430fmI c1144430fmI) {
        this.a = c1144430fmI;
    }
}
