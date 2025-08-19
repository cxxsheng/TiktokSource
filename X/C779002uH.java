package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02uH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C779002uH {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("save_fig")
    public final String LIZIZ;

    @SerializedName("fig_list")
    public final List<C390101Wu> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C779002uH)) {
            return false;
        }
        C779002uH c779002uH = (C779002uH) obj;
        return Intrinsics.areEqual(this.LIZ, c779002uH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c779002uH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c779002uH.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C390101Wu> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageItem(title=");
        sb.append(this.LIZ);
        sb.append(", saveFig=");
        sb.append(this.LIZIZ);
        sb.append(", figList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C390101Wu> LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C779002uH() {
        this(null, null, null);
    }

    public C779002uH(String str, String str2, List<C390101Wu> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
    }
}
