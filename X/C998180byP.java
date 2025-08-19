package X;

import bytekn.foundation.logger.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0byP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998180byP {
    public final String LIZ;

    public C998180byP(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
    }

    public final void LIZ(Object value, String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            C998210byS c998210byS = new C998210byS(key, value, z);
            InterfaceC998200byR interfaceC998200byR = C998170byO.LIZ.get(this.LIZ);
            if (interfaceC998200byR != null) {
                interfaceC998200byR.LIZ(c998210byS);
                return;
            }
            throw new IllegalStateException("Scene not initialized.");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.mob.mob18.mob19", "pud", "java/lang/Exception", ProfileManager.VERSION);
            Log.INSTANCE.d(FunctoolsKt.LIZIZ(this), "Scene not initialized.");
        }
    }
}
