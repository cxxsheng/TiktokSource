package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC682102ee implements InterfaceC669002cX {
    public InterfaceC682202ef LIZ;
    public boolean LIZIZ;

    public abstract InterfaceC682202ef LIZJ(Context context);

    @Override // X.InterfaceC669002cX
    public final boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.LIZIZ) {
            this.LIZIZ = true;
            this.LIZ = LIZJ(context);
        }
        if (this.LIZ != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC669002cX
    public final boolean LIZIZ(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zLIZ = false;
        try {
            if (!this.LIZIZ) {
                this.LIZIZ = true;
                this.LIZ = LIZJ(context);
            }
            InterfaceC682202ef interfaceC682202ef = this.LIZ;
            if (interfaceC682202ef == null) {
                return false;
            }
            zLIZ = interfaceC682202ef.LIZ(z);
            return zLIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas46.ref18", "sebas6ena", "java/lang/Throwable", ProfileManager.VERSION);
            return zLIZ;
        }
    }
}
