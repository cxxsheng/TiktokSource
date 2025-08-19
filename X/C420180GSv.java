package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GSv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C420180GSv {

    @SerializedName("select_max_cnt")
    public final int LIZ;

    @SerializedName("max_cnt_tips")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C420180GSv)) {
            return false;
        }
        C420180GSv c420180GSv = (C420180GSv) obj;
        return this.LIZ == c420180GSv.LIZ && Intrinsics.areEqual(this.LIZIZ, c420180GSv.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcUgcFusionRecommendKeywordConfig(maxSelectedCnt=");
        sb.append(this.LIZ);
        sb.append(", maxSelectedCntToast=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C420180GSv() {
        this(3, "最多可添加 3 个关键词");
    }

    public C420180GSv(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
