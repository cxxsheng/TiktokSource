package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.voavhs.head.view.FeaturedComment;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWX, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWX implements C0CWR {
    public final FeaturedComment LIZ;
    public final ECUrlModel LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CWX)) {
            return false;
        }
        C0CWX c0cwx = (C0CWX) obj;
        return Intrinsics.areEqual(this.LIZ, c0cwx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cwx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cwx.LIZJ) && this.LIZLLL == c0cwx.LIZLLL;
    }

    public final int hashCode() {
        FeaturedComment featuredComment = this.LIZ;
        int iHashCode = (featuredComment == null ? 0 : featuredComment.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str = this.LIZJ;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeaturedCommentVO(featuredComment=");
        sb.append(this.LIZ);
        sb.append(", bgImage=");
        sb.append(this.LIZIZ);
        sb.append(", contentDescription=");
        sb.append(this.LIZJ);
        sb.append(", fullscreen=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0CWR
    public final ECUrlModel LIZ() {
        return this.LIZIZ;
    }

    @Override // X.C0CWR
    public final String getDescription() {
        return this.LIZJ;
    }

    public C0CWX() {
        this(null, null, null, true);
    }

    @Override // X.C0CWR
    public final List<ECUrlModel> LIZIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public C0CWX(FeaturedComment featuredComment, ECUrlModel eCUrlModel, String str, boolean z) {
        this.LIZ = featuredComment;
        this.LIZIZ = eCUrlModel;
        this.LIZJ = str;
        this.LIZLLL = z;
    }
}
