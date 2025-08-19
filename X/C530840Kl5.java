package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kl5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C530840Kl5 {
    public final ArrayList<C530930KlE> LIZ;
    public final ArrayList<String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C530840Kl5) {
            return CheckNpe.checkEqual(((C530840Kl5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CopyMediaInfo:%s,%s", LIZ());
    }

    public C530840Kl5() {
        this(new ArrayList(), new ArrayList());
    }

    public C530840Kl5(ArrayList<C530930KlE> imageInfos, ArrayList<String> videoPaths) {
        Intrinsics.checkNotNullParameter(imageInfos, "imageInfos");
        Intrinsics.checkNotNullParameter(videoPaths, "videoPaths");
        this.LIZ = imageInfos;
        this.LIZIZ = videoPaths;
    }
}
