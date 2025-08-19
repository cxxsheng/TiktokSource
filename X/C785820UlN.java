package X;

import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UlN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785820UlN implements Comparable<C785820UlN> {
    public final InteractStickerStruct a;
    public final int b;

    public final Object[] LIZIZ() {
        return new Object[]{this.a, Integer.valueOf(this.b)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C785820UlN) {
            return CheckNpe.checkEqual(((C785820UlN) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InteractStickerLayerWrapper:%s,%s", LIZIZ());
    }

    @Override // java.lang.Comparable
    public final int compareTo(C785820UlN c785820UlN) {
        C785820UlN other = c785820UlN;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.b - other.b;
    }

    public C785820UlN(int i, InteractStickerStruct struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        this.a = struct;
        this.b = i;
    }
}
