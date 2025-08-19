package Y;

import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.minigame.merge.miniapp.business.ui.TitleBarServiceImpl;
import com.minigame.merge.miniapp.titlemenu.MenuDialogService;
import com.minigame.merge.miniapp.titlemenu.more.AbsDialog;

/* loaded from: classes4.dex */
public class ARunnableS10S0310000_11 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS10S0310000_11 aRunnableS10S0310000_11) {
        TitleBarServiceImpl titleBarServiceImpl = (TitleBarServiceImpl) aRunnableS10S0310000_11.l0;
        ArrayMap arrayMap = (ArrayMap) aRunnableS10S0310000_11.l1;
        IAppInfo iAppInfo = (IAppInfo) aRunnableS10S0310000_11.l2;
        boolean z = aRunnableS10S0310000_11.z3;
        titleBarServiceImpl.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(arrayMap, iAppInfo.getAppId(), Boolean.valueOf(!z));
        AbsDialog menuDialog = ((MenuDialogService) titleBarServiceImpl.getAppContext().getService(MenuDialogService.class)).getMenuDialog();
        if (menuDialog != null) {
            menuDialog.notifyDataSetChanged();
        }
    }

    public static final void run$1(ARunnableS10S0310000_11 aRunnableS10S0310000_11) {
        TitleBarServiceImpl titleBarServiceImpl = (TitleBarServiceImpl) aRunnableS10S0310000_11.l0;
        ArrayMap arrayMap = (ArrayMap) aRunnableS10S0310000_11.l1;
        IAppInfo iAppInfo = (IAppInfo) aRunnableS10S0310000_11.l2;
        boolean z = aRunnableS10S0310000_11.z3;
        titleBarServiceImpl.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(arrayMap, iAppInfo.getAppId(), Boolean.valueOf(!z));
        AbsDialog menuDialog = ((MenuDialogService) titleBarServiceImpl.getAppContext().getService(MenuDialogService.class)).getMenuDialog();
        if (menuDialog != null) {
            menuDialog.notifyDataSetChanged();
        }
    }

    public ARunnableS10S0310000_11(TitleBarServiceImpl titleBarServiceImpl, ArrayMap arrayMap, IAppInfo iAppInfo, boolean z, int i) {
        this.$t = i;
        this.l0 = titleBarServiceImpl;
        this.l1 = arrayMap;
        this.l2 = iAppInfo;
        this.z3 = z;
    }
}
