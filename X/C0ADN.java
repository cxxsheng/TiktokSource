package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ADN, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ADN {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZ;

    @SerializedName("img")
    public final UrlModel LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ADN)) {
            return false;
        }
        C0ADN c0adn = (C0ADN) obj;
        return Intrinsics.areEqual(this.LIZ, c0adn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0adn.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.LIZIZ;
        return iHashCode + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAiVideoRSInfo(content=");
        sb.append(this.LIZ);
        sb.append(", image=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final UrlModel LIZIZ() {
        return this.LIZIZ;
    }

    public C0ADN() {
        this(null, null);
    }

    public C0ADN(String str, UrlModel urlModel) {
        this.LIZ = str;
        this.LIZIZ = urlModel;
    }
}
