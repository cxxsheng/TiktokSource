package X;

import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;

/* renamed from: X.1Ae4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188411Ae4 {
    public static DspScene LIZ(Integer num) {
        DspScene dspScene = DspScene.FULL_SONG;
        int serverValue = dspScene.getServerValue();
        if (num == null || num.intValue() != serverValue) {
            DspScene dspScene2 = DspScene.MUSIC_DETAIL_FULL_SONG;
            int serverValue2 = dspScene2.getServerValue();
            if (num != null && num.intValue() == serverValue2) {
                return dspScene2;
            }
            DspScene dspScene3 = DspScene.COMMENT_MUSIC_FULL_SONG;
            int serverValue3 = dspScene3.getServerValue();
            if (num != null && num.intValue() == serverValue3) {
                return dspScene3;
            }
            DspScene dspScene4 = DspScene.COLLECT_AND_RECOMMEND_MUSIC;
            int serverValue4 = dspScene4.getServerValue();
            if (num != null && num.intValue() == serverValue4) {
                return dspScene4;
            }
        }
        return dspScene;
    }
}
