package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FnM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404850FnM {

    @SerializedName("item_info")
    public final Aweme LIZ;

    @SerializedName("heat")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404850FnM)) {
            return false;
        }
        C404850FnM c404850FnM = (C404850FnM) obj;
        return Intrinsics.areEqual(this.LIZ, c404850FnM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404850FnM.LIZIZ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChartItemStruct(itemInfo=");
        sb.append(this.LIZ);
        sb.append(", heat=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.LIZ;
    }

    public C404850FnM(Aweme aweme, Integer num) {
        this.LIZ = aweme;
        this.LIZIZ = num;
    }
}
