package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PdI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653410PdI {
    public final C653870Pe2 LIZ;
    public final C653550PdW LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C653410PdI) {
            return CheckNpe.checkEqual(((C653410PdI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SourceCompositionModel:%s,%s", LIZ());
    }

    public C653410PdI(C653870Pe2 songSourceModel, C653550PdW videoSourceModel) {
        Intrinsics.checkNotNullParameter(songSourceModel, "songSourceModel");
        Intrinsics.checkNotNullParameter(videoSourceModel, "videoSourceModel");
        this.LIZ = songSourceModel;
        this.LIZIZ = videoSourceModel;
    }
}
