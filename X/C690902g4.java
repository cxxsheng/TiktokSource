package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.02g4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C690902g4 {
    public static void LIZ() {
        if (AppContextManager.INSTANCE.isPreinstall()) {
            try {
                C698802hL.LIZ();
                return;
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.HiddenApiAccessUtil", "removeHiddenApiRestriction", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                System.out.println((Object) "第二次加载 libflipped.so");
                return;
            }
        }
        C698802hL.LIZ();
    }
}
