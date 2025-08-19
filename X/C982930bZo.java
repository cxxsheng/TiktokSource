package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.NearbyTabPinTopConfig;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.TopGuideType;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.strategy.NearbyPinComponentStrategyViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.basic.utils.FreqConsumptionRecord;
import com.ss.android.ugc.aweme.basic.utils.NearbyFrequencyBean;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* renamed from: X.0bZo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982930bZo implements InterfaceC981800bXz {
    public final NearbyPageType LIZ;
    public final LifecycleOwner LIZIZ;
    public final NearbyContainerViewModel LIZJ;
    public final C982000bYJ LIZLLL;
    public final CommonResourceAbility LJ;
    public InterfaceC983050ba0 LJFF;
    public boolean LJI;

    @Override // X.InterfaceC981800bXz
    public final void LIZ(InterfaceC983030bZy config) {
        boolean z;
        String freqKey;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(config, "config");
        Keva keva = C982950bZq.LIZ;
        String freqKey2 = config.getScene();
        Intrinsics.checkNotNullParameter(freqKey2, "freqKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canBeConsumed:");
        sb.append(freqKey2);
        CrashlyticsWrapper.log("NearbyTabPinTopFrequency", StringBuilderCache.release(sb));
        NearbyFrequencyBean nearbyFrequencyBeanLIZJ = C982950bZq.LIZJ(freqKey2);
        if (nearbyFrequencyBeanLIZJ != null) {
            List listLIZIZ = C982950bZq.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("canBeConsumed:");
            sb2.append(freqKey2);
            sb2.append(" after got record：");
            sb2.append(listLIZIZ);
            CrashlyticsWrapper.log("NearbyTabPinTopFrequency", StringBuilderCache.release(sb2));
            if (listLIZIZ != null) {
                if (listLIZIZ.isEmpty()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("canBeConsumed:");
                    sb3.append(freqKey2);
                    sb3.append(" record is empty");
                    CrashlyticsWrapper.log("NearbyTabPinTopFrequency", StringBuilderCache.release(sb3));
                    z = true;
                } else if (nearbyFrequencyBeanLIZJ.getFreqKey() == null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("canBeConsumed:");
                    sb4.append(freqKey2);
                    sb4.append(" key is NULL");
                    CrashlyticsWrapper.log("NearbyTabPinTopFrequency", StringBuilderCache.release(sb4));
                    z = false;
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jLJIIJ = C1003980c7l.LJIIJ(nearbyFrequencyBeanLIZJ.getFreqTimeY(), jCurrentTimeMillis);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listLIZIZ) {
                        FreqConsumptionRecord freqConsumptionRecord = (FreqConsumptionRecord) obj;
                        if (freqConsumptionRecord != null) {
                            freqKey = freqConsumptionRecord.getFreqKey();
                        } else {
                            freqKey = null;
                        }
                        if (Intrinsics.areEqual(freqKey, nearbyFrequencyBeanLIZJ.getFreqKey())) {
                            LongRange longRange = new LongRange(jLJIIJ, jCurrentTimeMillis);
                            if (freqConsumptionRecord != null && (lValueOf = Long.valueOf(freqConsumptionRecord.getDate())) != null && longRange.contains(lValueOf.longValue())) {
                                arrayList.add(obj);
                            }
                        }
                    }
                    int size = arrayList.size();
                    if (size < nearbyFrequencyBeanLIZJ.getFreqCountX()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("canBeConsumed-result:");
                    sb5.append(freqKey2);
                    sb5.append('(');
                    sb5.append(size);
                    sb5.append(", ");
                    sb5.append(nearbyFrequencyBeanLIZJ.getFreqCountX());
                    sb5.append(") -> ");
                    sb5.append(z);
                    CrashlyticsWrapper.log("NearbyTabPinTopFrequency", StringBuilderCache.release(sb5));
                }
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("trigger:");
            sb6.append(config);
            CrashlyticsWrapper.log("FregTriggerTabPinTop", StringBuilderCache.release(sb6));
            InterfaceC1009050cFw pinTopAbility = EzHomePage.getPinTopAbility();
            if (pinTopAbility != null) {
                pinTopAbility.ym(config.getComponentId(), "homepage_groupon", new C982920bZn(this, config, null, null));
                return;
            }
            return;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("cannot trigger:");
        sb7.append(config);
        sb7.append(" because of frequency");
        CrashlyticsWrapper.log("FregTriggerTabPinTop", StringBuilderCache.release(sb7));
    }

    @Override // X.InterfaceC981800bXz
    public final void LIZIZ(InterfaceC983030bZy config, String actionType, String str) {
        int i;
        String componentId;
        boolean z;
        String str2;
        NearbyTabPinTopConfig.PinTopCouponInfo pinTopCouponInfo;
        NearbyTabPinTopConfig.PinTopCouponInfo pinTopCouponInfo2;
        NearbyTabPinTopConfig.CouponInfo couponInfo;
        NearbyTabPinTopConfig.PinTopCouponInfo pinTopCouponInfo3;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (!this.LJI) {
            return;
        }
        HashMap<String, String> map = C1000060c1R.LIZ;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("component_type", "hp_channel_pin_top"), TuplesKt.to("biz_id", "homepage_groupon"));
        TopGuideType guideType = config.getGuideType();
        if (guideType == null) {
            i = -1;
        } else {
            i = C981030bWk.LIZ[guideType.ordinal()];
        }
        String str3 = "";
        Integer numValueOf = null;
        if (i != 1) {
            if (i != 2) {
                if ((i != 3 && i != 4) || !(config instanceof NearbyTabPinTopConfig.PinTopCouponInfo) || (pinTopCouponInfo3 = (NearbyTabPinTopConfig.PinTopCouponInfo) config) == null || (componentId = pinTopCouponInfo3.getComponentId()) == null) {
                    componentId = "";
                }
            } else {
                componentId = "homepage_groupon_pin_top_feedcard";
            }
        } else {
            componentId = "homepage_groupon_pin_top_popup";
        }
        mapMutableMapOf.put("component_id", componentId);
        boolean z2 = config instanceof NearbyTabPinTopConfig.PinTopCouponInfo;
        if (z2 && (pinTopCouponInfo2 = (NearbyTabPinTopConfig.PinTopCouponInfo) config) != null && (couponInfo = pinTopCouponInfo2.getCouponInfo()) != null) {
            String couponId = couponInfo.getCouponId();
            if (couponId == null) {
                couponId = "";
            }
            mapMutableMapOf.put("life_coupon_id", couponId);
            String couponType = couponInfo.getCouponType();
            if (couponType != null) {
                str3 = couponType;
            }
            mapMutableMapOf.put("life_coupon_type", str3);
        }
        C1000060c1R.LIZ(actionType, "homepage_groupon", mapMutableMapOf);
        if (z2 && (pinTopCouponInfo = (NearbyTabPinTopConfig.PinTopCouponInfo) config) != null) {
            pinTopCouponInfo.setActionType(actionType);
        }
        CommonResourceAbility commonResourceAbility = this.LJ;
        if (commonResourceAbility != null && !commonResourceAbility.LIZIZ(ICommonResourceAbility.DialogVoidType.COLD_START, "dialog", "top_dialog").LIZ) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = !z;
        if (z3 && !C989900bl3.LJIILJJIL(this.LIZ)) {
            this.LJI = false;
            InterfaceC1009050cFw pinTopAbility = EzHomePage.getPinTopAbility();
            if (pinTopAbility != null) {
                pinTopAbility.ym(config.getComponentId(), "homepage_groupon", new C982920bZn(this, config, actionType, str));
                return;
            }
            return;
        }
        if (!z3) {
            str2 = "avoid_popup";
        } else {
            str2 = "in_undertake";
        }
        TopGuideType guideType2 = config.getGuideType();
        if (guideType2 != null) {
            numValueOf = Integer.valueOf(guideType2.getValue());
        }
        C5663022o.LIZ(C547560LSt.LIZIZ(0, numValueOf), str2, componentId, false);
    }

    public C982930bZo(NearbyPageType pageType, C1000050c1Q lifeOwner, NearbyContainerViewModel containerVM, C982000bYJ uiStyleManager, NearbyPinComponentStrategyViewModel strategyViewModel, CommonResourceAbility commonResourceAbility) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(lifeOwner, "lifeOwner");
        Intrinsics.checkNotNullParameter(containerVM, "containerVM");
        Intrinsics.checkNotNullParameter(uiStyleManager, "uiStyleManager");
        Intrinsics.checkNotNullParameter(strategyViewModel, "strategyViewModel");
        this.LIZ = pageType;
        this.LIZIZ = lifeOwner;
        this.LIZJ = containerVM;
        this.LIZLLL = uiStyleManager;
        this.LJ = commonResourceAbility;
        this.LJI = true;
        containerVM.getGuideCustomUiShow().observe(lifeOwner, new C507060Jnp(new ALambdaS907S0100000_23(this, 60)));
    }
}
