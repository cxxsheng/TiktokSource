package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.anchorsetting.PrivilegeSettingDetailDialog;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05dW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1439505dW {
    @JvmStatic
    public static void LIZ(Context context, String from) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(from, "from");
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("PrivilegeSettingDetailDialog") instanceof PrivilegeSettingDetailDialog) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("PrivilegeSettingDetailDialog");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.api.anchorsetting.PrivilegeSettingDetailDialog");
                LiveBottomSheetDialogFragment liveBottomSheetDialogFragment = (LiveBottomSheetDialogFragment) fragmentFindFragmentByTag;
                liveBottomSheetDialogFragment.setAnimationType("right");
                liveBottomSheetDialogFragment.setShouldUseNewPanel(true);
                if (liveBottomSheetDialogFragment.isAdded()) {
                    return;
                } else {
                    liveBottomSheetDialogFragment.showNow(supportFragmentManager, "PrivilegeSettingDetailDialog");
                }
            } else {
                new PrivilegeSettingDetailDialog().showNow(supportFragmentManager, "PrivilegeSettingDetailDialog");
            }
            HashMap map = new HashMap();
            map.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
            map.put("enter_from", from);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_danmu_restriction_settings_show", map, new Object[0]);
        }
    }
}
