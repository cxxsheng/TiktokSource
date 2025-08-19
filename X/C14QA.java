package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14QA, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14QA {

    @SerializedName("footer_update_data")
    public String LIZ;

    @SerializedName("header_update_data")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14QA)) {
            return false;
        }
        C14QA c14qa = (C14QA) obj;
        return Intrinsics.areEqual(this.LIZ, c14qa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14qa.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxUpdateData(footerUpdateData=");
        sb.append(this.LIZ);
        sb.append(", headerUpdateData=");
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

    public C14QA() {
        this(null, null);
    }

    public C14QA(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
