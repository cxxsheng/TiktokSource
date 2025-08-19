package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.AnchorViewProps;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DialogProps;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DiamondPropsCacheData;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.basic.experiment.NearbyHalfArrowExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bsE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994350bsE {
    public static final C994360bsF LIZIZ(String str) {
        View tabView;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (tabView = topTabAbility.getTabView("homepage_groupon")) != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(tabView, iArr);
            Context mainActivity = ActivityStack.getMainActivity();
            if (mainActivity == null) {
                mainActivity = ApplicationHolder.getApplication();
            }
            return new C994360bsF(str, Integer.valueOf((((C840900Ws1.LIZIZ() - C0WTV.LIZ(mainActivity)) - iArr[1]) - tabView.getHeight()) - DimensUtilKt.LIZIZ(50)), -1, 0, 0, 0, 0, Integer.valueOf(DuxUnitExtensionKt.dp2px(12)), Integer.valueOf(DuxUnitExtensionKt.dp2px(12)));
        }
        return null;
    }

    public static final Pair LIZLLL(NearbyPageType pageType, boolean z) {
        ITopTabAbility topTabAbility;
        View tabView;
        int width;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (C0GAK.LIZ[pageType.ordinal()] == 2 && (topTabAbility = EzHomePage.getTopTabAbility()) != null && (tabView = topTabAbility.getTabView("homepage_groupon")) != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(tabView, iArr);
            if (z) {
                width = -1;
            } else {
                int[] iArr2 = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(tabView, iArr2);
                width = iArr2[0] + (tabView.getWidth() / 2);
            }
            boolean z2 = true;
            C994360bsF c994360bsF = new C994360bsF("groupon_tab", null, Integer.valueOf(width), 0, 0, 0, 0, 0, 0, Integer.valueOf(width), Integer.valueOf(iArr[1] + (tabView.getHeight() / 2)), Integer.valueOf(width));
            if (width != -1) {
                z2 = false;
            }
            return new Pair(c994360bsF, Boolean.valueOf(z2));
        }
        return new Pair(null, null);
    }

    public static final C994360bsF LJ(boolean z, String str, C990460blx lifecycleOwner) {
        String str2;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (Intrinsics.areEqual(str, "life_order")) {
            str2 = "order_entry";
        } else if (Intrinsics.areEqual(str, "0")) {
            str2 = "collection_entry";
        } else {
            str2 = str;
        }
        if (z) {
            return LIZIZ(str);
        }
        InterfaceC987320bgt interfaceC987320bgtLIZ = C982030bYM.LIZIZ.LIZ(lifecycleOwner);
        if (interfaceC987320bgtLIZ != null) {
            if (str2 == null) {
                str2 = "";
            }
            View viewXk1 = interfaceC987320bgtLIZ.xk1(str2);
            if (viewXk1 != null) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewXk1, iArr);
                viewXk1.getWidth();
                int iLIZIZ = DimensUtilKt.LIZIZ(4);
                Context mainActivity = ActivityStack.getMainActivity();
                if (mainActivity == null) {
                    mainActivity = ApplicationHolder.getApplication();
                }
                return new C994360bsF(str, Integer.valueOf((((C840900Ws1.LIZIZ() - C0WTV.LIZ(mainActivity)) - iArr[1]) - viewXk1.getHeight()) - iLIZIZ), Integer.valueOf(iArr[0] + (viewXk1.getWidth() / 2)), Integer.valueOf(iArr[0] - iLIZIZ), Integer.valueOf(iArr[1] - iLIZIZ), Integer.valueOf(iArr[0] + viewXk1.getWidth() + iLIZIZ), Integer.valueOf(iArr[1] + viewXk1.getHeight() + iLIZIZ), Integer.valueOf(DuxUnitExtensionKt.dp2px(12)), Integer.valueOf(DuxUnitExtensionKt.dp2px(12)));
            }
        }
        return LIZIZ(str);
    }

    public static final C994360bsF LIZ(DiamondPropsCacheData diamondPropsCacheData, Integer num, Integer num2, Context context) {
        Integer left;
        Integer top;
        Integer right;
        Integer bottom;
        Integer yOffset;
        int i;
        Intrinsics.checkNotNullParameter(diamondPropsCacheData, "<this>");
        AnchorViewProps anchorViewProps = diamondPropsCacheData.getAnchorViewProps();
        if (anchorViewProps != null) {
            left = anchorViewProps.getLeft();
        } else {
            left = null;
        }
        int iLIZIZ = C547560LSt.LIZIZ(0, left);
        AnchorViewProps anchorViewProps2 = diamondPropsCacheData.getAnchorViewProps();
        if (anchorViewProps2 != null) {
            top = anchorViewProps2.getTop();
        } else {
            top = null;
        }
        int iLIZIZ2 = C547560LSt.LIZIZ(0, top);
        AnchorViewProps anchorViewProps3 = diamondPropsCacheData.getAnchorViewProps();
        if (anchorViewProps3 != null) {
            right = anchorViewProps3.getRight();
        } else {
            right = null;
        }
        int iLIZIZ3 = C547560LSt.LIZIZ(0, right);
        AnchorViewProps anchorViewProps4 = diamondPropsCacheData.getAnchorViewProps();
        if (anchorViewProps4 != null) {
            bottom = anchorViewProps4.getBottom();
        } else {
            bottom = null;
        }
        int iLIZIZ4 = C547560LSt.LIZIZ(0, bottom);
        if (!Intrinsics.areEqual(diamondPropsCacheData.getXTabHeight(), num)) {
            iLIZIZ2 = (iLIZIZ2 - C547560LSt.LIZIZ(0, diamondPropsCacheData.getXTabHeight())) + C547560LSt.LIZIZ(0, num);
            iLIZIZ4 = (iLIZIZ4 - C547560LSt.LIZIZ(0, diamondPropsCacheData.getXTabHeight())) + C547560LSt.LIZIZ(0, num);
        }
        if (!Intrinsics.areEqual(diamondPropsCacheData.getSearchHeight(), num2)) {
            iLIZIZ2 = (iLIZIZ2 - C547560LSt.LIZIZ(0, diamondPropsCacheData.getSearchHeight())) + C547560LSt.LIZIZ(0, num2);
            iLIZIZ4 = (iLIZIZ4 - C547560LSt.LIZIZ(0, diamondPropsCacheData.getSearchHeight())) + C547560LSt.LIZIZ(0, num2);
        }
        int i2 = iLIZIZ3 - iLIZIZ;
        int iLIZIZ5 = ((C840900Ws1.LIZIZ() - C0WTV.LIZ(context)) - iLIZIZ2) - (iLIZIZ4 - iLIZIZ2);
        DialogProps dialogProps = diamondPropsCacheData.getDialogProps();
        if (dialogProps != null) {
            yOffset = dialogProps.getYOffset();
        } else {
            yOffset = null;
        }
        int iDp2px = iLIZIZ5 - DuxUnitExtensionKt.dp2px(C547560LSt.LIZIZ(0, yOffset));
        if (NearbyHalfArrowExp.LIZ()) {
            i = -1;
        } else {
            i = iLIZIZ + (i2 / 2);
        }
        if (iLIZIZ2 <= 0 || iLIZIZ4 <= 0 || iDp2px <= 0) {
            return null;
        }
        return new C994360bsF(diamondPropsCacheData.getViewId(), Integer.valueOf(iDp2px), Integer.valueOf(i), 0, 0, 0, 0, 0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C994360bsF LIZJ(com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct r7, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r8, android.content.Context r9, java.lang.String r10, java.lang.Integer r11, java.lang.Integer r12) {
        /*
            java.lang.String r0 = "pageType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r2 = 0
            if (r10 != 0) goto L9
            return r2
        L9:
            com.ss.android.ugc.aweme.basic.experiment.HalfOptSettingConfig r0 = com.ss.android.ugc.aweme.basic.experiment.NearbyHalfOptSetting.LIZ()
            com.ss.android.ugc.aweme.basic.experiment.GroupConfig r6 = r0.getGroupConfig(r10)
            if (r6 != 0) goto L14
            return r2
        L14:
            int[] r1 = X.C0GAK.LIZ
            int r0 = r8.ordinal()
            r0 = r1[r0]
            r4 = 1
            r3 = 2
            if (r0 == r4) goto L3f
            if (r0 != r3) goto Ld7
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r1 == 0) goto Ld7
            java.lang.String r0 = "homepage_groupon"
            android.view.View r1 = r1.getTabView(r0)
        L2e:
            if (r1 == 0) goto Ld7
            if (r7 != 0) goto L56
            com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct r0 = X.C989900bl3.LJIIIZ(r8)
            if (r0 == 0) goto L3e
            com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct r7 = r0.getHalfScreen()
            if (r7 != 0) goto L56
        L3e:
            return r2
        L3f:
            com.ss.android.ugc.aweme.service.MainPageExperimentService r0 = com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl.LJI()
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto Ld7
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r1 == 0) goto Ld7
            java.lang.String r0 = "homepage_nearby"
            android.view.View r1 = r1.getTabView(r0)
            goto L2e
        L56:
            int[] r0 = new int[r3]
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r1, r0)
            int r2 = r1.getHeight()
            r0 = r0[r4]
            int r2 = r2 + r0
            java.lang.Integer r0 = r7.getDiamondCardHeight()
            if (r0 == 0) goto Lcc
            int r5 = r0.intValue()
        L6c:
            int r0 = X.C0WTV.LIZ(r9)
            int r4 = X.C840900Ws1.LIZIZ()
            int r4 = r4 - r0
            int r4 = r4 - r2
            r1 = 0
            int r0 = X.C547560LSt.LIZIZ(r1, r11)
            int r4 = r4 - r0
            int r0 = X.C547560LSt.LIZIZ(r1, r12)
            int r4 = r4 - r0
            java.lang.Integer r2 = r6.getYOffset()
            r0 = 15
            int r0 = X.C547560LSt.LIZIZ(r0, r2)
            int r0 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r0)
            int r4 = r4 - r0
            int r0 = com.bytedance.dux.tools.DuxUnitExtensionKt.dp2px(r5)
            int r4 = r4 - r0
            boolean r0 = com.ss.android.ugc.aweme.basic.experiment.NearbyHalfArrowExp.LIZ()
            if (r0 == 0) goto Lc6
            r0 = -1
        L9c:
            X.0bsF r2 = new X.0bsF
            java.lang.String r3 = r7.getId()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r1)
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r2
        Lc6:
            int r0 = X.C840900Ws1.LIZJ()
            int r0 = r0 / r3
            goto L9c
        Lcc:
            java.lang.Integer r1 = r6.getCardHeight()
            r0 = 44
            int r5 = X.C547560LSt.LIZIZ(r0, r1)
            goto L6c
        Ld7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C994350bsE.LIZJ(com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType, android.content.Context, java.lang.String, java.lang.Integer, java.lang.Integer):X.0bsF");
    }
}
