package X;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.power.ui.ThemeGuideForPowerDialogFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X56, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X56 extends AbstractC19823812aX<DialogFragment> {
    public static final Keva b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public static int j;
    public static long k;
    public static int l;

    /* renamed from: m, reason: collision with root package name */
    public static String f2422m;
    public static boolean n;
    public static int o;
    public static boolean p;

    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    static {
        Keva repo = Keva.getRepo("theme_guide_for_power");
        b = repo;
        c = "last_show_time";
        d = "show_cnt";
        e = "show_scene";
        f = "show_reason";
        g = "enter_setting";
        h = "last_policy";
        i = "need_mob";
        j = repo.getInt("show_cnt", 0);
        k = repo.getLong("last_show_time", 0L);
        l = repo.getInt("show_reason", 0);
        f2422m = repo.getString("show_scene", "");
        n = repo.getBoolean("enter_setting", false);
        o = repo.getInt("last_policy", -1);
        p = repo.getBoolean("need_mob", false);
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = context.LIZ;
        if (!(context2 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context2) == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) {
            return null;
        }
        ThemeGuideForPowerDialogFragment themeGuideForPowerDialogFragment = new ThemeGuideForPowerDialogFragment();
        themeGuideForPowerDialogFragment.show(supportFragmentManager, "");
        long jCurrentTimeMillis = System.currentTimeMillis();
        k = jCurrentTimeMillis;
        Keva keva = b;
        keva.storeLong(c, jCurrentTimeMillis);
        int i2 = j + 1;
        j = i2;
        keva.storeInt(d, i2);
        String strLJ = C20152713mU.LJI().LJ();
        f2422m = strLJ;
        keva.storeString(e, strLJ);
        l = 0;
        keva.storeInt(f, 0);
        n = false;
        keva.storeBoolean(g, false);
        int iCurrentSetting = TiktokSkinHelper.currentSetting();
        o = iCurrentSetting;
        keva.storeInt(h, iCurrentSetting);
        p = true;
        keva.storeBoolean(i, true);
        return themeGuideForPowerDialogFragment;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        long registerTime;
        int i2;
        User curUser;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C189400hN.LIZ == 0 || TiktokSkinHelper.isNightMode() || HomepageCommonService.LJII().LJIJJLI() || !"com.ss.android.ugc.aweme.main.MainActivity".equals(C20152713mU.LJI().d)) {
            return false;
        }
        if (C189400hN.LIZIZ == 0) {
            if (!AccountProxyService.userService().isLogin()) {
                return false;
            }
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null) {
                registerTime = curUser.getRegisterTime() * 1000;
            } else {
                registerTime = 0;
            }
            if (System.currentTimeMillis() - registerTime < -1875767296 || (i2 = j) >= 4) {
                return false;
            }
            if (i2 >= 2 && System.currentTimeMillis() - k <= 604800000) {
                return false;
            }
            if (k != 0 && System.currentTimeMillis() - k <= 60000) {
                return false;
            }
        }
        return true;
    }
}
