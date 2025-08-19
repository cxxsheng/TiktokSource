package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.035k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8285035k {
    public static final boolean LIZ() {
        Boolean shouldShowMentionSettingsEntrance;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && (shouldShowMentionSettingsEntrance = curUser.getShouldShowMentionSettingsEntrance()) != null) {
            return shouldShowMentionSettingsEntrance.booleanValue();
        }
        return false;
    }
}
