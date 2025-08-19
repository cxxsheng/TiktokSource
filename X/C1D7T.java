package X;

import com.ss.android.ugc.aweme.follow.tetris.component.notice.BasicNoticeHandler;
import com.ss.android.ugc.aweme.follow.tetris.component.notice.FollowFeedRedPointViewProxy;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D7T, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D7T {
    public static final /* synthetic */ int LIZ = 0;

    public static BasicNoticeHandler LIZ(NoticeCount noticeCount, FollowFeedRedPointViewProxy viewProxy, InterfaceC2254821D7d callback) {
        boolean z;
        C2236501CYr bubbleStruct;
        int iLIZ;
        Intrinsics.checkNotNullParameter(noticeCount, "noticeCount");
        Intrinsics.checkNotNullParameter(viewProxy, "viewProxy");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AFLambdaS338S0000000_40 aFLambdaS338S0000000_40 = null;
        if (noticeCount.getStyle() == 0 || noticeCount.getGroup() == 41) {
            return null;
        }
        if (noticeCount.getGroup() == 38) {
            aFLambdaS338S0000000_40 = AFLambdaS326S0000000_28.get$arr$(338);
        } else if (C1022310cbK.LIZ(Integer.valueOf(noticeCount.getGroup()))) {
            aFLambdaS338S0000000_40 = AFLambdaS338S0000000_40.get$arr$(LivePhotoEditExperiments.DEFAULT);
            if (noticeCount.getGroup() == 491) {
                aFLambdaS338S0000000_40 = AFLambdaS338S0000000_40.get$arr$(501);
            }
        }
        C1D7W c1d7w = new C1D7W(viewProxy, callback);
        c1d7w.LJ = noticeCount;
        if (c1d7w.LJFF.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            String noticeName = noticeCount.getNoticeName();
            if (noticeName == null) {
                noticeName = "";
            }
            c1d7w.LJFF = noticeName;
        }
        if (c1d7w.LIZLLL <= 0) {
            c1d7w.LIZLLL = noticeCount.getDuration();
        }
        C1D7O c1d7o = c1d7w.LIZJ;
        C1D7O c1d7m = C2254801D7b.LIZIZ;
        if (Intrinsics.areEqual(c1d7o, c1d7m)) {
            int style = noticeCount.getStyle();
            if (style != 1) {
                if (style != 2) {
                    if (style != 3) {
                        if (style == 4 && (bubbleStruct = noticeCount.getBubbleStruct()) != null && (iLIZ = bubbleStruct.LIZ()) != 0 && (iLIZ == 1 || iLIZ == 2)) {
                            c1d7m = new C1D7L(bubbleStruct);
                        }
                    } else {
                        String hintText = noticeCount.getHintText();
                        if (hintText != null) {
                            str = hintText;
                        }
                        c1d7m = new C1D7K(str);
                    }
                } else {
                    c1d7m = new C1D7M(noticeCount.getHintCnt());
                }
            } else {
                c1d7m = new C1D7O() { // from class: X.1D7N
                };
            }
            c1d7w.LIZJ = c1d7m;
        }
        if (aFLambdaS338S0000000_40 != null) {
            c1d7w.LJI = aFLambdaS338S0000000_40;
        }
        return new BasicNoticeHandler(c1d7w);
    }
}
