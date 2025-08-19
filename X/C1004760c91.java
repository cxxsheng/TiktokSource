package X;

import android.app.Application;
import androidx.activity.result.ActivityResultCaller;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.basic.utils.BubbleClickAnalyzeMobHelper;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralDotManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry.NearbyGeneralBubbleTask;
import com.ss.android.ugc.aweme.feed.constants.NearbyDotRemoveEvent;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.struct.BubbleAutoRefreshFeedInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.api.data.BubbleDotOnShowAction;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleOnShowAction;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStyle;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleUploadImpressionScene;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralDotStyle;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.ss.android.ugc.aweme.homepage.touch.DismissReason;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0c91, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004760c91 implements InterfaceC1005030c9S {
    public Pair<NearbyBubbleStruct, NearbyGeneralBubbleStruct> LIZ;
    public final C1004830c98 LIZIZ = new ViewPager.OnPageChangeListener() { // from class: X.0c98
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            NearbyBubbleStruct first;
            Pair<NearbyBubbleStruct, NearbyGeneralBubbleStruct> pair = this.a.LIZ;
            NearbyGeneralBubbleStruct second = null;
            if (pair != null) {
                first = pair.getFirst();
            } else {
                first = null;
            }
            Pair<NearbyBubbleStruct, NearbyGeneralBubbleStruct> pair2 = this.a.LIZ;
            if (pair2 != null) {
                second = pair2.getSecond();
            }
            NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
            if (second != null && second.getBubbleShowOutClick() == 1) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video change to dismiss pop view with (");
            sb.append(C1004650c8q.LIZJ(first));
            sb.append(')');
            CrashlyticsWrapper.log(4, "NearbyBubbleTag", StringBuilderCache.release(sb));
            LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
            if (mainActivityLifecycleOwner != null) {
                PopViewManager.LJIIIIZZ(mainActivityLifecycleOwner, new String[]{"close_from"}, AFLambdaS321S0000000_23.get$arr$(764));
            }
            C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
            if (mPFHomeTabBubbleAbility == null) {
                return;
            }
            mPFHomeTabBubbleAbility.Bh1(C1004810c96.LIZIZ(C1004650c8q.LIZLLL(second)));
        }
    };

    public static NearbyBubbleStruct LJ(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        int value;
        int i;
        NearbyBubbleStruct nearbyBubbleStruct = new NearbyBubbleStruct();
        nearbyBubbleStruct.nearbyTabBubbleText = nearbyGeneralBubbleStruct.getBubbleText();
        nearbyBubbleStruct.nearbyTabBubbleType = nearbyGeneralBubbleStruct.getType();
        Integer style = nearbyGeneralBubbleStruct.getStyle();
        if (style != null) {
            value = style.intValue();
        } else {
            value = NearbyGeneralBubbleStyle.STYLE_DEFAULT.getValue();
        }
        nearbyBubbleStruct.style = value;
        nearbyBubbleStruct.nearbyGeneralBubbleStruct = nearbyGeneralBubbleStruct;
        nearbyBubbleStruct.dotText = nearbyGeneralBubbleStruct.getDotText();
        Integer dotStyle = nearbyGeneralBubbleStruct.getDotStyle();
        int value2 = NearbyGeneralDotStyle.STYLE_COUNT.getValue();
        if (dotStyle != null && dotStyle.intValue() == value2) {
            i = 1;
        } else {
            int value3 = NearbyGeneralDotStyle.STYLE_TEXT.getValue();
            if (dotStyle != null && dotStyle.intValue() == value3) {
                i = 2;
            } else {
                i = 0;
            }
        }
        nearbyBubbleStruct.dotStyle = i;
        return nearbyBubbleStruct;
    }

    @Override // X.InterfaceC1005030c9S
    public final void LIZLLL(NearbyGeneralBubbleStruct dslStruct) {
        Intrinsics.checkNotNullParameter(dslStruct, "dslStruct");
        TabRouteConfig tabRouteConfig = new TabRouteConfig("nearby_base_bubble_task", "click_guide_bubble", "GroupBuyMsgReachClient_handleGeneralBubbleClicked", 0);
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        LifecycleOwner mainActivityLifecycleOwner = ezHomePage.getMainActivityLifecycleOwner();
        if (C1004650c8q.LIZLLL(dslStruct) == NearbyPageType.TAB_GROUP_BUY) {
            IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
            if (iMFPageAbility != null) {
                iMFPageAbility.Xx(tabRouteConfig, (String) ((HashMap) InterfaceC1147250fqq.LIZ).get(76));
            }
            if (mainActivityLifecycleOwner != null) {
                PopViewManager.LJIIIIZZ(mainActivityLifecycleOwner, new String[]{"close_from"}, AFLambdaS321S0000000_23.get$arr$(763));
            }
        }
        C972830bJW<BubbleClickAnalyzeMobHelper> c972830bJW = BubbleClickAnalyzeMobHelper.LJ;
        BubbleClickAnalyzeMobHelper bubbleClickAnalyzeMobHelperLIZ = C1004100c7x.LIZ(C1004650c8q.LIZLLL(dslStruct));
        if (bubbleClickAnalyzeMobHelperLIZ != null) {
            bubbleClickAnalyzeMobHelperLIZ.LIZ(1);
        }
        int uploadImpressionScene = dslStruct.getUploadImpressionScene();
        if (uploadImpressionScene == NearbyGeneralBubbleUploadImpressionScene.CLICK.getValue() || uploadImpressionScene == NearbyGeneralBubbleUploadImpressionScene.DISAPPEAR_OR_CLICK.getValue()) {
            C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
            ImpressionData.Type type = ImpressionData.Type.CLICK;
            String exposeMsg = dslStruct.getExposeMsg();
            if (exposeMsg == null) {
                exposeMsg = "";
            }
            c2401111IsM.LLLLII(C984150bbm.LIZ(new ImpressionData(type, "nearby#bubble", exposeMsg, dslStruct.getImpressionSvrData()), 7));
        }
    }

    @Override // X.InterfaceC1005030c9S
    public final void LIZIZ(C1021060cZJ entity, NearbyGeneralBubbleStruct dslStruct) {
        boolean z;
        boolean z2;
        NearbyGeneralBubbleStruct nearbyGeneralBubble;
        String bubbleText;
        String bubbleText2;
        String actionApiUrl;
        int iIntValue;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
        String bubbleId;
        Integer numValueOf;
        ActivityResultCaller activityResultCallerSY0;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(dslStruct, "dslStruct");
        NearbyBubbleStruct bubbleStruct = LJ(dslStruct);
        C1004830c98 onPageSelectedListener = this.LIZIZ;
        Intrinsics.checkNotNullParameter(bubbleStruct, "bubbleStruct");
        Intrinsics.checkNotNullParameter(onPageSelectedListener, "onPageSelectedListener");
        LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if (mainActivityLifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC1676770tcu interfaceC1676770tcu = (InterfaceC1676770tcu) C788130Up6.LJFF(InterfaceC1676770tcu.class, mainActivityLifecycleOwner);
            if (interfaceC1676770tcu != null && (activityResultCallerSY0 = interfaceC1676770tcu.SY0()) != null) {
                if (activityResultCallerSY0 instanceof InterfaceC1676750tcs) {
                    ((InterfaceC1676750tcs) activityResultCallerSY0).addOnPageChangeListener(onPageSelectedListener);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("show Pop view with (");
                sb.append(C1004650c8q.LIZJ(bubbleStruct));
                sb.append(')');
                CrashlyticsWrapper.log(4, "NearbyBubbleTag", StringBuilderCache.release(sb));
            }
        }
        this.LIZ = TuplesKt.to(bubbleStruct, dslStruct);
        long jCurrentTimeMillis = System.currentTimeMillis();
        dslStruct.setBubbleShowTime(jCurrentTimeMillis);
        Application application = C440190H7u.LIZ;
        Intrinsics.checkNotNull(application);
        int iLIZJ = C1004650c8q.LIZJ(bubbleStruct);
        if (bubbleStruct.getAttributeSafety() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (bubbleStruct.getAttributeSafety() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1004730c8y.LIZLLL(application, dslStruct, bubbleStruct, iLIZJ, z, z2, C1004650c8q.LIZLLL(dslStruct));
        int typeSafety = bubbleStruct.getTypeSafety();
        Keva keva = C1003980c7l.LIZ;
        C1003980c7l.LJIILLIIL(typeSafety, C1004650c8q.LIZLLL(dslStruct));
        NearbyTabDotInfo nearbyTabDotInfoLJIIIZ = C1003980c7l.LJIIIZ(C1004650c8q.LIZLLL(dslStruct));
        if (nearbyTabDotInfoLJIIIZ != null) {
            NearbyGeneralDotManager nearbyGeneralDotManager = NearbyGeneralDotManager.a;
            int value = NearbyDotRemoveEvent.NEW_BUBBLE.getValue();
            NearbyGeneralBubbleStruct nearbyGeneralBubble2 = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
            NearbyPageType nearbyPageTypeLIZLLL = C1004650c8q.LIZLLL(dslStruct);
            nearbyGeneralDotManager.getClass();
            NearbyGeneralDotManager.LIZLLL(value, nearbyPageTypeLIZLLL, nearbyGeneralBubble2);
            NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
            NearbyGeneralBubbleStruct nearbyGeneralBubble3 = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
            if (nearbyGeneralBubble3 != null) {
                bubbleId = nearbyGeneralBubble3.getBubbleId();
            } else {
                bubbleId = null;
            }
            NearbyGeneralBubbleManager.LIZIZ(bubbleId);
            NearbyGeneralBubbleStruct nearbyGeneralBubble4 = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
            if (nearbyGeneralBubble4 != null) {
                numValueOf = Integer.valueOf(nearbyGeneralBubble4.getUploadImpressionScene());
            } else {
                numValueOf = null;
            }
            int value2 = NearbyGeneralBubbleUploadImpressionScene.DISAPPEAR.getValue();
            if (numValueOf != null && numValueOf.intValue() == value2) {
                NearbyGeneralBubbleManager.LJIJI(nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble());
            }
        }
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        NearbyPageType nearbyPageTypeLIZLLL2 = C1004650c8q.LIZLLL(dslStruct);
        if (nearbyTabDotInfoLJIIIZ != null) {
            nearbyGeneralBubble = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
        } else {
            nearbyGeneralBubble = null;
        }
        C1021840caZ.LIZJ(nearbyPageTypeLIZLLL2, nearbyGeneralBubble, true, NearbyDotRemoveEvent.NEW_BUBBLE.getValue());
        C1003980c7l.LJ(C1004650c8q.LIZLLL(dslStruct));
        C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct2 = bubbleStruct.nearbyGeneralBubbleStruct;
        if (nearbyGeneralBubbleStruct2 != null) {
            bubbleText = nearbyGeneralBubbleStruct2.getBubbleText();
        } else {
            bubbleText = null;
        }
        String str = "";
        if (!StringUtilsKt.isNonNullOrEmpty(bubbleText) ? (bubbleText2 = bubbleStruct.nearbyTabBubbleText) == null : !((nearbyGeneralBubbleStruct = bubbleStruct.nearbyGeneralBubbleStruct) != null && (bubbleText2 = nearbyGeneralBubbleStruct.getBubbleText()) != null)) {
            bubbleText2 = "";
        }
        c2401111IsM.LJJJJLL(bubbleText2, "", bubbleStruct, dslStruct, C1004650c8q.LIZLLL(dslStruct));
        C1004650c8q.LJ(bubbleStruct, dslStruct, true, null);
        NearbyGeneralBubbleManager nearbyGeneralBubbleManager2 = NearbyGeneralBubbleManager.LIZ;
        NearbyGeneralBubbleManager.LIZ(C1004650c8q.LIZLLL(dslStruct), "bubble_show");
        Object obj = C983070ba2.LIZ;
        C983070ba2.LJFF(C1004650c8q.LIZJ(bubbleStruct));
        C972830bJW<BubbleClickAnalyzeMobHelper> c972830bJW = BubbleClickAnalyzeMobHelper.LJ;
        BubbleClickAnalyzeMobHelper bubbleClickAnalyzeMobHelperLIZ = C1004100c7x.LIZ(C1004650c8q.LIZLLL(dslStruct));
        if (bubbleClickAnalyzeMobHelperLIZ != null) {
            int iLIZJ2 = C1004650c8q.LIZJ(bubbleStruct);
            bubbleClickAnalyzeMobHelperLIZ.LIZIZ = System.currentTimeMillis();
            bubbleClickAnalyzeMobHelperLIZ.LIZJ = iLIZJ2;
            bubbleClickAnalyzeMobHelperLIZ.LIZLLL = bubbleStruct;
        }
        c2401111IsM.LJJ(C1004650c8q.LIZLLL(dslStruct), C1004650c8q.LIZJ(bubbleStruct), new BubbleAutoRefreshFeedInfo(C1004650c8q.LIZJ(bubbleStruct), false, -1L));
        BubbleDotOnShowAction onShowAction = dslStruct.getOnShowAction();
        if (onShowAction != null && (actionApiUrl = onShowAction.getActionApiUrl()) != null && actionApiUrl.length() != 0 && onShowAction.getActionType() == NearbyGeneralBubbleOnShowAction.ACTION_POLLING.getValue()) {
            long pollingInterval = c2401111IsM.getPollingInterval();
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(onShowAction.getPollingInterval(), 0);
            if (iCoerceAtLeast > 0) {
                pollingInterval = iCoerceAtLeast;
            }
            if (pollingInterval > 0) {
                String bubbleId2 = dslStruct.getBubbleId();
                if (bubbleId2 != null) {
                    str = bubbleId2;
                }
                Integer pollingLimit = onShowAction.getPollingLimit();
                if (pollingLimit != null) {
                    iIntValue = pollingLimit.intValue();
                } else {
                    iIntValue = 1000;
                }
                NearbyGeneralBubbleTask.Companion.LIZ(new C1005410cA4(str, pollingInterval, Integer.valueOf(iIntValue), true), dslStruct);
            }
        }
        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(C1004650c8q.LIZLLL(dslStruct));
        if (c993790brKLJIIL != null) {
            c993790brKLJIIL.LJJIII = jCurrentTimeMillis;
        }
        C1004880c9D.LIZ(C1004650c8q.LIZLLL(dslStruct));
    }

    @Override // X.InterfaceC1005030c9S
    public final void LIZJ(C1021060cZJ entity, NearbyGeneralBubbleStruct dslStruct, AbstractC1007290cD6 reason) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(dslStruct, "dslStruct");
        Intrinsics.checkNotNullParameter(reason, "reason");
        NearbyBubbleStruct nearbyBubbleStructLJ = LJ(dslStruct);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reason_home_tab_bubble_");
        sb.append(reason.LIZ);
        C1004650c8q.LJ(nearbyBubbleStructLJ, dslStruct, false, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1005030c9S
    public final void LIZ(C1021060cZJ entity, NearbyGeneralBubbleStruct dslStruct, DismissReason reason) {
        boolean z;
        ActivityResultCaller activityResultCallerSY0;
        InterfaceC1676750tcs interfaceC1676750tcs;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(dslStruct, "dslStruct");
        Intrinsics.checkNotNullParameter(reason, "reason");
        NearbyBubbleStruct nearbyBubbleStructLJ = LJ(dslStruct);
        C1004830c98 onPageSelectedListener = this.LIZIZ;
        Intrinsics.checkNotNullParameter(onPageSelectedListener, "onPageSelectedListener");
        String str = (String) PopViewManager.LIZLLL("close_from");
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        LifecycleOwner mainActivityLifecycleOwner = ezHomePage.getMainActivityLifecycleOwner();
        boolean z2 = false;
        if ((str == null || str.length() == 0) && mainActivityLifecycleOwner != null) {
            PopViewManager.LJIIIIZZ(mainActivityLifecycleOwner, new String[]{"close_from"}, AFLambdaS321S0000000_23.get$arr$(762));
        }
        if (dslStruct.getNotDotUndertake() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!z && C1004880c9D.LIZLLL(C1004650c8q.LIZLLL(dslStruct)) && C1004600c8l.LJI(dslStruct)) {
            String str2 = (String) PopViewManager.LIZLLL("close_from");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canShowDotInScene with (");
            sb.append(C1004650c8q.LIZJ(nearbyBubbleStructLJ));
            sb.append(' ');
            sb.append(str2);
            sb.append(')');
            CrashlyticsWrapper.log(4, "NearbyBubbleTag", StringBuilderCache.release(sb));
            if (C1004650c8q.LIZLLL(dslStruct) != NearbyPageType.TAB_GROUP_BUY ? !Intrinsics.areEqual(str2, "enter_nearby") : !Intrinsics.areEqual(str2, "enter_groupon")) {
                if (AnonymousClass0184.LIZ == 0) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            Keva keva = C1003980c7l.LIZ;
            C1003980c7l.LJIILLIIL(-1, C1004650c8q.LIZLLL(dslStruct));
        } else {
            IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
            if (iMFPageAbility == null || !iMFPageAbility.z70()) {
                String str3 = (String) PopViewManager.LIZLLL("close_from");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("dot will not show: ");
                sb2.append(str3);
                CrashlyticsWrapper.log(4, "NearbyBubbleTag", StringBuilderCache.release(sb2));
                if (C1004650c8q.LIZLLL(dslStruct) == NearbyPageType.TAB_GROUP_BUY && !Intrinsics.areEqual("enter_groupon", str3)) {
                    Keva keva2 = C1003980c7l.LIZ;
                    C1003980c7l.LJIILLIIL(-1, C1004650c8q.LIZLLL(dslStruct));
                    C1003980c7l.LJIILJJIL(C1004650c8q.LIZLLL(dslStruct));
                    C1003980c7l.LIZLLL(C1004650c8q.LIZLLL(dslStruct));
                    C972480bIx c972480bIx = NewNearbyUndertakeManager.Companion;
                    NearbyPageType nearbyPageTypeLIZLLL = C1004650c8q.LIZLLL(dslStruct);
                    c972480bIx.getClass();
                    NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageTypeLIZLLL);
                    if (newNearbyUndertakeManagerLIZ != null) {
                        newNearbyUndertakeManagerLIZ.clearUndertakeParams();
                    }
                }
            }
        }
        if (mainActivityLifecycleOwner != null) {
            PopViewManager.LJIIIIZZ(mainActivityLifecycleOwner, new String[]{"close_from"}, AFLambdaS321S0000000_23.get$arr$(761));
        }
        LifecycleOwner mainActivityLifecycleOwner2 = ezHomePage.getMainActivityLifecycleOwner();
        if (mainActivityLifecycleOwner2 != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC1676770tcu interfaceC1676770tcu = (InterfaceC1676770tcu) C788130Up6.LJFF(InterfaceC1676770tcu.class, mainActivityLifecycleOwner2);
            if (interfaceC1676770tcu != null && (activityResultCallerSY0 = interfaceC1676770tcu.SY0()) != null && (activityResultCallerSY0 instanceof InterfaceC1676750tcs) && (interfaceC1676750tcs = (InterfaceC1676750tcs) activityResultCallerSY0) != null) {
                interfaceC1676750tcs.removeOnPageChangeListener(onPageSelectedListener);
            }
        }
        CrashlyticsWrapper.log(4, "NearbyBubbleTag", "dismiss Pop view with (" + C1004650c8q.LIZJ(nearbyBubbleStructLJ) + ')');
        this.LIZ = null;
    }
}
