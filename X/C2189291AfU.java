package X;

import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSubPage;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.MiniLunaPageParams;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.player.player.PageContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AfU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2189291AfU {
    public static MiniLunaEnterData LIZJ(PageContext pageContext) {
        MobParam mobParam;
        if (pageContext != null && (mobParam = pageContext.c) != null) {
            return mobParam.getMiniLunaEnterData();
        }
        return null;
    }

    public static MiniLunaCommonParams LIZ(PageContext pageContext, DspType dspType) {
        String miniSubPage;
        MiniLunaPageParams miniLunaPageParams;
        MiniLunaEnterData miniLunaEnterDataLIZJ = LIZJ(pageContext);
        MiniLunaSceneName.Companion.getClass();
        MiniLunaSceneName miniLunaSceneNameLIZIZ = C2192381AkT.LIZIZ(pageContext);
        MiniLunaPage.Companion.getClass();
        MiniLunaPage miniLunaPageLIZ = C2192291AkK.LIZ(pageContext);
        MiniLunaSubPage.Companion.getClass();
        DiversionEntranceParam diversionEntranceParam = null;
        if (pageContext != null && (miniLunaPageParams = pageContext.f) != null) {
            miniSubPage = miniLunaPageParams.getMiniSubPage();
        } else {
            miniSubPage = null;
        }
        MiniLunaSubPage miniLunaSubPage = MiniLunaSubPage.SUB_PAGE_LUNA_FAVORITE_TRACK;
        if (!Intrinsics.areEqual(miniSubPage, miniLunaSubPage.getPage())) {
            miniLunaSubPage = MiniLunaSubPage.SUB_PAGE_DOUYIN_FAVORITE_TRACK;
            if (!Intrinsics.areEqual(miniSubPage, miniLunaSubPage.getPage())) {
                miniLunaSubPage = MiniLunaSubPage.SUB_PAGE_SELF_PLAYLIST;
                if (!Intrinsics.areEqual(miniSubPage, miniLunaSubPage.getPage())) {
                    miniLunaSubPage = MiniLunaSubPage.SUB_PAGE_COLLECT_PLAYLIST;
                    if (!Intrinsics.areEqual(miniSubPage, miniLunaSubPage.getPage())) {
                        miniLunaSubPage = MiniLunaSubPage.SUB_PAGE_OTHER_PLAYLIST;
                        if (!Intrinsics.areEqual(miniSubPage, miniLunaSubPage.getPage())) {
                            if (miniSubPage == null) {
                                miniSubPage = "";
                            }
                            miniLunaSubPage = new MiniLunaSubPage(miniSubPage);
                        }
                    }
                }
            }
        }
        if (pageContext != null) {
            diversionEntranceParam = pageContext.e;
        }
        return new MiniLunaCommonParams(miniLunaEnterDataLIZJ, miniLunaSceneNameLIZIZ, miniLunaPageLIZ, miniLunaSubPage, diversionEntranceParam, dspType);
    }
}
