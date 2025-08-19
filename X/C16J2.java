package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16J2, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16J2 {

    @SerializedName("default_selected_type")
    public final String LIZ;

    @SerializedName("display_style")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("list")
    public final List<C16J4> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16J2)) {
            return false;
        }
        C16J2 c16j2 = (C16J2) obj;
        return Intrinsics.areEqual(this.LIZ, c16j2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16j2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16j2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16j2.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<C16J4> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCollectionSelectorStruct(defaultSelectedType=");
        sb.append(this.LIZ);
        sb.append(", display_style=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", list=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C16J4> LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C16J2() {
        this(null, null, null, null);
    }

    public C16J2(String str, String str2, String str3, List<C16J4> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = list;
    }
}
