package X;

import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.external.MiniLunaPageParams;
import com.ss.android.ugc.aweme.player.player.PageContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AkK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2192291AkK {
    public static MiniLunaPage LIZ(PageContext pageContext) {
        String miniPage;
        MiniLunaPageParams miniLunaPageParams;
        if (pageContext != null && (miniLunaPageParams = pageContext.f) != null) {
            miniPage = miniLunaPageParams.getMiniPage();
        } else {
            miniPage = null;
        }
        MiniLunaPage miniLunaPage = MiniLunaPage.TRACK_RECOMMEND;
        if (!Intrinsics.areEqual(miniPage, miniLunaPage.getPage())) {
            miniLunaPage = MiniLunaPage.LIBRARY;
            if (!Intrinsics.areEqual(miniPage, miniLunaPage.getPage())) {
                miniLunaPage = MiniLunaPage.USER;
                if (!Intrinsics.areEqual(miniPage, miniLunaPage.getPage())) {
                    miniLunaPage = MiniLunaPage.LONG_LYRICS;
                    if (!Intrinsics.areEqual(miniPage, miniLunaPage.getPage())) {
                        miniLunaPage = MiniLunaPage.LONG_LYRICS_CARD;
                        if (!Intrinsics.areEqual(miniPage, miniLunaPage.getPage())) {
                            miniLunaPage = MiniLunaPage.SUB_PLAY_PAGE;
                            if (!Intrinsics.areEqual(miniPage, miniLunaPage.getPage())) {
                                miniLunaPage = MiniLunaPage.SINGLE_PLAY_PAGE;
                                if (!Intrinsics.areEqual(miniPage, miniLunaPage.getPage())) {
                                    miniLunaPage = MiniLunaPage.PLAYLIST;
                                    if (!Intrinsics.areEqual(miniPage, miniLunaPage.getPage())) {
                                        miniLunaPage = MiniLunaPage.PLAYLIST_ADD_SONG;
                                        if (!Intrinsics.areEqual(miniPage, miniLunaPage.getPage())) {
                                            miniLunaPage = MiniLunaPage.PLAYLIST_MANAGE_SONG;
                                            if (!Intrinsics.areEqual(miniPage, miniLunaPage.getPage())) {
                                                miniLunaPage = MiniLunaPage.PLAYLIST_LIST;
                                                if (!Intrinsics.areEqual(miniPage, miniLunaPage.getPage())) {
                                                    miniLunaPage = MiniLunaPage.DSP_COMMENT;
                                                    if (!Intrinsics.areEqual(miniPage, miniLunaPage.getPage())) {
                                                        if (miniPage == null) {
                                                            miniPage = "";
                                                        }
                                                        miniLunaPage = new MiniLunaPage(miniPage);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return miniLunaPage;
    }
}
