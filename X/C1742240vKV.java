package X;

import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vKV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1742240vKV {
    public final int LIZ;
    public Resources LIZIZ;

    public C1742240vKV() {
        this(3);
    }

    public final int hashCode() {
        int iHashCode;
        int i = this.LIZ * 31;
        Resources resources = this.LIZIZ;
        if (resources != null) {
            iHashCode = resources.hashCode();
        } else {
            iHashCode = 0;
        }
        return i + iHashCode;
    }

    public C1742240vKV(int i) {
        this.LIZ = i;
    }

    public final boolean equals(Object obj) {
        Resources resources;
        if (!(obj instanceof C1742240vKV) || (resources = ((C1742240vKV) obj).LIZIZ) == null || this.LIZIZ == null) {
            return false;
        }
        Long lValueOf = null;
        Long lValueOf2 = Long.valueOf(resources.getId());
        Resources resources2 = this.LIZIZ;
        if (resources2 != null) {
            lValueOf = Long.valueOf(resources2.getId());
        }
        if (!Intrinsics.areEqual(lValueOf2, lValueOf)) {
            return false;
        }
        return true;
    }
}
