package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeControl;
import com.ss.android.ugc.aweme.forward.share.DisableReason;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.ImageCommentStruct;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eDU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084410eDU {
    public static final C1084410eDU LIZ = new C1084410eDU();

    public final boolean LIZIZ(Aweme aweme, Integer num) {
        C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
        if (c1093580eSH.getCommonService().LIZIZ(aweme)) {
            return false;
        }
        if (C1084420eDV.LIZ()) {
            FriendsDailyUtils.INSTANCE.getClass();
            if (FriendsDailyUtils.LIZ() || !((ArrayList) ShareHelper.LJ()).contains("share_to_story") || (SettingsManager.getInstance().getBooleanValue("hide_story_share_post", true) && aweme != null && aweme.isStory() && !C21629519e6.LJJIII(aweme))) {
                return false;
            }
            return true;
        }
        FriendsDailyUtils.INSTANCE.getClass();
        if (FriendsDailyUtils.LIZ()) {
            return false;
        }
        if (num != null && num.intValue() == 1 && (!c1093580eSH.getCommonService().LIZ(aweme).LIZ || !((ArrayList) ShareHelper.LJ()).contains("share_to_story"))) {
            return false;
        }
        return true;
    }

    public final C1084430eDW LIZ(Aweme aweme, Integer num, Boolean bool) {
        String str;
        AwemeControl awemeControl;
        ImageCommentStruct imageComemntStruct;
        String str2;
        AwemeControl awemeControl2;
        ImageCommentStruct imageComemntStruct2;
        boolean z = false;
        if (C1084420eDV.LIZ()) {
            if (aweme != null && (imageComemntStruct2 = aweme.getImageComemntStruct()) != null) {
                str2 = imageComemntStruct2.commentId;
            } else {
                str2 = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(str2)) {
                return new C1084430eDW(false, null, null, 6);
            }
            if (C14BS.LIZIZ.LJII().LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity())) {
                return new C1084430eDW(false, DisableReason.WATCH_TOGETHER, null, 4);
            }
            C1084430eDW c1084430eDWLIZ = C1093580eSH.LIZIZ.getCommonService().LIZ(aweme);
            if (!c1084430eDWLIZ.LIZ) {
                return c1084430eDWLIZ;
            }
            if (num == null || num.intValue() != 1 || (aweme != null && (awemeControl2 = aweme.getAwemeControl()) != null && awemeControl2.canShare() && !Intrinsics.areEqual(bool, Boolean.TRUE))) {
                z = true;
            }
            return new C1084430eDW(z, null, null, 6);
        }
        if (aweme != null && (imageComemntStruct = aweme.getImageComemntStruct()) != null) {
            str = imageComemntStruct.commentId;
        } else {
            str = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            return new C1084430eDW(false, null, null, 6);
        }
        if (num != null && num.intValue() == 1) {
            if (aweme != null && (awemeControl = aweme.getAwemeControl()) != null && awemeControl.canShare() && !Intrinsics.areEqual(bool, Boolean.TRUE)) {
                z = true;
            }
            return new C1084430eDW(z, null, null, 6);
        }
        return new C1084430eDW(true, null, null, 6);
    }
}
