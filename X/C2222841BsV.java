package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.reader.model.custom_view.page.PageElement;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1BsV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2222841BsV {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final int LJFF;
    public final PageElement LJI;
    public final JSONObject LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2222841BsV)) {
            return false;
        }
        C2222841BsV c2222841BsV = (C2222841BsV) obj;
        return Intrinsics.areEqual(this.LIZ, c2222841BsV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2222841BsV.LIZIZ) && this.LIZJ == c2222841BsV.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2222841BsV.LIZLLL) && Intrinsics.areEqual(this.LJ, c2222841BsV.LJ) && this.LJFF == c2222841BsV.LJFF && Intrinsics.areEqual(this.LJI, c2222841BsV.LJI) && Intrinsics.areEqual(this.LJII, c2222841BsV.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31;
        Integer num = this.LJ;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.LJFF) * 31;
        PageElement pageElement = this.LJI;
        int iHashCode3 = (iHashCode2 + (pageElement == null ? 0 : pageElement.hashCode())) * 31;
        JSONObject jSONObject = this.LJII;
        return iHashCode3 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewNode(contentId=");
        sb.append(this.LIZ);
        sb.append(", contentType=");
        sb.append(this.LIZIZ);
        sb.append(", offset=");
        sb.append(this.LIZJ);
        sb.append(", viewType=");
        sb.append(this.LIZLLL);
        sb.append(", pageNo=");
        sb.append(this.LJ);
        sb.append(", status=");
        sb.append(this.LJFF);
        sb.append(", pageElement=");
        sb.append(this.LJI);
        sb.append(", extra=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2222841BsV(String contentId, String contentType, int i, String viewType, Integer num, int i2, PageElement pageElement, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        this.LIZ = contentId;
        this.LIZIZ = contentType;
        this.LIZJ = i;
        this.LIZLLL = viewType;
        this.LJ = num;
        this.LJFF = i2;
        this.LJI = pageElement;
        this.LJII = jSONObject;
    }
}
