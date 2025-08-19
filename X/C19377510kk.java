package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10kk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19377510kk {

    @SerializedName("secret_request_refuse_text")
    public final String LIZ;

    @SerializedName("secret_request_confirm_text")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19377510kk)) {
            return false;
        }
        C19377510kk c19377510kk = (C19377510kk) obj;
        return Intrinsics.areEqual(this.LIZ, c19377510kk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19377510kk.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelationButtonText(secretRequestRefuseText=");
        sb.append(this.LIZ);
        sb.append(", secretRequestConfirmText=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C19377510kk() {
        this("移除", "通过");
    }

    public C19377510kk(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
