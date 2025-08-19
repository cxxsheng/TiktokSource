package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Trd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764220Trd {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C764220Trd) {
            return CheckNpe.checkEqual(((C764220Trd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnifyEditorApi$ClipLiveData:%s,%s,%s", LIZ());
    }

    public C764220Trd(String clip, boolean z, String from) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = clip;
        this.LIZIZ = z;
        this.LIZJ = from;
    }
}
