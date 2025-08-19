package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wNM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1782450wNM {
    public final SurfaceTexture LIZ;
    public final Surface LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;

    public final boolean LIZ() {
        try {
            if (!this.LIZLLL) {
                return true;
            }
            this.LIZIZ.release();
            this.LIZ.release();
            this.LIZLLL = false;
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.liv16.con5.sur.sur20", "rel", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e(this.LIZJ, "release surface exception:", e);
            return false;
        }
    }

    public C1782450wNM(Surface surface, SurfaceTexture surfaceTexture) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.LIZ = surfaceTexture;
        this.LIZIZ = surface;
        this.LIZJ = "SurfaceHolder";
        this.LIZLLL = true;
    }
}
