package X;

import android.text.TextUtils;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.utils.UrlUtils;

/* renamed from: X.0Oxp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C640660Oxp {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public float LJ;
    public Config.VideoCodec LJFF;
    public Config.VideoProfile LJI;
    public Boolean LJII;
    public int LJIIIIZZ;
    public Config.AudioSampleRate LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public Config.AudioProfile LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public long LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ = "none";

    public C640660Oxp() {
        LJ(360, 640);
        this.LIZJ = 800;
        this.LIZLLL = 15;
        this.LJ = 2.0f;
        this.LJFF = Config.VideoCodec.H264;
        this.LJI = Config.VideoProfile.HIGH;
        this.LJII = Boolean.FALSE;
        this.LJIIIIZZ = 0;
        this.LJIIIZ = Config.AudioSampleRate.SAMPLE_RATE_44K;
        this.LJIIJ = 2;
        this.LJIIJJI = 128;
        this.LJIIL = Config.AudioProfile.LC;
        this.LJIILIIL = "";
        this.LJIILJJIL = "";
    }

    public final int LIZ() {
        int i = C640720Oxv.LIZIZ[this.LJIIIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return 44100;
                }
                return 48000;
            }
            return 32000;
        }
        return 16000;
    }

    public final String LIZIZ() {
        String str = String.format("%6s", Integer.toHexString(this.LJIIIIZZ).toUpperCase());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#");
        sb.append(str.replaceAll(" ", "0"));
        return StringBuilderCache.release(sb);
    }

    public final String LIZJ() {
        if (!TextUtils.isEmpty(this.LJIILLIIL)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJIILLIIL);
            sb.append(".");
            sb.append(this.LJIILL);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public final String LIZLLL() {
        String strAddParam = this.LJIILIIL;
        if (!TextUtils.isEmpty(strAddParam)) {
            long j = this.LJIILL;
            if (j != 0) {
                strAddParam = UrlUtils.AddParam(strAddParam, "pri", String.valueOf(j));
            }
        }
        if (!TextUtils.isEmpty(strAddParam) && !TextUtils.isEmpty(LIZJ())) {
            return UrlUtils.AddParam(strAddParam, "_session_id", LIZJ());
        }
        return strAddParam;
    }

    public final void LJ(int i, int i2) {
        this.LIZ = (((i + 2) - 1) / 2) * 2;
        this.LIZIZ = (((i2 + 2) - 1) / 2) * 2;
    }
}
