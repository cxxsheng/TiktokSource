package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWT, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWT implements C0CWR {

    @SerializedName("image_list")
    public final List<ImageModel> LIZ;

    @SerializedName("more_hint_text")
    public final TextWithOneIconElement LIZIZ;

    @Override // X.C0CWR
    public final ECUrlModel LIZ() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CWT)) {
            return false;
        }
        C0CWT c0cwt = (C0CWT) obj;
        return Intrinsics.areEqual(this.LIZ, c0cwt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cwt.LIZIZ);
    }

    @Override // X.C0CWR
    public final String getDescription() {
        return null;
    }

    public final int hashCode() {
        List<ImageModel> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        TextWithOneIconElement textWithOneIconElement = this.LIZIZ;
        return iHashCode + (textWithOneIconElement != null ? textWithOneIconElement.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeaturedShow(imageList=");
        sb.append(this.LIZ);
        sb.append(", moreHintText=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ImageModel> LIZJ() {
        return this.LIZ;
    }

    public final TextWithOneIconElement LIZLLL() {
        return this.LIZIZ;
    }

    public C0CWT() {
        this(null, null);
    }

    @Override // X.C0CWR
    public final List<ECUrlModel> LIZIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public C0CWT(List<ImageModel> list, TextWithOneIconElement textWithOneIconElement) {
        this.LIZ = list;
        this.LIZIZ = textWithOneIconElement;
    }
}
