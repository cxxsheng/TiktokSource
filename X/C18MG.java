package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.log.point.MobTracePoint;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.18MG, reason: invalid class name */
/* loaded from: classes40.dex */
public /* synthetic */ class C18MG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MobTracePoint.Mob.values().length];
        try {
            iArr[MobTracePoint.Mob.PICK_ENTRY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.log.par.ErrorTraceInterceptor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MobTracePoint.Mob.PICK_SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.com1.spl.log.par.ErrorTraceInterceptor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
