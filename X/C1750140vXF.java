package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.im.core.api.account.AccountChangeType;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.b2c.config.ServiceContainerCRoleIdWhiteList;
import com.ss.android.ugc.aweme.im.b2c.config.ServiceContainerModeManager$tryFetchConfig$1;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* renamed from: X.0vXF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750140vXF {
    public static final C1750140vXF LIZ = new C1750140vXF();

    static {
        C20437814rN.LIZ().LIZ(new InterfaceC20452714tm() { // from class: X.0vXX
            @Override // X.InterfaceC20452714tm
            public final void onAccountChange(AccountChangeType type, C20440214rl c20440214rl) {
                Intrinsics.checkNotNullParameter(type, "type");
                if (type == AccountChangeType.SWITCH || type == AccountChangeType.LOGIN) {
                    C1750140vXF.LJI(0, "onAccountChange", false);
                }
            }
        });
    }

    public static boolean LIZIZ() {
        IMKevaConfig.Companion.getClass();
        if (C1750190vXK.LIZ().getUidKeva().getInt("service_guide_show_time_new", 0) < 1) {
            return false;
        }
        return true;
    }

    public static boolean LJ() {
        IMKevaConfig.Companion.getClass();
        return Intrinsics.areEqual(C1750190vXK.LIZ().getServiceContainerMsgStyleConfig(), ProfileManager.VERSION);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Boolean] */
    public static boolean LJFF() {
        boolean z;
        boolean z2;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            ServiceContainerCRoleIdWhiteList serviceContainerCRoleIdWhiteList = ServiceContainerCRoleIdWhiteList.LIZ;
            List<Long> roleIds = C0FQE.LIZIZ().getRoleIds();
            serviceContainerCRoleIdWhiteList.getClass();
            boolean z3 = false;
            if (!ServiceContainerCRoleIdWhiteList.LIZ(roleIds) && !C1723190upm.LIZ()) {
                z = false;
            } else {
                z = true;
            }
            IMKevaConfig.Companion.getClass();
            String serviceContainerBPopWindowConfig = C1750190vXK.LIZ().getServiceContainerBPopWindowConfig();
            if (serviceContainerBPopWindowConfig != null && serviceContainerBPopWindowConfig.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && z2) {
                z3 = true;
            }
            callResult.value = Boolean.valueOf(z3);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public static boolean LIZJ(List list) {
        int i = C1750210vXM.LIZ;
        if (!C1748700vUv.LJIJJLI(list) || ABManager.getInstance().getIntValue(true, "service_container_client", 31744, 0) != 3) {
            ServiceContainerCRoleIdWhiteList.LIZ.getClass();
            if (!ServiceContainerCRoleIdWhiteList.LIZ(list)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(java.util.List r6) {
        /*
            com.ss.android.ugc.aweme.im.b2c.config.ServiceContainerRoleIdWhiteList r0 = com.ss.android.ugc.aweme.im.b2c.config.ServiceContainerRoleIdWhiteList.LIZ
            r0.getClass()
            r5 = 1
            if (r6 == 0) goto L2f
            java.util.Iterator r4 = r6.iterator()
        Lc:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r4.next()
            java.lang.Number r0 = (java.lang.Number) r0
            long r2 = r0.longValue()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.b2c.config.ServiceContainerRoleIdWhiteList.LIZJ
            java.lang.Object r1 = r0.getValue()
            java.util.HashSet r1 = (java.util.HashSet) r1
            java.lang.String r0 = java.lang.String.valueOf(r2)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto Lc
        L2e:
            return r5
        L2f:
            com.ss.android.ugc.aweme.im.b2c.config.ServiceContainerCRoleIdWhiteList r0 = com.ss.android.ugc.aweme.im.b2c.config.ServiceContainerCRoleIdWhiteList.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.b2c.config.ServiceContainerCRoleIdWhiteList.LIZ(r6)
            if (r0 != 0) goto L2e
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1750140vXF.LIZLLL(java.util.List):boolean");
    }

    public static JSONObject LIZ(IMUser iMUser) {
        JSONObject jSONObject = new JSONObject();
        int intValue = 0;
        if (iMUser != null && C1748700vUv.LJIJJLI(iMUser.getRoleIds())) {
            List<Long> roleIds = iMUser.getRoleIds();
            int i = C1750210vXM.LIZ;
            if (C1748700vUv.LJIJJLI(roleIds)) {
                intValue = ABManager.getInstance().getIntValue(true, "service_container_client", 31744, 0);
            }
            jSONObject.put("service_container_client", intValue);
        } else if (C1748700vUv.LJIJJLI(C0FQE.LIZIZ().getRoleIds())) {
            int i2 = C1723190upm.LIZ;
            if (C1748700vUv.LJIJJLI(C0FQE.LIZIZ().getRoleIds())) {
                intValue = ABManager.getInstance().getIntValue(true, "service_container_business", 31744, 0);
            }
            jSONObject.put("service_container_business", intValue);
            return jSONObject;
        }
        return jSONObject;
    }

    public static void LJI(int i, String str, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        String serviceContainerBPopWindowConfig;
        InterfaceC2246511Cpa experimentService;
        if (!PlatformAbility.LIZIZ.getAccount().isLogin()) {
            IMLog2.LJIIJ(IMModuleTag.SERVICE_CONTAINER, "tryFetchConfig user not login", null);
            return;
        }
        if (i > 2) {
            IMLog2.LJIIJ(IMModuleTag.SERVICE_CONTAINER, "deep>2 cancel", null);
            return;
        }
        IIMInternalService iIMInternalService = IMInternalProxy.get();
        if (iIMInternalService != null && (experimentService = iIMInternalService.getExperimentService()) != null && experimentService.LJJJI()) {
            z2 = true;
        } else {
            z2 = false;
        }
        IMKevaConfig.Companion.getClass();
        long lastFetchServiceContainerConfigTs = C1750190vXK.LIZ().getLastFetchServiceContainerConfigTs();
        long configGlobalInterval = C1750190vXK.LIZ().getConfigGlobalInterval();
        if (System.currentTimeMillis() - lastFetchServiceContainerConfigTs > configGlobalInterval) {
            z3 = true;
        } else {
            z3 = false;
        }
        String serviceContainerMsgStyleConfig = C1750190vXK.LIZ().getServiceContainerMsgStyleConfig();
        String serviceContainerTopLeftPlusMenuConfig = C1750190vXK.LIZ().getServiceContainerTopLeftPlusMenuConfig();
        if (z3 || ((serviceContainerMsgStyleConfig != null && serviceContainerMsgStyleConfig.length() == 0) || (z2 ? serviceContainerTopLeftPlusMenuConfig == null || serviceContainerTopLeftPlusMenuConfig.length() == 0 : (serviceContainerBPopWindowConfig = C1750190vXK.LIZ().getServiceContainerBPopWindowConfig()) == null || serviceContainerBPopWindowConfig.length() == 0))) {
            z4 = true;
        } else {
            z4 = false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.SERVICE_CONTAINER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryFetchConfig from=");
        sb.append(str);
        sb.append(" pullFromServer=");
        sb.append(z4);
        sb.append(" interval=");
        sb.append(configGlobalInterval);
        sb.append(" roleIds=");
        sb.append(C0FQE.LIZIZ().getRoleIds());
        sb.append(" serviceContainerMsgStyleConfig=");
        sb.append(serviceContainerMsgStyleConfig);
        sb.append(" serviceContainerBPopWindowConfig=");
        sb.append(C1750190vXK.LIZ().getServiceContainerBPopWindowConfig());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (z4) {
            List<Long> roleIds = C0FQE.LIZIZ().getRoleIds();
            if (roleIds != null && !roleIds.isEmpty() && !LIZLLL(roleIds) && !z2) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ServiceContainerModeManager$tryFetchConfig$1(z, z2, i, null), 2, null);
        }
    }
}
