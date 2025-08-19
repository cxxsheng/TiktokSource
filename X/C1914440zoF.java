package X;

import com.bytedance.locallife.common.adapter.StringJsonAdapterFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zoF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914440zoF {

    @SerializedName("module_title_icon")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public final PoiImageUrlModel LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1914440zoF) && Intrinsics.areEqual(this.LIZ, ((C1914440zoF) obj).LIZ);
    }

    public final int hashCode() {
        PoiImageUrlModel poiImageUrlModel = this.LIZ;
        if (poiImageUrlModel == null) {
            return 0;
        }
        return poiImageUrlModel.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("COIModuleSkinConfig(moduleTitleIcon=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PoiImageUrlModel LIZ() {
        return this.LIZ;
    }

    public C1914440zoF() {
        this(null);
    }

    public C1914440zoF(PoiImageUrlModel poiImageUrlModel) {
        this.LIZ = poiImageUrlModel;
    }
}
