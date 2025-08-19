package X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.PushOnlineSettings;
import com.example.ug.explore.api.widget.guide.configsystem.CustomSystemInstallDialogData;
import com.example.ug.explore.api.widget.guide.configsystem.SysCustomInstallDialogSetting;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;

/* renamed from: X.0Hhg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C452290Hhg {
    public static volatile C452290Hhg LJIIIZ;
    public boolean LIZ;
    public boolean LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public C452220HhZ LJ;
    public InterfaceC452340Hhl LJFF;
    public C452330Hhk LJI;
    public boolean LJII = true;
    public InterfaceC1117050f48 LJIIIIZZ;

    public static C452290Hhg LIZJ() {
        if (LJIIIZ == null) {
            synchronized (C452290Hhg.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new C452290Hhg();
                }
            }
        }
        return LJIIIZ;
    }

    public final String LIZ(Context context) {
        try {
            synchronized (this) {
                if (this.LJ == null) {
                    this.LJ = ((PushOnlineSettings) C0HTK.LIZ(context, PushOnlineSettings.class)).LJLJJLL();
                }
            }
            this.LJ = this.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[allowCustomSysAlertDialog]customSysDialogConfig:");
            sb.append(C0HW1.LIZIZ(this.LJ));
            ALog.i("CustomSysDialogServiceImpl", StringBuilderCache.release(sb));
            Lazy lazy = SysCustomInstallDialogSetting.LIZIZ;
            if (!((CustomSystemInstallDialogData) lazy.getValue()).getAllowCustomSysDialog()) {
                ALog.i("CustomSysDialogServiceImpl", "[allowCustomSysAlertDialog]return false because allowCustomSysDialog is false");
                return "mCustomSysDialogConfig.allowCustomSysDialog is false";
            }
            if (Build.VERSION.SDK_INT < 29) {
                ALog.i("CustomSysDialogServiceImpl", "[allowCustomSysAlertDialog]device android api too low");
                return "device android api too low";
            }
            if (!C446330HVk.LIZLLL() && !TiktokSkinHelper.systemNightMode()) {
                String str = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mChannel;
                String strLIZIZ = ((C446340HVl) C443700HLh.LIZ.LJIIJ()).LIZIZ(context, (C446350HVm) C0HW1.LIZ(C446350HVm.class, ((CustomSystemInstallDialogData) lazy.getValue()).getRiskDevice()));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[allowCustomSysAlertDialog]channel:");
                sb2.append(str);
                sb2.append("riskDevice:");
                sb2.append(strLIZIZ);
                ALog.i("CustomSysDialogServiceImpl", StringBuilderCache.release(sb2));
                if (!TextUtils.equals(strLIZIZ, "0")) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[allowCustomSysAlertDialog]return false because rs:");
                    sb3.append(strLIZIZ);
                    ALog.i("CustomSysDialogServiceImpl", StringBuilderCache.release(sb3));
                    return strLIZIZ;
                }
                String strLIZIZ2 = LIZIZ(context);
                if (!TextUtils.equals(strLIZIZ2, ProfileManager.VERSION)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[allowCustomSysAlertDialog]return false because curDeviceSupportCustomSysDialog is false:");
                    sb4.append(strLIZIZ2);
                    ALog.i("CustomSysDialogServiceImpl", StringBuilderCache.release(sb4));
                    return strLIZIZ2;
                }
                String strLIZJ = C442370HGe.LIZJ("ro.build.version.emui");
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[allowCustomSysAlertDialog] device rom is is ");
                sb5.append(strLIZJ);
                ALog.i("CustomSysDialogServiceImpl", StringBuilderCache.release(sb5));
                for (String str2 : ((CustomSystemInstallDialogData) lazy.getValue()).getRomBlackList().split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    if (strLIZJ.startsWith(str2)) {
                        return "hit black list";
                    }
                }
                int i = Build.VERSION.SDK_INT;
                if (i < 29) {
                    ALog.i("CustomSysDialogServiceImpl", "[allowCustomSysAlertDialog]return false because cur device lower than Q");
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("device api too low-");
                    sb6.append(i);
                    return StringBuilderCache.release(sb6);
                }
                DisplayMetrics displayMetrics = new DisplayMetrics();
                Rect rectLIZ = C446330HVk.LIZ(context);
                ActivityLifecycleObserver.getIns().getTopActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                int i2 = displayMetrics.widthPixels;
                int i3 = displayMetrics.heightPixels;
                if (i3 < i2) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("[allowCustomSysAlertDialog]landscape mode,screenWidth:");
                    sb7.append(i2);
                    sb7.append(" screenHeight:");
                    sb7.append(i3);
                    ALog.i("CustomSysDialogServiceImpl", StringBuilderCache.release(sb7));
                    return "not support landscape mode";
                }
                if (rectLIZ != null) {
                    int i4 = rectLIZ.right - rectLIZ.left;
                    int i5 = rectLIZ.bottom - rectLIZ.top;
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("[allowCustomSysAlertDialog]screenWidth:");
                    sb8.append(i2);
                    sb8.append(" realScreenWidth:");
                    sb8.append(i4);
                    sb8.append(" screenHeight:");
                    sb8.append(i3);
                    sb8.append(" realScreenHeight:");
                    sb8.append(i5);
                    ALog.i("CustomSysDialogServiceImpl", StringBuilderCache.release(sb8));
                    if (i4 != i2) {
                        return "device width not match app width";
                    }
                }
                if (!this.LIZIZ) {
                    return ProfileManager.VERSION;
                }
                ALog.i("CustomSysDialogServiceImpl", "[allowCustomSysAlertDialog]return false because mCustomDialogIsShowing is true");
                return "has custom dialog showing";
            }
            ALog.i("CustomSysDialogServiceImpl", "[allowCustomSysAlertDialog]return false because not support DarkMode");
            return "not support dark mode";
        } catch (Exception e) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("[allowCustomSysAlertDialog]exception:");
            sb9.append(e);
            ALog.e("CustomSysDialogServiceImpl", StringBuilderCache.release(sb9));
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("exception:");
            sb10.append(e);
            return StringBuilderCache.release(sb10);
        }
    }

    public final synchronized String LIZIZ(Context context) {
        if (this.LJI != null) {
            return ProfileManager.VERSION;
        }
        C452330Hhk c452330Hhk = new C452330Hhk();
        this.LJI = c452330Hhk;
        try {
            c452330Hhk.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "androidhwext:style/Theme.Emui.Dialog.Alert", null, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[curDeviceSupportCustomSysDialog]identifier_v1:");
            sb.append(this.LJI.LIZ);
            C0HZA.LJI("CustomSysDialogServiceImpl", StringBuilderCache.release(sb));
            C452330Hhk c452330Hhk2 = this.LJI;
            if (c452330Hhk2.LIZ <= 0) {
                c452330Hhk2.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "androidhwext:style/Theme.Emui.Dialog", null, null);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[curDeviceSupportCustomSysDialog]identifier_v2:");
                sb2.append(this.LJI.LIZ);
                C0HZA.LJI("CustomSysDialogServiceImpl", StringBuilderCache.release(sb2));
            }
            C452330Hhk c452330Hhk3 = this.LJI;
            if (c452330Hhk3.LIZ <= 0) {
                C0HZA.LJ("CustomSysDialogServiceImpl", "[curDeviceSupportCustomSysDialog]return false because sysAlertDialogThemeId<0");
                this.LJI = null;
                return "sysAlertDialogThemeId<0";
            }
            c452330Hhk3.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "customPanel", "id", "android");
            C452330Hhk c452330Hhk4 = this.LJI;
            if (c452330Hhk4.LIZIZ <= 0) {
                C0HZA.LJ("CustomSysDialogServiceImpl", "[curDeviceSupportCustomSysDialog]return false because customPanelId<0");
                this.LJI = null;
                return "customPanelId<0";
            }
            c452330Hhk4.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
            C452330Hhk c452330Hhk5 = this.LJI;
            if (c452330Hhk5.LIZJ <= 0) {
                C0HZA.LJ("CustomSysDialogServiceImpl", "[curDeviceSupportCustomSysDialog]return false because statusBarResourceId<0");
                this.LJI = null;
                return "statusBarResourceId<0";
            }
            context.getResources();
            c452330Hhk5.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "parentPanel", "id", "android");
            C452330Hhk c452330Hhk6 = this.LJI;
            if (c452330Hhk6.LIZLLL <= 0) {
                C0HZA.LJ("CustomSysDialogServiceImpl", "[curDeviceSupportCustomSysDialog]return false because parentPanelId<0");
                this.LJI = null;
                return "parentPanelId<0";
            }
            context.getResources();
            c452330Hhk6.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "buttonPanel", "id", "android");
            C452330Hhk c452330Hhk7 = this.LJI;
            if (c452330Hhk7.LJ <= 0) {
                C0HZA.LJ("CustomSysDialogServiceImpl", "[curDeviceSupportCustomSysDialog]return false because buttonPanelId<0");
                this.LJI = null;
                return "buttonPanelId<0";
            }
            c452330Hhk7.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "emui_dialog_bg", "color", "androidhwext");
            C452330Hhk c452330Hhk8 = this.LJI;
            if (c452330Hhk8.LJFF <= 0) {
                C0HZA.LJ("CustomSysDialogServiceImpl", "[curDeviceSupportCustomSysDialog]return false because emuiDialogBgColorId<0");
                this.LJI = null;
                return "emuiDialogBgColorId<0";
            }
            c452330Hhk8.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "emui_corner_radius_dialog", "dimen", "androidhwext");
            C452330Hhk c452330Hhk9 = this.LJI;
            if (c452330Hhk9.LJI <= 0) {
                C0HZA.LJ("CustomSysDialogServiceImpl", "[curDeviceSupportCustomSysDialog]return false because emuiDialogCornerRadiusId<0");
                this.LJI = null;
                return "emuiDialogCornerRadiusId<0";
            }
            context.getResources();
            c452330Hhk9.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "button2", "id", "android");
            if (this.LJI.LJII <= 0) {
                C0HZA.LJ("CustomSysDialogServiceImpl", "[curDeviceSupportCustomSysDialog]return false because negativeButtonIdId<0");
                this.LJI = null;
                return "negativeButtonIdId<0";
            }
            return ProfileManager.VERSION;
        } catch (Throwable th) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[curDeviceSupportCustomSysDialog]exception:");
            sb3.append(th.getLocalizedMessage());
            C0HZA.LJ("CustomSysDialogServiceImpl", StringBuilderCache.release(sb3));
            this.LJI = null;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("exception-");
            sb4.append(th.getLocalizedMessage());
            return StringBuilderCache.release(sb4);
        }
    }

    public final void LIZLLL(String str, boolean z) {
        this.LIZIZ = false;
        this.LIZ = false;
        this.LIZJ = null;
        InterfaceC452340Hhl interfaceC452340Hhl = this.LJFF;
        if (interfaceC452340Hhl != null) {
            if (z) {
                interfaceC452340Hhl.LJ();
            } else {
                interfaceC452340Hhl.LJII();
            }
        }
    }
}
