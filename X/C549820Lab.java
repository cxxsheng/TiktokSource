package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingActivity;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingViewModel;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C549820Lab {
    public static ChatThemeSettingViewModel LIZ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activityLJII = ZoomUtils.LJII(context);
        if (activityLJII instanceof ChatThemeSettingActivity) {
            Object objYk1 = ((C1727080uw3) ViewModelProviders.of((FragmentActivity) activityLJII).get(C1727080uw3.class)).Yk1(ChatThemeSettingViewModel.class);
            if (objYk1 != null) {
                return (ChatThemeSettingViewModel) objYk1;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingViewModel");
        }
        return null;
    }
}
