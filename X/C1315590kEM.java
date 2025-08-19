package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.Futures;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.core.UsageStatistic;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.api.ParentalPlatformApi;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenFrontierManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeSpHelper;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.teen.host.service.TeenServiceImpl;
import java.util.HashMap;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0kEM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1315590kEM extends AbstractC1313640kBD {
    public TextView g;
    public TextView h;
    public String j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f3160m;
    public final RenamedArrayMap n = new RenamedArrayMap();

    @Override // X.AbstractC1313640kBD, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/timelock/ui/fragment/TimeUnlockFragment";
    }

    @Override // X.AbstractC1313640kBD, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TimeUnlockFragment";
    }

    @Override // X.AbstractC1313640kBD, X.InterfaceC1313670kBG
    public final void onSuccess() {
        super.onSuccess();
        xV(true);
    }

    @Override // X.AbstractC1313640kBD, X.InterfaceC1313670kBG
    public final void onFailed() {
        super.onFailed();
        xV(false);
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() && TextUtils.equals(this.j, "logout")) {
            TeenFrontierManager.a.LIZ("password error", false);
        }
    }

    @Override // X.AbstractC1313640kBD
    public final void CV() {
        if (getActivity() != null) {
            getActivity().finish();
        }
        wV(this.c);
        C1315320kDv<Boolean> c1315320kDvLIZJ = C1315250kDo.LIZJ();
        if (c1315320kDvLIZJ != null) {
            c1315320kDvLIZJ.LIZJ(Boolean.TRUE);
            return;
        }
        if (TextUtils.equals(this.j, "logout") || TextUtils.equals(this.j, "add_account") || TextUtils.equals(this.j, "switch_account")) {
            return;
        }
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f118b96).show();
        SharePrefCache.inst().getTodayVideoPlayTime().LIZLLL(0L, false);
        C1315080kDX.LIZIZ.LIZIZ(2, 0L);
    }

    public final void EV() {
        String str;
        if (!this.n.isEmpty()) {
            return;
        }
        if (C1315250kDo.LIZJ() == null) {
            this.k = 0;
            this.n.put("target", "time_up");
        } else if (!AccountProxyService.userService().isLogin()) {
            this.k = 1;
            this.n.put("target", "log_in");
        } else {
            this.k = 2;
            this.n.put("target", "log_out");
        }
        if (TimeLockRuler.isTeenModeON()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        this.n.put("is_teen_mode", str);
    }

    @Override // X.AbstractC1313640kBD, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        boolean zLJIIJ;
        super.onDestroy();
        if (!this.l) {
            C817460VvJ.LJ(this.k, 2);
        }
        if (TextUtils.equals(this.j, "main_time_ticker")) {
            if (TeenageEERefactorExp.LIZIZ()) {
                TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
                zLJIIJ = TeenageModeManagerNew.LJIIIZ();
            } else {
                TeenageModeManager.LIZ.getClass();
                zLJIIJ = TeenageModeManager.LJIIJ();
            }
            if (this.l || !zLJIIJ) {
                AntiAddictionNoticeComponent.a.getClass();
                DisplayReminderManager displayReminderManager = AntiAddictionNoticeComponent.i;
                displayReminderManager.getClass();
                Platform.LIZ.getClass();
                displayReminderManager.LJFF(new RemindEvent(System.currentTimeMillis(), "", "", "", 12, 0, 0L, 0L, "", -1, null, MapsKt__MapsKt.emptyMap()));
                C1317600kHb.LJJJJJ.storeInt(displayReminderManager.LIZLLL.LIZLLL, 0);
                UsageStatistic usageStatistic = AntiAddictionNoticeComponent.h;
                if (usageStatistic.LIZLLL != null) {
                    if (!usageStatistic.LIZJ.isRunning()) {
                        usageStatistic.LIZJ.start();
                    }
                    usageStatistic.LJI();
                }
            }
        }
    }

    @Override // X.AbstractC1314610kCm
    public final void xV(boolean z) {
        String str;
        String str2;
        EV();
        RenamedArrayMap renamedArrayMap = this.n;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        renamedArrayMap.put("is_success", str);
        if (TeenServiceImpl.LIZLLL().LIZIZ() == 1) {
            str2 = "android_fallback";
        } else {
            str2 = "";
        }
        if (!this.n.containsKey("teen_special_version")) {
            this.n.put("teen_special_version", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_input_password", this.n, "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeUnlockFragment", "com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeUnlockFragment", "mobSubmitPassword", "(Z)V", "0");
        this.l = z;
        C817460VvJ.LJ(this.k, !z ? 1 : 0);
    }

    @Override // X.AbstractC1314610kCm
    public final void AV(String str) {
        boolean zLJII;
        boolean zLJIIIZ;
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() && TextUtils.equals(this.j, "logout")) {
            TeenFrontierManager.a.LIZ("submit password", true);
        }
        uV();
        if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
            zLJII = TeenageModeManagerNew.LJII();
        } else {
            TeenageModeManager.LIZ.getClass();
            zLJII = TeenageModeManager.LJII();
        }
        if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew2 = TeenageModeManagerNew.LIZ;
            zLJIIIZ = TeenageModeManagerNew.LJIIIIZZ();
        } else {
            TeenageModeManager.LIZ.getClass();
            zLJIIIZ = TeenageModeManager.LJIIIZ();
        }
        C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
        if (C819790Vz4.LIZIZ() == IParentalPlatformService.Role.CHILD) {
            HashMap map = new HashMap();
            map.put(Scene.SCENE_SERVICE, this.f3160m);
            Futures.LIZ(ParentalPlatformApi.LJ(str), new C1315310kDu(this, map));
            return;
        }
        if (zLJII) {
            if (TextUtils.equals(this.j, "logout") && C01QW.LIZIZ() && zLJIIIZ) {
                BV(1, str, this.f3160m);
                return;
            } else {
                BV(null, str, this.f3160m);
                return;
            }
        }
        if (TeenModeSpHelper.LIZ().getBoolean("did_has_passport", false)) {
            BV(null, str, this.f3160m);
            return;
        }
        Context context = getContext();
        if (context == null) {
            return;
        }
        DmtToast.makeNeutralToast(context, R.string.__res_0x7f1135e0).show();
        this.c.setText((CharSequence) null);
        xV(false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:0|2|(24:4|(1:6)(1:107)|7|(1:9)|10|(1:12)(1:106)|13|(6:15|(2:17|(1:19)(2:74|(1:76)(2:77|(1:79)(1:80))))(2:81|(1:86)(1:85))|20|(1:22)(1:73)|23|(1:27))(6:87|(1:89)(1:105)|90|(1:92)(1:104)|93|(2:97|(2:101|(1:103))))|28|(2:68|(1:72))(4:32|(1:34)|35|(1:(1:67))(2:39|(1:(1:42))(2:59|(4:61|(2:64|62)|129|65))))|43|(4:45|(1:47)|48|(3:50|(1:52)|53))|54|(1:56)(1:58)|57|127|110|111|(1:115)(1:114)|116|(1:118)(2:120|(1:122))|119|125|126)(1:108)|109|10|(0)(0)|13|(0)(0)|28|(3:30|68|(2:70|72))(0)|43|(0)|54|(0)(0)|57|127|110|111|(0)(0)|116|(0)(0)|119|125|126) */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x03b3, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x03b4, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, "c.s.a.u.aw.com6.pro1.tim6.ui.fra.tim21", "mopags", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.ss.android.agilelogger.ALog.w("TimeUnlockFragment", "fail to assemble parameters", r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03ac A[Catch: JSONException -> 0x03b3, TryCatch #0 {JSONException -> 0x03b3, blocks: (B:110:0x033c, B:116:0x038f, B:119:0x03a0, B:120:0x03ac), top: B:127:0x033c }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0299  */
    @Override // X.AbstractC1313640kBD, X.AbstractC1314610kCm, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r23, android.os.Bundle r24) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 972
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1315590kEM.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d0a5e, viewGroup, false);
    }
}
