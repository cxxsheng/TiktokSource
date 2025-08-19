package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTM, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTM {

    @SerializedName("show_guide_ad_count")
    public final int LIZ;

    @SerializedName("enable_vibrate")
    public final boolean LIZIZ;

    @SerializedName("enable_preload_lynx_pendant")
    public final int LIZJ;

    @SerializedName("local_test_config")
    public final C775780UOn LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UTM)) {
            return false;
        }
        C0UTM c0utm = (C0UTM) obj;
        return this.LIZ == c0utm.LIZ && this.LIZIZ == c0utm.LIZIZ && this.LIZJ == c0utm.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0utm.LIZLLL);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31;
        C775780UOn c775780UOn = this.LIZLLL;
        return i + (c775780UOn == null ? 0 : c775780UOn.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedAdRewardConfig(showGuideAdCount=");
        sb.append(this.LIZ);
        sb.append(", enableVibrate=");
        sb.append(this.LIZIZ);
        sb.append(", enablePreloadLynxPendant=");
        sb.append(this.LIZJ);
        sb.append(", localTestConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C0UTM() {
        this(3, true, 0, null);
    }

    public C0UTM(int i, boolean z, int i2, C775780UOn c775780UOn) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = i2;
        this.LIZLLL = c775780UOn;
    }
}
