package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fUA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133190fUA {

    @SerializedName("lottie_resource")
    public final C1133030fTu LIZ;

    @SerializedName("img_url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133190fUA)) {
            return false;
        }
        C1133190fUA c1133190fUA = (C1133190fUA) obj;
        return Intrinsics.areEqual(this.LIZ, c1133190fUA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1133190fUA.LIZIZ);
    }

    public final int hashCode() {
        C1133030fTu c1133030fTu = this.LIZ;
        int iHashCode = (c1133030fTu == null ? 0 : c1133030fTu.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AssistantResource(lottieResource=");
        sb.append(this.LIZ);
        sb.append(", imgUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final C1133030fTu LIZIZ() {
        return this.LIZ;
    }

    public C1133190fUA() {
        this(null, null);
    }

    public C1133190fUA(C1133030fTu c1133030fTu, String str) {
        this.LIZ = c1133030fTu;
        this.LIZIZ = str;
    }
}
