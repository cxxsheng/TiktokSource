package X;

import android.content.Context;
import android.view.SurfaceView;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.asve.editor.ASVEEditor;
import com.ss.android.vesdk.VEEditor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS29S0410000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ALG, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ALG {
    public final C0S1H LIZ;
    public final Lazy LIZIZ;

    public final long LIZ() {
        return this.LIZ.getCurPosition();
    }

    public final long LIZIZ() {
        return this.LIZ.getDuration();
    }

    public final boolean LIZLLL() {
        return LIZJ().d;
    }

    public final C2200071Aws LIZJ() {
        return (C2200071Aws) this.LIZIZ.getValue();
    }

    public final boolean LJ() {
        if (this.LIZ.getState() == VEEditor.VEState.STARTED) {
            return true;
        }
        return false;
    }

    public final void LJI(boolean z) {
        LIZJ().d = z;
    }

    public final void LJII(boolean z) {
        LIZJ().e = z;
    }

    public final boolean LJFF(long j, VEEditor.SEEK_MODE seekMode) {
        Intrinsics.checkNotNullParameter(seekMode, "seekMode");
        if (this.LIZ.LJJJJZ((int) j, seekMode) == 0) {
            return true;
        }
        return false;
    }

    public C1ALG(Context context, SurfaceView surfaceView, LifecycleOwner lifecycleOwner, ASVEEditor veEditor, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(veEditor, "veEditor");
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = veEditor;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS29S0410000_46(context, lifecycleOwner, this, surfaceView, z, 2));
    }
}
