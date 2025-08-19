package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.signal.config.DesktopSignal;
import com.example.ug.explore.api.widget.signal.config.SignalInfo;
import com.google.common.base.Enums;
import com.google.common.base.Optional;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService;
import com.ss.android.ugc.aweme.search.widget.SearchWidgetOperator;
import com.ss.android.ugc.aweme.search.widget.service.DySearchWidgetServiceImpl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0f6Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118560f6Z extends AbstractC1118890f76 {
    public String d = "";

    /* JADX WARN: Type inference failed for: r15v0, types: [X.0f77, java.lang.Object] */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
        String strLIZ;
        String strLIZIZ;
        InterfaceC1118620f6f params = (InterfaceC1118620f6f) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ArrayList arrayList = new ArrayList();
        List<String> desktopSignalInfos = params.getDesktopSignalInfos();
        final FragmentActivity fragmentActivity = null;
        if (desktopSignalInfos != null) {
            int i = 0;
            for (Object obj : desktopSignalInfos) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                DesktopSignal desktopSignal = new DesktopSignal("search_business", new SignalInfo("", str));
                if (i == 0) {
                    C1118540f6X c1118540f6XLIZLLL = C1118550f6Y.LIZLLL(str);
                    StringBuilder sb = StringBuilderCache.get();
                    if (c1118540f6XLIZLLL != null) {
                        strLIZ = c1118540f6XLIZLLL.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    sb.append(strLIZ);
                    sb.append('_');
                    sb.append(AccountProxyService.userService().getCurUser().getUid());
                    sb.append('_');
                    if (c1118540f6XLIZLLL != null) {
                        strLIZIZ = c1118540f6XLIZLLL.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    sb.append(strLIZIZ);
                    this.d = StringBuilderCache.release(sb);
                }
                arrayList.add(desktopSignal);
                i = i2;
            }
        }
        C1110600etj c1110600etj = new C1110600etj();
        c1110600etj.LJIIZILJ(params.getDesktopGuideTitle());
        c1110600etj.LJIIL(params.getDesktopGuideDescription());
        c1110600etj.LJIILL();
        c1110600etj.LJIILLIIL("立即添加");
        c1110600etj.LJIILIIL(params.getDesktopGuidePic());
        c1110600etj.LJIILJJIL(params.getDesktopGuideResource());
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) ownerActivity;
        }
        final String appWidgetKey = params.getAppWidgetKey();
        final String bindAlasrc = params.getBindAlasrc();
        final ?? r15 = new InterfaceC1112130ewC() { // from class: X.0f77
            @Override // X.InterfaceC1112130ewC
            public final void onSuccess() {
                InterfaceC1118940f7B interfaceC1118940f7B = (InterfaceC1118940f7B) XBridgeKTXKt.createXModel(InterfaceC1118940f7B.class);
                interfaceC1118940f7B.setInstallSuccess(1);
                interfaceC1118940f7B.setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1118940f7B, null, 2, null);
            }

            @Override // X.InterfaceC1112130ewC
            public final void onFail() {
                InterfaceC1118940f7B interfaceC1118940f7B = (InterfaceC1118940f7B) XBridgeKTXKt.createXModel(InterfaceC1118940f7B.class);
                interfaceC1118940f7B.setInstallSuccess(0);
                interfaceC1118940f7B.setCode(0);
                callback.onFailure(0, "", interfaceC1118940f7B);
                ISearchWidgetService iSearchWidgetServiceLIZ = DySearchWidgetServiceImpl.LIZ();
                if (iSearchWidgetServiceLIZ != null) {
                    C1118560f6Z c1118560f6Z = this;
                    iSearchWidgetServiceLIZ.requestWidgetToastRecord(c1118560f6Z.d, 1, new ALambdaS909S0100000_25(c1118560f6Z, 67));
                }
            }
        };
        Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
        if (fragmentActivity != null) {
            SearchWidgetOperator.LIZ = new WeakReference<>(r15);
            DesktopAppServiceImpl.LJIIZILJ().LJIILIIL("search_business", "search_result_page", new InterfaceC1110430etS() { // from class: X.0ewB
                @Override // X.InterfaceC1110430etS
                public final void LJIILIIL(C1110350etK sceneInfo) {
                    Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                }

                @Override // X.InterfaceC1110430etS
                public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
                    InterfaceC1112130ewC interfaceC1112130ewC;
                    Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
                    if ((C1020003s3.LIZ(desktopAppStatusChangeInfo.LJIIIIZZ, "search_result_page") || C1020003s3.LIZ(desktopAppStatusChangeInfo.LIZIZ, "search_widget_with_tools_widget_v2")) && (interfaceC1112130ewC = r15) != null) {
                        interfaceC1112130ewC.onSuccess();
                    }
                }

                @Override // X.InterfaceC1110430etS
                public final void LIZIZ(C1110350etK c1110350etK, String str2) {
                    C1105450elQ.LJFF(c1110350etK, str2);
                }

                @Override // X.InterfaceC1110430etS
                public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                    C1105450elQ.LJ(c1110350etK, c1110230et8);
                }

                @Override // X.InterfaceC1110430etS
                public final void LJII(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                    C1105450elQ.LIZJ(c1110350etK, c1110230et8);
                }

                @Override // X.InterfaceC1110430etS
                public final void LJIILLIIL(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
                    InterfaceC1112130ewC interfaceC1112130ewC;
                    Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                    Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
                    C1105450elQ.LIZIZ(sceneInfo, desktopAppStrategyInfo);
                    String str2 = desktopAppStrategyInfo.LIZLLL;
                    if (!Intrinsics.areEqual(str2, "long_pic_teach") && !Intrinsics.areEqual(str2, "add_pop_long_pic_teach") && (interfaceC1112130ewC = r15) != null) {
                        interfaceC1112130ewC.onFail();
                    }
                }

                @Override // X.InterfaceC1110430etS
                public final void LJIILJJIL(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) throws JSONException {
                    Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                    Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
                    C1105450elQ.LIZ(sceneInfo, desktopAppGuideClickInfo);
                    String str2 = desktopAppGuideClickInfo.LJ;
                    if (Intrinsics.areEqual(str2, "long_pic_teach") || Intrinsics.areEqual(str2, "add_pop_long_pic_teach")) {
                        if (!Intrinsics.areEqual(desktopAppGuideClickInfo.LIZJ, IDesktopInstallListener.WidgetGuideClickType.CLICK_CLOSE_TYPE.getType()) && !Intrinsics.areEqual(desktopAppGuideClickInfo.LIZJ, IDesktopInstallListener.WidgetGuideClickType.CLICK_CANCEL_TYPE.getType())) {
                            SearchWidgetOperator.LIZIZ(bindAlasrc, arrayList);
                        } else {
                            InterfaceC1112130ewC interfaceC1112130ewC = r15;
                            if (interfaceC1112130ewC == null) {
                                return;
                            }
                            interfaceC1112130ewC.onFail();
                        }
                    }
                }

                @Override // X.InterfaceC1110430etS
                public final void LJFF(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) throws JSONException {
                    InterfaceC1112130ewC interfaceC1112130ewC;
                    AppWidgetKey appWidgetKey2;
                    Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                    Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
                    C1105450elQ.LIZLLL(sceneInfo, desktopAppGuideClickInfo);
                    if (!Intrinsics.areEqual(desktopAppGuideClickInfo.LIZJ, IDesktopInstallListener.WidgetGuideClickType.CLICK_CLOSE_TYPE.getType()) && !Intrinsics.areEqual(desktopAppGuideClickInfo.LIZJ, IDesktopInstallListener.WidgetGuideClickType.CLICK_CANCEL_TYPE.getType())) {
                        FragmentActivity fragmentActivity2 = fragmentActivity;
                        String str2 = appWidgetKey;
                        if (fragmentActivity2 != null) {
                            AppWidgetKey.Companion.getClass();
                            Optional ifPresent = Enums.getIfPresent(AppWidgetKey.class, str2);
                            if (ifPresent == null || (appWidgetKey2 = (AppWidgetKey) ifPresent.orNull()) == null) {
                                appWidgetKey2 = AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2;
                            }
                            if (DySearchWidgetServiceImpl.LIZ().checkAppWidgetInstalled(fragmentActivity2, appWidgetKey2) && C1020003s3.LIZ(desktopAppGuideClickInfo.LIZIZ, "search_widget_with_tools_widget_v2") && C1020003s3.LIZ("add_pop", desktopAppGuideClickInfo.LJ)) {
                                SearchWidgetOperator.LIZIZ(bindAlasrc, arrayList);
                                InterfaceC1112130ewC interfaceC1112130ewC2 = r15;
                                if (interfaceC1112130ewC2 != null) {
                                    interfaceC1112130ewC2.onSuccess();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (Intrinsics.areEqual(desktopAppGuideClickInfo.LJ, "add_pop_long_pic_teach") || (interfaceC1112130ewC = r15) == null) {
                        return;
                    }
                    interfaceC1112130ewC.onFail();
                }
            });
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Default_");
            String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
            if (strTryGetDeviceId == null) {
                strTryGetDeviceId = "empty";
            }
            sb2.append(strTryGetDeviceId);
            sb2.append('_');
            sb2.append(System.currentTimeMillis());
            DesktopRequestData desktopRequestData = new DesktopRequestData("search_business", "search_result_page", "none_guide", "", "0", StringBuilderCache.release(sb2), null);
            DesktopAppManager.INSTANCE.getClass();
            DesktopAppManager.LJIIZILJ(false, desktopRequestData);
        }
    }
}
