package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.SelectEpisodeButtonType;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.ugc.aweme.SelectEpisodeButtonStruct;

/* renamed from: X.0tzo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1690970tzo {
    public static final boolean LIZ(Aweme aweme) {
        SelectEpisodeButtonStruct selectEpisodeButtonStruct;
        if (aweme == null) {
            return false;
        }
        ILongVideoPlusService.LIZ.getClass();
        if (!ILongVideoPlusService.Companion.LIZ().LJJ(aweme) || (selectEpisodeButtonStruct = aweme.selectEpisodeButton) == null || selectEpisodeButtonStruct.buttonType != SelectEpisodeButtonType.LVIDEO_EPISODE.getType() || !ILongVideoPlusService.Companion.LIZ().LJ().LIZ()) {
            return false;
        }
        return true;
    }
}
