package X;

import android.view.SurfaceView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362950lSk {
    public final Function1<SurfaceView, Unit> LIZ;
    public final Function1<Integer, Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function1<Float, Unit> LJ;
    public final Function1<Float, Unit> LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1362950lSk) {
            return CheckNpe.checkEqual(((C1362950lSk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoPreviewActions:%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1362950lSk(Function1<? super SurfaceView, Unit> createSurface, Function1<? super Integer, Unit> seekProcess, Function0<Unit> clickPlayer, Function0<Unit> seekOver, Function1<? super Float, Unit> changeSpeed, Function1<? super Float, Unit> changeSpeedClickEvent) {
        Intrinsics.checkNotNullParameter(createSurface, "createSurface");
        Intrinsics.checkNotNullParameter(seekProcess, "seekProcess");
        Intrinsics.checkNotNullParameter(clickPlayer, "clickPlayer");
        Intrinsics.checkNotNullParameter(seekOver, "seekOver");
        Intrinsics.checkNotNullParameter(changeSpeed, "changeSpeed");
        Intrinsics.checkNotNullParameter(changeSpeedClickEvent, "changeSpeedClickEvent");
        this.LIZ = createSurface;
        this.LIZIZ = seekProcess;
        this.LIZJ = clickPlayer;
        this.LIZLLL = seekOver;
        this.LJ = changeSpeed;
        this.LJFF = changeSpeedClickEvent;
    }
}
