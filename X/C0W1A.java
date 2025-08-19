package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.setting.ui.action.FindMyWayCanBeSearchedByShareItemAction;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W1A, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W1A {
    public static void LIZ(String scene) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null) {
            FindMyWayCanBeSearchedByShareItemAction findMyWayCanBeSearchedByShareItemAction = new FindMyWayCanBeSearchedByShareItemAction(fragmentActivity, null);
            PrivacySettingViewModel privacySettingViewModel = findMyWayCanBeSearchedByShareItemAction.b;
            privacySettingViewModel.getClass();
            privacySettingViewModel.d = scene;
            findMyWayCanBeSearchedByShareItemAction.LIZJ();
        }
    }
}
