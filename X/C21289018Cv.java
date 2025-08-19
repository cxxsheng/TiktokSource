package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.18Cv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21289018Cv {
    public static final C21289018Cv LIZJ;

    @SerializedName("othersCollectSongSchema")
    public String LIZ = "aweme://lynxview/?channel=lynx_music_dsp&bundle=others_collect_song%2Ftemplate.js&use_rifle=1&dynamic=1";

    @SerializedName("collectSongSchema")
    public String LIZIZ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    static {
        C21289018Cv c21289018Cv = new C21289018Cv();
        c21289018Cv.LIZ = "aweme://lynxview/?channel=lynx_music_dsp&bundle=others_collect_song%2Ftemplate.js&use_rifle=1&dynamic=1";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://lynxview/?dynamic=1&use_rifle=1&channel=lynx_music_dsp&bundle=collect_song%2Ftemplate.js&");
        C21288818Ct.LIZ.getClass();
        sb.append(C21288818Ct.LIZ());
        c21289018Cv.LIZIZ = StringBuilderCache.release(sb);
        LIZJ = c21289018Cv;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DspSchema(hotSongSchema=");
        sb.append(this.LIZ);
        sb.append(", collectSongSchema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ(String str) {
        this.LIZIZ = str;
    }
}
