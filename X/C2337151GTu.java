package X;

import android.content.Context;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.manager.TaskManager;
import com.bytedance.qss.core.SpearCollector;
import com.bytedance.qss.logger.LLog;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1GTu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2337151GTu {
    @JvmStatic
    public static final void LIZ(String stacktrace_message) {
        Object objInvoke;
        Intrinsics.checkNotNullParameter(stacktrace_message, "stacktrace_message");
        InterfaceC1236270iAQ interfaceC1236270iAQ = null;
        try {
            Function0<Object> function0 = C03IG.LIZ.get(InterfaceC1236270iAQ.class);
            if (function0 != null) {
                objInvoke = function0.invoke();
            } else {
                objInvoke = null;
            }
            if (!(objInvoke instanceof InterfaceC1236270iAQ)) {
                objInvoke = null;
            }
            interfaceC1236270iAQ = (InterfaceC1236270iAQ) objInvoke;
        } catch (Throwable unused) {
        }
        if (interfaceC1236270iAQ != null) {
            interfaceC1236270iAQ.reportInfo("enforceMainThreadIfNeeded", stacktrace_message);
        }
    }

    @JvmStatic
    public static final void LIZJ(Context context) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(context, "context");
        int i6 = C2220911BpO.LIZ;
        InterfaceC2337071GTm interfaceC2337071GTm = new InterfaceC2337071GTm() { // from class: X.1G2F
            /* JADX WARN: Type inference failed for: r0v0, types: [X.0eaD] */
            @Override // X.InterfaceC2337071GTm
            public final C1098500eaD LIZIZ() {
                return new Object() { // from class: X.0eaD

                    @SerializedName("process_cpu_time")
                    public double LIZ;

                    @SerializedName("total_cpu_time")
                    public double LIZIZ;

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CpuInfo(processCpuTime=");
                        sb.append(this.LIZ);
                        sb.append(", totalCpuTime=");
                        sb.append(this.LIZIZ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }
                };
            }

            @Override // X.InterfaceC2337071GTm
            public final String LIZJ() throws JSONException {
                String strLIZ = C468000IGt.LIZIZ(ApplicationHolder.getApplication()).LIZ("build_timestamp", "0");
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getString(...)");
                return strLIZ;
            }

            /* JADX WARN: Type inference failed for: r2v0, types: [X.14w5] */
            @Override // X.InterfaceC2337071GTm
            public final C20467014w5 LIZ() {
                C468530IIu c468530IIuLJIILLIIL = DeviceInfo.LJIILLIIL();
                ?? r2 = new Object() { // from class: X.14w5

                    @SerializedName("vm_peak")
                    public long LIZ = -1;

                    @SerializedName("vm_size")
                    public long LIZIZ = -1;

                    @SerializedName("max_fd_count")
                    public long LIZJ = -1;

                    @SerializedName("fd_count")
                    public long LIZLLL = -1;

                    @SerializedName("thread_count")
                    public int LJ = -1;

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MemoryInfo(vmPeak=");
                        sb.append(this.LIZ);
                        sb.append(", vmSize=");
                        sb.append(this.LIZIZ);
                        sb.append(", maxFdCount=");
                        sb.append(this.LIZJ);
                        sb.append(", fdCount=");
                        sb.append(this.LIZLLL);
                        sb.append(", threadCount=");
                        sb.append(this.LJ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    public final void LIZ(long j) {
                        this.LIZLLL = j;
                    }

                    public final void LIZIZ(long j) {
                        this.LIZJ = j;
                    }

                    public final void LIZJ(int i7) {
                        this.LJ = i7;
                    }

                    public final void LIZLLL(long j) {
                        this.LIZ = j;
                    }

                    public final void LJ(long j) {
                        this.LIZIZ = j;
                    }
                };
                r2.LIZLLL(c468530IIuLJIILLIIL.LIZ);
                r2.LJ(c468530IIuLJIILLIIL.LIZIZ);
                r2.LIZIZ(c468530IIuLJIILLIIL.LIZJ);
                r2.LIZ(c468530IIuLJIILLIIL.LIZLLL);
                r2.LIZJ(c468530IIuLJIILLIIL.LJ);
                return r2;
            }

            /* JADX WARN: Code restructure failed: missing block: B:47:0x0084, code lost:
            
                if (r1 != null) goto L48;
             */
            /* JADX WARN: Removed duplicated region for block: B:48:0x0086 A[PHI: r2
              0x0086: PHI (r2v3 java.lang.String) = (r2v0 java.lang.String), (r2v6 java.lang.String) binds: [B:47:0x0084, B:31:0x005d] A[DONT_GENERATE, DONT_INLINE], RETURN] */
            @Override // X.InterfaceC2337071GTm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String getPageName() {
                /*
                    r8 = this;
                    java.lang.String r0 = com.ss.android.ugc.aweme.oscar.OscarInitLauncher.LIZ
                    android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getValidTopActivity()
                    java.lang.String r7 = ""
                    if (r1 == 0) goto L5f
                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.main.IMainActivity
                    if (r0 == 0) goto Lc2
                    com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
                    r3 = 0
                    if (r0 == 0) goto Lbf
                    java.lang.String r6 = r0.currentShowTab()
                L19:
                    com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
                    if (r0 == 0) goto Lbc
                    java.lang.String r5 = r0.currentShowTab()
                L23:
                    boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
                    if (r0 == 0) goto Lb9
                    X.0M0g r0 = X.AbstractC21647719h2.w
                    androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
                    r0.getClass()
                    X.19h2 r4 = X.C565630M0g.LIZ(r1)
                L32:
                    if (r4 == 0) goto L70
                    java.lang.String r0 = "page_feed"
                    boolean r0 = r4.isCurrentPager(r0)
                    if (r0 == 0) goto L70
                    r2 = 1
                    if (r4 == 0) goto L6e
                    int r0 = r4.hl1()
                    if (r0 != 0) goto L6e
                    r1 = 1
                L46:
                    java.lang.String r0 = "homepage_home"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                    if (r1 == 0) goto L70
                    if (r0 == 0) goto L60
                    com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
                    if (r0 == 0) goto L5f
                    if (r6 != 0) goto L59
                    r6 = r7
                L59:
                    java.lang.String r2 = r0.getEnterFrom(r6, r2)
                L5d:
                    if (r2 != 0) goto L86
                L5f:
                    return r7
                L60:
                    com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
                    if (r0 == 0) goto L5f
                    if (r5 != 0) goto L69
                    r5 = r7
                L69:
                    java.lang.String r2 = r0.getEnterFrom(r5, r2)
                    goto L5d
                L6e:
                    r1 = 0
                    goto L46
                L70:
                    java.lang.String r2 = "page_profile"
                    if (r4 == 0) goto L89
                    boolean r0 = r4.isCurrentPager(r2)
                    if (r0 == 0) goto L89
                    if (r4 == 0) goto L87
                    com.ss.android.ugc.aweme.base.ui.CommonPageFragment r1 = r4.dl1(r2)
                L80:
                    boolean r0 = r1 instanceof androidx.fragment.app.Fragment
                    if (r0 == 0) goto L89
                    if (r1 == 0) goto L89
                L86:
                    return r2
                L87:
                    r1 = r3
                    goto L80
                L89:
                    java.lang.String r2 = "page_setting"
                    if (r4 == 0) goto La2
                    boolean r0 = r4.isCurrentPager(r2)
                    if (r0 == 0) goto La2
                    if (r4 == 0) goto La0
                    com.ss.android.ugc.aweme.base.ui.CommonPageFragment r1 = r4.dl1(r2)
                L99:
                    boolean r0 = r1 instanceof androidx.fragment.app.Fragment
                    if (r0 == 0) goto La2
                    if (r1 == 0) goto La2
                    return r2
                La0:
                    r1 = r3
                    goto L99
                La2:
                    java.lang.String r2 = "page_side_bar"
                    if (r4 == 0) goto L5f
                    boolean r0 = r4.isCurrentPager(r2)
                    if (r0 == 0) goto L5f
                    if (r4 == 0) goto Lb2
                    com.ss.android.ugc.aweme.base.ui.CommonPageFragment r3 = r4.dl1(r2)
                Lb2:
                    boolean r0 = r3 instanceof androidx.fragment.app.Fragment
                    if (r0 == 0) goto L5f
                    if (r3 == 0) goto L5f
                    return r2
                Lb9:
                    r4 = r3
                    goto L32
                Lbc:
                    r5 = r3
                    goto L23
                Lbf:
                    r6 = r3
                    goto L19
                Lc2:
                    java.lang.Class r0 = r1.getClass()
                    java.lang.String r7 = r0.getSimpleName()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1G2F.getPageName():java.lang.String");
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // X.InterfaceC2337071GTm
            public final void LIZLLL(C1G2G info) {
                Intrinsics.checkNotNullParameter(info, "info");
                String strLIZLLL = info.LIZLLL();
                if (strLIZLLL == null) {
                    return;
                }
                switch (strLIZLLL.hashCode()) {
                    case -2005156103:
                        if (strLIZLLL.equals("qss_toast")) {
                            String strValueOf = String.valueOf(info.LIZLLL());
                            C793650Uy0 c793650Uy0 = new C793650Uy0();
                            c793650Uy0.LJFF("subtype", info.LIZJ());
                            c793650Uy0.LJFF("toastText", info.LIZLLL);
                            c793650Uy0.LJFF("style", info.LJ);
                            c793650Uy0.LIZJ(info.LJIIJJI, "duration");
                            c793650Uy0.LIZJ(info.LIZ(), "commonInfo");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3(strValueOf, c793650Uy0.LIZ, "com.ss.android.ugc.aweme.qss.QssInitLauncher", "com.ss.android.ugc.aweme.qss.QssInitLauncher$initQss$1", "reportInfo", "(Lcom/bytedance/qss/base/IInfo;)V", "0");
                            break;
                        }
                        break;
                    case -1628422111:
                        if (strLIZLLL.equals("qss_exception")) {
                            String strValueOf2 = String.valueOf(info.LIZLLL());
                            C793650Uy0 c793650Uy02 = new C793650Uy0();
                            c793650Uy02.LJFF("subtype", info.LIZJ());
                            c793650Uy02.LJFF("className", info.LIZLLL);
                            c793650Uy02.LJFF("methodName", info.LJ);
                            c793650Uy02.LJFF("exceptionType", info.LJFF);
                            c793650Uy02.LJFF("errorStackTrace", info.LIZIZ());
                            c793650Uy02.LIZJ(info.LIZ(), "commonInfo");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3(strValueOf2, c793650Uy02.LIZ, "com.ss.android.ugc.aweme.qss.QssInitLauncher", "com.ss.android.ugc.aweme.qss.QssInitLauncher$initQss$1", "reportInfo", "(Lcom/bytedance/qss/base/IInfo;)V", "0");
                            break;
                        }
                        break;
                    case -964950251:
                        if (strLIZLLL.equals("qss_child_thread_do_view")) {
                            String strValueOf3 = String.valueOf(info.LIZLLL());
                            C793650Uy0 c793650Uy03 = new C793650Uy0();
                            c793650Uy03.LJFF("stacktrace_message", info.LIZLLL);
                            c793650Uy03.LJFF("moment", info.LJ);
                            c793650Uy03.LIZJ(info.LIZ(), "commonInfo");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3(strValueOf3, c793650Uy03.LIZ, "com.ss.android.ugc.aweme.qss.QssInitLauncher", "com.ss.android.ugc.aweme.qss.QssInitLauncher$initQss$1", "reportInfo", "(Lcom/bytedance/qss/base/IInfo;)V", "0");
                            break;
                        }
                        break;
                    case -324797539:
                        if (strLIZLLL.equals("FreezeDetector")) {
                            String strValueOf4 = String.valueOf(info.LIZLLL());
                            C793650Uy0 c793650Uy04 = new C793650Uy0();
                            c793650Uy04.LJFF("tag", info.LIZLLL);
                            c793650Uy04.LJFF("onStop_time", info.LJ);
                            c793650Uy04.LJFF("viewName", info.LJFF);
                            c793650Uy04.LIZJ(info.LIZ(), "commonInfo");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3(strValueOf4, c793650Uy04.LIZ, "com.ss.android.ugc.aweme.qss.QssInitLauncher", "com.ss.android.ugc.aweme.qss.QssInitLauncher$initQss$1", "reportInfo", "(Lcom/bytedance/qss/base/IInfo;)V", "0");
                            break;
                        }
                        break;
                    case -273336217:
                        if (strLIZLLL.equals("qss_network_code_monitor")) {
                            String strValueOf5 = String.valueOf(info.LIZLLL());
                            C793650Uy0 c793650Uy05 = new C793650Uy0();
                            c793650Uy05.LJFF("subtype", info.LIZJ());
                            c793650Uy05.LJFF(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, info.LIZLLL);
                            c793650Uy05.LIZJ(info.LJIIJJI, "code");
                            c793650Uy05.LJFF("method", info.LJ);
                            c793650Uy05.LJFF("originUrl", info.LJFF);
                            c793650Uy05.LJFF("requestHeaders", info.LJI);
                            c793650Uy05.LJFF("stackInfo", info.LJII);
                            c793650Uy05.LJFF("contentType", info.LJIIIZ);
                            c793650Uy05.LIZJ(info.LIZ(), "commonInfo");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3(strValueOf5, c793650Uy05.LIZ, "com.ss.android.ugc.aweme.qss.QssInitLauncher", "com.ss.android.ugc.aweme.qss.QssInitLauncher$initQss$1", "reportInfo", "(Lcom/bytedance/qss/base/IInfo;)V", "0");
                            break;
                        }
                        break;
                    case -209631226:
                        if (strLIZLLL.equals("black_detector")) {
                            String strValueOf6 = String.valueOf(info.LIZLLL());
                            C793650Uy0 c793650Uy06 = new C793650Uy0();
                            c793650Uy06.LJFF("trigger", info.LJFF);
                            c793650Uy06.LJFF("find_reason", info.LIZLLL);
                            c793650Uy06.LJFF("reason_details", info.LJ);
                            c793650Uy06.LJFF("blackInfoData", info.LJI);
                            c793650Uy06.LIZJ(info.LIZ(), "commonInfo");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3(strValueOf6, c793650Uy06.LIZ, "com.ss.android.ugc.aweme.qss.QssInitLauncher", "com.ss.android.ugc.aweme.qss.QssInitLauncher$initQss$1", "reportInfo", "(Lcom/bytedance/qss/base/IInfo;)V", "0");
                            break;
                        }
                        break;
                    case 1454223740:
                        if (strLIZLLL.equals("qss_network_res_monitor")) {
                            String strValueOf7 = String.valueOf(info.LIZLLL());
                            C793650Uy0 c793650Uy07 = new C793650Uy0();
                            c793650Uy07.LJFF("subtype", info.LIZJ());
                            c793650Uy07.LJFF("stage", info.LIZLLL);
                            c793650Uy07.LJFF(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, info.LJ);
                            c793650Uy07.LJFF("contentType", info.LJFF);
                            c793650Uy07.LIZJ(info.LJIIJJI, "times");
                            c793650Uy07.LIZJ(info.LJIIL, "totalBodySize");
                            c793650Uy07.LJFF("stackInfo", info.LJI);
                            c793650Uy07.LJFF("headers", info.LJII);
                            c793650Uy07.LJFF("originUrl", info.LJIIIIZZ);
                            c793650Uy07.LJFF("everyRequestTimes", info.LJIIIZ);
                            c793650Uy07.LIZJ(info.LIZ(), "commonInfo");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3(strValueOf7, c793650Uy07.LIZ, "com.ss.android.ugc.aweme.qss.QssInitLauncher", "com.ss.android.ugc.aweme.qss.QssInitLauncher$initQss$1", "reportInfo", "(Lcom/bytedance/qss/base/IInfo;)V", "0");
                            break;
                        }
                        break;
                }
            }
        };
        int i7 = 0;
        C1GU1.LIZ = false;
        LLog.LJ.getClass();
        LLog.LIZIZ = true;
        C0WT1.LIZIZ = context;
        C0WT1.LIZ = true;
        Lazy lazy = SpearCollector.LIZ;
        C2336971GTc c2336971GTc = (C2336971GTc) SettingsManager.getInstance().getValueSafely("freeze_screen_detector", C2336971GTc.class, C2336961GTb.LIZ);
        if ((c2336971GTc != null && c2336971GTc.LIZ) || C1GU1.LIZ) {
            Object value = SpearCollector.LJI.getValue();
            if (c2336971GTc != null) {
                i5 = c2336971GTc.LIZIZ;
            } else {
                i5 = 0;
            }
            SpearCollector.LIZIZ(i5, value);
        }
        C1291860jc5 c1291860jc5 = (C1291860jc5) SettingsManager.getInstance().getValueSafely("net_code_settings_config", C1291860jc5.class, C1291850jc4.LIZ);
        if ((c1291860jc5 != null && c1291860jc5.LIZ) || C1GU1.LIZ) {
            Object value2 = SpearCollector.LIZLLL.getValue();
            if (c1291860jc5 != null) {
                i4 = c1291860jc5.LIZIZ;
            } else {
                i4 = 0;
            }
            SpearCollector.LIZIZ(i4, value2);
        }
        C1280160jJD c1280160jJD = (C1280160jJD) SettingsManager.getInstance().getValueSafely("net_res_settings_config", C1280160jJD.class, C1280170jJE.LIZ);
        if ((c1280160jJD != null && c1280160jJD.LIZ) || C1GU1.LIZ) {
            Object value3 = SpearCollector.LJ.getValue();
            if (c1280160jJD != null) {
                i3 = c1280160jJD.LIZIZ;
            } else {
                i3 = 0;
            }
            SpearCollector.LIZIZ(i3, value3);
        }
        C2337191GTy c2337191GTy = (C2337191GTy) SettingsManager.getInstance().getValueSafely("toast_settings_config", C2337191GTy.class, C2337201GTz.LIZ);
        if ((c2337191GTy != null && c2337191GTy.LIZ) || C1GU1.LIZ) {
            Object value4 = SpearCollector.LJFF.getValue();
            if (c2337191GTy != null) {
                i2 = c2337191GTy.LIZIZ;
            } else {
                i2 = 0;
            }
            SpearCollector.LIZIZ(i2, value4);
        }
        C2337171GTw c2337171GTw = (C2337171GTw) SettingsManager.getInstance().getValueSafely("exception_settings_config", C2337171GTw.class, C2337181GTx.LIZ);
        if ((c2337171GTw != null && c2337171GTw.LIZ) || C1GU1.LIZ) {
            Object value5 = SpearCollector.LIZJ.getValue();
            if (c2337171GTw != null) {
                i = c2337171GTw.LIZIZ;
            } else {
                i = 0;
            }
            SpearCollector.LIZIZ(i, value5);
        }
        C2336981GTd c2336981GTd = (C2336981GTd) SettingsManager.getInstance().getValueSafely("black_detector_settings_config", C2336981GTd.class, C2336991GTe.LIZ);
        if ((c2336981GTd != null && c2336981GTd.LIZ) || C1GU1.LIZ) {
            Object value6 = SpearCollector.LJII.getValue();
            if (c2336981GTd != null) {
                i7 = c2336981GTd.LIZIZ;
            }
            SpearCollector.LIZIZ(i7, value6);
        }
        SpearCollector.LIZIZ(100, SpearCollector.LJIIIIZZ.getValue());
        TaskManager.LJ.getClass();
        TaskManager.LIZJ();
        C2337121GTr.LIZ = interfaceC2337071GTm;
    }

    @JvmStatic
    public static final void LIZIZ(int i, String system, CharSequence toastText) {
        Object objInvoke;
        Intrinsics.checkNotNullParameter(toastText, "toastText");
        Intrinsics.checkNotNullParameter(system, "system");
        C1GU0 c1gu0 = null;
        try {
            Function0<Object> function0 = C03IG.LIZ.get(C1GU0.class);
            if (function0 != null) {
                objInvoke = function0.invoke();
            } else {
                objInvoke = null;
            }
            if (!(objInvoke instanceof C1GU0)) {
                objInvoke = null;
            }
            c1gu0 = (C1GU0) objInvoke;
        } catch (Throwable unused) {
        }
        if (c1gu0 != null) {
            c1gu0.reportInfo(toastText.toString(), i, system);
        }
    }
}
