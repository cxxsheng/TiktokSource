package X;

import com.bytedance.live.livelink.kmp.api.core.mixer.AudioProfile;
import com.bytedance.live.livelink.kmp.api.core.mixer.AudioSampleRate;
import com.bytedance.live.livelink.kmp.api.core.mixer.VideoCodec;
import com.bytedance.live.livelink.kmp.api.core.mixer.VideoProfile;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.utils.UrlUtils;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0P1K, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P1K {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public float LJ;
    public VideoCodec LJFF;
    public VideoProfile LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public AudioSampleRate LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public AudioProfile LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public long LJIILL;
    public String LJIILLIIL;

    public C0P1K() {
        LJ(360, 640);
        this.LIZJ = 800;
        this.LIZLLL = 15;
        this.LJ = 2.0f;
        this.LJFF = VideoCodec.H264;
        this.LJI = VideoProfile.HIGH;
        this.LJII = false;
        this.LJIIIIZZ = 0;
        this.LJIIIZ = AudioSampleRate.SAMPLE_RATE_44K;
        this.LJIIJ = 2;
        this.LJIIJJI = 128;
        this.LJIIL = AudioProfile.LC;
        this.LJIILIIL = "";
        this.LJIILJJIL = "";
    }

    public final int LIZ() {
        int i = C0P1J.LIZ[this.LJIIIZ.ordinal()];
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

    public final String LIZJ() {
        if (this.LJIILLIIL != null && (!StringsKt__StringsKt.isBlank(r0))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJIILLIIL);
            sb.append('.');
            sb.append(this.LJIILL);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public final String LIZIZ() {
        String hexString = Integer.toHexString(this.LJIIIIZZ);
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(color)");
        String upperCase = hexString.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String str = String.format("%6s", Arrays.copyOf(new Object[]{upperCase}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(new Regex(" ").replace(str, "0"));
        return StringBuilderCache.release(sb);
    }

    public final String LIZLLL() {
        String url = this.LJIILIIL;
        if (!StringsKt__StringsKt.isBlank(url)) {
            long j = this.LJIILL;
            if (j != 0) {
                String value = String.valueOf(j);
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(value, "value");
                url = UrlUtils.AddParam(url, "pri", value);
                Intrinsics.checkNotNullExpressionValue(url, "AddParam(url, key, value)");
            }
        }
        if ((!StringsKt__StringsKt.isBlank(url)) && (!StringsKt__StringsKt.isBlank(LIZJ()))) {
            String value2 = LIZJ();
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(value2, "value");
            String strAddParam = UrlUtils.AddParam(url, "_session_id", value2);
            Intrinsics.checkNotNullExpressionValue(strAddParam, "AddParam(url, key, value)");
            return strAddParam;
        }
        return url;
    }

    public final String toString() {
        return "MixStreamConfig{videoWidth=" + this.LIZ + ", videoHeight=" + this.LIZIZ + ", videoBitrate=" + this.LIZJ + ", videoFrameRate=" + this.LIZLLL + ", videoGop=" + this.LJ + ", videoCodec=" + this.LJFF + ", videoProfile=" + this.LJI + ", videoSupportBFrame=" + this.LJII + ", backgroundColor=" + this.LJIIIIZZ + ", audioSampleRate=" + this.LJIIIZ + ", audioChannels=" + this.LJIIJ + ", audioBitrate=" + this.LJIIJJI + ", audioProfile=" + this.LJIIL + ", mStreamUrl='" + this.LJIILIIL + "', streamName='" + this.LJIILJJIL + "', mStreamUrlPriority=" + this.LJIILL + ", mStreamUuid=" + this.LJIILLIIL + '}';
    }

    public final void LJ(int i, int i2) {
        this.LIZ = (((i + 2) - 1) / 2) * 2;
        this.LIZIZ = (((i2 + 2) - 1) / 2) * 2;
    }
}
