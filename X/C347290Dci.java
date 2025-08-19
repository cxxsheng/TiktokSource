package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347290Dci {

    @SerializedName("toast_content")
    public final String LIZ;

    @SerializedName("header")
    public final C347300Dcj LIZIZ;

    @SerializedName("items")
    public final List<C968860bD7> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C347290Dci)) {
            return false;
        }
        C347290Dci c347290Dci = (C347290Dci) obj;
        return Intrinsics.areEqual(this.LIZ, c347290Dci.LIZ) && Intrinsics.areEqual(this.LIZIZ, c347290Dci.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c347290Dci.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C347300Dcj c347300Dcj = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c347300Dcj == null ? 0 : c347300Dcj.hashCode())) * 31;
        List<C968860bD7> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeadImageRateData(toastContent=");
        sb.append(this.LIZ);
        sb.append(", header=");
        sb.append(this.LIZIZ);
        sb.append(", items=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C347300Dcj LIZ() {
        return this.LIZIZ;
    }

    public final List<C968860bD7> LIZIZ() {
        return this.LIZJ;
    }

    public C347290Dci() {
        this(null, null, null);
    }

    public C347290Dci(String str, C347300Dcj c347300Dcj, List<C968860bD7> list) {
        this.LIZ = str;
        this.LIZIZ = c347300Dcj;
        this.LIZJ = list;
    }
}
