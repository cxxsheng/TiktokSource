package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fYe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1135970fYe {

    @SerializedName("image_folder")
    public final String LIZ;

    @SerializedName("json_name")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1135970fYe)) {
            return false;
        }
        C1135970fYe c1135970fYe = (C1135970fYe) obj;
        return Intrinsics.areEqual(this.LIZ, c1135970fYe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1135970fYe.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalLottieResource(folderName=");
        sb.append(this.LIZ);
        sb.append(", jsonName=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C1135970fYe() {
        this(null, null);
    }

    public C1135970fYe(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
