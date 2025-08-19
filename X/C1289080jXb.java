package X;

import Y.ACallableS227S0000000_46;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.cathy.CathyInitTask;
import com.ss.android.ugc.aweme.cathy.CathyOptV1;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.ipc.IPCOptAB;
import com.ss.android.ugc.aweme.ipc.IPCOptDevAB;
import com.ss.android.ugc.aweme.ipc.IPCOptResultAB;
import com.ss.android.ugc.aweme.ipc.NetInfoOptAB;
import com.ss.android.ugc.aweme.ipc.NetInfoOptPlusAB;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0jXb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289080jXb {
    public static void LIZ() {
        C1289180jXl c1289180jXl;
        boolean booleanValue;
        boolean booleanValue2;
        C1270140j33 c1270140j33;
        String strLIZLLL;
        C1263400isB c1263400isB;
        C1289190jXm c1289190jXm;
        C1288790jX8 c1288790jX8;
        C1289210jXo c1289210jXo;
        Object objCreateFailure;
        C1289200jXn c1289200jXn;
        try {
            c1289180jXl = (C1289180jXl) ABManager.getInstance().getValueSafely(true, "class_name_opt", 31744, C1289180jXl.class, C1289150jXi.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.op.cla24", "u", "java/lang/Throwable", ProfileManager.VERSION);
            c1289180jXl = C1289150jXi.LIZ;
        }
        C1289150jXi.LIZIZ = c1289180jXl;
        int intValue = 0;
        try {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "opt_slow_get_process_name", 31744, false);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ex.pro200", "u", "java/lang/Throwable", ProfileManager.VERSION);
            booleanValue = false;
        }
        C440520H9b.LIZ = booleanValue;
        try {
            booleanValue2 = ABManager.getInstance().getBooleanValue(true, "opt_runtime_exec", 31744, false);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.op.slo.run6", "u", "java/lang/Throwable", ProfileManager.VERSION);
            booleanValue2 = false;
        }
        C0I80.LIZ = booleanValue2;
        IPCOptDevAB.INSTANCE.update();
        IPCLiveOptAB.INSTANCE.update();
        IPCOptResultAB.INSTANCE.update();
        IPCOptAB.INSTANCE.update();
        NetInfoOptPlusAB.INSTANCE.update();
        NetInfoOptAB.INSTANCE.update();
        if (!C2377771Hvo.LIZIZ) {
            C2377771Hvo.LIZIZ = true;
            System.currentTimeMillis();
            try {
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.op.sli9.dof1", "u", "java/lang/Throwable", ProfileManager.VERSION);
            }
            try {
                c1288790jX8 = (C1288790jX8) ABManager.getInstance().getValueSafely(true, "do_frame_homepage_hot", 31744, C1288790jX8.class, C1288800jX9.LIZ);
            } catch (Throwable th5) {
                CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.op.dof.hom59", "u", "java/lang/Throwable", ProfileManager.VERSION);
                c1288790jX8 = C1288800jX9.LIZ;
            }
            C1288800jX9.LIZIZ = c1288790jX8;
            try {
                c1289210jXo = (C1289210jXo) ABManager.getInstance().getValueSafely(true, "do_frame_video_play", 31744, C1289210jXo.class, C1289130jXg.LIZ);
            } catch (Throwable th6) {
                CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.op.dof.vid266", "u", "java/lang/Throwable", ProfileManager.VERSION);
                c1289210jXo = C1289130jXg.LIZ;
            }
            C1289130jXg.LIZIZ = c1289210jXo;
            try {
                objCreateFailure = (C1288780jX7) ABManager.getInstance().getValueSafely(true, "do_frame_live_preview", 31744, C1288780jX7.class, C1288810jXA.LIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th7) {
                CatcherTrace.reportThrowable(th7, "c.s.a.u.aw.op.dof.liv471", "u", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th7);
                Result.m1866constructorimpl(objCreateFailure);
            }
            C1288780jX7 c1288780jX7 = C1288810jXA.LIZ;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = c1288780jX7;
            }
            C1288810jXA.LIZIZ = (C1288780jX7) objCreateFailure;
            try {
                c1289200jXn = (C1289200jXn) ABManager.getInstance().getValueSafely(true, "do_frame_live_inner", 31744, C1289200jXn.class, C1289120jXf.LIZ);
            } catch (Throwable th8) {
                CatcherTrace.reportThrowable(th8, "c.s.a.u.aw.op.dof.liv426", "u", "java/lang/Throwable", ProfileManager.VERSION);
                c1289200jXn = C1289120jXf.LIZ;
            }
            C1289120jXf.LIZIZ = c1289200jXn;
        }
        ABManager aBManager = ABManager.getInstance();
        C436101g4 c436101g4 = C436201g5.LIZ;
        C436101g4 c436101g42 = (C436101g4) aBManager.getValueSafely(true, "page_load_block_gc_opt", 31744, C436101g4.class, c436101g4);
        if (c436101g42 != null) {
            c436101g4 = c436101g42;
        }
        c436101g4.LIZ(C436201g5.LIZIZ);
        try {
            c1270140j33 = (C1270140j33) ABManager.getInstance().getValueSafely(true, "fluency_attribution", 31744, C1270140j33.class, C1270150j34.LIZ);
        } catch (Throwable th9) {
            CatcherTrace.reportThrowable(th9, "c.s.a.u.aw.fp.at.flu3", "u", "java/lang/Throwable", ProfileManager.VERSION);
            c1270140j33 = C1270150j34.LIZ;
        }
        C1270150j34.LIZIZ = c1270140j33;
        if (c1270140j33 != null) {
            strLIZLLL = c1270140j33.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        C1270150j34.LIZJ = TextUtils.equals(strLIZLLL, "all");
        try {
            c1263400isB = (C1263400isB) ABManager.getInstance().getValueSafely(true, "slide_monitor", 31744, C1263400isB.class, C1263410isC.LIZ);
        } catch (Throwable th10) {
            CatcherTrace.reportThrowable(th10, "c.s.a.u.aw.fp.sli36", "u", "java/lang/Throwable", ProfileManager.VERSION);
            c1263400isB = C1263410isC.LIZ;
        }
        C1263410isC.LIZIZ = c1263400isB;
        C20988083z c20988083z = AnonymousClass0840.LIZ;
        try {
            AnonymousClass0840.LIZIZ = (C20988083z) ABManager.getInstance().getValueSafely(true, "text_view_opt", 31744, C20988083z.class, AnonymousClass0840.LIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tex.tex69", "u", "java/lang/Exception", ProfileManager.VERSION);
            AnonymousClass0840.LIZIZ = AnonymousClass0840.LIZ;
        }
        C1289100jXd.LIZJ = ABManager.getInstance().getIntValue(true, "app_compat_init_opt", 31744, 0);
        Keva.getRepo("ab_repo_cold_boot").storeInt("key_app_compat_init_opt", C1289100jXd.LIZJ);
        C1289100jXd.LIZ = true;
        C1289090jXc.LIZJ = ABManager.getInstance().getIntValue(true, "font_callback_opt", 31744, 0);
        Keva.getRepo("ab_repo_cold_boot").storeInt("key_font_callback_opt", C1289090jXc.LIZJ);
        C1289090jXc.LIZ = true;
        try {
            c1289190jXm = (C1289190jXm) ABManager.getInstance().getValueSafely(true, "view_shadow_opt", 31744, C1289190jXm.class, C1289160jXj.LIZ);
        } catch (Throwable th11) {
            CatcherTrace.reportThrowable(th11, "c.s.a.u.aw.tex.vie29", "u", "java/lang/Throwable", ProfileManager.VERSION);
            c1289190jXm = C1289160jXj.LIZ;
        }
        C1289160jXj.LIZIZ = c1289190jXm;
        CathyInitTask cathyInitTask = CathyInitTask.a;
        cathyInitTask.getClass();
        if (CathyOptV1.LIZ()) {
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add((LegoTask) cathyInitTask);
            transaction.commit();
        }
        C1289110jXe.LIZJ = ABManager.getInstance().getIntValue(true, "material_init_opt", 31744, 0);
        Keva.getRepo("ab_repo_cold_boot").storeInt("key_material_init_opt", C1289110jXe.LIZJ);
        C1289110jXe.LIZ = true;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "on_predraw_report_int", 31744, 5);
        } catch (Throwable th12) {
            CatcherTrace.reportThrowable(th12, "c.s.a.u.aw.ab.OnPreDrawReportAB", "u", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C1077710e2g.LIZ = intValue;
        Task.call(new ACallableS227S0000000_46(1), Task.BACKGROUND_EXECUTOR);
    }
}
