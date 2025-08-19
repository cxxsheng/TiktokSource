package X;

import Y.AObserverS402S0200000_46;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutTabPreloadExperiment;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.c2page.api.IC2CardService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.pad.topic.PadTopicTabDataManager;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1BK1, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BK1 extends C1BQV implements IEnterTabPredict {
    public String c;
    public C2202531B2a d;

    @Override // X.C1BQV, X.C1BN7
    public final int LJJIJ() {
        return 1;
    }

    @Override // X.C1BQV
    public final boolean LJJJIL() {
        return false;
    }

    @Override // X.C1BQV
    public final boolean LJJJJLI() {
        return true;
    }

    @Override // X.C1BQV
    public final void LJJJJZI() {
        super.LJJJJZI();
        LJJLIIIJ();
    }

    @Override // X.C1BQV, X.C1BN7
    public final boolean isDarkMode() {
        return TiktokSkinHelper.isNightMode();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final IEnterTabPredict.SCENE[] LJJIIJ() {
        IEnterTabPredict.SCENE[] sceneArr = HangoutTabPreloadExperiment.LIZ;
        return (IEnterTabPredict.SCENE[]) HangoutTabPreloadExperiment.LIZIZ.getValue();
    }

    @Override // X.C1BQV, X.C1BN7
    public final String title() {
        String strTitle = super.title();
        if (StringsKt__StringsKt.isBlank(strTitle)) {
            return "经验";
        }
        return strTitle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1BKF LJJLI() {
        Fragment fragment;
        WeakReference<Fragment> weakReference = this.a.LIZJ;
        if (weakReference == null || (fragment = weakReference.get()) == 0 || !(fragment instanceof C1BKF) || !fragment.isAdded()) {
            return null;
        }
        return (C1BKF) fragment;
    }

    public final void LJJLIIIJ() {
        C1BKR.LIZIZ.LJIJJLI();
        if (((Boolean) C489701oi.LIZIZ("homepage_hangout", Boolean.class, "nita_preload_opt", Boolean.FALSE)).booleanValue()) {
            IC2CardService.LIZ.getClass();
            IC2CardService.Companion.LIZ().LJIIJJI(ActivityStack.getTopActivity(), "homepage_hangout", MapsKt__MapsKt.emptyMap());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BK1(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
    }

    @Override // X.C1BQV
    public final void LJJJLL(Bundle bundle) {
        C1BN0 mPFTabChangeAbility;
        C2202531B2a c2202531B2a = this.d;
        if (c2202531B2a != null && (mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null)) != null) {
            mPFTabChangeAbility.bH0(c2202531B2a);
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final void LJJII(IEnterTabPredict.SCENE predictScene) {
        Intrinsics.checkNotNullParameter(predictScene, "predictScene");
        int i = C2179001A9n.LIZ[predictScene.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        LJJLIIIJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIIJ(final java.lang.String r4) {
        /*
            r3 = this;
            X.1BKF r2 = r3.LJJLI()
            if (r2 != 0) goto L7
            return
        L7:
            java.lang.String r0 = "back_press"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L2d
            android.os.Bundle r1 = X.C1BR0.LIZ
            if (r1 == 0) goto L2b
            java.lang.String r0 = "enter_method"
            java.lang.Object r1 = r1.get(r0)
        L19:
            java.lang.String r0 = "gesture_return"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L2d
            r1 = 0
        L22:
            X.1BK4 r0 = new X.1BK4
            r0.<init>()
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.runOnUiThread(r0)
            return
        L2b:
            r1 = 0
            goto L19
        L2d:
            r1 = 1
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BK1.LJJLIIIIJ(java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0i7b, X.1B2a] */
    @Override // X.C1BQV, X.C1BN7
    public final void LIZ(Bundle bundle) {
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonObject asJsonObject;
        JsonElement jsonElement3;
        if (IPadCommonServiceDelegate.INSTANCE.LJII()) {
            Lazy lazy = PadTopicTabDataManager.LIZ;
            if (PadTopicTabDataManager.LIZIZ(tabId()) <= 0 && ((jsonElement = this.a.LJIIIIZZ) == null || !jsonElement.isJsonObject() || (jsonElement2 = this.a.LJIIIIZZ) == null || (asJsonObject = jsonElement2.getAsJsonObject()) == null || (jsonElement3 = asJsonObject.get("need_show_bubble")) == null || jsonElement3.getAsBoolean())) {
                String strTabId = tabId();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(title());
                sb.append("频道上线啦～");
                C1022180cb7 c1022180cb7 = new C1022180cb7(strTabId, StringBuilderCache.release(sb), 5);
                c1022180cb7.LIZIZ = "hangout_tab_tip_bubble";
                C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                if (mPFHomeTabBubbleAbility != null) {
                    mPFHomeTabBubbleAbility.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: X.1BKA
                        @Override // X.InterfaceC1005100c9Z
                        public final void LIZ() {
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onDismiss() {
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onFail(String failMessage) {
                            Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onShow() {
                            Lazy lazy2 = PadTopicTabDataManager.LIZ;
                            PadTopicTabDataManager.LIZJ(1, this.LIZ.tabId());
                        }
                    });
                }
            }
        }
        FragmentActivity fragmentActivityLJJIJLIJ = LJJIJLIJ();
        if (fragmentActivityLJJIJLIJ != null) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivityLJJIJLIJ);
            abstractC21647719h2LIZ.ul1(fragmentActivityLJJIJLIJ, new AObserverS402S0200000_46(this, abstractC21647719h2LIZ, 5));
        }
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != 0) {
            ?? r0 = new InterfaceC1234520i7b() { // from class: X.1B2a
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    C1BK1 c1bk1 = this.a;
                    InterfaceC2386531INs interfaceC2386531INs = C2386521INr.LIZ;
                    c1bk1.c = C2386521INr.LJIIL(tabId, otherTabChangeInfo.LIZLLL, otherTabChangeInfo.LJ);
                }
            };
            this.d = r0;
            mPFTabChangeAbility.kf1(r0);
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIILIIL(String exitType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        LJJLIIIIJ(exitType);
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJJ(Bundle bundle, String exitType) {
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        LJJLIIIIJ(exitType);
    }

    @Override // X.C1BQV, X.C1BN7
    public final Map<String, String> LJLL(MainPageMobEvent event, C1BKW publicMobParams) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        if (event == MainPageMobEvent.EVENT_ENTER_HOMEPAGE_TAB) {
            return C1BKR.LIZIZ.LJIL(publicMobParams.LIZ, publicMobParams.LIZIZ);
        }
        return C1BKX.LIZ(event, publicMobParams);
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJI(Bundle bundle, String enterType) {
        String string;
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        String string2 = null;
        if (bundle != null) {
            string = bundle.getString("enter_method");
            string2 = bundle.getString("enter_from");
        } else {
            string = null;
        }
        C1BKF c1bkfLJJLI = LJJLI();
        if (c1bkfLJJLI != null) {
            C2VariableStore.INSTANCE.getClass();
            C20293214Lv c20293214LvLJIIIZ = C2VariableStore.LJIIIZ("homepage_hangout");
            String strLJII = C2VariableStore.LJII();
            Intrinsics.checkNotNullParameter(strLJII, "<set-?>");
            c20293214LvLJIIIZ.LIZLLL = strLJII;
            ThreadUtils.runOnUiThread(new C1BK3(c1bkfLJJLI, this, string, string2));
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LLLILZLLLI(String refreshType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) params);
        eventMapBuilderNewBuilder.appendParam("enter_from", C1BKR.LIZIZ.getEventType());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_hangout", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.tab.HangoutHomeTab", "com.bytedance.ies.ugc.aweme.hangout.tab.HangoutHomeTab", "onRefreshMob", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LIZLLL(String enterType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) params);
        if (Intrinsics.areEqual(enterType, "switch_top_tab")) {
            C1BKR c1bkr = C1BKR.LIZIZ;
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            c1bkr.LJIJJ(eventMapBuilderNewBuilder, true);
        } else {
            C1BKR c1bkr2 = C1BKR.LIZIZ;
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            c1bkr2.LJIJJ(eventMapBuilderNewBuilder, false);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_homepage_hangout", mapBuilder, "com.bytedance.ies.ugc.aweme.hangout.tab.HangoutHomeTab", "com.bytedance.ies.ugc.aweme.hangout.tab.HangoutHomeTab", "onEnterMob", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
        String str = mapBuilder.get("enter_method");
        String str2 = mapBuilder.get("enter_from");
        C1BKF c1bkfLJJLI = LJJLI();
        if (c1bkfLJJLI != null) {
            C2VariableStore.INSTANCE.getClass();
            C20293214Lv c20293214LvLJIIIZ = C2VariableStore.LJIIIZ("homepage_hangout");
            String strLJII = C2VariableStore.LJII();
            Intrinsics.checkNotNullParameter(strLJII, "<set-?>");
            c20293214LvLJIIIZ.LIZLLL = strLJII;
            ThreadUtils.runOnUiThread(new C1BK3(c1bkfLJJLI, this, str, str2));
        }
    }
}
