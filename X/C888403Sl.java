package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Sl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C888403Sl extends C889203St {
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final Set<String> LJFF;
    public final String LJI;

    public C888403Sl() {
        this(null, 0, null, null, 31);
    }

    public final Object[] LIZJ() {
        return new Object[]{this.LIZJ, Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C888403Sl) {
            return CheckNpe.checkEqual(((C888403Sl) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultipleColumnFeedSequenceConfig:%s,%s,%s,%s,%s", LIZJ());
    }

    @Override // X.C889203St
    public final String LIZ() {
        return this.LIZJ;
    }

    @Override // X.C889203St
    public final String LIZIZ() {
        return this.LJI;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C888403Sl(String key, int i, String mainKey, Set features, int i2) {
        String type;
        key = (i2 & 1) != 0 ? "" : key;
        i = (i2 & 2) != 0 ? 0 : i;
        mainKey = (i2 & 4) != 0 ? "" : mainKey;
        features = (i2 & 8) != 0 ? SetsKt__SetsKt.emptySet() : features;
        if ((i2 & 16) != 0) {
            type = "mob_info";
        } else {
            type = null;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(mainKey, "mainKey");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(type, "type");
        super(key, type);
        this.LIZJ = key;
        this.LIZLLL = i;
        this.LJ = mainKey;
        this.LJFF = features;
        this.LJI = type;
    }
}
