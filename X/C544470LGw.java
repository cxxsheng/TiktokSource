package X;

import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LGw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544470LGw {
    public static ShareCallbackMob.TerminalPage LIZ(BaseShareContext baseShareContext) {
        int i;
        Intrinsics.checkNotNullParameter(baseShareContext, "<this>");
        BaseShareContext.EnterIntoType enterIntoType = baseShareContext.getEnterIntoType();
        if (enterIntoType == null) {
            i = -1;
        } else {
            i = C0LH5.LIZ[enterIntoType.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                int shareMobType = baseShareContext.getShareMobType() & 255;
                int i2 = baseShareContext.shareExtensionType & 15;
                C0LGG c0lggLIZ = C0LGH.LIZ(baseShareContext.openShareExtra);
                if (c0lggLIZ.LJII() >= 1) {
                    if (i2 == 2) {
                        return ShareCallbackMob.TerminalPage.RECORD;
                    }
                } else if (shareMobType == 6) {
                    return ShareCallbackMob.TerminalPage.RECORD;
                }
                if (i2 == 1) {
                    if (shareMobType != 1) {
                        if (shareMobType != 2) {
                            if (shareMobType != 5) {
                                return ShareCallbackMob.TerminalPage.IMAGE_DAILY_EDIT;
                            }
                            int iLIZ = c0lggLIZ.LIZ();
                            if (iLIZ != 1 && iLIZ != 2) {
                                return ShareCallbackMob.TerminalPage.VIDEO_DAILY_EDIT;
                            }
                            return ShareCallbackMob.TerminalPage.IMAGE_DAILY_EDIT;
                        }
                        return ShareCallbackMob.TerminalPage.VIDEO_DAILY_EDIT;
                    }
                    return ShareCallbackMob.TerminalPage.IMAGE_DAILY_EDIT;
                }
                if (baseShareContext.mTargetSceneType == 2) {
                    return ShareCallbackMob.TerminalPage.PUBLISH;
                }
                if (shareMobType == 1) {
                    return ShareCallbackMob.TerminalPage.IMAGE_EDIT;
                }
                if (shareMobType == 4) {
                    return ShareCallbackMob.TerminalPage.MUSIC_EDIT;
                }
                return ShareCallbackMob.TerminalPage.VIDEO_EDIT;
            }
            return ShareCallbackMob.TerminalPage.PUBLISH;
        }
        return ShareCallbackMob.TerminalPage.RECORD;
    }
}
