package X;

import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.abtest.TabPushGuideSettings;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15HL, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15HL extends PushGuide {
    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
    public final boolean LIZJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
    public final String LJFF() {
        return "message_tab_banner";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
    public final String LJI() {
        return "message";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
    public final String LJIIIIZZ() {
        return "banner";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
    public final List<String> LJII() {
        return CollectionsKt__CollectionsJVMKt.listOf(null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
    public final void LJIILLIIL() {
        PushGuide.NoticeGuideShowInfo noticeGuideShowInfoLJIIL = LJIIL();
        noticeGuideShowInfoLJIIL.setShowTimes(noticeGuideShowInfoLJIIL.getShowTimes() + 1);
        if (noticeGuideShowInfoLJIIL.getShowTimes() > TabPushGuideSettings.LIZ().LIZLLL()) {
            noticeGuideShowInfoLJIIL.setShowTimes(1);
        }
        noticeGuideShowInfoLJIIL.setLastShowTimeInDay(System.currentTimeMillis());
        Keva.getRepo("open_push_guide_repo_name").storeString(LJIIIZ(), GsonProtectorUtils.toJson(new Gson(), noticeGuideShowInfoLJIIL));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide
    public final boolean LIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        PushGuideManager.LIZ.getClass();
        double d = 86400000;
        if (LJIIL().getLastShowTimeInDay() + (TabPushGuideSettings.LIZ().LIZ() * d) <= System.currentTimeMillis()) {
            User curUser = PlatformAbility.LIZIZ.getAccount().getCurUser();
            if (curUser == null || curUser.getFriendCount() <= 0) {
                return false;
            }
            if (LJIIL().getShowTimes() < TabPushGuideSettings.LIZ().LIZLLL() || r4.getLastShowTimeInDay() + (TabPushGuideSettings.LIZ().LIZIZ() * d) <= System.currentTimeMillis()) {
                return true;
            }
            IMLog iMLog = IMLog.LIZ;
            return false;
        }
        IMLog.LIZIZ("PushGuideManager", "!canShow because last time too later");
        return false;
    }
}
