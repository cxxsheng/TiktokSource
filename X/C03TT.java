package X;

import X.C03TP;
import com.ss.android.ugc.aweme.feed.experience.SingleColumnFeedSequenceConfig$1;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03TT, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03TT extends C889203St {
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final Function4<? super C03TP, ? super String, ? super Aweme, ? super Map<String, ? extends Object>, Boolean> LJFF;
    public final Set<String> LJI;
    public final Set<String> LJII;
    public final Set<String> LJIIIIZZ;
    public final String LJIIIZ;
    public final Map<String, String[]> LJIIJ;
    public final int LJIIJJI;
    public final Map<String, ? extends Object> LJIIL;

    public C03TT() {
        this(null, 0, 0, null, null, null, null, null, null, 0, 2047);
    }

    public final Object[] LIZJ() {
        return new Object[]{this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, Integer.valueOf(this.LJIIJJI), this.LJIIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03TT) {
            return CheckNpe.checkEqual(((C03TT) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SingleColumnFeedSequenceConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    @Override // X.C889203St
    public final String LIZ() {
        return this.LIZJ;
    }

    @Override // X.C889203St
    public final String LIZIZ() {
        return this.LJIIIZ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C03TT(String key, int i, int i2, Function4 itemFilter, Set custom, Set extra, Set features, String type, Map rawFilter, int i3, int i4) {
        Map<String, ? extends Object> others;
        key = (i4 & 1) != 0 ? "" : key;
        i = (i4 & 2) != 0 ? 0 : i;
        i2 = (i4 & 4) != 0 ? 0 : i2;
        itemFilter = (i4 & 8) != 0 ? (SingleColumnFeedSequenceConfig$1) new Function4<C03TP, String, Aweme, Map<String, ? extends Object>, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.experience.SingleColumnFeedSequenceConfig$1
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Boolean invoke(C03TP c03tp, String str, Aweme aweme, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(c03tp, "<unused var>");
                Intrinsics.checkNotNullParameter(str, "<unused var>");
                Intrinsics.checkNotNullParameter(aweme, "<unused var>");
                return Boolean.TRUE;
            }
        } : itemFilter;
        custom = (i4 & 16) != 0 ? SetsKt__SetsKt.emptySet() : custom;
        extra = (i4 & 32) != 0 ? SetsKt__SetsKt.emptySet() : extra;
        features = (i4 & 64) != 0 ? SetsKt__SetsKt.emptySet() : features;
        type = (i4 & 128) != 0 ? "read" : type;
        rawFilter = (i4 & 256) != 0 ? MapsKt__MapsKt.emptyMap() : rawFilter;
        i3 = (i4 & 512) != 0 ? 0 : i3;
        if ((i4 & 1024) != 0) {
            others = MapsKt__MapsKt.emptyMap();
        } else {
            others = null;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(itemFilter, "itemFilter");
        Intrinsics.checkNotNullParameter(custom, "custom");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(rawFilter, "rawFilter");
        Intrinsics.checkNotNullParameter(others, "others");
        super(key, type);
        this.LIZJ = key;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = itemFilter;
        this.LJI = custom;
        this.LJII = extra;
        this.LJIIIIZZ = features;
        this.LJIIIZ = type;
        this.LJIIJ = rawFilter;
        this.LJIIJJI = i3;
        this.LJIIL = others;
    }
}
