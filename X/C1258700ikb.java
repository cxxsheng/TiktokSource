package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.channel.CmdManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.legoImp.task.LoginTasks;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import org.json.JSONObject;

/* renamed from: X.0ikb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1258700ikb {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static final String[] LIZJ = {"com.bytedance.fastbot.tweak.FastbotActivity", "com.ss.android.ugc.customactivityoncrash_implement.ui.CustomErrorActivity"};
    public static Boolean LIZLLL;
    public static int LJ;

    public static boolean LIZJ() {
        if (LIZLLL == null) {
            try {
                LIZLLL = false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.cr.cra2", "iscratra1pr", "java/lang/Exception", ProfileManager.VERSION);
                LIZLLL = Boolean.FALSE;
            }
        }
        return LIZLLL.booleanValue();
    }

    public static void LIZIZ(Activity activity) {
        if (!LoginTasks.INSTANCE.isLogin() && !LIZIZ) {
            for (String str : LIZJ) {
                if (activity == null || activity.getClass().getName().equals(str)) {
                    return;
                }
            }
            LoginTasks loginTasks = LoginTasks.INSTANCE;
            C798600VEh localPhoneNum = loginTasks.getLocalPhoneNum();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("+86");
            sb.append(localPhoneNum.LIZ);
            loginTasks.quickLogin(StringBuilderCache.release(sb), String.valueOf(localPhoneNum.LIZIZ), new InterfaceC798620VEj() { // from class: X.0ikc
                @Override // X.InterfaceC798620VEj
                public final void loginSuccess() {
                    C1258700ikb.LIZIZ = true;
                    C1258700ikb.LJ = 0;
                }

                @Override // X.InterfaceC798620VEj
                public final void loginFailed(int i, String str2) {
                    C1258700ikb.LIZIZ = false;
                    int i2 = C1258700ikb.LJ + 1;
                    C1258700ikb.LJ = i2;
                    if (i2 == 1) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("code:");
                        sb2.append(i);
                        sb2.append(" msg:");
                        sb2.append(str2);
                        ALog.e("DebugCrashLog", StringBuilderCache.release(sb2));
                        return;
                    }
                    Activity mainActivity = ActivityStack.getMainActivity();
                    if (mainActivity != null) {
                        C1258700ikb.LIZIZ(mainActivity);
                    }
                }
            });
        }
    }

    public static void LIZ(Context context) {
        String str;
        JSONObject jSONObject;
        String str2 = "";
        try {
            String strLIZ = C442250HFs.LIZIZ(context).LIZ("build_branch");
            String strLIZ2 = C442250HFs.LIZIZ(context).LIZ("target_branch");
            String strLIZ3 = C468000IGt.LIZIZ(context).LIZ("commit", "");
            if (!TextUtils.isEmpty(strLIZ3)) {
                Npth.addTag("coco_inner_vision_automation_slardar_tag", strLIZ3);
            }
            CmdManager cmdManager = CmdManager.LJJI;
            if (CmdManager.LJJIFFI() || CmdManager.LJIIZILJ) {
                Npth.addTag("caseai_inner_vision_automation_slardar_tag", strLIZ3);
                Npth.addTag("caseai_inner_vision_automation_slardar_tag", AppContextManager.INSTANCE.getVersionName());
            }
            if (TextUtils.isEmpty(strLIZ) || "null".equals(strLIZ)) {
                str = "";
            } else {
                str = strLIZ;
            }
            if (!TextUtils.isEmpty(strLIZ2) && !"null".equals(strLIZ2)) {
                str2 = strLIZ2;
            }
            if (!TextUtils.isEmpty(strLIZ)) {
                Npth.addTag("build_branch", strLIZ);
                new StringBuilder();
                Npth.addTag("from_to", O.C(str, "->", str2));
            }
            String strLIZ4 = C442250HFs.LIZIZ(context).LIZ("JENKINS_BUILD_RESULT");
            if (!TextUtils.isEmpty(strLIZ4)) {
                Npth.addTag("jenkins_build_result", strLIZ4);
            }
            C442250HFs c442250HFsLIZIZ = C442250HFs.LIZIZ(context);
            if (!TextUtils.isEmpty("stable_check") && (jSONObject = c442250HFsLIZIZ.LIZ) != null && jSONObject.optBoolean("stable_check", false)) {
                Npth.addTag("develop_apk_type", "develop_stable_test");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.cr.cra2", "abubra2tagifnee", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
