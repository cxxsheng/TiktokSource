package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.18Cu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21288918Cu {

    @SerializedName("dspSchema")
    public C21289018Cv LIZ;

    @SerializedName("musicianEntrySchema")
    public String LIZIZ;

    @SerializedName("miniQishuiSchema")
    public C21289318Cy LIZJ;

    public final C21289018Cv LIZ() {
        return this.LIZ;
    }

    public final C21289318Cy LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final void LJFF() {
        this.LIZIZ = "aweme://lynxview/?dynamic=1&use_bdx=1&channel=lynx_music_musician_entry&bundle=template.js&enable_font_scale=1&height=40";
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChinaMusicSchemaStruct(dspSchema=");
        sb.append(this.LIZ);
        sb.append(", musicianEntrySchema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL(C21289018Cv c21289018Cv) {
        this.LIZ = c21289018Cv;
    }

    public final void LJ(C21289318Cy c21289318Cy) {
        this.LIZJ = c21289318Cy;
    }
}
