package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ca8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320210Ca8 {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("subItems")
    public final List<C21055086o> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320210Ca8)) {
            return false;
        }
        C320210Ca8 c320210Ca8 = (C320210Ca8) obj;
        return Intrinsics.areEqual(this.LIZ, c320210Ca8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c320210Ca8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c320210Ca8.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C21055086o> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PickerItem(key=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", subItems=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<C21055086o> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C320210Ca8() {
        this(null, null, null);
    }

    public C320210Ca8(String str, String str2, List<C21055086o> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
    }
}
