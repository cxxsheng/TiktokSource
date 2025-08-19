package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0h66, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1195150h66 {

    @SerializedName("bbox")
    public C1195710h70 LIZ;

    @SerializedName("source")
    public String LIZIZ;

    @SerializedName("mm_obj_tags")
    public List<C1195020h5t> LIZJ;

    @SerializedName("need_hidden")
    public int LIZLLL;

    @SerializedName("ocr_text")
    public String LJ = "";

    @SerializedName("is_full_box")
    public int LJFF;

    public final C1195710h70 LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final List<C1195020h5t> LJFF() {
        return this.LIZJ;
    }

    public final int LJI() {
        return this.LJFF;
    }

    public final C1195150h66 LIZ() {
        C1195710h70 c1195710h70LIZ;
        C1195150h66 c1195150h66 = new C1195150h66();
        C1195710h70 c1195710h70 = this.LIZ;
        List<C1195020h5t> list = null;
        if (c1195710h70 != null) {
            c1195710h70LIZ = c1195710h70.LIZ();
        } else {
            c1195710h70LIZ = null;
        }
        c1195150h66.LIZ = c1195710h70LIZ;
        c1195150h66.LIZIZ = this.LIZIZ;
        List<C1195020h5t> list2 = this.LIZJ;
        if (list2 != null) {
            list = CollectionsKt___CollectionsKt.toList(list2);
        }
        c1195150h66.LIZJ = list;
        c1195150h66.LIZLLL = this.LIZLLL;
        c1195150h66.LJFF = this.LJFF;
        c1195150h66.LJ = this.LJ;
        return c1195150h66;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetectionObj(bbox=");
        sb.append(this.LIZ);
        sb.append(", source=");
        sb.append(this.LIZIZ);
        sb.append(", tags=");
        sb.append(this.LIZJ);
        sb.append(", needHidden=");
        sb.append(this.LIZLLL);
        sb.append(", isFullBox=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJII(C1195710h70 c1195710h70) {
        this.LIZ = c1195710h70;
    }
}
