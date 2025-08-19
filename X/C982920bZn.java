package X;

import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import android.util.TypedValue;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.NearbyTabPinTopConfig;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.PinTopCouponUIHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.TopGuideType;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.fe.LifeGrouponTabRemoveCardJsEventSubscriber;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason;
import com.ss.android.ugc.aweme.homepage.edit.pintop.component.PzPinTopTask;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0bZn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982920bZn implements InterfaceC1006720cCB {
    public final /* synthetic */ C982930bZo LIZ;
    public final /* synthetic */ InterfaceC983030bZy LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ String LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v47, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v66, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1006720cCB
    public final void LIZ(PzPinTopTask pzPinTopTask, PinTopFailedReason reason, String str) {
        int i;
        Integer numValueOf;
        NearbyTabPinTopConfig.PinTopCouponInfo pinTopCouponInfo;
        NearbyTabPinTopConfig.PinTopCouponInfo pinTopCouponInfo2;
        String str2;
        C0UVY c0uvyLIZ;
        Integer numValueOf2;
        NearbyContainerViewModel nearbyContainerViewModel;
        Map<String, Object> extraMap;
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check frequecy:");
        sb.append(reason);
        sb.append(", ");
        sb.append(str);
        CrashlyticsWrapper.log("Craig", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("check frequecy:");
        sb2.append(reason);
        sb2.append(", ");
        sb2.append(str);
        CrashlyticsWrapper.log("FregTriggerTabPinTop", StringBuilderCache.release(sb2));
        C982930bZo c982930bZo = this.LIZ;
        c982930bZo.LJFF = pzPinTopTask;
        Integer numValueOf3 = null;
        Integer numValueOf4 = null;
        String text = null;
        T t2 = 0;
        T tValueOf = 0;
        if (reason == PinTopFailedReason.SUCCESS) {
            if (!c982930bZo.LIZIZ.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                TopGuideType guideType = this.LIZIZ.getGuideType();
                if (guideType != null) {
                    numValueOf4 = Integer.valueOf(guideType.getValue());
                }
                C5663022o.LIZ(C547560LSt.LIZIZ(0, numValueOf4), "in_second_page", this.LIZIZ.getComponentId(), false);
                return;
            }
            this.LIZ.LIZJ.setCacheGuideTask(pzPinTopTask);
            String str3 = this.LIZJ;
            if (str3 != null && (nearbyContainerViewModel = this.LIZ.LIZJ) != null && (extraMap = nearbyContainerViewModel.getExtraMap()) != null) {
                extraMap.put("life_act_type", str3);
            }
            C982000bYJ c982000bYJ = this.LIZ.LIZLLL;
            final InterfaceC983030bZy interfaceC983030bZy = this.LIZIZ;
            String str4 = this.LIZJ;
            String str5 = this.LIZLLL;
            c982000bYJ.getClass();
            if (interfaceC983030bZy != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("tryShowPinComponent:");
                sb3.append(interfaceC983030bZy);
                sb3.append(", with uiType:");
                sb3.append(interfaceC983030bZy.getGuideType());
                sb3.append(", guide enable至为false");
                CrashlyticsWrapper.log("NearbyUITabPinTop", StringBuilderCache.release(sb3));
                Boolean value = c982000bYJ.LIZIZ.getGuideCustomUiShow().getValue();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(value, bool)) {
                    CrashlyticsWrapper.log("NearbyUITabPinTop", "component is showing");
                    return;
                }
                TopGuideType guideType2 = interfaceC983030bZy.getGuideType();
                if (guideType2 == null) {
                    i = -1;
                } else {
                    i = C981020bWj.LIZ[guideType2.ordinal()];
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                CrashlyticsWrapper.log("NearbyUITabPinTop", "showSnackBarToPinTop");
                                NearbyPageType nearbyPageType = c982000bYJ.LIZ;
                                NearbyPageType nearbyPageType2 = NearbyPageType.TAB_NEARBY;
                                if (nearbyPageType == nearbyPageType2) {
                                    str2 = "homepage_nearby";
                                } else {
                                    str2 = "homepage_groupon";
                                }
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("NearbyUITabPinTop ; showPinTop ; config : ");
                                sb4.append(interfaceC983030bZy);
                                CrashlyticsWrapper.log(StringBuilderCache.release(sb4));
                                if (c982000bYJ.LIZ == nearbyPageType2 && C2401111IsM.LIZIZ.z7() && (c0uvyLIZ = NearbyTabPinTopConfig.LIZ()) != null && (numValueOf2 = Integer.valueOf(c0uvyLIZ.LIZLLL())) != null && numValueOf2.intValue() == 1) {
                                    Log.d("NearbyUITabPinTop", "服务端下发规避条件，同城内snackbar在有团购tab的时候不出");
                                    return;
                                }
                                CrashlyticsWrapper.log("NearbyUITabPinTop", "showSnackBarToPinTop call tryShowGuideBubble");
                                C982950bZq.LIZ("snack_bar");
                                InterfaceC1009050cFw pinTopAbility = EzHomePage.getPinTopAbility();
                                if (pinTopAbility == null) {
                                    return;
                                }
                                String componentId = interfaceC983030bZy.getComponentId();
                                InterfaceC2208541BPd interfaceC2208541BPd = new InterfaceC2208541BPd() { // from class: X.0bZr
                                    @Override // X.InterfaceC2208541BPd
                                    public final void onSuccess() {
                                        CrashlyticsWrapper.log("NearbyUITabPinTop", "showSnackBarToPinTop callback success");
                                        C983010bZw.LIZ.getClass();
                                        String strLIZJ = C983010bZw.LIZ().LIZJ();
                                        if (strLIZJ != null && strLIZJ.length() > 0) {
                                            try {
                                                C983040bZz.LIZ.getClass();
                                                if (SettingsManager.getInstance().getBooleanValue("nearby_guide_open_success_use_bullet", false)) {
                                                    BulletSdk bulletSdk = BulletSdk.INSTANCE;
                                                    Activity topActivity = ActivityStack.getTopActivity();
                                                    Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                                                    Uri uri = Uri.parse(strLIZJ);
                                                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                                                    bulletSdk.open(topActivity, uri, null, "default_bid");
                                                    return;
                                                }
                                                SmartRouter.buildRoute(ActivityStack.getTopActivity(), strLIZJ).open();
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.gu.pin5.NearbyPinUIStyleManager$showSnackBarToPinTop$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append("after success open schema failed:");
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                                sb5.append(Unit.INSTANCE);
                                                CrashlyticsWrapper.log("NearbyUITabPinTop", StringBuilderCache.release(sb5));
                                            }
                                        }
                                    }

                                    @Override // X.InterfaceC2208541BPd
                                    public final void LJ(PinTopFailedReason reason2, String str6) {
                                        Intrinsics.checkNotNullParameter(reason2, "reason");
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("NearbyTabPinTopMgr ; onFailed ; reason : ");
                                        sb5.append(reason2.getErrorCode());
                                        sb5.append(" ; strategyType : ");
                                        sb5.append(str6);
                                        CrashlyticsWrapper.log(StringBuilderCache.release(sb5));
                                        if (reason2.getErrorCode() < 100) {
                                            StringBuilder sb6 = StringBuilderCache.get();
                                            sb6.append("onFailed ; reason : ");
                                            sb6.append(reason2);
                                            sb6.append(", ; strategyType : ");
                                            sb6.append(str6);
                                            C0LQI.LIZ(StringBuilderCache.release(sb6));
                                            return;
                                        }
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append("showSnackBar success, scene: ");
                                        sb7.append(interfaceC983030bZy.getScene());
                                        C0LQI.LIZ(StringBuilderCache.release(sb7));
                                    }
                                };
                                InterfaceC983030bZy guideConfig = c982000bYJ.LIZIZ.getGuideConfig();
                                if (guideConfig != null) {
                                    text = guideConfig.getText();
                                }
                                pinTopAbility.XP(componentId, str2, interfaceC2208541BPd, text, c982000bYJ.LIZIZ.getExtraMap());
                                return;
                            }
                            if (!(interfaceC983030bZy instanceof NearbyTabPinTopConfig.PinTopCouponInfo) || (pinTopCouponInfo2 = (NearbyTabPinTopConfig.PinTopCouponInfo) interfaceC983030bZy) == null) {
                                return;
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("showEnhanceSnackBar: ");
                            sb5.append(pinTopCouponInfo2);
                            Log.d("NearbyUITabPinTop", StringBuilderCache.release(sb5));
                            PinTopCouponUIHandler pinTopCouponUIHandler = (PinTopCouponUIHandler) c982000bYJ.LJ.getValue();
                            Application application = ApplicationHolder.getApplication();
                            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                            pinTopCouponUIHandler.LJIIIIZZ(pinTopCouponInfo2, application, c982000bYJ.LIZ);
                            return;
                        }
                        if (!(interfaceC983030bZy instanceof NearbyTabPinTopConfig.PinTopCouponInfo) || (pinTopCouponInfo = (NearbyTabPinTopConfig.PinTopCouponInfo) interfaceC983030bZy) == null) {
                            return;
                        }
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("showCommonPinTopDialog: ");
                        sb6.append(pinTopCouponInfo);
                        Log.d("NearbyUITabPinTop", StringBuilderCache.release(sb6));
                        PinTopCouponUIHandler pinTopCouponUIHandler2 = (PinTopCouponUIHandler) c982000bYJ.LJ.getValue();
                        Application application2 = ApplicationHolder.getApplication();
                        Intrinsics.checkNotNullExpressionValue(application2, "getApplication(...)");
                        pinTopCouponUIHandler2.LJIIIIZZ(pinTopCouponInfo, application2, c982000bYJ.LIZ);
                        return;
                    }
                    if (!c982000bYJ.LIZIZ.getEnInsertCard()) {
                        return;
                    }
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("insertCardToSecondLineFeedToPinTop:");
                    sb7.append(c982000bYJ.LIZ);
                    CrashlyticsWrapper.log("NearbyUITabPinTop", StringBuilderCache.release(sb7));
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    CallResult callResult = callScope.getCallResult();
                    C983010bZw.LIZ.getClass();
                    String strLIZIZ = C983010bZw.LIZ().LIZIZ();
                    if (strLIZIZ != null) {
                        if (strLIZIZ.length() > 0) {
                            C981960bYF.LIZ.storeBoolean("card_showing", true);
                            NearbyC2CardData nearbyC2CardData = new NearbyC2CardData();
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("insert_card_");
                            sb8.append(System.currentTimeMillis());
                            String strRelease = StringBuilderCache.release(sb8);
                            NearbyC2DynamicCard nearbyC2DynamicCard = new NearbyC2DynamicCard();
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append(strLIZIZ);
                            sb9.append("&extra_info=");
                            sb9.append(c982000bYJ.LIZIZ.getExtraInfo());
                            nearbyC2DynamicCard.setSchema(StringBuilderCache.release(sb9));
                            nearbyC2DynamicCard.setPredictHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BuildConfig.VERSION_CODE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            nearbyC2DynamicCard.setCardType(1000);
                            nearbyC2DynamicCard.setRenderType(1001);
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("{\\\"control_info\\\":{\\\"cover_height\\\":190,\\\"padding\\\":10,\\\"text_margin\\\":8,\\\"title_limit_line\\\":1,\\\"ui_style\\\":1},\\\"data\\\":{\\\"card_id\\\":\\\"");
                            sb10.append(strRelease);
                            sb10.append("\\\",\\\"card_type\\\":4}}");
                            nearbyC2DynamicCard.setCardData(StringBuilderCache.release(sb10));
                            nearbyC2DynamicCard.setCardId(strRelease);
                            nearbyC2CardData.setNearbyC2DynamicCard(nearbyC2DynamicCard);
                            nearbyC2CardData.setFirstPull(false);
                            ((LifeGrouponTabRemoveCardJsEventSubscriber) c982000bYJ.LIZJ.getValue()).c = nearbyC2CardData;
                            StringBuilder sb11 = StringBuilderCache.get();
                            sb11.append("insertCardToSecondLineFeedToPinTop: send event:");
                            sb11.append(strLIZIZ);
                            CrashlyticsWrapper.log("NearbyUITabPinTop", StringBuilderCache.release(sb11));
                            C979490bUG.LIZ(new C982870bZi(nearbyC2CardData, str4, str5), c982000bYJ.LIZ);
                        }
                        t2 = Unit.INSTANCE;
                    }
                    callResult.value = t2;
                    callScope.setHasMatched(true);
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                    return;
                }
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append("showDialogToPinTop:");
                sb12.append(c982000bYJ.LIZLLL);
                sb12.append(" - ");
                C983010bZw.LIZ.getClass();
                sb12.append(C983010bZw.LIZ().LIZ());
                CrashlyticsWrapper.log("NearbyUITabPinTop", StringBuilderCache.release(sb12));
                if (!c982000bYJ.LIZLLL) {
                    return;
                }
                c982000bYJ.LIZIZ.getGuideCustomUiShow().setValue(bool);
                CallScope callScope2 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                CallResult callResult2 = callScope2.getCallResult();
                TopGuideType guideType3 = interfaceC983030bZy.getGuideType();
                if (guideType3 != null) {
                    numValueOf = Integer.valueOf(guideType3.getValue());
                } else {
                    numValueOf = null;
                }
                C5663022o.LIZ(C547560LSt.LIZIZ(0, numValueOf), null, interfaceC983030bZy.getComponentId(), true);
                String strLIZ = C983010bZw.LIZ().LIZ();
                if (strLIZ != null) {
                    BulletSdk bulletSdk = BulletSdk.INSTANCE;
                    Activity topActivity = ActivityStack.getTopActivity();
                    Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append(strLIZ);
                    sb13.append("&extra_info=");
                    sb13.append(c982000bYJ.LIZIZ.getExtraInfo());
                    Uri uri = Uri.parse(StringBuilderCache.release(sb13));
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    tValueOf = Boolean.valueOf(bulletSdk.open(topActivity, uri, null, "default_bid"));
                }
                callResult2.value = tValueOf;
                callScope2.setHasMatched(true);
                if (!callScope2.getHasMatched()) {
                    callScope2.getCallResult().value = Unit.INSTANCE;
                }
                callScope2.getCallResult();
                return;
            }
            return;
        }
        c982930bZo.LJI = true;
        StringBuilder sb14 = StringBuilderCache.get();
        sb14.append("不出置顶组件,原因是：");
        sb14.append(reason);
        C0LQI.LIZ(StringBuilderCache.release(sb14));
        String strName = reason.name();
        TopGuideType guideType4 = this.LIZIZ.getGuideType();
        if (guideType4 != null) {
            numValueOf3 = Integer.valueOf(guideType4.getValue());
        }
        C5663022o.LIZ(C547560LSt.LIZIZ(0, numValueOf3), strName, this.LIZIZ.getComponentId(), false);
    }

    public C982920bZn(C982930bZo c982930bZo, InterfaceC983030bZy interfaceC983030bZy, String str, String str2) {
        this.LIZ = c982930bZo;
        this.LIZIZ = interfaceC983030bZy;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
