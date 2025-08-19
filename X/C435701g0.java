package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01g0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C435701g0 {

    @SerializedName("url")
    public String LIZ;

    @SerializedName("message_id_key")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C435701g0)) {
            return false;
        }
        C435701g0 c435701g0 = (C435701g0) obj;
        return Intrinsics.areEqual(this.LIZ, c435701g0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c435701g0.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseReasonTrackSettingData(url=");
        sb.append(this.LIZ);
        sb.append(", messageIdKey=");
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

    public C435701g0() {
        this("", "");
    }

    public C435701g0(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
