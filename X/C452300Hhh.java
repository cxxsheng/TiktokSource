package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.permission.boot.IOriginSysDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;

/* renamed from: X.0Hhh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C452300Hhh {
    public static volatile C452300Hhh LJII;
    public boolean LIZ;
    public boolean LIZIZ;
    public View LIZJ;
    public C452220HhZ LIZLLL;
    public IOriginSysDialog LJ;
    public C452320Hhj LJFF;
    public boolean LJI = true;

    public final C452220HhZ LIZ(Context context) {
        synchronized (this) {
            if (this.LIZLLL == null) {
                this.LIZLLL = ((PushOnlineSettings) C0HTK.LIZ(context, PushOnlineSettings.class)).LJLJJLL();
            }
        }
        return this.LIZLLL;
    }

    public final synchronized String LIZIZ(Context context) {
        if (this.LJFF != null) {
            return ProfileManager.VERSION;
        }
        C452320Hhj c452320Hhj = new C452320Hhj();
        this.LJFF = c452320Hhj;
        try {
            c452320Hhj.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "androidhwext:style/Theme.Emui.Dialog.Alert", null, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[curDeviceSupportCustomSysDialog]identifier_v1:");
            sb.append(this.LJFF.LIZ);
            C0HZA.LJI("CustomSysDialogServiceImpl", StringBuilderCache.release(sb));
            C452320Hhj c452320Hhj2 = this.LJFF;
            if (c452320Hhj2.LIZ <= 0) {
                c452320Hhj2.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "androidhwext:style/Theme.Emui.Dialog", null, null);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[curDeviceSupportCustomSysDialog]identifier_v2:");
                sb2.append(this.LJFF.LIZ);
                C0HZA.LJI("CustomSysDialogServiceImpl", StringBuilderCache.release(sb2));
            }
            C452320Hhj c452320Hhj3 = this.LJFF;
            if (c452320Hhj3.LIZ <= 0) {
                C0HZA.LJ("CustomSysDialogServiceImpl", "[curDeviceSupportCustomSysDialog]return false because sysAlertDialogThemeId<0");
                this.LJFF = null;
                return "sysAlertDialogThemeId<0";
            }
            c452320Hhj3.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "customPanel", "id", "android");
            C452320Hhj c452320Hhj4 = this.LJFF;
            if (c452320Hhj4.LIZIZ <= 0) {
                C0HZA.LJ("CustomSysDialogServiceImpl", "[curDeviceSupportCustomSysDialog]return false because customPanelId<0");
                this.LJFF = null;
                return "customPanelId<0";
            }
            c452320Hhj4.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
            C452320Hhj c452320Hhj5 = this.LJFF;
            if (c452320Hhj5.LIZJ <= 0) {
                C0HZA.LJ("CustomSysDialogServiceImpl", "[curDeviceSupportCustomSysDialog]return false because statusBarResourceId<0");
                this.LJFF = null;
                return "statusBarResourceId<0";
            }
            context.getResources();
            c452320Hhj5.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "parentPanel", "id", "android");
            C452320Hhj c452320Hhj6 = this.LJFF;
            if (c452320Hhj6.LIZLLL <= 0) {
                C0HZA.LJ("CustomSysDialogServiceImpl", "[curDeviceSupportCustomSysDialog]return false because parentPanelId<0");
                this.LJFF = null;
                return "parentPanelId<0";
            }
            context.getResources();
            c452320Hhj6.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "buttonPanel", "id", "android");
            C452320Hhj c452320Hhj7 = this.LJFF;
            if (c452320Hhj7.LJ <= 0) {
                C0HZA.LJ("CustomSysDialogServiceImpl", "[curDeviceSupportCustomSysDialog]return false because buttonPanelId<0");
                this.LJFF = null;
                return "buttonPanelId<0";
            }
            c452320Hhj7.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "emui_dialog_bg", "color", "androidhwext");
            C452320Hhj c452320Hhj8 = this.LJFF;
            if (c452320Hhj8.LJFF <= 0) {
                C0HZA.LJ("CustomSysDialogServiceImpl", "[curDeviceSupportCustomSysDialog]return false because emuiDialogBgColorId<0");
                this.LJFF = null;
                return "emuiDialogBgColorId<0";
            }
            c452320Hhj8.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "emui_corner_radius_dialog", "dimen", "androidhwext");
            C452320Hhj c452320Hhj9 = this.LJFF;
            if (c452320Hhj9.LJI <= 0) {
                C0HZA.LJ("CustomSysDialogServiceImpl", "[curDeviceSupportCustomSysDialog]return false because emuiDialogCornerRadiusId<0");
                this.LJFF = null;
                return "emuiDialogCornerRadiusId<0";
            }
            context.getResources();
            c452320Hhj9.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "button2", "id", "android");
            if (this.LJFF.LJII <= 0) {
                C0HZA.LJ("CustomSysDialogServiceImpl", "[curDeviceSupportCustomSysDialog]return false because negativeButtonIdId<0");
                this.LJFF = null;
                return "negativeButtonIdId<0";
            }
            return ProfileManager.VERSION;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.se.im.HwHwCustomSysDialogServiceImpl", "initSysIdSet", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[curDeviceSupportCustomSysDialog]exception:");
            sb3.append(th.getLocalizedMessage());
            C0HZA.LJ("CustomSysDialogServiceImpl", StringBuilderCache.release(sb3));
            this.LJFF = null;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("exception-");
            sb4.append(th.getLocalizedMessage());
            return StringBuilderCache.release(sb4);
        }
    }

    public final void LIZJ(String str, boolean z) {
        this.LIZIZ = false;
        this.LIZ = false;
        this.LIZJ = null;
        IOriginSysDialog iOriginSysDialog = this.LJ;
        if (iOriginSysDialog != null) {
            if (z) {
                if (ToolUtils.LIZLLL(C0HAY.LIZ) == 1) {
                    this.LJ.onUserAgree(true);
                } else {
                    this.LJ.onUserReject();
                }
            } else {
                iOriginSysDialog.onRequestResult(false, str);
            }
        }
        this.LJ = null;
    }
}
