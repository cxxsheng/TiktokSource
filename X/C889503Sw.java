package X;

import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Sw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C889503Sw extends C889203St {
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final Set<String> LJI;
    public final String LJII;

    public C889503Sw() {
        this(null, 0, 0, null, null, 63);
    }

    @Override // X.C889203St
    public final String LIZ() {
        return this.LIZJ;
    }

    @Override // X.C889203St
    public final String LIZIZ() {
        return this.LJII;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C889503Sw(String key, int i, int i2, String contentKey, Set features, int i3) {
        String type;
        key = (i3 & 1) != 0 ? "" : key;
        i = (i3 & 2) != 0 ? 0 : i;
        i2 = (i3 & 4) != 0 ? 0 : i2;
        contentKey = (i3 & 8) != 0 ? "" : contentKey;
        features = (i3 & 16) != 0 ? SetsKt__SetsKt.emptySet() : features;
        if ((i3 & 32) != 0) {
            type = "mob_secondary";
        } else {
            type = null;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(contentKey, "contentKey");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(type, "type");
        super(key, type);
        this.LIZJ = key;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = contentKey;
        this.LJI = features;
        this.LJII = type;
    }
}
