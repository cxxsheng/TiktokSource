package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Sl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2162408Sl {

    @SerializedName("tab_id")
    public String LIZ;

    @SerializedName("btn_ctr")
    public Float LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2162408Sl)) {
            return false;
        }
        C2162408Sl c2162408Sl = (C2162408Sl) obj;
        return Intrinsics.areEqual(this.LIZ, c2162408Sl.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c2162408Sl.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f = this.LIZIZ;
        return iHashCode + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ButtonTabInfo(tabId=");
        sb.append(this.LIZ);
        sb.append(", btnCtr=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2162408Sl() {
        this(null, null);
    }

    public C2162408Sl(String str, Float f) {
        this.LIZ = str;
        this.LIZIZ = f;
    }
}
