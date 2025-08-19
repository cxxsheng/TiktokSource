package X;

import com.bytedance.android.bcm.impl.model.ParamType;
import com.bytedance.android.bcm.impl.model.ValueType;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.1Ey3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302721Ey3 {

    @SerializedName("enum_value")
    public List<? extends Object> LJ;

    @SerializedName("android_flag")
    public final int LJFF;

    @SerializedName("is_required")
    public final int LJI;
    public transient C2302671Exy LJIIIIZZ;

    @SerializedName("bcm_field_name")
    public final String LIZ = "";

    @SerializedName("biz_type")
    public String LIZIZ = "ecom_entrance";

    @SerializedName("type")
    public final ValueType LIZJ = ValueType.UNDEFINED;

    @SerializedName("param_type")
    public final ParamType LIZLLL = ParamType.UNDEFINED;

    @SerializedName("rela_version_list")
    public final List<String> LJII = CollectionsKt__CollectionsKt.emptyList();

    public final int LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final List<Object> LIZLLL() {
        return this.LJ;
    }

    public final ParamType LJ() {
        return this.LIZLLL;
    }

    public final ValueType LJII() {
        return this.LIZJ;
    }

    public final List<String> LJIIIIZZ() {
        return this.LJII;
    }

    public final boolean LJFF() {
        if (this.LJI == 1) {
            return true;
        }
        return false;
    }

    public final List<Object> LJI() {
        if (this.LIZLLL == ParamType.ENUM) {
            return this.LJ;
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BcmUnit(valueType=");
        sb.append(this.LIZJ);
        sb.append(", paramType=");
        sb.append(this.LIZLLL);
        sb.append(", bcmFieldName='");
        sb.append(this.LIZ);
        sb.append("', enumValue=");
        sb.append(this.LJ);
        sb.append(", androidFlag=");
        sb.append(this.LJFF);
        sb.append(", isRequired=");
        sb.append(this.LJI);
        sb.append(", version=");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.LJII, null, null, null, 0, null, null, 63, null));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJIIIZ(List<? extends Object> list) {
        this.LJ = list;
    }
}
