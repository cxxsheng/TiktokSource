package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.086o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21055086o {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21055086o)) {
            return false;
        }
        C21055086o c21055086o = (C21055086o) obj;
        return Intrinsics.areEqual(this.LIZ, c21055086o.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21055086o.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PickerSubItem(key=");
        sb.append(this.LIZ);
        sb.append(", title=");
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

    public C21055086o() {
        this(null, null);
    }

    public C21055086o(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
