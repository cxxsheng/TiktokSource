package X;

import android.app.Activity;
import android.content.Context;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.BackPressConfig;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostStyleUIDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.PageTitleBar;
import com.bytedance.ies.xbridge.base.runtime.depend.PopupConfig;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ozH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1498440ozH extends AbstractC1498400ozD {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        IHostStyleUIDepend iHostStyleUIDepend;
        InterfaceC531440Km3 interfaceC531440Km3;
        String title;
        String titleColor;
        String navBarColor;
        String statusBarBgColor;
        String statusFontMode;
        String navBtnType;
        Number disableMaskClickClose;
        Number enablePullDownClose;
        Number disableBackPress;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Window window;
        InterfaceC1498410ozE params = (InterfaceC1498410ozE) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = (Context) provideContext(Context.class);
        XBaseRuntime xBaseRuntime = (XBaseRuntime) provideContext(XBaseRuntime.class);
        if (xBaseRuntime == null || (iHostStyleUIDepend = xBaseRuntime.LJFF) == null) {
            XBaseRuntime instance = XBaseRuntime.Companion.getINSTANCE();
            if (instance != null) {
                iHostStyleUIDepend = instance.LJFF;
            } else {
                iHostStyleUIDepend = null;
            }
        }
        XBaseRuntime xBaseRuntime2 = (XBaseRuntime) provideContext(XBaseRuntime.class);
        if (xBaseRuntime2 == null || (interfaceC531440Km3 = xBaseRuntime2.LJIILIIL) == null) {
            XBaseRuntime instance2 = XBaseRuntime.Companion.getINSTANCE();
            if (instance2 != null) {
                interfaceC531440Km3 = instance2.LJIILIIL;
            } else {
                interfaceC531440Km3 = null;
            }
        }
        if (context == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            return;
        }
        XBridgeMethodHelper.INSTANCE.getClass();
        Activity activityLIZ = XBridgeMethodHelper.LIZ(context);
        InterfaceC1498450ozI pageUI = params.getPageUI();
        if (pageUI != null) {
            title = pageUI.getTitle();
        } else {
            title = null;
        }
        InterfaceC1498450ozI pageUI2 = params.getPageUI();
        if (pageUI2 != null) {
            titleColor = pageUI2.getTitleColor();
        } else {
            titleColor = null;
        }
        InterfaceC1498450ozI pageUI3 = params.getPageUI();
        if (pageUI3 != null) {
            navBarColor = pageUI3.getNavBarColor();
        } else {
            navBarColor = null;
        }
        InterfaceC1498450ozI pageUI4 = params.getPageUI();
        if (pageUI4 != null) {
            statusBarBgColor = pageUI4.getStatusBarBgColor();
        } else {
            statusBarBgColor = null;
        }
        InterfaceC1498450ozI pageUI5 = params.getPageUI();
        if (pageUI5 != null) {
            statusFontMode = pageUI5.getStatusFontMode();
        } else {
            statusFontMode = null;
        }
        InterfaceC1498460ozJ pageInteraction = params.getPageInteraction();
        if (pageInteraction != null) {
            navBtnType = pageInteraction.getNavBtnType();
        } else {
            navBtnType = null;
        }
        InterfaceC1389690m9s popupInteraction = params.getPopupInteraction();
        if (popupInteraction != null) {
            disableMaskClickClose = popupInteraction.getDisableMaskClickClose();
        } else {
            disableMaskClickClose = null;
        }
        InterfaceC1389690m9s popupInteraction2 = params.getPopupInteraction();
        if (popupInteraction2 != null) {
            enablePullDownClose = popupInteraction2.getEnablePullDownClose();
        } else {
            enablePullDownClose = null;
        }
        InterfaceC1389680m9r commonInteraction = params.getCommonInteraction();
        if (commonInteraction != null) {
            disableBackPress = commonInteraction.getDisableBackPress();
        } else {
            disableBackPress = null;
        }
        if (statusFontMode != null) {
            if (activityLIZ != null) {
                window = activityLIZ.getWindow();
            } else {
                window = null;
            }
            C851730XMq.LJ(activityLIZ, window, Intrinsics.areEqual("dark", statusFontMode));
        }
        if (activityLIZ != null && statusBarBgColor != null && statusBarBgColor.length() != 0) {
            C851730XMq.LIZLLL(activityLIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(C851730XMq.LIZJ(statusBarBgColor)));
        }
        if (iHostStyleUIDepend != null) {
            iHostStyleUIDepend.setPageNaviStyle(getContextProviderFactory(), activityLIZ, new PageTitleBar(title, C851730XMq.LIZJ(titleColor), C851730XMq.LIZJ(navBarColor), navBtnType));
        }
        if (interfaceC531440Km3 != null) {
            getContextProviderFactory();
            if (disableMaskClickClose != null) {
                numValueOf = Integer.valueOf(disableMaskClickClose.intValue());
            } else {
                numValueOf = null;
            }
            if (enablePullDownClose != null) {
                numValueOf2 = Integer.valueOf(enablePullDownClose.intValue());
            } else {
                numValueOf2 = null;
            }
            interfaceC531440Km3.LIZLLL(activityLIZ, new PopupConfig(numValueOf, numValueOf2));
            getContextProviderFactory();
            if (disableBackPress != null) {
                numValueOf3 = Integer.valueOf(disableBackPress.intValue());
            } else {
                numValueOf3 = null;
            }
            interfaceC531440Km3.LIZ(activityLIZ, new BackPressConfig(numValueOf3));
        }
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1498420ozF.class)), null, 2, null);
    }
}
