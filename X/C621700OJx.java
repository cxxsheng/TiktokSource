package X;

import com.bytedance.android.ec.model.live.ECCustomizedElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OJx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C621700OJx {

    @SerializedName("jump_url")
    public final String LIZ;

    @SerializedName("element_blocks")
    public final List<ECCustomizedElement> LIZIZ;

    @SerializedName("schema_params_type")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C621700OJx)) {
            return false;
        }
        C621700OJx c621700OJx = (C621700OJx) obj;
        return Intrinsics.areEqual(this.LIZ, c621700OJx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c621700OJx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c621700OJx.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ECCustomizedElement> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECBackgroundContent(jumpUrl=");
        sb.append(this.LIZ);
        sb.append(", elementBlocks=");
        sb.append(this.LIZIZ);
        sb.append(", schemaParamsType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ECCustomizedElement> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C621700OJx() {
        this(null, null, null);
    }

    public C621700OJx(String str, List<ECCustomizedElement> list, String str2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = str2;
    }
}
