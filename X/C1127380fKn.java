package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fKn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127380fKn {

    @SerializedName("enable_dog_pendant_ug")
    public boolean LIZ;

    @SerializedName("require_login")
    public boolean LIZIZ;

    @SerializedName("dog_pendant_page")
    public String[] LIZJ;

    @SerializedName("block_video_type")
    public String[] LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1127380fKn)) {
            return false;
        }
        C1127380fKn c1127380fKn = (C1127380fKn) obj;
        return this.LIZ == c1127380fKn.LIZ && this.LIZIZ == c1127380fKn.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1127380fKn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1127380fKn.LIZLLL);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String[] strArr = this.LIZJ;
        int iHashCode = (i + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        String[] strArr2 = this.LIZLLL;
        return iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DogPendantUGData(isEnableDogPendantUG=");
        sb.append(this.LIZ);
        sb.append(", isRequireLogin=");
        sb.append(this.LIZIZ);
        sb.append(", dogPendantPageArray=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", blockVideoTypeArray=");
        sb.append(Arrays.toString(this.LIZLLL));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public C1127380fKn() {
        this(true, false, new String[]{"homepage.recommend", "homepage.follow", "homepage.nearby", "detail", "search.general", "search.video", "friend", "nearby"}, new String[]{"anti_addiction"});
    }

    public C1127380fKn(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = strArr;
        this.LIZLLL = strArr2;
    }
}
