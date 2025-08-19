package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970240bFL {

    @SerializedName("current_image")
    public final C970230bFK LIZ;

    @SerializedName("pet_track_info")
    public final Map<String, String> LIZIZ;

    @SerializedName("ai_settings")
    public final C896703Vq LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970240bFL)) {
            return false;
        }
        C970240bFL c970240bFL = (C970240bFL) obj;
        return Intrinsics.areEqual(this.LIZ, c970240bFL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c970240bFL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c970240bFL.LIZJ);
    }

    public final int hashCode() {
        C970230bFK c970230bFK = this.LIZ;
        int iHashCode = (c970230bFK == null ? 0 : c970230bFK.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        C896703Vq c896703Vq = this.LIZJ;
        return iHashCode2 + (c896703Vq != null ? c896703Vq.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PetElfInfo(currentImage=");
        sb.append(this.LIZ);
        sb.append(", petTrackInfo=");
        sb.append(this.LIZIZ);
        sb.append(", aiSettings=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C970230bFK LIZ() {
        return this.LIZ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LIZIZ;
    }

    public C970240bFL() {
        this(null, null, null);
    }

    public C970240bFL(C970230bFK c970230bFK, Map<String, String> map, C896703Vq c896703Vq) {
        this.LIZ = c970230bFK;
        this.LIZIZ = map;
        this.LIZJ = c896703Vq;
    }
}
