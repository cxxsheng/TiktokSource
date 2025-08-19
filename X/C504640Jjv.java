package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jjv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504640Jjv {

    @SerializedName("main_pic_upload")
    public final C0KVC LIZ;

    @SerializedName("sense_pic_upload")
    public final C0KVC LIZIZ;

    @SerializedName("sense_pic_upload_map")
    public final Map<String, List<C0KVC>> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C504640Jjv)) {
            return false;
        }
        C504640Jjv c504640Jjv = (C504640Jjv) obj;
        return Intrinsics.areEqual(this.LIZ, c504640Jjv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c504640Jjv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c504640Jjv.LIZJ);
    }

    public final int hashCode() {
        C0KVC c0kvc = this.LIZ;
        int iHashCode = (c0kvc == null ? 0 : c0kvc.hashCode()) * 31;
        C0KVC c0kvc2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0kvc2 == null ? 0 : c0kvc2.hashCode())) * 31;
        Map<String, List<C0KVC>> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecognizeSenseExerciseUploadRequest(mainPicUpload=");
        sb.append(this.LIZ);
        sb.append(", sensePicUpload=");
        sb.append(this.LIZIZ);
        sb.append(", senseMap=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C504640Jjv() {
        this(null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C504640Jjv(C0KVC c0kvc, C0KVC c0kvc2, Map<String, ? extends List<C0KVC>> map) {
        this.LIZ = c0kvc;
        this.LIZIZ = c0kvc2;
        this.LIZJ = map;
    }
}
