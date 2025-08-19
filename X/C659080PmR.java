package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.message.TagDressPageItem;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PmR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659080PmR {
    public final IImageModel LIZ;
    public final TagDressPageItem LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C659080PmR)) {
            return false;
        }
        C659080PmR c659080PmR = (C659080PmR) obj;
        return Intrinsics.areEqual(this.LIZ, c659080PmR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c659080PmR.LIZIZ) && this.LIZJ == c659080PmR.LIZJ;
    }

    public final int hashCode() {
        IImageModel iImageModel = this.LIZ;
        return ((((iImageModel == null ? 0 : iImageModel.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvHonorTagData(avatar=");
        sb.append(this.LIZ);
        sb.append(", tagDressPageItem=");
        sb.append(this.LIZIZ);
        sb.append(", mode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C659080PmR(IImageModel iImageModel, TagDressPageItem tagDressPageItem, int i) {
        Intrinsics.checkNotNullParameter(tagDressPageItem, "tagDressPageItem");
        this.LIZ = iImageModel;
        this.LIZIZ = tagDressPageItem;
        this.LIZJ = i;
    }
}
