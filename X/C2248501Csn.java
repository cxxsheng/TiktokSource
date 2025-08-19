package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.tools.cutsamemv.experiment.MusicDetailMatchOptConfig;
import kotlin.jvm.JvmStatic;

@ABKey("music_detail_match_optimize")
/* renamed from: X.1Csn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248501Csn {

    @Group(isDefault = true, value = "对照组")
    public static final MusicDetailMatchOptConfig LIZ = new MusicDetailMatchOptConfig();

    @JvmStatic
    public static final boolean LIZ() {
        ABManager aBManager = ABManager.getInstance();
        MusicDetailMatchOptConfig musicDetailMatchOptConfig = LIZ;
        MusicDetailMatchOptConfig musicDetailMatchOptConfig2 = (MusicDetailMatchOptConfig) aBManager.getValueSafely(true, "music_detail_match_optimize", 31744, MusicDetailMatchOptConfig.class, musicDetailMatchOptConfig);
        if (musicDetailMatchOptConfig2 != null) {
            musicDetailMatchOptConfig = musicDetailMatchOptConfig2;
        }
        return musicDetailMatchOptConfig.getAdjustCollectUI();
    }
}
