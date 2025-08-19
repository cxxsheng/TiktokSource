package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.dialog.PrivilegeSettingDialog;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05da, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1439905da {
    @JvmStatic
    public static void LIZ(Context context, boolean z, C2585009xt c2585009xt) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("PrivilegeSettingDialog") instanceof PrivilegeSettingDialog) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("PrivilegeSettingDialog");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.dialog.PrivilegeSettingDialog");
                PrivilegeSettingDialog privilegeSettingDialog = (PrivilegeSettingDialog) fragmentFindFragmentByTag;
                privilegeSettingDialog.setAnimationType("right");
                privilegeSettingDialog.setShouldUseNewPanel(true);
                privilegeSettingDialog.isMediaLiveMode = z;
                privilegeSettingDialog.fansClubConfig = c2585009xt;
                if (privilegeSettingDialog.isAdded()) {
                    return;
                } else {
                    privilegeSettingDialog.showNow(supportFragmentManager, "PrivilegeSettingDialog");
                }
            } else {
                PrivilegeSettingDialog privilegeSettingDialog2 = new PrivilegeSettingDialog();
                privilegeSettingDialog2.isMediaLiveMode = z;
                privilegeSettingDialog2.fansClubConfig = c2585009xt;
                privilegeSettingDialog2.showNow(supportFragmentManager, "PrivilegeSettingDialog");
            }
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            HashMap map = new HashMap();
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                currentUserIdStr = "0";
            }
            map.put("anchor_id", currentUserIdStr);
            iLiveLoggerLIZLLL.sendLog("livesdk_anchor_setting_revenue_function_page_show", map, new Object[0]);
        }
    }
}
