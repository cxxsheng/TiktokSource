package X;

import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PrepareData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13ap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20080413ap {
    public static final boolean LIZ(C20072813Zb cachedSession, PrepareData playData) {
        Intrinsics.checkNotNullParameter(playData, "playData");
        Intrinsics.checkNotNullParameter(cachedSession, "cachedSession");
        if (cachedSession.LJIILIIL != playData.LJIIJ) {
            return false;
        }
        if (playData.LJJJJZ == cachedSession.LJIILL && playData.LJJJJZI == cachedSession.LJIILLIIL) {
            return true;
        }
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        int engine_reuse_restrict_video_width_diff = playerSettingCenter.getENGINE_REUSE_RESTRICT_VIDEO_WIDTH_DIFF();
        int engine_reuse_restrict_video_height_diff = playerSettingCenter.getENGINE_REUSE_RESTRICT_VIDEO_HEIGHT_DIFF();
        if (Math.abs(playData.LJJJJZ - cachedSession.LJIILL) < engine_reuse_restrict_video_width_diff || Math.abs(playData.LJJJJZI - cachedSession.LJIILLIIL) < engine_reuse_restrict_video_height_diff) {
            return false;
        }
        return true;
    }
}
