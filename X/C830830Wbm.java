package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wbm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830830Wbm {

    @SerializedName("data_type")
    public final int LIZ;

    @SerializedName("card_data")
    public final Aweme LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C830830Wbm)) {
            return false;
        }
        C830830Wbm c830830Wbm = (C830830Wbm) obj;
        return this.LIZ == c830830Wbm.LIZ && Intrinsics.areEqual(this.LIZIZ, c830830Wbm.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Aweme aweme = this.LIZIZ;
        return i + (aweme == null ? 0 : aweme.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WatchLaterDataBean(dataType=");
        sb.append(this.LIZ);
        sb.append(", cardData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C830830Wbm(int i, Aweme aweme) {
        this.LIZ = i;
        this.LIZIZ = aweme;
    }
}
