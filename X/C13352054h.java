package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.054h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13352054h {
    public final Function0<Unit> LIZ;
    public final Function1<Integer, Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C13352054h) {
            return CheckNpe.checkEqual(((C13352054h) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniAILivePhotoBottomLoadingPanelActions:%s,%s,%s,%s", LIZ());
    }

    public C13352054h(Function0 hidePanel, Function0 clickCancel, Function0 clickRetry, Function1 updateProgress) {
        Intrinsics.checkNotNullParameter(hidePanel, "hidePanel");
        Intrinsics.checkNotNullParameter(updateProgress, "updateProgress");
        Intrinsics.checkNotNullParameter(clickCancel, "clickCancel");
        Intrinsics.checkNotNullParameter(clickRetry, "clickRetry");
        this.LIZ = hidePanel;
        this.LIZIZ = updateProgress;
        this.LIZJ = clickCancel;
        this.LIZLLL = clickRetry;
    }
}
