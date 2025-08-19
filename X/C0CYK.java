package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv3.repository.dto.DetailMoreInfo;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYK, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CYK extends VOIdentifier {
    public static final C0CYL h = new C0CYL();
    public final ECUrlModel b;
    public final int c;
    public final DetailMoreInfo d;
    public final Integer e;
    public final List<ECUrlModel> f;
    public final List<String> g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CYK)) {
            return false;
        }
        C0CYK c0cyk = (C0CYK) obj;
        return Intrinsics.areEqual(this.b, c0cyk.b) && this.c == c0cyk.c && Intrinsics.areEqual(this.d, c0cyk.d) && Intrinsics.areEqual(this.e, c0cyk.e) && Intrinsics.areEqual(this.f, c0cyk.f) && Intrinsics.areEqual(this.g, c0cyk.g);
    }

    public final int hashCode() {
        int iHashCode = ((this.b.hashCode() * 31) + this.c) * 31;
        DetailMoreInfo detailMoreInfo = this.d;
        int iHashCode2 = (iHashCode + (detailMoreInfo == null ? 0 : detailMoreInfo.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<ECUrlModel> list = this.f;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.g;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4DetailImageVO(image=");
        sb.append(this.b);
        sb.append(", index=");
        sb.append(this.c);
        sb.append(", moreInfo=");
        sb.append(this.d);
        sb.append(", showHeight=");
        sb.append(this.e);
        sb.append(", allImages=");
        sb.append(this.f);
        sb.append(", picTypes=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0CYK(ECUrlModel image, int i, DetailMoreInfo detailMoreInfo, Integer num, List<? extends ECUrlModel> list, List<String> list2) {
        Intrinsics.checkNotNullParameter(image, "image");
        this.b = image;
        this.c = i;
        this.d = detailMoreInfo;
        this.e = num;
        this.f = list;
        this.g = list2;
    }
}
