package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushGuideBannerSettings;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12o8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19908112o8 {

    @SerializedName("need_request")
    public final int LIZ;

    @SerializedName("banner_config")
    public final PushGuideMessage LIZIZ;

    public C19908112o8() {
        this(0, null, 3, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19908112o8)) {
            return false;
        }
        C19908112o8 c19908112o8 = (C19908112o8) obj;
        return this.LIZ == c19908112o8.LIZ && Intrinsics.areEqual(this.LIZIZ, c19908112o8.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        PushGuideMessage pushGuideMessage = this.LIZIZ;
        return i + (pushGuideMessage == null ? 0 : pushGuideMessage.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImPushGuideBannerConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", bannerConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PushGuideMessage LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C19908112o8(int i, PushGuideMessage pushGuideMessage) {
        this.LIZ = i;
        this.LIZIZ = pushGuideMessage;
    }

    public C19908112o8(int i, PushGuideMessage pushGuideMessage, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? (PushGuideMessage) ImPushGuideBannerSettings.LIZIZ.getValue() : pushGuideMessage);
    }
}
