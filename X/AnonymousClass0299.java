package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0299, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0299 {

    @SerializedName("creation_id")
    public final String LIZ;

    @SerializedName("pic_nums")
    public final Integer LIZIZ;

    @SerializedName("bach_content_feature")
    public final String LIZJ;

    @SerializedName("image_datas")
    public final List<C425020Gen> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0299)) {
            return false;
        }
        AnonymousClass0299 anonymousClass0299 = (AnonymousClass0299) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass0299.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass0299.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass0299.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass0299.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<C425020Gen> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContentUnderstandingRequestParams(creationId=");
        sb.append(this.LIZ);
        sb.append(", picNums=");
        sb.append(this.LIZIZ);
        sb.append(", bachContentFeature=");
        sb.append(this.LIZJ);
        sb.append(", imageDatas=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass0299(String creationId, Integer num, String str, List<C425020Gen> list) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = creationId;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = list;
    }
}
