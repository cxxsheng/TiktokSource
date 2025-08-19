package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b0U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961030b0U {

    @SerializedName("group_disturb_key")
    public String LIZ;

    @SerializedName("group_disturb_status")
    public int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C961030b0U)) {
            return false;
        }
        C961030b0U c961030b0U = (C961030b0U) obj;
        return Intrinsics.areEqual(this.LIZ, c961030b0U.LIZ) && this.LIZIZ == c961030b0U.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupDisturbStruct(groupDisturbKey=");
        sb.append(this.LIZ);
        sb.append(", groupDisturbStatus=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C961030b0U() {
        this("", -1);
    }

    public final void LIZJ(int i) {
        this.LIZIZ = i;
    }

    public C961030b0U(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
