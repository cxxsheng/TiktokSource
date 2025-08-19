package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.homepage.bubble.ability.listener.FailType;
import com.ss.android.ugc.aweme.homepage.bubble.expr.HomeTabBubbleStyleExpr;
import com.ss.android.ugc.aweme.homepage.bubble.popview.HomePageTabTrigger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dgp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2266561Dgp {
    public static final C2266561Dgp LIZ = new C2266561Dgp();
    public static final String LIZIZ = C2266561Dgp.class.getSimpleName();
    public static final List<InterfaceC2211041BYt> LIZJ = new ArrayList();

    public static void LJFF() {
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null && mPFHomeTabBubbleAbility.V01() != null) {
            PopViewManager.LIZ(HomePageTabTrigger.LIZ);
        }
        LJI();
    }

    public static void LJI() {
        List<InterfaceC2211041BYt> list = LIZJ;
        if (((ArrayList) list).isEmpty()) {
            return;
        }
        Iterator it = CollectionsKt___CollectionsKt.toList(list).iterator();
        while (it.hasNext()) {
            ((InterfaceC2211041BYt) it.next()).W4();
        }
    }

    public static void LJII() {
        C20199513u2 c20199513u2V01;
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            c20199513u2V01 = mPFHomeTabBubbleAbility.V01();
        } else {
            c20199513u2V01 = null;
        }
        if ((c20199513u2V01 instanceof C1BTK) || (c20199513u2V01 instanceof C1BTH) || (c20199513u2V01 instanceof C1BTJ)) {
            PopViewManager.LIZ(HomePageTabTrigger.LIZ);
        }
        LJI();
    }

    public static C20199513u2 LIZLLL(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (Intrinsics.areEqual(tabId, "homepage_publish")) {
            return new C1BTI(tabId);
        }
        C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
        if (iMPFPageAbility != null) {
            return iMPFPageAbility.zi0(tabId);
        }
        return null;
    }

    public static void LIZIZ(String tabId) {
        AbstractC1022410cbU abstractC1022410cbUUu0;
        C1D5G mPFHomeTabBubbleAbility;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1D5G mPFHomeTabBubbleAbility2 = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility2 != null && (abstractC1022410cbUUu0 = mPFHomeTabBubbleAbility2.uu0()) != null && Intrinsics.areEqual(abstractC1022410cbUUu0.LIZ, tabId) && (mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility()) != null) {
            mPFHomeTabBubbleAbility.C70();
        }
    }

    public static boolean LIZJ(String tabId) {
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (LIZLLL(tabId) instanceof C1BTI) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null && (value = mutableLiveData.getValue()) != null) {
                return value.booleanValue();
            }
            return true;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            return topTabAbility.isCurrentDarkMode(false);
        }
        return true;
    }

    public static Pair LJ(String entranceId) {
        Intrinsics.checkNotNullParameter(entranceId, "entranceId");
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if (topCornerAbility == null) {
            String str = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("top corner unexpected ");
            sb.append(entranceId);
            ALog.e(str, StringBuilderCache.release(sb));
            return TuplesKt.to(null, FailType.TAB_NOT_FIND);
        }
        View viewZ1 = topCornerAbility.z1(entranceId);
        View viewPB0 = topCornerAbility.PB0(entranceId);
        if (viewPB0 != null && viewPB0.getVisibility() == 0 && viewZ1 != null && viewZ1.getVisibility() == 0) {
            return TuplesKt.to(viewPB0, null);
        }
        String str2 = LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("top corner, ");
        sb2.append(entranceId);
        sb2.append(", not shown");
        ALog.e(str2, StringBuilderCache.release(sb2));
        return TuplesKt.to(null, FailType.TAB_IS_HIDE);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIIZ(int r6, android.content.Context r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "tabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.01PL r0 = com.ss.android.ugc.aweme.homepage.touch.ab.AdInterceptHomepageBubbleConfig.LIZ
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            kotlin.Lazy r2 = com.ss.android.ugc.aweme.homepage.touch.ab.AdInterceptHomepageBubbleConfig.LIZIZ
            java.lang.Object r0 = r2.getValue()
            X.01PL r0 = (X.C01PL) r0
            boolean r0 = r0.LIZIZ()
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L50
            java.lang.Object r0 = r2.getValue()
            X.01PL r0 = (X.C01PL) r0
            java.lang.Integer r0 = r0.LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L50
            r0 = 1
        L31:
            java.lang.String r3 = "Bubble"
            if (r0 != 0) goto L52
            X.1BUJ r2 = X.C1BUJ.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isAdVideoInterceptBubble: false, checkStage: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = " is not config checkStage"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LIZLLL(r3, r0)
            return r5
        L50:
            r0 = 0
            goto L31
        L52:
            boolean r0 = r7 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Ld9
            androidx.fragment.app.FragmentActivity r7 = (androidx.fragment.app.FragmentActivity) r7
            if (r7 == 0) goto Ld9
            com.ss.android.ugc.aweme.feed.services.ICommonFeedService r0 = com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl.LJJJ()
            java.lang.Object r1 = r0.tryGetCurVideoItemParams(r7)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            if (r0 == 0) goto Ld8
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r1
            if (r1 == 0) goto Ld8
            int r0 = r1.getPageType()
            if (r0 != 0) goto Ld6
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.getAweme()
            if (r0 == 0) goto Ld6
            boolean r0 = r0.isAd()
            if (r0 != r4) goto Ld6
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            java.lang.Object r0 = r2.getValue()
            X.01PL r0 = (X.C01PL) r0
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto Ld6
            java.lang.Object r0 = r2.getValue()
            X.01PL r0 = (X.C01PL) r0
            java.lang.Integer r0 = r0.LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto Ld6
            java.lang.Object r0 = r2.getValue()
            X.01PL r0 = (X.C01PL) r0
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto Ld6
            java.lang.Object r0 = r2.getValue()
            X.01PL r0 = (X.C01PL) r0
            java.util.List r0 = r0.LIZJ()
            boolean r0 = r0.contains(r8)
            if (r0 != 0) goto Ld6
        Lb8:
            X.1BUJ r2 = X.C1BUJ.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isAdVideoInterceptBubble: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", tabId: "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LIZLLL(r3, r0)
            return r4
        Ld6:
            r4 = 0
            goto Lb8
        Ld8:
            return r5
        Ld9:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2266561Dgp.LJIIIZ(int, android.content.Context, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2301211Evc LJIIIIZZ(X.C112J r10, java.lang.String r11, X.AbstractC1022410cbU r12, X.InterfaceC1005100c9Z r13, java.lang.Integer r14) {
        /*
            Method dump skipped, instructions count: 1173
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2266561Dgp.LJIIIIZZ(X.112J, java.lang.String, X.0cbU, X.0c9Z, java.lang.Integer):X.1Evc");
    }

    @JvmStatic
    public static final DuxPopover LIZ(Context context, String tabId, int i, boolean z, View contentView, final InterfaceC1005100c9Z interfaceC1005100c9Z, Integer num, Float f, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        DuxPopover.Builder builder = new DuxPopover.Builder((Activity) context);
        builder.setUseDefaultView(false);
        builder.setView(contentView);
        builder.LJI = false;
        builder.LJFF = true;
        builder.LJJIIJZLJL = !z6;
        builder.setNeedShadow(!z5);
        builder.LJJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F000000");
        builder.LJJIII = 10.0f;
        builder.LIZLLL(0.0f, DuxUnitExtensionKt.dp2px(2.0f));
        builder.setOutSideTouchable(z);
        builder.LJJ = 0.0f;
        if (f != null) {
            builder.LJJIJIIJI = DuxUnitExtensionKt.dp2px(f.floatValue());
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else if (contentView instanceof C08KN) {
            iIntValue = R.color.__res_0x7f060156;
        } else {
            LIZ.getClass();
            if (LIZJ(tabId)) {
                iIntValue = HomeTabBubbleStyleExpr.LIZ().LIZLLL;
            } else {
                iIntValue = HomeTabBubbleStyleExpr.LIZ().LJ;
            }
        }
        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, iIntValue));
        builder.setNeedArrow(!z3);
        builder.LJJIJ = z4;
        builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.1FB4
            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
            public final void clickBubble() {
                InterfaceC1005100c9Z interfaceC1005100c9Z2 = interfaceC1005100c9Z;
                if (interfaceC1005100c9Z2 != null) {
                    interfaceC1005100c9Z2.LIZ();
                }
            }
        });
        builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.1FBJ
            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
            public final void bubbleDismiss() {
                InterfaceC1005100c9Z interfaceC1005100c9Z2 = interfaceC1005100c9Z;
                if (interfaceC1005100c9Z2 != null) {
                    interfaceC1005100c9Z2.onDismiss();
                }
            }
        });
        InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.1FB5
            @Override // X.InterfaceC1036180cxh
            public final void bubbleShow() {
                InterfaceC1005100c9Z interfaceC1005100c9Z2 = interfaceC1005100c9Z;
                if (interfaceC1005100c9Z2 != null) {
                    interfaceC1005100c9Z2.onShow();
                }
            }
        };
        builder.getClass();
        builder.LJIJJLI = interfaceC1036180cxh;
        builder.setAutoDismissDelayMillis(i * 1000);
        builder.showAsDropDown(z2);
        return builder.build();
    }
}
