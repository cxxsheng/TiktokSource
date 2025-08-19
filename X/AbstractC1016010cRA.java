package X;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.locallife.aweme.groupon.api.IHalfScreenGuideViewCreator;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.BaseNearbyBottomDialogKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyBottomDialogFragment;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager$buildDialog$dialogCreator$1$1;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.RoundedNativeContainerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.anniex.RoundedAnnieXContainerView;
import com.bytedance.locallife.aweme.groupon.struct.ArrowStyleConfigStruct;
import com.bytedance.locallife.aweme.groupon.struct.CloseAnimationConfig;
import com.bytedance.locallife.aweme.groupon.struct.HalfClosedAction;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.basic.experiment.NearbyCommonHalfTTIOpt;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0cRA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1016010cRA implements InterfaceC1016070cRG, InterfaceC1016490cRw, InterfaceC994250bs4 {
    public final NearbyBottomDialogStruct LIZ;
    public final NearbyFeedStyle LIZIZ;
    public final NearbyPageType LIZJ;
    public final AbstractC995820bub LIZLLL;
    public final int LJ;
    public InterfaceC1016070cRG LJFF;
    public final C1016060cRF LJI;
    public InterfaceC995530bu8<AnnieXLynxView> LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;

    @Override // X.InterfaceC994250bs4
    public final C1016060cRF getErrorHandler() {
        return this.LJI;
    }

    @Override // X.InterfaceC1016070cRG
    public final void LIZ() {
        InterfaceC1016070cRG interfaceC1016070cRG = this.LJFF;
        if (interfaceC1016070cRG != null) {
            interfaceC1016070cRG.LIZ();
        }
    }

    @Override // X.InterfaceC1016070cRG
    public final void LIZJ() {
        InterfaceC1016070cRG interfaceC1016070cRG = this.LJFF;
        if (interfaceC1016070cRG != null) {
            interfaceC1016070cRG.LIZJ();
        }
    }

    @Override // X.InterfaceC1016490cRw
    public final String LIZLLL() {
        return String.valueOf(LJI());
    }

    public final long LJI() {
        return ((Number) this.LJIIIZ.getValue()).longValue();
    }

    @Override // X.InterfaceC1016070cRG
    public final void onShow() {
        ((C1016300cRd) this.LJIIJ.getValue()).LIZIZ();
        InterfaceC1016070cRG interfaceC1016070cRG = this.LJFF;
        if (interfaceC1016070cRG != null) {
            interfaceC1016070cRG.onShow();
        }
        C1016310cRe.LIZIZ();
    }

    @Override // X.InterfaceC994250bs4
    public final void LIZIZ(NearbyHalfDialogManager$buildDialog$dialogCreator$1$1 nearbyHalfDialogManager$buildDialog$dialogCreator$1$1) {
        this.LJFF = nearbyHalfDialogManager$buildDialog$dialogCreator$1$1;
    }

    @Override // X.InterfaceC1016070cRG
    public final void onDismiss(String str) {
        InterfaceC1016070cRG interfaceC1016070cRG = this.LJFF;
        if (interfaceC1016070cRG != null) {
            interfaceC1016070cRG.onDismiss(str);
        }
        InterfaceC995530bu8<AnnieXLynxView> interfaceC995530bu8 = this.LJII;
        if (interfaceC995530bu8 != null) {
            interfaceC995530bu8.LJIIJJI();
        }
        ((C1016300cRd) this.LJIIJ.getValue()).LIZ();
    }

    @Override // X.InterfaceC1016490cRw
    public final void redirect(String uri) {
        Boolean appendCommonParams;
        Integer windowHeightConfig;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (((Number) this.LJIIIIZZ.getValue()).intValue() == 1) {
            Uri uri2 = Uri.parse(uri);
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
            HashMap map = new HashMap();
            map.put("open_session_id", String.valueOf(LJI()));
            NearbyPageType nearbyPageType = this.LIZJ;
            NearbyHalfScreenStruct halfScreen = this.LIZ.getHalfScreen();
            if (halfScreen != null) {
                appendCommonParams = halfScreen.getAppendCommonParams();
            } else {
                appendCommonParams = null;
            }
            boolean z = false;
            boolean zLIZLLL = C547560LSt.LIZLLL(appendCommonParams, false);
            NearbyHalfScreenStruct halfScreen2 = this.LIZ.getHalfScreen();
            if (halfScreen2 != null && (windowHeightConfig = halfScreen2.getWindowHeightConfig()) != null && windowHeightConfig.intValue() == 1) {
                z = true;
            }
            Uri uriLIZLLL = BaseNearbyBottomDialogKt.LIZLLL(uri2, map, nearbyPageType, zLIZLLL, z);
            AbstractC995820bub abstractC995820bub = this.LIZLLL;
            if (abstractC995820bub != null) {
                abstractC995820bub.LJIIIIZZ(1);
            }
            InterfaceC995530bu8<AnnieXLynxView> interfaceC995530bu8 = this.LJII;
            if (interfaceC995530bu8 != null) {
                String string = uriLIZLLL.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                interfaceC995530bu8.LJFF(string, uriLIZLLL, null, null, null);
            }
        }
    }

    public final Integer LJFF(int i) {
        View tabView;
        int i2;
        ArrowStyleConfigStruct arrowStyleconfig;
        NearbyBottomDialogStruct nearbyBottomDialogStruct;
        NearbyHalfScreenStruct halfScreen;
        Integer style;
        ArrowStyleConfigStruct arrowStyleconfig2;
        UrlModel targetImgUrl;
        Integer height = null;
        if (this.LIZJ != NearbyPageType.TAB_GROUP_BUY) {
            return null;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (tabView = topTabAbility.getTabView("homepage_groupon")) != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(tabView, iArr);
            int height2 = tabView.getHeight();
            int i3 = this.LJ;
            if (height2 == 0) {
                height2 = i3;
            }
            int i4 = iArr[1];
            int statusBarHeight = ScreenUtils.getStatusBarHeight();
            if (i4 == 0) {
                i4 = statusBarHeight;
            }
            NearbyHalfScreenStruct halfScreen2 = this.LIZ.getHalfScreen();
            if (halfScreen2 != null && (arrowStyleconfig = halfScreen2.getArrowStyleconfig()) != null && arrowStyleconfig.getTargetImgUrl() != null && (nearbyBottomDialogStruct = this.LIZ) != null && (halfScreen = nearbyBottomDialogStruct.getHalfScreen()) != null && (style = halfScreen.getStyle()) != null && style.intValue() == 1) {
                i2 = (i - i4) - (height2 / 2);
                NearbyHalfScreenStruct halfScreen3 = this.LIZ.getHalfScreen();
                if (halfScreen3 != null && (arrowStyleconfig2 = halfScreen3.getArrowStyleconfig()) != null && (targetImgUrl = arrowStyleconfig2.getTargetImgUrl()) != null) {
                    height = targetImgUrl.getHeight();
                }
                height2 = DuxUnitExtensionKt.dp2px(C547560LSt.LIZIZ(44, height)) / 2;
            } else {
                i2 = i - i4;
            }
            return Integer.valueOf(i2 - height2);
        }
        return Integer.valueOf((int) (i * 0.9d));
    }

    public final void LJ(C1016240cRX builder, NearbyBottomDialogStruct struct) {
        Integer numValueOf;
        Integer style;
        Integer originHeightPercent;
        Integer maxHeightPercent;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Integer windowHeightConfig;
        HalfClosedAction halfClosedAction;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(struct, "struct");
        NearbyHalfScreenStruct halfScreen = struct.getHalfScreen();
        CloseAnimationConfig closeAnimation = null;
        if (halfScreen != null) {
            numValueOf = Integer.valueOf(halfScreen.getCloseType());
        } else {
            numValueOf = null;
        }
        builder.LJIJ = numValueOf;
        NearbyHalfScreenStruct halfScreen2 = struct.getHalfScreen();
        if (halfScreen2 != null) {
            style = halfScreen2.getStyle();
        } else {
            style = null;
        }
        builder.LJIJI = style;
        NearbyPageType nearbyPageType = this.LIZJ;
        Intrinsics.checkNotNullParameter(nearbyPageType, "<set-?>");
        builder.LJIJJ = nearbyPageType;
        builder.LJIJJLI = String.valueOf(LJI());
        NearbyHalfScreenStruct halfScreen3 = struct.getHalfScreen();
        if (halfScreen3 != null) {
            originHeightPercent = halfScreen3.getOriginHeightPercent();
        } else {
            originHeightPercent = null;
        }
        builder.LJIL = originHeightPercent;
        NearbyHalfScreenStruct halfScreen4 = struct.getHalfScreen();
        if (halfScreen4 != null) {
            maxHeightPercent = halfScreen4.getMaxHeightPercent();
        } else {
            maxHeightPercent = null;
        }
        builder.LJJ = maxHeightPercent;
        NearbyHalfScreenStruct halfScreen5 = struct.getHalfScreen();
        if (halfScreen5 != null) {
            boolValueOf = Boolean.valueOf(halfScreen5.getSendViewAppeared());
        } else {
            boolValueOf = null;
        }
        builder.LJJI = C547560LSt.LIZLLL(boolValueOf, false);
        NearbyHalfScreenStruct halfScreen6 = struct.getHalfScreen();
        if (halfScreen6 != null) {
            boolValueOf2 = Boolean.valueOf(halfScreen6.getSendBackEvent());
        } else {
            boolValueOf2 = null;
        }
        builder.LJJIFFI = C547560LSt.LIZLLL(boolValueOf2, false);
        NearbyHalfScreenStruct halfScreen7 = struct.getHalfScreen();
        if (halfScreen7 != null) {
            windowHeightConfig = halfScreen7.getWindowHeightConfig();
        } else {
            windowHeightConfig = null;
        }
        builder.LJJII = windowHeightConfig;
        NearbyHalfScreenStruct halfScreen8 = struct.getHalfScreen();
        if (halfScreen8 != null && (halfClosedAction = halfScreen8.getHalfClosedAction()) != null) {
            closeAnimation = halfClosedAction.getCloseAnimation();
        }
        builder.LJJIII = closeAnimation;
    }

    public final void LJIIIIZZ(final NearbyBottomDialogFragment dialog, RoundedAnnieXContainerView roundedAnnieXContainerView, RoundedNativeContainerView roundedNativeContainerView) {
        String contentUrl;
        Object obj;
        Boolean appendCommonParams;
        boolean z;
        Integer windowHeightConfig;
        Object obj2;
        String contentUrl2;
        String contentUrl3;
        Boolean appendCommonParams2;
        Object objCreateFailure;
        String nativeViewType;
        String string;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        String str = "";
        TemplateData templateDataFromMap = null;
        String clz = null;
        templateDataFromMap = null;
        templateDataFromMap = null;
        if (((Number) this.LJIIIIZZ.getValue()).intValue() == 2) {
            if (roundedAnnieXContainerView != null) {
                roundedAnnieXContainerView.setVisibility(8);
            }
            if (roundedNativeContainerView != null) {
                roundedNativeContainerView.setVisibility(0);
                NearbyHalfScreenStruct halfScreen = this.LIZ.getHalfScreen();
                if (halfScreen != null && (contentUrl3 = halfScreen.getContentUrl()) != null) {
                    if (dialog instanceof DialogFragment) {
                        final int id = roundedNativeContainerView.getContainer().getId();
                        if (id == -1) {
                            this.LJI.LIZ("id of nativeContainer is invalid");
                            return;
                        }
                        NearbyHalfScreenStruct halfScreen2 = this.LIZ.getHalfScreen();
                        if (halfScreen2 != null) {
                            appendCommonParams2 = halfScreen2.getAppendCommonParams();
                        } else {
                            appendCommonParams2 = null;
                        }
                        if (C547560LSt.LIZLLL(appendCommonParams2, false) && (strLIZJ = BaseNearbyBottomDialogKt.LIZJ(this.LIZJ, contentUrl3)) != null) {
                            contentUrl3 = strLIZJ;
                        }
                        try {
                            Uri uri = Uri.parse(contentUrl3);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            objCreateFailure = BaseNearbyBottomDialogKt.LIZ(uri, this.LIZJ);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.hal.ann1.BaseNearbyAnnieXBottomDialog", "lopag", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        Uri uri2 = (Uri) objCreateFailure;
                        if (uri2 != null && (string = uri2.toString()) != null) {
                            contentUrl3 = string;
                        }
                        NearbyHalfScreenStruct halfScreen3 = this.LIZ.getHalfScreen();
                        if (halfScreen3 != null && (nativeViewType = halfScreen3.getNativeViewType()) != null) {
                            str = nativeViewType;
                        }
                        for (IHalfScreenGuideViewCreator.ViewType viewType : IHalfScreenGuideViewCreator.ViewType.values()) {
                            if (Intrinsics.areEqual(str, viewType.getType())) {
                                clz = viewType.getClz();
                            }
                        }
                        if (clz == null) {
                            this.LJI.LIZ("not found IHalfScreenGuideViewCreator impl class for ".concat(str));
                            return;
                        }
                        try {
                            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(clz).newInstance();
                            if (objNewInstance instanceof IHalfScreenGuideViewCreator) {
                                IHalfScreenGuideViewCreator iHalfScreenGuideViewCreator = (IHalfScreenGuideViewCreator) objNewInstance;
                                if (iHalfScreenGuideViewCreator != null) {
                                    final Fragment fragmentCreateView = iHalfScreenGuideViewCreator.createView(contentUrl3);
                                    if (fragmentCreateView == null) {
                                        return;
                                    }
                                    float fDp2px = DuxUnitExtensionKt.dp2px(20.0f);
                                    roundedNativeContainerView.setTlRadius(fDp2px);
                                    roundedNativeContainerView.setTrRadius(fDp2px);
                                    TimonTransmit.android_view_View_post(roundedNativeContainerView, new Runnable() { // from class: X.0cRC
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            if (!dialog.isAdded()) {
                                                this.LJI.LIZ("parent fragment is not added");
                                                return;
                                            }
                                            DialogFragment dialogFragment = dialog;
                                            int i = id;
                                            Fragment fragment = fragmentCreateView;
                                            try {
                                                FragmentTransaction fragmentTransactionBeginTransaction = dialogFragment.getChildFragmentManager().beginTransaction();
                                                fragmentTransactionBeginTransaction.add(i, fragment);
                                                Result.m1866constructorimpl(Integer.valueOf(fragmentTransactionBeginTransaction.commitAllowingStateLoss()));
                                            } catch (Throwable th2) {
                                                CatcherTrace.reportThrowable(th2, "c.b.lo.aw.groupon.bi.hal.ann1.BaseNearbyAnnieXBottomDialog$loadPage$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                                            }
                                        }
                                    });
                                    return;
                                }
                            }
                            this.LJI.LIZ("failed to create IHalfScreenGuideViewCreator instance for ".concat(str));
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.hal.ann1.BaseNearbyAnnieXBottomDialog", "cnatpag", "java/lang/Exception", ProfileManager.VERSION);
                            return;
                        }
                    }
                    this.LJI.LIZ("dialog is not a instance of DialogFragment");
                    return;
                }
                this.LJI.LIZ("url is null");
                return;
            }
            this.LJI.LIZ("nativeContainer is null");
            return;
        }
        if (roundedAnnieXContainerView != null) {
            roundedAnnieXContainerView.setVisibility(0);
        }
        if (roundedNativeContainerView != null) {
            roundedNativeContainerView.setVisibility(8);
        }
        if (roundedAnnieXContainerView == null) {
            this.LJI.LIZ("bulletContainer is null");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open schema:");
        NearbyHalfScreenStruct halfScreen4 = this.LIZ.getHalfScreen();
        if (halfScreen4 != null) {
            contentUrl = halfScreen4.getContentUrl();
        } else {
            contentUrl = null;
        }
        sb.append(contentUrl);
        StringBuilderCache.release(sb);
        NearbyHalfScreenStruct halfScreen5 = this.LIZ.getHalfScreen();
        if (halfScreen5 != null && (contentUrl2 = halfScreen5.getContentUrl()) != null) {
            str = contentUrl2;
        }
        Uri uri3 = Uri.parse(str);
        try {
            String queryParameter = uri3.getQueryParameter("bid");
            if (queryParameter != null && queryParameter.length() != 0) {
                Intrinsics.checkNotNull(queryParameter);
                roundedAnnieXContainerView.e = queryParameter;
                obj2 = queryParameter;
            } else {
                obj2 = null;
            }
            Result.m1866constructorimpl(obj2);
            obj = obj2;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.lo.aw.groupon.bi.hal.ann1.BaseNearbyAnnieXBottomDialog", "lopag", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
            obj = objCreateFailure2;
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
        Intrinsics.checkNotNull(uri3);
        HashMap map = new HashMap();
        map.put("open_session_id", String.valueOf(LJI()));
        Map<String, String> appendParam = NearbyCommonHalfTTIOpt.LIZIZ().getAppendParam();
        if (appendParam != null) {
            map.putAll(appendParam);
        }
        NearbyPageType nearbyPageType = this.LIZJ;
        NearbyHalfScreenStruct halfScreen6 = this.LIZ.getHalfScreen();
        if (halfScreen6 != null) {
            appendCommonParams = halfScreen6.getAppendCommonParams();
        } else {
            appendCommonParams = null;
        }
        boolean zLIZLLL = C547560LSt.LIZLLL(appendCommonParams, false);
        NearbyHalfScreenStruct halfScreen7 = this.LIZ.getHalfScreen();
        if (halfScreen7 != null && (windowHeightConfig = halfScreen7.getWindowHeightConfig()) != null && windowHeightConfig.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        Uri uriLIZLLL = BaseNearbyBottomDialogKt.LIZLLL(uri3, map, nearbyPageType, zLIZLLL, z);
        AbstractC995820bub abstractC995820bub = this.LIZLLL;
        if (abstractC995820bub != null) {
            abstractC995820bub.LJIIIIZZ(0);
        }
        AbstractC995820bub abstractC995820bub2 = this.LIZLLL;
        if (abstractC995820bub2 != null) {
            roundedAnnieXContainerView.LIZLLL(null, abstractC995820bub2, false);
        }
        String string2 = uriLIZLLL.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        Map mapLIZ = C784150Uig.LIZ(string2);
        if (mapLIZ != null && !mapLIZ.isEmpty()) {
            try {
                templateDataFromMap = TemplateData.fromMap(mapLIZ);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.lo.aw.groupon.bi.hal.ann1.BaseNearbyAnnieXBottomDialog", "lopag", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th3));
            }
        }
        roundedAnnieXContainerView.LJFF(string2, uriLIZLLL, null, null, templateDataFromMap);
    }

    public final int LJII(Context context, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(context, "context");
        if ((i2 == 100 || i3 == 100) && Build.VERSION.SDK_INT <= 29) {
            return C840900Ws1.LIZIZ();
        }
        return C840900Ws1.LIZIZ() - i;
    }

    public AbstractC1016010cRA(NearbyBottomDialogStruct struct, NearbyFeedStyle feedStyle, NearbyPageType pageType, C995790buY c995790buY) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = struct;
        this.LIZIZ = feedStyle;
        this.LIZJ = pageType;
        this.LIZLLL = c995790buY;
        this.LJ = AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748);
        this.LJI = new C1016060cRF();
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 70));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(97));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 71));
    }
}
