package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import kotlin.jvm.JvmStatic;

@ABKey("AWEMusicDetailRelatedEnable")
/* renamed from: X.0kmg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336870kmg {
    public static final C1336860kmf LIZ;

    public static final boolean LIZ() {
        return LIZ.LIZJ();
    }

    static {
        C1336860kmf c1336860kmf = new C1336860kmf(false, "相关音乐", false, "原作品音乐不可用，为你展示更多音乐", false);
        C1336860kmf c1336860kmf2 = (C1336860kmf) ABManager.getInstance().getValueSafely(true, "AWEMusicDetailRelatedEnable", 31744, C1336860kmf.class, c1336860kmf);
        if (c1336860kmf2 != null) {
            c1336860kmf = c1336860kmf2;
        }
        LIZ = c1336860kmf;
    }

    @JvmStatic
    public static final boolean LIZIZ(MusicDetailFragmentData musicDetailFragmentData) {
        Integer musicCardType;
        if (musicDetailFragmentData == null || (musicCardType = musicDetailFragmentData.getMusicCardType()) == null || musicCardType.intValue() != 3) {
            return false;
        }
        return true;
    }
}
