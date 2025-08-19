package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m3X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385760m3X {
    public final ExitActionDescriptorType LIZ;
    public final String LIZIZ;
    public final C1385820m3d LIZJ;
    public final C1385750m3W LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1385760m3X)) {
            return false;
        }
        C1385760m3X c1385760m3X = (C1385760m3X) obj;
        return this.LIZ == c1385760m3X.LIZ && Intrinsics.areEqual(this.LIZIZ, c1385760m3X.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1385760m3X.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1385760m3X.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C1385820m3d c1385820m3d = this.LIZJ;
        int iHashCode2 = (iHashCode + (c1385820m3d == null ? 0 : c1385820m3d.hashCode())) * 31;
        C1385750m3W c1385750m3W = this.LIZLLL;
        return iHashCode2 + (c1385750m3W != null ? c1385750m3W.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExitActionDescriptor(descriptorType=");
        sb.append(this.LIZ);
        sb.append(", descriptorSource=");
        sb.append(this.LIZIZ);
        sb.append(", action=");
        sb.append(this.LIZJ);
        sb.append(", exitDialogUiState=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1385760m3X(ExitActionDescriptorType descriptorType, String descriptorSource, C1385820m3d c1385820m3d, C1385750m3W c1385750m3W) {
        Intrinsics.checkNotNullParameter(descriptorType, "descriptorType");
        Intrinsics.checkNotNullParameter(descriptorSource, "descriptorSource");
        this.LIZ = descriptorType;
        this.LIZIZ = descriptorSource;
        this.LIZJ = c1385820m3d;
        this.LIZLLL = c1385750m3W;
    }

    public /* synthetic */ C1385760m3X(ExitActionDescriptorType exitActionDescriptorType, String str, C1385820m3d c1385820m3d, C1385750m3W c1385750m3W, int i) {
        this(exitActionDescriptorType, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : c1385820m3d, (i & 8) != 0 ? null : c1385750m3W);
    }

    public static C1385760m3X LIZ(C1385760m3X c1385760m3X, String descriptorSource, C1385820m3d c1385820m3d, C1385750m3W c1385750m3W, int i) {
        ExitActionDescriptorType descriptorType;
        if ((i & 1) != 0) {
            descriptorType = c1385760m3X.LIZ;
        } else {
            descriptorType = null;
        }
        if ((i & 2) != 0) {
            descriptorSource = c1385760m3X.LIZIZ;
        }
        if ((i & 4) != 0) {
            c1385820m3d = c1385760m3X.LIZJ;
        }
        if ((i & 8) != 0) {
            c1385750m3W = c1385760m3X.LIZLLL;
        }
        c1385760m3X.getClass();
        Intrinsics.checkNotNullParameter(descriptorType, "descriptorType");
        Intrinsics.checkNotNullParameter(descriptorSource, "descriptorSource");
        return new C1385760m3X(descriptorType, descriptorSource, c1385820m3d, c1385750m3W);
    }
}
