package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DDh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339700DDh {

    @SerializedName("feedbacks")
    public final List<C339690DDg> LIZ;

    @SerializedName("click_toast")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C339700DDh)) {
            return false;
        }
        C339700DDh c339700DDh = (C339700DDh) obj;
        return Intrinsics.areEqual(this.LIZ, c339700DDh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c339700DDh.LIZIZ);
    }

    public final int hashCode() {
        List<C339690DDg> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedbackList(feedbacks=");
        sb.append(this.LIZ);
        sb.append(", clickToast=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<C339690DDg> LIZIZ() {
        return this.LIZ;
    }

    public C339700DDh() {
        this(null, null);
    }

    public C339700DDh(List<C339690DDg> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
