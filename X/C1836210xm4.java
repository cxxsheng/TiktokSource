package X;

import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.service.INotificationManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xm4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1836210xm4 {
    public static String LIZ() {
        ComponentActivity componentActivity;
        FragmentActivity fragmentActivity;
        String strJ0;
        Activity topActivity = ActivityStack.getTopActivity();
        String lowerCase = null;
        if (topActivity instanceof ComponentActivity) {
            componentActivity = (ComponentActivity) topActivity;
        } else {
            componentActivity = null;
        }
        if (componentActivity == null) {
            return "others";
        }
        INotificationManager iNotificationManagerLIZ = NotificationManager.LIZ();
        if (iNotificationManagerLIZ.LJJJ(componentActivity, Boolean.FALSE)) {
            return "chat";
        }
        if (iNotificationManagerLIZ.LJJJ(componentActivity, Boolean.TRUE)) {
            return "chat_half";
        }
        if (iNotificationManagerLIZ.LJII(componentActivity)) {
            return "message";
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getRecommendFeed().isInMainFeed()) {
            return "homepage_hot";
        }
        if (platformAbility.getFamiliarTab().LLIIL(componentActivity)) {
            return "homepage_familiar";
        }
        if (platformAbility.getFollowFeed().LJJI()) {
            return "homepage_follow";
        }
        if (componentActivity instanceof XrAvCallActivity) {
            return "call";
        }
        if ((componentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) componentActivity) != null && (strJ0 = platformAbility.getAwemeMain().J0(fragmentActivity)) != null) {
            lowerCase = strJ0.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (Intrinsics.areEqual(lowerCase, "user")) {
            return "personal_homepage";
        }
        if (!Intrinsics.areEqual(componentActivity.getClass().getName(), "com.ss.android.ugc.aweme.live.LivePlayActivity") && !Intrinsics.areEqual(componentActivity.getClass().getName(), "com.ss.android.ugc.aweme.live.LivePlayActivityV2")) {
            if (!Intrinsics.areEqual(componentActivity.getClass().getName(), "com.ss.android.ugc.aweme.profile.ui.UserProfileActivity")) {
                return "others";
            }
            return "others_homepage";
        }
        return "live_detail";
    }
}
