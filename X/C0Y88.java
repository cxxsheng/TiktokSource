package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y88, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y88 {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public final C0Y8A LJII;

    public C0Y88() {
        this(null, null, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Y88)) {
            return false;
        }
        C0Y88 c0y88 = (C0Y88) obj;
        return Intrinsics.areEqual(this.LIZ, c0y88.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0y88.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0y88.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0y88.LIZLLL) && Intrinsics.areEqual(this.LJ, c0y88.LJ) && Intrinsics.areEqual(this.LJFF, c0y88.LJFF) && Intrinsics.areEqual(this.LJI, c0y88.LJI) && Intrinsics.areEqual(this.LJII, c0y88.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        C0Y8A c0y8a = this.LJII;
        return iHashCode + (c0y8a == null ? 0 : c0y8a.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchItemClickParams(searchId=");
        sb.append(this.LIZ);
        sb.append(", searchResultId=");
        sb.append(this.LIZIZ);
        sb.append(", listItemId=");
        sb.append(this.LIZJ);
        sb.append(", isAlAddIn=");
        sb.append(this.LIZLLL);
        sb.append(", buttonType=");
        sb.append(this.LJ);
        sb.append(", alAddInButtonType=");
        sb.append(this.LJFF);
        sb.append(", tokenType=");
        sb.append(this.LJI);
        sb.append(", event=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0Y88(String buttonType, C0Y8A c0y8a, int i) {
        String searchId;
        String searchResultId;
        String listItemId;
        String isAlAddIn;
        String alAddInButtonType;
        if ((i & 1) != 0) {
            searchId = "";
        } else {
            searchId = null;
        }
        if ((i & 2) != 0) {
            searchResultId = "";
        } else {
            searchResultId = null;
        }
        if ((i & 4) != 0) {
            listItemId = "";
        } else {
            listItemId = null;
        }
        if ((i & 8) != 0) {
            isAlAddIn = "";
        } else {
            isAlAddIn = null;
        }
        buttonType = (i & 16) != 0 ? "" : buttonType;
        if ((i & 32) != 0) {
            alAddInButtonType = "";
        } else {
            alAddInButtonType = null;
        }
        String tokenType = (i & 64) == 0 ? null : "";
        c0y8a = (i & 128) != 0 ? null : c0y8a;
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(searchResultId, "searchResultId");
        Intrinsics.checkNotNullParameter(listItemId, "listItemId");
        Intrinsics.checkNotNullParameter(isAlAddIn, "isAlAddIn");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(alAddInButtonType, "alAddInButtonType");
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        this.LIZ = searchId;
        this.LIZIZ = searchResultId;
        this.LIZJ = listItemId;
        this.LIZLLL = isAlAddIn;
        this.LJ = buttonType;
        this.LJFF = alAddInButtonType;
        this.LJI = tokenType;
        this.LJII = c0y8a;
    }
}
