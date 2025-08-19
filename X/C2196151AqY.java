package X;

import com.ss.android.ugc.aweme.dsp.common.utils.DiversionFromAction;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.MusicCardExtensionDialogContext;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.miniluna.diversion.MiniLunaGuideUseLunaUtil;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;

/* renamed from: X.1AqY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196151AqY {
    public static void LIZ(String str, MusicCardExtensionDialogContext musicCardExtensionDialogContext, boolean z) {
        String str2;
        if (str != null && str.length() > 0) {
            String str3 = null;
            if (1 != 0) {
                GuideUseLunaScene guideUseLunaSceneLIZ = C2199171AvQ.LIZ(GuideUseLunaScene.MUSIC_CARD_PLAYLIST_LUNA_FAVOURITE);
                if (musicCardExtensionDialogContext == null || (str2 = musicCardExtensionDialogContext.d) == null) {
                    str2 = "";
                }
                GuideUseLunaDialogScene.Companion.getClass();
                C2193221Alp c2193221Alp = new C2193221Alp(str, 0, str2, null, null, GuideUseLunaDialogScene.MUSIC_CARD_PLAYLIST.getValue(), null, 204);
                if (musicCardExtensionDialogContext != null) {
                    str3 = musicCardExtensionDialogContext.c;
                }
                GuideUseLunaUtils.LJIIIZ(guideUseLunaSceneLIZ, str, c2193221Alp, str3, false, null, z, null, BalanceExecutionNormalLow.ID);
                return;
            }
        }
        MiniLunaGuideUseLunaUtil.LIZIZ(MiniLunaGuideUseLunaUtil.LIZ, C2199171AvQ.LIZ(GuideUseLunaScene.MUSIC_CARD_PLAYLIST_LUNA_FAVOURITE), new C2193231Alq(DiversionFromAction.MUSIC_CARD.getFrom()), z, 4);
    }
}
