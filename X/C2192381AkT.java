package X;

import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.external.MiniLunaPageParams;
import com.ss.android.ugc.aweme.player.player.PageContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AkT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2192381AkT {
    public static MiniLunaSceneName LIZIZ(PageContext pageContext) {
        String sceneName;
        MiniLunaPageParams miniLunaPageParams;
        if (pageContext != null && (miniLunaPageParams = pageContext.f) != null) {
            sceneName = miniLunaPageParams.getSceneName();
        } else {
            sceneName = null;
        }
        return LIZ(sceneName);
    }

    public static MiniLunaSceneName LIZ(String str) {
        MiniLunaSceneName miniLunaSceneName = MiniLunaSceneName.TRACK_RECOMMEND;
        if (!Intrinsics.areEqual(str, miniLunaSceneName.getSceneName())) {
            miniLunaSceneName = MiniLunaSceneName.LIBRARY;
            if (!Intrinsics.areEqual(str, miniLunaSceneName.getSceneName())) {
                miniLunaSceneName = MiniLunaSceneName.USER;
                if (!Intrinsics.areEqual(str, miniLunaSceneName.getSceneName())) {
                    miniLunaSceneName = MiniLunaSceneName.SINGLE_PLAY_PAGE;
                    if (!Intrinsics.areEqual(str, miniLunaSceneName.getSceneName())) {
                        miniLunaSceneName = MiniLunaSceneName.MUSICIAN_PERSONAL_HOMEPAGE;
                        if (!Intrinsics.areEqual(str, miniLunaSceneName.getSceneName())) {
                            miniLunaSceneName = MiniLunaSceneName.AWEME_MANUAL;
                            if (!Intrinsics.areEqual(str, miniLunaSceneName.getSceneName())) {
                                miniLunaSceneName = MiniLunaSceneName.SEARCH_TRACK_RECO;
                                if (!Intrinsics.areEqual(str, miniLunaSceneName.getSceneName())) {
                                    miniLunaSceneName = MiniLunaSceneName.SEARCH;
                                    if (!Intrinsics.areEqual(str, miniLunaSceneName.getSceneName())) {
                                        miniLunaSceneName = MiniLunaSceneName.RECO;
                                        if (!Intrinsics.areEqual(str, miniLunaSceneName.getSceneName())) {
                                            if (str == null) {
                                                str = "";
                                            }
                                            miniLunaSceneName = new MiniLunaSceneName(str);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return miniLunaSceneName;
    }
}
