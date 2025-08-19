package X;

import Y.ACListenerS560S0100000_38;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.experiment.BlockItSeeMeTextExperiment;
import com.ss.android.ugc.aweme.profile.model.ProfileTabItem;
import com.ss.android.ugc.aweme.profile.model.PublishRemindInfo;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.10Tx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19295010Tx extends C10W6 {
    public static boolean LJJIJ(User user) {
        PublishRemindInfo publishRemindInfo;
        if (user != null && (publishRemindInfo = user.publishRemindInfo) != null && publishRemindInfo.isPunish) {
            int i = publishRemindInfo.banType;
            if (i == 1 || i == 18 || i == 19) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJJIJIIJI(User user) {
        if (user != null && !TextUtils.isEmpty(user.getAccountInfoUrl()) && !user.isBlocked() && AccountProxyService.userService().isLogin()) {
            return true;
        }
        return false;
    }

    public static int LJJIIZ(User user) {
        if (user.getProfileTabInfoStruct() != null) {
            return user.getProfileTabInfoStruct().getProfileLandingTab();
        }
        if (C10W6.LJJI(user)) {
            return 14;
        }
        if (C10W6.LJIIZILJ(user)) {
            return 30;
        }
        if (C10W6.LJIJJ(user)) {
            return 0;
        }
        return user.getTabType();
    }

    public static String LJJIIZI(User user) {
        String name = null;
        if (user != null && user.getProfileTabInfoStruct() != null && user.getProfileTabInfoStruct().getProfileTabList() != null) {
            for (ProfileTabItem profileTabItem : user.getProfileTabInfoStruct().getProfileTabList()) {
                if (profileTabItem.getId() == 14 && profileTabItem.getName() != null && !TextUtils.isEmpty(profileTabItem.getName())) {
                    name = profileTabItem.getName();
                }
            }
        }
        if (TextUtils.isEmpty(name)) {
            return C817760Vvn.LJ().getString(R.string.__res_0x7f11b813);
        }
        return name;
    }

    public static DmtDialog.Builder LJJIIJZLJL(Context context, User user, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        String str = String.format(BlockItSeeMeTextExperiment.LIZ().LIZJ(), new Object[0]);
        Keva repo = Keva.getRepo("repo_no_see_him_first_toast");
        if (repo.getBoolean(C10W6.LIZJ().getUid(), true)) {
            repo.storeBoolean(C10W6.LIZJ().getUid(), false);
            str = String.format(BlockItSeeMeTextExperiment.LIZ().LIZIZ(), new Object[0]);
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(context);
        builder.setTitle(context.getString(R.string.__res_0x7f111e7b, AnonymousClass1164.LIZIZ.LJIJI().LJFF(user)));
        builder.setMessage(str);
        builder.setPositiveButton(R.string.__res_0x7f116e32, onClickListener);
        builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS560S0100000_38(onClickListener2, 14));
        builder.setOnCancelListener(new DialogInterfaceOnCancelListenerC19295110Ty());
        return builder;
    }
}
