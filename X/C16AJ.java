package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16AJ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16AJ implements AnonymousClass1688 {
    public static final C16AJ LJI = new C16AJ(false, (String) null, (String) (0 == true ? 1 : 0), (UrlModel) (0 == true ? 1 : 0), (C1013310cMo) (0 == true ? 1 : 0), 63);
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final UrlModel LIZLLL;
    public final C16AO LJ;
    public final C1013310cMo LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C16AJ() {
        this(false, (String) null, (String) (0 == true ? 1 : 0), (UrlModel) (0 == true ? 1 : 0), (C1013310cMo) (0 == true ? 1 : 0), 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16AJ)) {
            return false;
        }
        C16AJ c16aj = (C16AJ) obj;
        return this.LIZ == c16aj.LIZ && Intrinsics.areEqual(this.LIZIZ, c16aj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16aj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16aj.LIZLLL) && Intrinsics.areEqual(this.LJ, c16aj.LJ) && Intrinsics.areEqual(this.LJFF, c16aj.LJFF);
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        C1013310cMo c1013310cMo = this.LJFF;
        return iHashCode + (c1013310cMo == null ? 0 : c1013310cMo.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseViewState(isAnchorEnable=");
        sb.append(this.LIZ);
        sb.append(", tag=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", icon=");
        sb.append(this.LIZLLL);
        sb.append(", style=");
        sb.append(this.LJ);
        sb.append(", anchorStyle=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C16AJ LIZ(C16AJ c16aj, C16AO c16ao, int i) {
        boolean z;
        String tag;
        String title;
        UrlModel icon;
        C16AO style = c16ao;
        if ((i & 1) != 0) {
            z = c16aj.LIZ;
        } else {
            z = false;
        }
        C1013310cMo c1013310cMo = null;
        if ((i & 2) != 0) {
            tag = c16aj.LIZIZ;
        } else {
            tag = null;
        }
        if ((i & 4) != 0) {
            title = c16aj.LIZJ;
        } else {
            title = null;
        }
        if ((i & 8) != 0) {
            icon = c16aj.LIZLLL;
        } else {
            icon = null;
        }
        if ((i & 16) != 0) {
            style = c16aj.LJ;
        }
        if ((i & 32) != 0) {
            c1013310cMo = c16aj.LJFF;
        }
        c16aj.getClass();
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(style, "style");
        return new C16AJ(z, tag, title, icon, style, c1013310cMo);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C16AJ(boolean z, String str, String str2, UrlModel urlModel, C1013310cMo c1013310cMo, int i) {
        C20772116Aa c20772116Aa;
        UrlModel urlModel2 = urlModel;
        String str3 = str;
        boolean z2 = (i & 1) != 0 ? false : z;
        str3 = (i & 2) != 0 ? "" : str3;
        String str4 = (i & 4) == 0 ? str2 : "";
        urlModel2 = (i & 8) != 0 ? new UrlModel() : urlModel2;
        if ((i & 16) != 0) {
            c20772116Aa = new C16AO() { // from class: X.16Aa
            };
        } else {
            c20772116Aa = null;
        }
        this(z2, str3, str4, urlModel2, c20772116Aa, (i & 32) == 0 ? c1013310cMo : null);
    }

    public C16AJ(boolean z, String tag, String title, UrlModel icon, C16AO style, C1013310cMo c1013310cMo) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(style, "style");
        this.LIZ = z;
        this.LIZIZ = tag;
        this.LIZJ = title;
        this.LIZLLL = icon;
        this.LJ = style;
        this.LJFF = c1013310cMo;
    }
}
