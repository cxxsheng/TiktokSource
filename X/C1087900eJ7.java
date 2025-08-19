package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.bdp.bdpbase.util.ActivityUtil;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeControl;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eJ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087900eJ7 {
    public static int LIZ(Context context) {
        Activity activityIfNecessary = ActivityUtil.getActivityIfNecessary(context);
        Intrinsics.checkNotNullExpressionValue(activityIfNecessary, "getActivityIfNecessary(...)");
        if (activityIfNecessary instanceof IMainActivity) {
            return 1;
        }
        if (activityIfNecessary instanceof AnonymousClass1463) {
            return 2;
        }
        if (activityIfNecessary instanceof InterfaceC1969107gk) {
            return 3;
        }
        return -1;
    }

    public static boolean LIZIZ(Aweme aweme) {
        AwemeStatus status;
        AwemeControl awemeControl;
        PrivacyPermissionService privacyPermissionService;
        VideoControl videoControl;
        Aweme forwardItem;
        if (aweme != null && AccountProxyService.userService().isLogin() && (status = aweme.getStatus()) != null && status.isAllowShare()) {
            if (aweme.isForwardAweme()) {
                if (aweme.getForwardItem() != null && ((forwardItem = aweme.getForwardItem()) == null || !forwardItem.isDelete())) {
                    if (!PrivacyPermissionService.LIZIZ.LJFF(aweme.getForwardItem())) {
                        Intrinsics.checkNotNull(aweme);
                        if (!C21629519e6.LJJJJLL(aweme.getForwardItem())) {
                            return false;
                        }
                    }
                    if (!C1086910eHW.LIZJ(aweme)) {
                        privacyPermissionService = PrivacyPermissionService.LIZIZ;
                        if (!privacyPermissionService.LJFF(aweme)) {
                        }
                        videoControl = aweme.getVideoControl();
                        return videoControl == null ? true : true;
                    }
                }
            } else if (!C1086910eHW.LIZJ(aweme) && !C10W6.LJIJJLI(aweme.getAuthor()) && (awemeControl = aweme.getAwemeControl()) != null && awemeControl.canShare() && !aweme.isLiveReplay()) {
                privacyPermissionService = PrivacyPermissionService.LIZIZ;
                if (!privacyPermissionService.LJFF(aweme) || privacyPermissionService.LJJJJLI(aweme)) {
                    videoControl = aweme.getVideoControl();
                    if (videoControl == null && videoControl.timerStatus == 0) {
                        return false;
                    }
                }
            }
        }
        return false;
    }
}
