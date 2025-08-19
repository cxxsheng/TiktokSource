package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Geq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425050Geq {

    @SerializedName(UserBox.TYPE)
    public final String LIZ;

    @SerializedName("image_tos_list")
    public final List<String> LIZIZ;

    @SerializedName("ai_portrait_list")
    public final List<String> LIZJ;

    @SerializedName("source_id")
    public final String LIZLLL;

    @SerializedName("raw_graph")
    public final String LJ;

    @SerializedName("params")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C425050Geq)) {
            return false;
        }
        C425050Geq c425050Geq = (C425050Geq) obj;
        return Intrinsics.areEqual(this.LIZ, c425050Geq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c425050Geq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c425050Geq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c425050Geq.LIZLLL) && Intrinsics.areEqual(this.LJ, c425050Geq.LJ) && Intrinsics.areEqual(this.LJFF, c425050Geq.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        List<String> list = this.LIZJ;
        return ((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateAigcRequestResource(uuid=");
        sb.append(this.LIZ);
        sb.append(", imageTosList=");
        sb.append(this.LIZIZ);
        sb.append(", aiPortrait=");
        sb.append(this.LIZJ);
        sb.append(", sourceId=");
        sb.append(this.LIZLLL);
        sb.append(", rawGraph=");
        sb.append(this.LJ);
        sb.append(", params=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public C425050Geq(String uuid, List<String> imageTosList, List<String> list, String sourceId, String rawGraph, String params) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(imageTosList, "imageTosList");
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(rawGraph, "rawGraph");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = uuid;
        this.LIZIZ = imageTosList;
        this.LIZJ = list;
        this.LIZLLL = sourceId;
        this.LJ = rawGraph;
        this.LJFF = params;
    }
}
