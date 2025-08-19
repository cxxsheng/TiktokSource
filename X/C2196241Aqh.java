package X;

import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aqh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196241Aqh {
    public static EnterMiniMethod LIZ(String str) {
        EnterMiniMethod enterMiniMethod = EnterMiniMethod.FEED_FAV_POP;
        if (!Intrinsics.areEqual(str, enterMiniMethod.getMethod())) {
            enterMiniMethod = EnterMiniMethod.FEED_FAV_ARROW;
            if (!Intrinsics.areEqual(str, enterMiniMethod.getMethod())) {
                enterMiniMethod = EnterMiniMethod.VIDEO_TICKER_ICON_ENTRANCE_SELF;
                if (!Intrinsics.areEqual(str, enterMiniMethod.getMethod())) {
                    enterMiniMethod = EnterMiniMethod.VIDEO_TICKER_ICON_ENTRANCE_POPUP;
                    if (!Intrinsics.areEqual(str, enterMiniMethod.getMethod())) {
                        enterMiniMethod = EnterMiniMethod.VIDEO_COMMENT_SELF;
                        if (!Intrinsics.areEqual(str, enterMiniMethod.getMethod())) {
                            enterMiniMethod = EnterMiniMethod.VIDEO_COMMENT_POPUP;
                            if (!Intrinsics.areEqual(str, enterMiniMethod.getMethod())) {
                                enterMiniMethod = EnterMiniMethod.MUSIC_DETAIL_ARROW;
                                if (!Intrinsics.areEqual(str, enterMiniMethod.getMethod())) {
                                    enterMiniMethod = EnterMiniMethod.MUSIC_DETAIL_COVER;
                                    if (!Intrinsics.areEqual(str, enterMiniMethod.getMethod())) {
                                        enterMiniMethod = EnterMiniMethod.MUSIC_DETAIL_BLANK;
                                        if (!Intrinsics.areEqual(str, enterMiniMethod.getMethod())) {
                                            enterMiniMethod = EnterMiniMethod.MUSIC_DETAIL_SNAME;
                                            if (!Intrinsics.areEqual(str, enterMiniMethod.getMethod())) {
                                                enterMiniMethod = EnterMiniMethod.PUSH;
                                                if (!Intrinsics.areEqual(str, enterMiniMethod.getMethod())) {
                                                    enterMiniMethod = EnterMiniMethod.FEED_META_SONG;
                                                    if (!Intrinsics.areEqual(str, enterMiniMethod.getMethod())) {
                                                        enterMiniMethod = EnterMiniMethod.MUSICIAN_MUSIC_TAB;
                                                        if (!Intrinsics.areEqual(str, enterMiniMethod.getMethod())) {
                                                            enterMiniMethod = EnterMiniMethod.MUSICIAN_FAV_POP;
                                                            if (!Intrinsics.areEqual(str, enterMiniMethod.getMethod())) {
                                                                enterMiniMethod = EnterMiniMethod.SHARE_BACK_FLOW;
                                                                if (!Intrinsics.areEqual(str, enterMiniMethod.getMethod())) {
                                                                    enterMiniMethod = EnterMiniMethod.VIDEO_BOTTOM_LUNA_BAR_POPUP;
                                                                    if (!Intrinsics.areEqual(str, enterMiniMethod.getMethod())) {
                                                                        if (str == null) {
                                                                            str = "other";
                                                                        }
                                                                        enterMiniMethod = new EnterMiniMethod(str);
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
                    }
                }
            }
        }
        return enterMiniMethod;
    }
}
