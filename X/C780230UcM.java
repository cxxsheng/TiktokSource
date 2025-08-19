package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UcM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780230UcM {

    @SerializedName("sampling_rate")
    public final float LIZ;

    @SerializedName("biz_tag")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780230UcM)) {
            return false;
        }
        C780230UcM c780230UcM = (C780230UcM) obj;
        return Float.compare(this.LIZ, c780230UcM.LIZ) == 0 && Intrinsics.areEqual(this.LIZIZ, c780230UcM.LIZIZ);
    }

    public final int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.LIZ) * 31;
        List<String> list = this.LIZIZ;
        return iFloatToIntBits + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiImageSettingModel(samplingRate=");
        sb.append(this.LIZ);
        sb.append(", bizTagWhiteList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final float LIZIZ() {
        return this.LIZ;
    }

    public C780230UcM() {
        this(0.0f, null);
    }

    public C780230UcM(float f, List<String> list) {
        this.LIZ = f;
        this.LIZIZ = list;
    }
}
