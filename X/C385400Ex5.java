package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ex5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C385400Ex5 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C385400Ex5)) {
            return false;
        }
        C385400Ex5 c385400Ex5 = (C385400Ex5) obj;
        return Intrinsics.areEqual(this.LIZ, c385400Ex5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c385400Ex5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c385400Ex5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c385400Ex5.LIZLLL) && Intrinsics.areEqual(this.LJ, c385400Ex5.LJ) && Intrinsics.areEqual(this.LJFF, c385400Ex5.LJFF) && Intrinsics.areEqual(this.LJI, c385400Ex5.LJI) && Intrinsics.areEqual(this.LJII, c385400Ex5.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c385400Ex5.LJIIIIZZ);
    }

    public final int hashCode() {
        return (((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode();
    }

    public C385400Ex5() {
        this("", "", "", "", "", "", "", "", "");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemaParams(insertRoomId='");
        sb.append(this.LIZ);
        sb.append("', sourceKey='");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZIZ);
        sb2.append('_');
        sb2.append(this.LIZJ);
        sb.append(StringBuilderCache.release(sb2));
        sb.append("', pageTitle='");
        sb.append(this.LIZLLL);
        sb.append("', pageBgUrl='");
        sb.append(this.LJ);
        sb.append("', staggerCardStyle='");
        sb.append(this.LJFF);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C385400Ex5(String insertRoomId, String enterFromMerge, String enterMethod, String pageTitle, String pageBgUrl, String staggerCardStyle, String guideEntranceType, String tabEntranceRoomId, String tabEntranceAnchorId) {
        Intrinsics.checkNotNullParameter(insertRoomId, "insertRoomId");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
        Intrinsics.checkNotNullParameter(pageBgUrl, "pageBgUrl");
        Intrinsics.checkNotNullParameter(staggerCardStyle, "staggerCardStyle");
        Intrinsics.checkNotNullParameter(guideEntranceType, "guideEntranceType");
        Intrinsics.checkNotNullParameter(tabEntranceRoomId, "tabEntranceRoomId");
        Intrinsics.checkNotNullParameter(tabEntranceAnchorId, "tabEntranceAnchorId");
        this.LIZ = insertRoomId;
        this.LIZIZ = enterFromMerge;
        this.LIZJ = enterMethod;
        this.LIZLLL = pageTitle;
        this.LJ = pageBgUrl;
        this.LJFF = staggerCardStyle;
        this.LJI = guideEntranceType;
        this.LJII = tabEntranceRoomId;
        this.LJIIIIZZ = tabEntranceAnchorId;
    }
}
