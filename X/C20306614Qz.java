package X;

import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Qz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20306614Qz {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public Pair<AnnieXLynxModel, AnnieXLynxView> LJ;
    public final boolean LJFF;

    public C20306614Qz() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20306614Qz)) {
            return false;
        }
        C20306614Qz c20306614Qz = (C20306614Qz) obj;
        return Intrinsics.areEqual(this.LIZ, c20306614Qz.LIZ) && this.LIZIZ == c20306614Qz.LIZIZ && this.LIZJ == c20306614Qz.LIZJ && this.LIZLLL == c20306614Qz.LIZLLL && Intrinsics.areEqual(this.LJ, c20306614Qz.LJ) && this.LJFF == c20306614Qz.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Pair<AnnieXLynxModel, AnnieXLynxView> pair = this.LJ;
        return ((iHashCode + (pair == null ? 0 : pair.hashCode())) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECBlenderPreloadLynxContext(schema=");
        sb.append(this.LIZ);
        sb.append(", isRunInMainThread=");
        sb.append(this.LIZIZ);
        sb.append(", isEnableMutableContextPreCreate=");
        sb.append(this.LIZJ);
        sb.append(", isLoaded=");
        sb.append(this.LIZLLL);
        sb.append(", preCreateLynxItem=");
        sb.append(this.LJ);
        sb.append(", shouldLoad=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20306614Qz(String schema, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = schema;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = false;
        this.LJ = null;
        this.LJFF = true;
    }
}
