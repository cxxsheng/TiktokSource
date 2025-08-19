package X;

import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d17, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038300d17 {
    public final InterfaceC1039280d2h LIZ;
    public final CommentColorMode LIZIZ;
    public final InterfaceC1038170d0u LIZJ;
    public final InterfaceC1039750d3S LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1038300d17) {
            return CheckNpe.checkEqual(((C1038300d17) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DiggBuryComponentContext:%s,%s,%s,%s", LIZ());
    }

    public C1038300d17(C1038360d1D commentComponentContext, CommentColorMode colorMode, InterfaceC1038170d0u diggListener, InterfaceC1039750d3S buryListener) {
        Intrinsics.checkNotNullParameter(commentComponentContext, "commentComponentContext");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        Intrinsics.checkNotNullParameter(diggListener, "diggListener");
        Intrinsics.checkNotNullParameter(buryListener, "buryListener");
        this.LIZ = commentComponentContext;
        this.LIZIZ = colorMode;
        this.LIZJ = diggListener;
        this.LIZLLL = buryListener;
    }
}
