package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02FY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02FY {

    @SerializedName("music_info_key")
    public final String[] LIZ;

    @SerializedName("send_fps")
    public final Double LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicInfoConfig(musicInfoKey=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", sendFps=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Double LIZIZ() {
        return this.LIZIZ;
    }

    public C02FY() {
        this(null, null);
    }

    public final int hashCode() {
        int iHashCode;
        String[] strArr = this.LIZ;
        int iHashCode2 = 0;
        if (strArr != null) {
            iHashCode = Arrays.hashCode(strArr);
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        Double d = this.LIZIZ;
        if (d != null) {
            iHashCode2 = d.hashCode();
        }
        return i + iHashCode2;
    }

    public final boolean LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String[] strArr = this.LIZ;
        if (strArr != null && ArraysKt___ArraysKt.contains(strArr, key)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C02FY.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.types.musicinfo.MusicInfoStickerHandler.Companion.MusicInfoConfig");
        C02FY c02fy = (C02FY) obj;
        String[] strArr = this.LIZ;
        if (strArr != null) {
            String[] strArr2 = c02fy.LIZ;
            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                return false;
            }
        } else if (c02fy.LIZ != null) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZIZ, c02fy.LIZIZ);
    }

    public C02FY(String[] strArr, Double d) {
        this.LIZ = strArr;
        this.LIZIZ = d;
    }
}
