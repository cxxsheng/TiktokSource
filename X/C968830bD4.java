package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bD4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968830bD4 {

    @SerializedName("nickname")
    public final String LIZ;

    @SerializedName("avatar_thumb")
    public final UrlModel LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968830bD4)) {
            return false;
        }
        C968830bD4 c968830bD4 = (C968830bD4) obj;
        return Intrinsics.areEqual(this.LIZ, c968830bD4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968830bD4.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.LIZIZ;
        return iHashCode + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Owner(nickname=");
        sb.append(this.LIZ);
        sb.append(", avatarThumb=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C968830bD4() {
        this(null, null);
    }

    public C968830bD4(String str, UrlModel urlModel) {
        this.LIZ = str;
        this.LIZIZ = urlModel;
    }
}
