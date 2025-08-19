package X;

import android.view.SurfaceView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qbk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677930Qbk {
    public final Function1<SurfaceView, Unit> LIZ;
    public final Function1<SurfaceView, Unit> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C677930Qbk) {
            return CheckNpe.checkEqual(((C677930Qbk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelectFramePreviewActions:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C677930Qbk(Function1<? super SurfaceView, Unit> initNleSession, Function1<? super SurfaceView, Unit> updateSurfaceView) {
        Intrinsics.checkNotNullParameter(initNleSession, "initNleSession");
        Intrinsics.checkNotNullParameter(updateSurfaceView, "updateSurfaceView");
        this.LIZ = initNleSession;
        this.LIZIZ = updateSurfaceView;
    }
}
