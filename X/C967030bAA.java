package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.util.Arrays;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bAA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967030bAA {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("expire_time_in_minute")
    public final int LIZIZ;

    @SerializedName("expire_time_in_minute_with_scene")
    public final Map<String, Integer> LIZJ;

    @SerializedName("validate_feed_type")
    public final Integer[] LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967030bAA)) {
            return false;
        }
        C967030bAA c967030bAA = (C967030bAA) obj;
        return this.LIZ == c967030bAA.LIZ && this.LIZIZ == c967030bAA.LIZIZ && Intrinsics.areEqual(this.LIZJ, c967030bAA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c967030bAA.LIZLLL);
    }

    public final int hashCode() {
        return (((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + Arrays.hashCode(this.LIZLLL);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedRestoreConfigData(enable=");
        sb.append(this.LIZ);
        sb.append(", expireTimeInMinute=");
        sb.append(this.LIZIZ);
        sb.append(", expireTimeWithScene=");
        sb.append(this.LIZJ);
        sb.append(", validateFeedType=");
        sb.append(Arrays.toString(this.LIZLLL));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final Map<String, Integer> LIZJ() {
        return this.LIZJ;
    }

    public final Integer[] LIZLLL() {
        return this.LIZLLL;
    }

    public C967030bAA() {
        this(0, 30, MapsKt__MapsKt.mapOf(TuplesKt.to("choose_first_feed", Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W)), TuplesKt.to("first_unread_feed", 25200)), new Integer[]{0, 4, 2, 68, 101});
    }

    public C967030bAA(int i, int i2, Map<String, Integer> expireTimeWithScene, Integer[] validateFeedType) {
        Intrinsics.checkNotNullParameter(expireTimeWithScene, "expireTimeWithScene");
        Intrinsics.checkNotNullParameter(validateFeedType, "validateFeedType");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = expireTimeWithScene;
        this.LIZLLL = validateFeedType;
    }
}
