package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* renamed from: X.0eoy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107650eoy {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String reason) {
        Object objValueOf;
        C1107600eot c1107600eot;
        Intrinsics.checkNotNullParameter(reason, "reason");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("BusinessTechEventHelper", O.C("mobBusinessStateChange type=2000000000 state=", reason));
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("coin_business_type", String.valueOf(2000000000));
        c793650Uy0.LJFF("coin_business_state", reason);
        ICoinGlobalManager iCoinGlobalManagerLIZ = CoinGlobalManager.LIZ();
        if (iCoinGlobalManagerLIZ != null) {
            objValueOf = Boolean.valueOf(iCoinGlobalManagerLIZ.isCoinVisible());
        } else {
            objValueOf = "";
        }
        c793650Uy0.LIZJ(objValueOf, "coin_business_is_visible");
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
        if (obj == null) {
            campaignLogger.e("CampaignServiceManager", O.C("inject not found: ", Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName()));
        }
        Object value = null;
        if (!(obj instanceof C0UKK)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null && (c1107600eot = (C1107600eot) interfaceC1103330ei0.getValue()) != null) {
            Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class));
            if (obj2 == null) {
                campaignLogger.e("CampaignServiceManager", O.C("inject not found: ", Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class).getQualifiedName()));
            }
            if (!(obj2 instanceof InterfaceC786540UmX)) {
                obj2 = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj2;
            if (interfaceC1103330ei02 != null) {
                value = interfaceC1103330ei02.getValue();
            }
            Intrinsics.checkNotNull(c793650Uy0);
            if (value != null) {
                try {
                    String jSONString = FormatExtensionKtKt.toJSONString(value);
                    if (jSONString.length() > 0) {
                        JSONObject jSONObject = new JSONObject(jSONString);
                        Iterator<String> itKeys = jSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            try {
                                c793650Uy0.LIZJ(jSONObject.get(next), next);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ali1.co.ev.bus8", "aalkvatp", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.cam.coi.ali1.co.ev.bus8", "agolfeatp", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            c793650Uy0.LIZLLL("pendant_id", c1107600eot.LJI());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_coin_business_state_change", c793650Uy0.LIZ, "com.ss.android.ugc.campaign.coin.alienation.core.event.BusinessTechEventHelper", "com.ss.android.ugc.campaign.coin.alienation.core.event.BusinessTechEventHelper", "mobBusinessStateChangeInner", "(ILjava/lang/String;)V", "0");
    }
}
