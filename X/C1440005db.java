package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.anchorsetting.XiaoAnSettingDialog;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.message.model.SkyEyeAnchorSetMessage;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05db, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1440005db {
    @JvmStatic
    public static void LIZ(DataCenter dataCenter, Context context, SkyEyeAnchorSetMessage skyEyeAnchorSetMessage) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("PrivilegeSettingDialog") instanceof XiaoAnSettingDialog) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("PrivilegeSettingDialog");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.api.anchorsetting.XiaoAnSettingDialog");
                XiaoAnSettingDialog xiaoAnSettingDialog = (XiaoAnSettingDialog) fragmentFindFragmentByTag;
                xiaoAnSettingDialog.setAnimationType("right");
                xiaoAnSettingDialog.setShouldUseNewPanel(true);
                xiaoAnSettingDialog.setSkyEyeAnchorSetMessage(skyEyeAnchorSetMessage);
                xiaoAnSettingDialog.dataCenter = dataCenter;
                if (xiaoAnSettingDialog.isAdded()) {
                    return;
                } else {
                    xiaoAnSettingDialog.showNow(supportFragmentManager, "PrivilegeSettingDialog");
                }
            } else {
                XiaoAnSettingDialog xiaoAnSettingDialog2 = new XiaoAnSettingDialog();
                xiaoAnSettingDialog2.setSkyEyeAnchorSetMessage(skyEyeAnchorSetMessage);
                xiaoAnSettingDialog2.dataCenter = dataCenter;
                xiaoAnSettingDialog2.showNow(supportFragmentManager, "PrivilegeSettingDialog");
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
