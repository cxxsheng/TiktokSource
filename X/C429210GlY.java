package X;

import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GlY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429210GlY {
    public final InterfaceC741680SwN LIZ;
    public final boolean LIZIZ;
    public final InfiniWindowsPreviewApi.PackFrom LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C429210GlY) {
            return CheckNpe.checkEqual(((C429210GlY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniWindowsPreviewApi$PackLiveData:%s,%s,%s", LIZ());
    }

    public C429210GlY(InterfaceC741680SwN pack, boolean z, InfiniWindowsPreviewApi.PackFrom from) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = pack;
        this.LIZIZ = z;
        this.LIZJ = from;
    }
}
