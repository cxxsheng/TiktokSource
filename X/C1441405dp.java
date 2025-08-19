package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.anchorsetting.CommentSettingDialog;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05dp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1441405dp {
    @JvmStatic
    public static void LIZ(Context context, boolean z, boolean z2, DataCenter dataCenter, InterfaceC1950507dk dialogAbility, boolean z3, long j, String ticketName, Map logParams) {
        long id;
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        long id2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogAbility, "dialogAbility");
        Intrinsics.checkNotNullParameter(ticketName, "ticketName");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            long id3 = 0;
            if (supportFragmentManager.findFragmentByTag("CommentSettingDialog") instanceof CommentSettingDialog) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("CommentSettingDialog");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.api.anchorsetting.CommentSettingDialog");
                CommentSettingDialog commentSettingDialog = (CommentSettingDialog) fragmentFindFragmentByTag;
                commentSettingDialog.setAnimationType("right");
                commentSettingDialog.setShouldUseNewPanel(true);
                commentSettingDialog.isMediaLiveMode = z2;
                commentSettingDialog.dialogAbility = dialogAbility;
                commentSettingDialog.isPreview = z;
                commentSettingDialog.dataCenter = dataCenter;
                if (!z && dataCenter != null) {
                    id2 = DataCenterExtensionsKt.room(dataCenter).getId();
                } else {
                    id2 = 0;
                }
                commentSettingDialog.roomId = id2;
                commentSettingDialog.isPaidLive = z3;
                commentSettingDialog.paidLiveTicketId = j;
                commentSettingDialog.paidLiveTicketName = ticketName;
                if (commentSettingDialog.isAdded()) {
                    return;
                }
                commentSettingDialog.showNow(supportFragmentManager, "CommentSettingDialog");
                commentSettingDialog.logParams.clear();
                commentSettingDialog.logParams.putAll(logParams);
            } else {
                CommentSettingDialog commentSettingDialog2 = new CommentSettingDialog();
                commentSettingDialog2.isMediaLiveMode = z2;
                commentSettingDialog2.dialogAbility = dialogAbility;
                commentSettingDialog2.isPreview = z;
                commentSettingDialog2.dataCenter = dataCenter;
                if (!z && dataCenter != null) {
                    id = DataCenterExtensionsKt.room(dataCenter).getId();
                } else {
                    id = 0;
                }
                commentSettingDialog2.roomId = id;
                commentSettingDialog2.isPaidLive = z3;
                commentSettingDialog2.paidLiveTicketId = j;
                commentSettingDialog2.paidLiveTicketName = ticketName;
                commentSettingDialog2.logParams.putAll(logParams);
                commentSettingDialog2.showNow(supportFragmentManager, "CommentSettingDialog");
            }
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            HashMap map = new HashMap();
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            String str = "0";
            if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                currentUserIdStr = "0";
            }
            map.put("anchor_id", currentUserIdStr);
            iLiveLoggerLIZLLL.sendLog("livesdk_anchor_setting_revenue_function_page_show", map, new Object[0]);
            ILiveLogger iLiveLoggerLIZLLL2 = C2359291HGy.LIZLLL();
            HashMap map2 = new HashMap();
            map2.put("enter_from_merge", "direct_shoot");
            map2.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
            if (!z && dataCenter != null) {
                id3 = DataCenterExtensionsKt.room(dataCenter).getId();
            }
            map2.put("room_id", String.valueOf(id3));
            if (z3) {
                str = ProfileManager.VERSION;
            }
            map2.put("is_paidlive", str);
            map2.put("ticket_id", String.valueOf(j));
            map2.put("ticket_name", ticketName);
            iLiveLoggerLIZLLL2.sendLog("livesdk_anchor_interact_right_click", map2, new Object[0]);
        }
    }
}
