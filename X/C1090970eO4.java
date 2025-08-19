package X;

import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eO4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090970eO4 {
    public static boolean LIZ(LongPressPanelParams params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme = params.getAweme();
        if (aweme == null) {
            return false;
        }
        String str2 = params.b;
        String str3 = params.f9894t;
        if (!ToolsDetailServiceImpl.LJJIJIIJI().LJIIIZ()) {
            return false;
        }
        NewFaceStickerBean stickerEntranceInfo = aweme.getStickerEntranceInfo();
        if (stickerEntranceInfo != null) {
            str = stickerEntranceInfo.ownerId;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, C10W6.LIZJ().getUid()) || aweme.isStory() || !PrivacyPermissionService.LIZIZ.LJFF(aweme) || !Intrinsics.areEqual(str2, "personal_homepage") || !Intrinsics.areEqual(str3, ProfileServiceImpl.LIZ().getTabNameByType(0))) {
            return false;
        }
        return true;
    }
}
