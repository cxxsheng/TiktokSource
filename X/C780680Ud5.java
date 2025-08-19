package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ud5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780680Ud5 {

    @SerializedName("function_name")
    public final String LIZ;

    @SerializedName(PushMessageHelper.ERROR_MESSAGE)
    public final String LIZIZ;

    @SerializedName("operate_type")
    public final int LIZJ;

    @SerializedName("result_json")
    public final List<Object> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780680Ud5)) {
            return false;
        }
        C780680Ud5 c780680Ud5 = (C780680Ud5) obj;
        return Intrinsics.areEqual(this.LIZ, c780680Ud5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c780680Ud5.LIZIZ) && this.LIZJ == c780680Ud5.LIZJ && Intrinsics.areEqual(this.LIZLLL, c780680Ud5.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31;
        List<Object> list = this.LIZLLL;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RerankResult(functionName=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(", operateType=");
        sb.append(this.LIZJ);
        sb.append(", resultJson=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public C780680Ud5() {
        this("", "", -1, CollectionsKt__CollectionsKt.emptyList());
    }

    public C780680Ud5(String str, String str2, int i, List<Object> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = list;
    }
}
