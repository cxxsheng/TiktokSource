package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0h5t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195020h5t {

    @SerializedName("tag_space")
    public String LIZ;

    @SerializedName("tag_name")
    public String LIZIZ;

    @SerializedName("tag_id")
    public String LIZJ;

    @SerializedName("wikiid")
    public String LIZLLL;

    @SerializedName("prob")
    public Double LJ = Double.valueOf(0.0d);

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetectionTag(tagSpace=");
        sb.append(this.LIZ);
        sb.append(", tagName=");
        sb.append(this.LIZIZ);
        sb.append(", tagId=");
        sb.append(this.LIZJ);
        sb.append(", wikiId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ(Double d) {
        this.LJ = d;
    }

    public final void LIZJ(String str) {
        this.LIZJ = str;
    }

    public final void LIZLLL(String str) {
        this.LIZIZ = str;
    }

    public final void LJ(String str) {
        this.LIZ = str;
    }

    public final void LJFF(String str) {
        this.LIZLLL = str;
    }
}
