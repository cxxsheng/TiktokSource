package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("poi_fps_settings")
/* renamed from: X.017m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3243017m {
    public static final Set<String> LIZ;

    static {
        Object objCreateFailure;
        LIZ = SetsKt__SetsKt.emptySet();
        try {
            C3244017n c3244017n = (C3244017n) SettingsManager.getInstance().getValueSafely("poi_fps_settings", C3244017n.class, null);
            if (c3244017n == null || (objCreateFailure = c3244017n.LIZ()) == null) {
                objCreateFailure = SetsKt__SetsKt.emptySet();
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.p.too3.fp.FpsEnableSettings", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = SetsKt__SetsKt.emptySet();
        }
        LIZ = (Set) objCreateFailure;
    }

    @JvmStatic
    public static final boolean LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return !LIZ.contains(scene);
    }
}
