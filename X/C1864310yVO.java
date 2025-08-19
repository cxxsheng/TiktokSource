package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yVO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1864310yVO {

    @SerializedName("private_chat_manager")
    public final String LIZ;

    @SerializedName("enterprise_service_center")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1864310yVO)) {
            return false;
        }
        C1864310yVO c1864310yVO = (C1864310yVO) obj;
        return Intrinsics.areEqual(this.LIZ, c1864310yVO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1864310yVO.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseManagerConfig(managerSchema=");
        sb.append(this.LIZ);
        sb.append(", serviceSchema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C1864310yVO() {
        this(null, null);
    }

    public C1864310yVO(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
