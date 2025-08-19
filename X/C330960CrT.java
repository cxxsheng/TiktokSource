package X;

import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CrT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330960CrT {

    @SerializedName("index")
    public final Integer LIZ;

    @SerializedName("scaling")
    public final Float LIZIZ;

    @SerializedName("cell")
    public final HeaderContentModel LIZJ;

    @SerializedName("click_action")
    public final IAction LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C330960CrT)) {
            return false;
        }
        C330960CrT c330960CrT = (C330960CrT) obj;
        return Intrinsics.areEqual(this.LIZ, c330960CrT.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c330960CrT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c330960CrT.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c330960CrT.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        HeaderContentModel headerContentModel = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (headerContentModel == null ? 0 : headerContentModel.hashCode())) * 31;
        IAction iAction = this.LIZLLL;
        return iHashCode3 + (iAction != null ? iAction.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderMultiContent(index=");
        sb.append(this.LIZ);
        sb.append(", scaling=");
        sb.append(this.LIZIZ);
        sb.append(", cell=");
        sb.append(this.LIZJ);
        sb.append(", clickAction=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HeaderContentModel LIZ() {
        return this.LIZJ;
    }

    public final IAction LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C330960CrT() {
        this(null, null, null, null);
    }

    public C330960CrT(Integer num, Float f, HeaderContentModel headerContentModel, IAction iAction) {
        this.LIZ = num;
        this.LIZIZ = f;
        this.LIZJ = headerContentModel;
        this.LIZLLL = iAction;
    }
}
