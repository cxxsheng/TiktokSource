package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jlg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505730Jlg {

    @SerializedName("item_ids")
    public final List<String> LIZ;

    @SerializedName("template_id")
    public final String LIZIZ;

    @SerializedName("request_source")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C505730Jlg)) {
            return false;
        }
        C505730Jlg c505730Jlg = (C505730Jlg) obj;
        return Intrinsics.areEqual(this.LIZ, c505730Jlg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c505730Jlg.LIZIZ) && this.LIZJ == c505730Jlg.LIZJ;
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DreaminaShareIdReq(itemIds=");
        sb.append(this.LIZ);
        sb.append(", templateId=");
        sb.append(this.LIZIZ);
        sb.append(", requestSource=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C505730Jlg() {
        this(null, null, 2);
    }

    public C505730Jlg(List<String> list, String str, int i) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = i;
    }
}
