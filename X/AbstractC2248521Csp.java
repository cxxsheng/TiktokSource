package X;

import Y.ACallableS139S0200000_48;
import android.content.SharedPreferences;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.global.config.settings.pojo.IESSettingsProxy;
import com.ss.android.ugc.aweme.global.config.settings.pojo.IMXPlanSetting;
import com.ss.android.ugc.aweme.global.config.settings.pojo.IMXPlanUrlModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.DouyinSettingsWatcher;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Csp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2248521Csp implements C14YV {
    public static volatile AbstractC2248521Csp sInstance;
    public Gson gson = new Gson();
    public C1866260yYX imSetting;

    public abstract void onChange(IESSettingsProxy iESSettingsProxy);

    public C1866260yYX getImSetting() {
        C1866260yYX c1866260yYX = this.imSetting;
        if (c1866260yYX == null) {
            return defaultIMSetting();
        }
        return c1866260yYX;
    }

    public static AbstractC2248521Csp getInstance() {
        if (sInstance == null) {
            synchronized (AbstractC2248521Csp.class) {
                if (sInstance == null) {
                    sInstance = new DouyinSettingsWatcher();
                }
            }
        }
        return sInstance;
    }

    public static C1866260yYX defaultIMSetting() {
        C1866260yYX c1866260yYX = new C1866260yYX();
        c1866260yYX.LIZ = 0;
        c1866260yYX.LIZIZ = 10;
        c1866260yYX.LJ = false;
        c1866260yYX.LJFF = 5;
        c1866260yYX.LJI = 3;
        c1866260yYX.LIZ = SharePrefCache.inst().getOpenImLink();
        SharePrefCache.inst().getImUrlTemplate();
        c1866260yYX.LIZIZ = SharePrefCache.inst().getMultiSelectLimit();
        return c1866260yYX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$transferValue$0(IESSettingsProxy iESSettingsProxy) {
        updateAVSettings(iESSettingsProxy);
        return null;
    }

    private void updateAVSettings(IESSettingsProxy iESSettingsProxy) {
        IExternalService.Companion.getOrDefault().configService().updateServerSettings(iESSettingsProxy);
    }

    @Override // X.C14YV
    public final void change(IESSettingsProxy iESSettingsProxy) {
        transferValue(iESSettingsProxy);
        onCommonChange(iESSettingsProxy);
        onChange(iESSettingsProxy);
    }

    private void onCommonChange(IESSettingsProxy iESSettingsProxy) {
        if (C2248531Csq.LIZ == null) {
            synchronized (C2248531Csq.class) {
                if (C2248531Csq.LIZ == null) {
                    C2248531Csq.LIZ = new C2248531Csq();
                }
            }
        }
        C2248531Csq.LIZ.getClass();
        C2248531Csq.LIZ();
    }

    private final void transferValue(IESSettingsProxy iESSettingsProxy) {
        this.imSetting = convert(SharePrefCache.inst().getSharePref().edit(), iESSettingsProxy);
        if (ABManager.getInstance().getBooleanValue(true, "jank_opt_settings_callback", 31744, false)) {
            Task.callInBackground(new ACallableS139S0200000_48(this, iESSettingsProxy, 2));
        } else {
            updateAVSettings(iESSettingsProxy);
        }
    }

    public static C1866260yYX convert(SharedPreferences.Editor editor, IESSettingsProxy iESSettingsProxy) {
        InterfaceC2401351Isk interfaceC2401351Isk;
        C1866260yYX c1866260yYX = new C1866260yYX();
        try {
            SharePrefCache.inst().getOpenImLinkItem().LJ(editor, iESSettingsProxy.getOpenImLink());
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.glo.con1.set1.abs3", "con1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            SharePrefCache.inst().getImUrlTemplateItem().LJ(editor, iESSettingsProxy.getImUrlTemplate());
        } catch (NullValueException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.glo.con1.set1.abs3", "con1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        try {
            c1866260yYX.LIZ = iESSettingsProxy.getOpenImLink().intValue();
        } catch (NullValueException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.glo.con1.set1.abs3", "con1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        try {
            iESSettingsProxy.getImUrlTemplate();
        } catch (NullValueException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.glo.con1.set1.abs3", "con1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
        try {
            if (iESSettingsProxy.getImContactsMultiSelectLimit().intValue() > 0) {
                SharePrefCache.inst().getMultiSelectLimitItem().LJ(editor, iESSettingsProxy.getImContactsMultiSelectLimit());
                c1866260yYX.LIZIZ = iESSettingsProxy.getImContactsMultiSelectLimit().intValue();
            } else {
                c1866260yYX.LIZIZ = SharePrefCache.inst().getMultiSelectLimit();
            }
        } catch (NullValueException e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.glo.con1.set1.abs3", "con1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
            c1866260yYX.LIZIZ = SharePrefCache.inst().getMultiSelectLimit();
        }
        try {
            final IMXPlanSetting imXDisplayStyleConfig = iESSettingsProxy.getImXDisplayStyleConfig();
            if (imXDisplayStyleConfig == null) {
                interfaceC2401351Isk = null;
            } else {
                interfaceC2401351Isk = new InterfaceC2401351Isk() { // from class: X.1Isi
                    @Override // X.InterfaceC2401351Isk
                    public final int LIZ() {
                        try {
                            Integer chatMsgListStyle = imXDisplayStyleConfig.getChatMsgListStyle();
                            if (chatMsgListStyle != null) {
                                return chatMsgListStyle.intValue();
                            }
                            return 0;
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getChatMsgListStyle", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return 0;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final int LIZIZ() {
                        try {
                            Integer chatSubtitleStyle = imXDisplayStyleConfig.getChatSubtitleStyle();
                            if (chatSubtitleStyle != null) {
                                return chatSubtitleStyle.intValue();
                            }
                            return 0;
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getChatSubtitleStyle", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return 0;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final String LIZLLL() {
                        try {
                            return imXDisplayStyleConfig.getChatNoInstalledXButtonTitle();
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getChatNoInstalledXButtonTitle", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final String LJ() {
                        try {
                            return imXDisplayStyleConfig.getChatNoUnreadMsgTitle();
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getChatNoUnreadMsgTitle", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final String LJII() {
                        try {
                            return imXDisplayStyleConfig.getChatMsgFixedSubtitle();
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getChatMsgFixedSubtitle", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final String LJIIJ() {
                        try {
                            return imXDisplayStyleConfig.getExtraStr11();
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getExtraStr11", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final String LJIIJJI() {
                        try {
                            return imXDisplayStyleConfig.getExtraStr10();
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getExtraStr10", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final String LJIJ() {
                        try {
                            return imXDisplayStyleConfig.getAlertInstallTitle();
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getAlertInstallTitle", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final String LJIJI() {
                        try {
                            return imXDisplayStyleConfig.getChatInstalledXButtonTitle();
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getChatInstalledXButtonTitle", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final String LJIJJ() {
                        try {
                            return imXDisplayStyleConfig.getExtraStr7();
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getExtraStr7", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final String LJIJJLI() {
                        try {
                            return imXDisplayStyleConfig.getExtraStr6();
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getExtraStr6", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final String LJIL() {
                        try {
                            return imXDisplayStyleConfig.getExtraStr9();
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getExtraStr9", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final String LJJ() {
                        try {
                            return imXDisplayStyleConfig.getExtraStr8();
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getExtraStr8", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final String LJJI() {
                        try {
                            return imXDisplayStyleConfig.getDownloadXUrl();
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getDownloadXUrl", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final String LJJIFFI() {
                        try {
                            return imXDisplayStyleConfig.getExtraStr1();
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getExtraStr1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final String LJJII() {
                        try {
                            return imXDisplayStyleConfig.getExtraStr3();
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getExtraStr3", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final String LJJIII() {
                        try {
                            return imXDisplayStyleConfig.getExtraStr2();
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getExtraStr2", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final String LJJIIJ() {
                        try {
                            return imXDisplayStyleConfig.getExtraStr5();
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getExtraStr5", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final String LJJIIJZLJL() {
                        try {
                            return imXDisplayStyleConfig.getExtraStr4();
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getExtraStr4", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final C965740b85 LIZJ() {
                        try {
                            IMXPlanUrlModel profileMsgIcon = imXDisplayStyleConfig.getProfileMsgIcon();
                            Intrinsics.checkNotNullExpressionValue(profileMsgIcon, "getProfileMsgIcon(...)");
                            return new C965740b85(profileMsgIcon);
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getProfileMsgIcon", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final C965740b85 LJFF() {
                        try {
                            IMXPlanUrlModel chatNoUnreadMsgIcon = imXDisplayStyleConfig.getChatNoUnreadMsgIcon();
                            Intrinsics.checkNotNullExpressionValue(chatNoUnreadMsgIcon, "getChatNoUnreadMsgIcon(...)");
                            return new C965740b85(chatNoUnreadMsgIcon);
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getChatNoUnreadMsgIcon", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final C965740b85 LJI() {
                        try {
                            IMXPlanUrlModel profileDetailMsgIcon = imXDisplayStyleConfig.getProfileDetailMsgIcon();
                            Intrinsics.checkNotNullExpressionValue(profileDetailMsgIcon, "getProfileDetailMsgIcon(...)");
                            return new C965740b85(profileDetailMsgIcon);
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getProfileDetailMsgIcon", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final C965740b85 LJIIIIZZ() {
                        try {
                            IMXPlanUrlModel extraIcon8 = imXDisplayStyleConfig.getExtraIcon8();
                            Intrinsics.checkNotNullExpressionValue(extraIcon8, "getExtraIcon8(...)");
                            return new C965740b85(extraIcon8);
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getExtraIcon8", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final C965740b85 LJIIIZ() {
                        try {
                            IMXPlanUrlModel extraIcon7 = imXDisplayStyleConfig.getExtraIcon7();
                            Intrinsics.checkNotNullExpressionValue(extraIcon7, "getExtraIcon7(...)");
                            return new C965740b85(extraIcon7);
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getExtraIcon7", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final C965740b85 LJIIL() {
                        try {
                            IMXPlanUrlModel extraIcon2 = imXDisplayStyleConfig.getExtraIcon2();
                            Intrinsics.checkNotNullExpressionValue(extraIcon2, "getExtraIcon2(...)");
                            return new C965740b85(extraIcon2);
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getExtraIcon2", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final C965740b85 LJIILIIL() {
                        try {
                            IMXPlanUrlModel extraIcon1 = imXDisplayStyleConfig.getExtraIcon1();
                            Intrinsics.checkNotNullExpressionValue(extraIcon1, "getExtraIcon1(...)");
                            return new C965740b85(extraIcon1);
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getExtraIcon1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final C965740b85 LJIILJJIL() {
                        try {
                            IMXPlanUrlModel extraIcon6 = imXDisplayStyleConfig.getExtraIcon6();
                            Intrinsics.checkNotNullExpressionValue(extraIcon6, "getExtraIcon6(...)");
                            return new C965740b85(extraIcon6);
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getExtraIcon6", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final C965740b85 LJIILL() {
                        try {
                            IMXPlanUrlModel extraIcon5 = imXDisplayStyleConfig.getExtraIcon5();
                            Intrinsics.checkNotNullExpressionValue(extraIcon5, "getExtraIcon5(...)");
                            return new C965740b85(extraIcon5);
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getExtraIcon5", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final C965740b85 LJIILLIIL() {
                        try {
                            IMXPlanUrlModel extraIcon4 = imXDisplayStyleConfig.getExtraIcon4();
                            Intrinsics.checkNotNullExpressionValue(extraIcon4, "getExtraIcon4(...)");
                            return new C965740b85(extraIcon4);
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getExtraIcon4", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }

                    @Override // X.InterfaceC2401351Isk
                    public final C965740b85 LJIIZILJ() {
                        try {
                            IMXPlanUrlModel extraIcon3 = imXDisplayStyleConfig.getExtraIcon3();
                            Intrinsics.checkNotNullExpressionValue(extraIcon3, "getExtraIcon3(...)");
                            return new C965740b85(extraIcon3);
                        } catch (NullValueException e6) {
                            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$3", "getExtraIcon3", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            return null;
                        }
                    }
                };
            }
            c1866260yYX.LIZJ = new C2401341Isj(interfaceC2401351Isk);
        } catch (NullValueException e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.glo.con1.set1.abs3", "con1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
        }
        try {
            iESSettingsProxy.getImXUnreadCountStrategy().intValue();
        } catch (NullValueException e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.glo.con1.set1.abs3", "con1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
        }
        try {
            iESSettingsProxy.getImXUseEncryptedImage().intValue();
        } catch (NullValueException e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.glo.con1.set1.abs3", "con1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
        }
        try {
            iESSettingsProxy.getImCreateChatBubble().getShowFlag().intValue();
            iESSettingsProxy.getImCreateChatBubble().getTimeInterval().intValue();
        } catch (NullValueException e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.glo.con1.set1.abs3", "con1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e9);
        }
        try {
            iESSettingsProxy.getMaxMessageCountForRecommend().intValue();
        } catch (NullValueException e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.glo.con1.set1.abs3", "con1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e10);
        }
        try {
            c1866260yYX.LJ = iESSettingsProxy.getDisableImMessageFullFeedSlide().booleanValue();
        } catch (NullValueException e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.glo.con1.set1.abs3", "con1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e11);
        }
        try {
            c1866260yYX.LJFF = iESSettingsProxy.getEnabledImAsupporterMsgTypes().intValue();
        } catch (NullValueException e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.u.aw.glo.con1.set1.abs3", "con1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e12);
        }
        try {
            c1866260yYX.LJI = iESSettingsProxy.getEnabledImAsupporterFuncs().intValue();
        } catch (NullValueException e13) {
            CatcherTrace.reportThrowable(e13, "c.s.a.u.aw.glo.con1.set1.abs3", "con1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e13);
        }
        c1866260yYX.LIZLLL = iESSettingsProxy.getImImageDomains();
        return c1866260yYX;
    }
}
