package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02zC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C809502zC {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ;
    public final C036U LIZIZ;

    public C809502zC() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C809502zC) {
            return CheckNpe.checkEqual(((C809502zC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SequenceItemProviderPair:%s,%s", LIZ());
    }

    public C809502zC(String name, C036U provider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = name;
        this.LIZIZ = provider;
    }
}
