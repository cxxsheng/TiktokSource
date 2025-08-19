package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.widgets.header.CommentHeaderWidget;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.dsp.social.IMusicSocialService;
import com.ss.android.ugc.aweme.dsp.social.MusicAndSearchTopBarPriority;
import com.ss.android.ugc.aweme.dsp.social.MusicSocialServiceImpl;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19Kz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21565019Kz {
    public static C19L0 LIZJ() {
        return CommentHeaderWidget.q.getValue();
    }

    public static boolean LIZLLL(Aweme aweme) {
        JSONObject jSONObjectLJI;
        if (aweme != null && aweme.isAd() && (jSONObjectLJI = CommonAdUtilsKt.LJI(aweme, "1270")) != null && jSONObjectLJI.has("head_info")) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(Aweme aweme) {
        AnchorInfo anchorInfo;
        if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null) {
            return false;
        }
        String strLIZ = C451101iU.LIZ(anchorInfo.getExtra());
        if (!Intrinsics.areEqual(strLIZ, ProfileManager.VERSION) && !Intrinsics.areEqual(strLIZ, "2")) {
            return false;
        }
        return true;
    }

    public static boolean LJ(Aweme aweme, MusicAndSearchTopBarPriority priority) {
        if (aweme != null) {
            Intrinsics.checkNotNullParameter(priority, "priority");
            IMusicSocialService iMusicSocialServiceLJIIIIZZ = MusicSocialServiceImpl.LJIIIIZZ();
            Intrinsics.checkNotNull(aweme);
            if (iMusicSocialServiceLJIIIIZZ.LJI(aweme, priority)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJI(Aweme aweme, String str) {
        LIZJ().LJIJJLI();
        if (Intrinsics.areEqual(str, "iron_man")) {
            if (aweme != null && LIZJ().LJIIJ(0, aweme, true) && aweme.getMicroAppInfo() != null) {
                return true;
            }
            return false;
        }
        LIZJ().LJIJJ();
        if (Intrinsics.areEqual(str, "poi")) {
            if (aweme != null && LIZJ().LJIJI(0, aweme, true) && aweme.getPoiStruct() != null) {
                return true;
            }
            return false;
        }
        LIZJ().LJJI();
        if (Intrinsics.areEqual(str, "shopping_cart") && aweme != null && LIZJ().LJIIL(0, aweme, true) && aweme.getPromotion() != null) {
            return true;
        }
        return false;
    }

    public static int LIZIZ(VideoCommentPageParam videoCommentPageParam, CommentRoot commentRoot) {
        Aweme awemeLIZIZ;
        int iSp2px;
        int iDp2px;
        boolean z;
        String eventType = null;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        if (LIZLLL(awemeLIZIZ)) {
            return UnitUtils.dp2px(52.0d);
        }
        if (LJFF(awemeLIZIZ)) {
            return UnitUtils.dp2px(52.0d);
        }
        if (videoCommentPageParam != null) {
            eventType = videoCommentPageParam.getEventType();
        }
        if (awemeLIZIZ != null && C20848316bO.LIZ(awemeLIZIZ, eventType)) {
            return UnitUtils.dp2px(52.0d);
        }
        if (C1037970d0a.LIZ(videoCommentPageParam)) {
            return UnitUtils.dp2px(52.0d);
        }
        if (awemeLIZIZ != null) {
            if (LIZJ().LJIIZILJ(0, awemeLIZIZ, true) && !LIZJ().LIZLLL()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return UnitUtils.dp2px(54.0d);
            }
            if (awemeLIZIZ != null) {
                if (LIZJ().LJJIIJ(0, awemeLIZIZ, true) && !LIZJ().LIZLLL()) {
                    return UnitUtils.dp2px(54.0d);
                }
                if (LIZJ().LJJIII(0, awemeLIZIZ, true) && C408470FtC.LIZ(awemeLIZIZ) != null && !LIZJ().LIZLLL()) {
                    return UnitUtils.dp2px(54.0d);
                }
            }
        }
        LIZJ().LJIJJLI();
        if (LJI(awemeLIZIZ, "iron_man")) {
            iSp2px = UnitUtils.sp2px(23.0d);
            iDp2px = UnitUtils.dp2px(22.0d);
        } else {
            LIZJ().LJIJJ();
            if (LJI(awemeLIZIZ, "poi")) {
                iSp2px = UnitUtils.sp2px(36.0d);
                iDp2px = UnitUtils.dp2px(16.0d);
            } else {
                LIZJ().LJJI();
                if (LJI(awemeLIZIZ, "shopping_cart")) {
                    return UnitUtils.dp2px(58.0d);
                }
                if (awemeLIZIZ != null) {
                    if (LIZJ().LJJII(0, awemeLIZIZ, true)) {
                        return UnitUtils.dp2px(36.0d);
                    }
                    if (LIZJ().LJ(awemeLIZIZ)) {
                        return UnitUtils.dp2px(48.0d);
                    }
                }
                if (C2125308Ee.LIZ(awemeLIZIZ)) {
                    return UnitUtils.dp2px(42.0d);
                }
                if (C951360akt.LIZ(awemeLIZIZ)) {
                    return UnitUtils.dp2px(42.0d);
                }
                if (C405410FoG.LIZ(awemeLIZIZ)) {
                    return UnitUtils.dp2px(52.0d);
                }
                if (C405400FoF.LIZ(awemeLIZIZ)) {
                    return UnitUtils.dp2px(42.0d);
                }
                return 0;
            }
        }
        return iSp2px + iDp2px;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        if (r0 > 0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(android.content.Context r2, com.ss.android.ugc.aweme.comment.root.CommentRoot r3, com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r4) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1 = 0
            if (r3 == 0) goto Lc
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = X.C1052020dNF.LIZIZ(r3)
        Lc:
            r0 = 0
            if (r1 == 0) goto L58
            if (r4 == 0) goto L58
            com.ss.android.ugc.aweme.comment.root.CommentRoot r1 = X.C1050820dLJ.LIZ(r1)
            r4.getEnterCommentMethod()
            boolean r1 = X.C1043890dA8.LIZ(r4, r1)
            if (r1 == 0) goto L58
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.comment.experiment.CommentHeaderHeightFixSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L59
            boolean r0 = r2 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L59
            androidx.fragment.app.FragmentActivity r2 = (androidx.fragment.app.FragmentActivity) r2
            if (r2 == 0) goto L59
            X.07hW r0 = com.ss.android.ugc.aweme.comment.services.CommentService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.comment.services.CommentService r0 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()
            com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment r0 = r0.LJLLL(r2)
            if (r0 == 0) goto L59
            android.view.View r1 = r0.getView()
            if (r1 == 0) goto L59
            r0 = 2131371146(0x7f0a248a, float:1.8362319E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            if (r0 == 0) goto L59
            int r0 = r0.getHeight()
            if (r0 <= 0) goto L59
        L58:
            return r0
        L59:
            int r0 = LIZIZ(r4, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21565019Kz.LIZ(android.content.Context, com.ss.android.ugc.aweme.comment.root.CommentRoot, com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam):int");
    }
}
