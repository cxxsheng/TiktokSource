package X;

import android.content.Context;
import android.os.Build;
import android.view.View;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.utils.LoadResourceAbility;
import com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppInstallType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.task.core.model.ChannelType;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0etm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110630etm implements InterfaceC1110450etU {
    @Override // X.InterfaceC1110450etU
    public final void LIZIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
    }

    @Override // X.InterfaceC1110450etU
    public final boolean LIZLLL(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
        return false;
    }

    @Override // X.InterfaceC1110450etU
    public final void LJ(DesktopRequestData desktopRequestData) throws JSONException {
        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
        JSONObject jSONObject = desktopRequestData.LJI;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C1110640etn c1110640etnLIZLLL = TaskServiceImpl.LJJII().LIZLLL(desktopRequestData.getEnterFrom(), desktopRequestData.LIZ);
        if (c1110640etnLIZLLL != null) {
            List<C1104020ej7> listLIZLLL = c1110640etnLIZLLL.LIZLLL();
            if (listLIZLLL != null) {
                for (C1104020ej7 c1104020ej7 : listLIZLLL) {
                    if (Intrinsics.areEqual(c1104020ej7.LIZIZ(), desktopRequestData.LIZ) && Intrinsics.areEqual(c1104020ej7.LIZ(), desktopRequestData.getEnterFrom())) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c1104020ej7.LIZIZ());
                        sb.append('_');
                        sb.append(c1104020ej7.LIZ());
                        String strRelease = StringBuilderCache.release(sb);
                        HashMap<String, String> map = C0CUA.LIZ;
                        if (map.containsKey(strRelease) && !StringsKt__StringsJVMKt.equals$default(map.get(strRelease), c1110640etnLIZLLL.LIZIZ(), false, 2, null)) {
                            DesktopAppManager.INSTANCE.getClass();
                            LoadResourceAbility.LIZIZ(desktopRequestData, null);
                        }
                        if (Intrinsics.areEqual(desktopRequestData.getEnterFrom(), "ecom_live_room")) {
                            jSONObject.put("channel", ChannelType.UG_INCENTIVE.getValue());
                        } else {
                            jSONObject.put("channel", c1110640etnLIZLLL.LIZIZ());
                        }
                        jSONObject.put(MiPushMessage.KEY_TITLE, c1110640etnLIZLLL.LJIILIIL());
                        jSONObject.put(MiPushMessage.KEY_DESC, c1110640etnLIZLLL.LIZJ());
                        jSONObject.put("guide_pic", c1110640etnLIZLLL.LJFF());
                        jSONObject.put("right_button_text", c1110640etnLIZLLL.LJIIJJI());
                        jSONObject.put("right_button_icon", c1110640etnLIZLLL.LJIIJ());
                        jSONObject.put("right_button_badges", c1110640etnLIZLLL.LJIIIZ());
                        jSONObject.put("long_pic_button_text", c1110640etnLIZLLL.LJII());
                        jSONObject.put("reward_type", c1110640etnLIZLLL.LJIIIIZZ());
                        jSONObject.put("center_reward_number", c1110640etnLIZLLL.LIZ());
                        jSONObject.put("install_data", c1110640etnLIZLLL.LJI());
                        String strLIZIZ = c1110640etnLIZLLL.LIZIZ();
                        if (strLIZIZ != null) {
                            map.put(strRelease, strLIZIZ);
                        }
                    }
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preCheckServerRequest, widget is ");
            sb2.append(c1110640etnLIZLLL);
            sb2.append(", requestData is ");
            sb2.append(desktopRequestData);
            ALog.i("IncentiveGuideManager", StringBuilderCache.release(sb2));
        }
        desktopRequestData.LJI = jSONObject;
    }

    @Override // X.InterfaceC1110450etU
    public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
        C1111020euP c1111020euP;
        C1111010euO c1111010euO;
        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
        if (desktopRequestData != null) {
            try {
                c1111020euP = (C1111020euP) SettingsManager.getInstance().getValueSafely("ug_enter_from_check_install_pass_setting", C1111020euP.class, C1110670etq.LIZ);
                if (c1111020euP == null) {
                    c1111020euP = new C1111020euP();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.fre3.des16", "ispasins2ch", "java/lang/Exception", ProfileManager.VERSION);
                c1111020euP = new C1111020euP();
            }
            Iterator<C811970VmS> it = c1111020euP.LIZ().iterator();
            while (it.hasNext()) {
                C811970VmS next = it.next();
                if (Intrinsics.areEqual(next.LIZIZ(), desktopRequestData.LIZ) && Intrinsics.areEqual(next.LIZ(), desktopRequestData.getEnterFrom())) {
                    return false;
                }
            }
        }
        if (Intrinsics.areEqual(desktopInstallConfig.LIZLLL(), DesktopAppInstallType.WIDGET.getType())) {
            AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(desktopInstallConfig.LIZIZ());
            if (appWidgetKeyLIZIZ == null) {
                return false;
            }
            if (desktopRequestData != null) {
                try {
                    c1111010euO = (C1111010euO) SettingsManager.getInstance().getValueSafely("ug_enter_from_check_setting", C1111010euO.class, C1110680etr.LIZ);
                    if (c1111010euO == null) {
                        c1111010euO = new C1111010euO();
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.ug.leg.des.fre3.des20", "gchset", "java/lang/Exception", ProfileManager.VERSION);
                    c1111010euO = new C1111010euO();
                }
                Iterator<C811970VmS> it2 = c1111010euO.LIZ().iterator();
                while (it2.hasNext()) {
                    C811970VmS next2 = it2.next();
                    if (Intrinsics.areEqual(next2.LIZIZ(), desktopRequestData.LIZ) && Intrinsics.areEqual(next2.LIZ(), desktopRequestData.getEnterFrom())) {
                        AppWidgetUtils.LIZ.getClass();
                        AppWidgetUtils.LIZIZ().getClass();
                        return InstallStatusUtil.LJIIIIZZ(appWidgetKeyLIZIZ);
                    }
                }
            }
            AppWidgetUtils.LIZ.getClass();
            AppWidgetUtils.LIZIZ().getClass();
            return InstallStatusUtil.LJIIIZ(appWidgetKeyLIZIZ, null);
        }
        String str = "";
        if (Intrinsics.areEqual(desktopInstallConfig.LIZLLL(), DesktopAppInstallType.MICRO.getType())) {
            if (!(desktopInstallConfig instanceof C1110580eth)) {
                return false;
            }
            C441750HDu c441750HDu = C442040HEx.LIZ;
            String strLJIIIIZZ = ((C1110580eth) desktopInstallConfig).LJIIIIZZ();
            if (strLJIIIIZZ != null) {
                str = strLJIIIIZZ;
            }
            c441750HDu.getClass();
            return C441750HDu.LIZ(str);
        }
        if (Build.VERSION.SDK_INT < 26 || !Intrinsics.areEqual(desktopInstallConfig.LIZLLL(), DesktopAppInstallType.SHORTCUT.getType())) {
            return false;
        }
        C441330HCe c441330HCe = C442040HEx.LIZIZ;
        String strLIZIZ = desktopInstallConfig.LIZIZ();
        if (strLIZIZ != null) {
            str = strLIZIZ;
        }
        c441330HCe.getClass();
        return C441330HCe.LIZ(str);
    }

    @Override // X.InterfaceC1110450etU
    public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
        C1110660etp.LIZJ(context, c1110350etK);
        return null;
    }

    @Override // X.InterfaceC1110450etU
    public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
        Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
        boolean zLJFF = LJFF(sceneInfo.LIZLLL, desktopInstallConfig);
        boolean z3 = false;
        if (Intrinsics.areEqual(desktopInstallConfig.LIZLLL(), DesktopAppInstallType.SHORTCUT.getType()) && Build.VERSION.SDK_INT < 26) {
            z = false;
        } else {
            z = true;
        }
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z4 = !TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn();
        if (!zLJFF && z2 && z4 && z) {
            z3 = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canExecute() returned: canExecute = ");
        sb.append(z3);
        sb.append(",hasInstall = ");
        sb.append(zLJFF);
        sb.append(",checkPrivacyPolicy = ");
        sb.append(z2);
        sb.append(",checkTeenMode = ");
        sb.append(z4);
        sb.append(",sceneName = ");
        sb.append(sceneInfo.LIZLLL.LIZ);
        sb.append(",enterFrom = ");
        sb.append(sceneInfo.LIZLLL.getEnterFrom());
        sb.append(",TabChangeListener.tabIdInfo = ");
        sb.append(C03OR.c);
        sb.append("deviceCanShowShortcut = ");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        if (z3) {
            ALog.i("DesktopAppInitHelper", strRelease);
            return z3;
        }
        ALog.e("DesktopAppInitHelper", strRelease);
        return z3;
    }
}
