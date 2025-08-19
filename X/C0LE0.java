package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0LE0, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C0LE0 {

    @SerializedName("layer_weight")
    public int LIZ;

    @SerializedName("rotate")
    public float LJ;

    @SerializedName("normalized_size_x")
    public float LIZIZ = -1.0f;

    @SerializedName("normalized_size_y")
    public float LIZJ = -1.0f;

    @SerializedName("scale")
    public float LIZLLL = 1.0f;

    @SerializedName("offset_x")
    public float LJFF = 0.5f;

    @SerializedName("offset_y")
    public float LJI = 0.5f;

    @SerializedName("deletable")
    public boolean LJII = true;

    @SerializedName("interactive")
    public boolean LJIIIIZZ = true;

    public boolean LIZ() {
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Sticker{layerWeight=");
        sb.append(this.LIZ);
        sb.append(", normalizedSizeX=");
        sb.append(this.LIZIZ);
        sb.append(", normalizedSizeY=");
        sb.append(this.LIZJ);
        sb.append(", scale=");
        sb.append(this.LIZLLL);
        sb.append(", rotate=");
        sb.append(this.LJ);
        sb.append(", offsetX=");
        sb.append(this.LJFF);
        sb.append(", offsetY=");
        sb.append(this.LJI);
        sb.append(", deletable=");
        sb.append(this.LJII);
        sb.append(", interactive=");
        sb.append(this.LJIIIIZZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
