package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ynH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875400ynH {
    public final List<String> LIZ;
    public final int LIZIZ;
    public final InterfaceC1875020ymf LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1875400ynH) {
            return CheckNpe.checkEqual(((C1875400ynH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CreativeAIFeatureBridge$Input:%s,%s,%s", LIZ());
    }

    public C1875400ynH(List filePaths, int i, C1877130yq4 algorithmListener) {
        Intrinsics.checkNotNullParameter(filePaths, "filePaths");
        Intrinsics.checkNotNullParameter(algorithmListener, "algorithmListener");
        this.LIZ = filePaths;
        this.LIZIZ = i;
        this.LIZJ = algorithmListener;
    }
}
