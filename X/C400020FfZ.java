package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FfZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400020FfZ {

    @SerializedName("raw_ad_data")
    public final AwemeRawAd LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C400020FfZ) && Intrinsics.areEqual(this.LIZ, ((C400020FfZ) obj).LIZ);
    }

    public final int hashCode() {
        AwemeRawAd awemeRawAd = this.LIZ;
        if (awemeRawAd == null) {
            return 0;
        }
        return awemeRawAd.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdItem(rawAd=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AwemeRawAd LIZ() {
        return this.LIZ;
    }

    public C400020FfZ(AwemeRawAd awemeRawAd) {
        this.LIZ = awemeRawAd;
    }
}
