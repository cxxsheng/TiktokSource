package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KVD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KVD {

    @SerializedName("decrypt_image_url")
    public final String LIZ;

    @SerializedName("sense_exercise_pic_enum")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0KVD)) {
            return false;
        }
        C0KVD c0kvd = (C0KVD) obj;
        return Intrinsics.areEqual(this.LIZ, c0kvd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0kvd.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FEPicStruct(imgPath=");
        sb.append(this.LIZ);
        sb.append(", senseExercisePicEnum=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0KVD() {
        this("", null);
    }

    public C0KVD(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
