package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf;

import X.C12M5;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1463170o4O;
import X.C1468710oDK;
import X.C1469960oFL;
import X.C1470260oFp;
import X.C1470290oFs;
import X.C1470590oGM;
import X.C1471950oIY;
import X.C1474120oM3;
import X.C1637570sbg;
import X.C1654106Sy;
import X.C268930AZc;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import X.InterfaceC1462190o2o;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.model.ReloadPanelType;
import com.bytedance.android.live.browser.jsbridge.base.ShareLiveResultModel;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.context.ContextServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.KtExtensionKt;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.MiniAppExplainCardApi;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.GetPresetCardResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.PresetCardList;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingsInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.view.CoexistAnchorShelfDisplayDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.view.CommonAnchorShelfDisplayDialog;
import com.bytedance.android.live.openplatform.impl.miniappcommon.monitor.MiniAppMonitor;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.ShelfInfoContextService;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS346S0300000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

@ContextServiceImpl(liveAnchorService = "com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.LiveAnchorShelfContextService", previewAnchorService = "com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.PreviewAnchorShelfContextService")
/* loaded from: classes25.dex */
public abstract class AnchorShelfContextService extends ShelfInfoContextService {
    public static final C1470290oFs Companion = new Object() { // from class: X.0oFs
    };
    public ShelfInfo initShelfInfo;
    public ShelfInfo shelfInfoTemp;

    public void clickAnchorToolbarMiniApp() {
    }

    public abstract void modifyShelf(ShelfInfo shelfInfo, boolean z, Function1<? super ShelfInfo, Unit> function1, Function0<Unit> function0);

    public abstract void offShelf(String str, Function0<Unit> function0);

    public void openChoosePage(String clickSource, String liveType, InterfaceC1462190o2o interfaceC1462190o2o) {
        Intrinsics.checkNotNullParameter(clickSource, "clickSource");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
    }

    public abstract void openShelfManagementPage(ShelfInfo shelfInfo, String str);

    public final ShelfInfo getShelfInfoTemp() {
        return this.shelfInfoTemp;
    }

    public final void clearShelfInfoTemp() {
        this.shelfInfoTemp = null;
        this.initShelfInfo = null;
    }

    public final void closeShelfManagementPage() {
        RxBus.LIZJ().LIZ(new Object() { // from class: X.0oFt
        });
    }

    public final boolean isMounted() {
        if (getCurShelfInfo() != null) {
            return true;
        }
        return false;
    }

    public final ShelfInfo getCurShelfInfo() {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null) {
            return interfaceC1162704ZyZk1.getValue();
        }
        return null;
    }

    public final boolean interceptAddPage() {
        List<ShelfCardInfo> list;
        ShelfInfo shelfInfo;
        ShelfInfo shelfInfo2 = this.shelfInfoTemp;
        if (shelfInfo2 == null || (list = shelfInfo2.b) == null || list.size() <= 0) {
            return false;
        }
        ShelfInfo shelfInfo3 = this.shelfInfoTemp;
        if ((shelfInfo3 == null || !shelfInfo3.LJ()) && ((shelfInfo = this.shelfInfoTemp) == null || !shelfInfo.LIZLLL())) {
            return false;
        }
        return true;
    }

    public final void setShelfInfoTemp(ShelfInfo shelfInfo) {
        this.shelfInfoTemp = shelfInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorShelfContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    public final void copyShelfInfoTemp(ShelfInfo shelfInfo) {
        Intrinsics.checkNotNullParameter(shelfInfo, "shelfInfo");
        this.shelfInfoTemp = ShelfInfo.LIZ(shelfInfo, null, null, false, null, null, null, 1048575);
        this.initShelfInfo = ShelfInfo.LIZ(shelfInfo, null, null, false, null, null, null, 1048575);
    }

    public final Map<String, String> getCustomMap(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("jumpToOtherPageQuery");
        if (jSONObjectOptJSONObject != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() > 0) {
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("custom_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)));
            }
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public final void saveShelf(Function1<? super ShelfInfo, Unit> function1) {
        ShelfInfo shelfInfo = this.shelfInfoTemp;
        if (shelfInfo != null) {
            if (shelfInfo.b != null && (!r0.isEmpty())) {
                modifyShelf$default(this, shelfInfo, false, function1, null, 10, null);
                return;
            } else {
                offShelf$default(this, null, new ALambdaS861S0100000_30(function1, (Function1<? super ShareLiveResultModel, Unit>) 598), 1, null);
                return;
            }
        }
        offShelf$default(this, null, new ALambdaS861S0100000_30(function1, (Function1<? super ShareLiveResultModel, Unit>) 599), 1, null);
    }

    public final void copyShelfInfoTemp(String appId) {
        String str;
        ShelfInfo shelfInfoLIZ;
        ShelfMicroAppInfo shelfMicroAppInfo;
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (this.shelfInfoTemp != null) {
            return;
        }
        ShelfInfo curShelfInfo = getCurShelfInfo();
        ShelfInfo shelfInfoLIZ2 = null;
        if (curShelfInfo != null && (shelfMicroAppInfo = curShelfInfo.a) != null) {
            str = shelfMicroAppInfo.a;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, appId)) {
            shelfInfoLIZ = ShelfInfo.LIZ(curShelfInfo, null, null, false, null, null, null, 1048575);
        } else {
            shelfInfoLIZ = null;
        }
        this.shelfInfoTemp = shelfInfoLIZ;
        if (shelfInfoLIZ != null) {
            shelfInfoLIZ2 = ShelfInfo.LIZ(shelfInfoLIZ, null, null, false, null, null, null, 1048575);
        }
        this.initShelfInfo = shelfInfoLIZ2;
    }

    public final C1470260oFp getPageConfig(String page) {
        boolean z;
        List<ShelfCardInfo> list;
        List<ShelfCardInfo> list2;
        Intrinsics.checkNotNullParameter(page, "page");
        ShelfInfo shelfInfo = this.shelfInfoTemp;
        Object obj = null;
        if (shelfInfo != null && (list2 = shelfInfo.b) != null) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (KtExtensionKt.LIZ(page, ((ShelfCardInfo) next).LJJIJIIJI())) {
                    obj = next;
                    break;
                }
            }
        }
        int size = 0;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        ShelfInfo shelfInfo2 = this.shelfInfoTemp;
        if (shelfInfo2 != null && (list = shelfInfo2.b) != null) {
            size = list.size();
        }
        return new C1470260oFp(z, size, !Intrinsics.areEqual(this.shelfInfoTemp, this.initShelfInfo), C1470590oGM.LIZ.getValue().LJIILJJIL(), getOpenPlatformContext().f);
    }

    public void onOffShelfSuccess(Function0<Unit> function0) {
        String str;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk12;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        C268930AZc.LIZJ("AnchorShelfContextService", "onOffShelfSuccess");
        if (function0 != null) {
            function0.invoke();
        }
        RxBus rxBusLIZJ = RxBus.LIZJ();
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk12 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk12.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
            str = "";
        }
        rxBusLIZJ.LIZ(new C1463170o4O(str, ReloadPanelType.FROM_CAHCE, false, false, 12));
        RxBus.LIZJ().LIZ(new Object() { // from class: X.0oFr
        });
        C1462200o2p c1462200o2pLIZ2 = C1461930o2O.LIZ();
        if (c1462200o2pLIZ2 != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ2.Zk1()) != null) {
            interfaceC1162704ZyZk1.setValue(null);
        }
    }

    public final void setShelfInfoTemp(PresetCardList presetCardList) {
        List<ShelfCardInfo> listLIZ;
        ShelfMicroAppInfo shelfMicroAppInfoLIZIZ = null;
        if (presetCardList != null) {
            shelfMicroAppInfoLIZIZ = presetCardList.LIZIZ(getOpenPlatformContext().LJ());
            listLIZ = presetCardList.LIZ(getOpenPlatformContext().LJ());
        } else {
            listLIZ = null;
        }
        this.shelfInfoTemp = new ShelfInfo(shelfMicroAppInfoLIZIZ, listLIZ, 0L, 0L, 0L, 0, ShelfInfo.MountType.UnsetMount.getValue(), null, null, null, null, 0, 0, null, null, null, false, null, null, null);
    }

    public final void onMountPage(Bundle extraData) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        String string = extraData.getString("mount_params");
        try {
            objCreateFailure = new JSONObject(string);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min6.she.anc58", "omoupag", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject == null) {
            SafetyGuard.ensureNotReachHere("ttlive_miniapp_monitor", null, new Throwable("onMountPage, mountParamsStr = " + string));
            MiniAppMonitor.LIZ(MiniAppMonitor.ExceptionType.Mount, "mountParamsStr is invalid");
            C268930AZc.LIZIZ("AnchorShelfContextService", "onMountPage, mountParamsStr = " + string, null);
            return;
        }
        C268930AZc.LIZJ("AnchorShelfContextService", "onMountPage, mountParams = " + jSONObject);
        Context context = getOpenPlatformContext().b;
        String strOptString = jSONObject.optString("snapshotPath");
        if (strOptString == null) {
            strOptString = "";
        }
        C1471950oIY.LIZIZ(context, strOptString, AFLambdaS388S0000000_30.get$arr$(204), new ALambdaS346S0300000_30(this, jSONObject, extraData, 0), true);
    }

    public final void openShelfDisplayPage(ShelfInfo shelfInfo, String str) {
        CommonShelfDisplayDialog commonAnchorShelfDisplayDialog;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            if (C1654106Sy.LIZ.getValue().booleanValue()) {
                str = "more_btn_panel";
            } else {
                str = "operate_panel";
            }
        }
        if (C1469960oFL.LIZJ(shelfInfo)) {
            commonAnchorShelfDisplayDialog = new CoexistAnchorShelfDisplayDialog();
        } else {
            commonAnchorShelfDisplayDialog = new CommonAnchorShelfDisplayDialog();
        }
        Bundle bundle = new Bundle();
        bundle.putString("click_source", str);
        commonAnchorShelfDisplayDialog.setArguments(bundle);
        Context context = getOpenPlatformContext().b;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        commonAnchorShelfDisplayDialog.show((FragmentActivity) context);
    }

    public final void putCardOnShelf(ExplainCardSettingsInfo explainCardSettingsInfo, Function0<Unit> function0) {
        List listPlus;
        Intrinsics.checkNotNullParameter(explainCardSettingsInfo, "explainCardSettingsInfo");
        ShelfInfo shelfInfo = this.shelfInfoTemp;
        if (shelfInfo == null) {
            this.shelfInfoTemp = explainCardSettingsInfo.LJIIIIZZ();
        } else {
            ShelfCardInfo shelfCardInfo = explainCardSettingsInfo.b;
            if (shelfCardInfo != null) {
                List<ShelfCardInfo> list = shelfInfo.b;
                if (list != null) {
                    listPlus = CollectionsKt___CollectionsKt.plus((Collection<? extends ShelfCardInfo>) list, shelfCardInfo);
                } else {
                    listPlus = null;
                }
                this.shelfInfoTemp = ShelfInfo.LIZ(shelfInfo, null, listPlus, false, null, null, null, 1048573);
            }
        }
        C1468710oDK.LJII((C1468710oDK) getOpenPlatformContext().LIZIZ(C1468710oDK.class), "update_anchor_btn_state");
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void saveCard(ExplainCardSettingsInfo explainCardSettingsInfo, JSONObject jSONObject) {
        String str;
        String schema;
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        MiniAppExplainCardApi miniAppExplainCardApi = (MiniAppExplainCardApi) C1474120oM3.LIZ().LIZ(MiniAppExplainCardApi.class);
        ShelfMicroAppInfo shelfMicroAppInfoLJFF = explainCardSettingsInfo.LJFF();
        String strLJJIJIIJI = null;
        if (shelfMicroAppInfoLJFF != null) {
            str = shelfMicroAppInfoLJFF.a;
        } else {
            str = null;
        }
        ShelfCardInfo shelfCardInfo = explainCardSettingsInfo.b;
        if (shelfCardInfo != null) {
            schema = shelfCardInfo.getSchema();
        } else {
            schema = null;
        }
        ShelfCardInfo shelfCardInfo2 = explainCardSettingsInfo.b;
        if (shelfCardInfo2 != null) {
            strLJJIJIIJI = shelfCardInfo2.LJJIJIIJI();
        }
        Observable<C12M5<GetPresetCardResponse>> presetCard = miniAppExplainCardApi.getPresetCard(str, schema, strLJJIJIIJI, true);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = presetCard.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30(jSONObject, this, explainCardSettingsInfo, 35), 404), new AConsumerS117S0100000_30((Function1) AFLambdaS371S0000000_16.get$arr$(5), 404));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
    }

    public final void takeCardOffFromShelf(String page, Function0<Unit> function0) {
        List<ShelfCardInfo> list;
        Intrinsics.checkNotNullParameter(page, "page");
        ShelfInfo shelfInfo = this.shelfInfoTemp;
        if (shelfInfo != null && (list = shelfInfo.b) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                ShelfInfo shelfInfoLIZ = null;
                List listMinus = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (KtExtensionKt.LIZ(page, ((ShelfCardInfo) next).LJJIJIIJI())) {
                    if (next != null) {
                        ShelfInfo shelfInfo2 = this.shelfInfoTemp;
                        if (shelfInfo2 != null) {
                            List<ShelfCardInfo> list2 = shelfInfo2.b;
                            if (list2 != null) {
                                listMinus = CollectionsKt___CollectionsKt.minus(list2, next);
                            }
                            shelfInfoLIZ = ShelfInfo.LIZ(shelfInfo2, null, listMinus, false, null, null, null, 1048573);
                        }
                        this.shelfInfoTemp = shelfInfoLIZ;
                    }
                }
            }
        }
        C1468710oDK.LJII((C1468710oDK) getOpenPlatformContext().LIZIZ(C1468710oDK.class), "update_anchor_btn_state");
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final ShelfInfo updateAnchorLiveStatus(int i, ShelfInfo shelfInfo) {
        String str;
        String str2;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        Intrinsics.checkNotNullParameter(shelfInfo, "shelfInfo");
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        ShelfMicroAppInfo shelfMicroAppInfoLIZ = null;
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (shelfMicroAppInfo = value.a) != null) {
            str = shelfMicroAppInfo.a;
        } else {
            str = null;
        }
        ShelfMicroAppInfo shelfMicroAppInfo2 = shelfInfo.a;
        if (shelfMicroAppInfo2 != null) {
            str2 = shelfMicroAppInfo2.a;
        } else {
            str2 = null;
        }
        if (!Intrinsics.areEqual(str, str2)) {
            ShelfMicroAppInfo shelfMicroAppInfo3 = shelfInfo.a;
            if (shelfMicroAppInfo3 != null) {
                shelfMicroAppInfoLIZ = ShelfMicroAppInfo.LIZ(shelfMicroAppInfo3, null, i, 47);
            }
        } else {
            shelfMicroAppInfoLIZ = shelfInfo.a;
        }
        return ShelfInfo.LIZ(shelfInfo, shelfMicroAppInfoLIZ, null, false, null, null, null, 1048574);
    }

    public void onModifyShelfSuccess(ShelfInfo shelfInfo, Function1<? super ShelfInfo, Unit> function1, boolean z) {
        String str;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        Intrinsics.checkNotNullParameter(shelfInfo, "shelfInfo");
        C268930AZc.LIZJ("AnchorShelfContextService", "onModifyShelfSuccess");
        if (function1 != null) {
            function1.invoke(shelfInfo);
        }
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null) {
            interfaceC1162704ZyZk1.setValue(ShelfInfo.LIZ(shelfInfo, null, null, false, null, null, null, 1048575));
        }
        List<ShelfCardInfo> list = shelfInfo.b;
        if (list != null) {
            for (ShelfCardInfo shelfCardInfo : list) {
                if (shelfCardInfo.LJIJJLI()) {
                    ((AnchorMiniAppAppLogContextService) getOpenPlatformContext().LIZIZ(AnchorMiniAppAppLogContextService.class)).reportPageShelfAuditResult(shelfCardInfo);
                }
            }
        }
        RxBus rxBusLIZJ = RxBus.LIZJ();
        ShelfMicroAppInfo shelfMicroAppInfo = shelfInfo.a;
        if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
            str = "";
        }
        rxBusLIZJ.LIZ(new C1463170o4O(str, ReloadPanelType.FROM_CAHCE, true, false, 8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onOffShelfSuccess$default(AnchorShelfContextService anchorShelfContextService, Function0 function0, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                function0 = null;
            }
            anchorShelfContextService.onOffShelfSuccess(function0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onOffShelfSuccess");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void offShelf$default(AnchorShelfContextService anchorShelfContextService, String str, Function0 function0, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = "";
            }
            if ((i & 2) != 0) {
                function0 = null;
            }
            anchorShelfContextService.offShelf(str, function0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: offShelf");
    }

    public static /* synthetic */ void openShelfManagementPage$default(AnchorShelfContextService anchorShelfContextService, ShelfInfo shelfInfo, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                shelfInfo = anchorShelfContextService.shelfInfoTemp;
            }
            if ((i & 2) != 0) {
                str = null;
            }
            anchorShelfContextService.openShelfManagementPage(shelfInfo, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openShelfManagementPage");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void putCardOnShelf$default(AnchorShelfContextService anchorShelfContextService, ExplainCardSettingsInfo explainCardSettingsInfo, Function0 function0, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                function0 = null;
            }
            anchorShelfContextService.putCardOnShelf(explainCardSettingsInfo, function0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: putCardOnShelf");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void takeCardOffFromShelf$default(AnchorShelfContextService anchorShelfContextService, String str, Function0 function0, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                function0 = null;
            }
            anchorShelfContextService.takeCardOffFromShelf(str, function0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: takeCardOffFromShelf");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onModifyShelfSuccess$default(AnchorShelfContextService anchorShelfContextService, ShelfInfo shelfInfo, Function1 function1, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                function1 = null;
            }
            if ((i & 4) != 0) {
                z = false;
            }
            anchorShelfContextService.onModifyShelfSuccess(shelfInfo, function1, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onModifyShelfSuccess");
    }

    public static /* synthetic */ void openChoosePage$default(AnchorShelfContextService anchorShelfContextService, String str, String str2, InterfaceC1462190o2o interfaceC1462190o2o, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                interfaceC1462190o2o = null;
            }
            anchorShelfContextService.openChoosePage(str, str2, interfaceC1462190o2o);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openChoosePage");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void modifyShelf$default(AnchorShelfContextService anchorShelfContextService, ShelfInfo shelfInfo, boolean z, Function1 function1, Function0 function0, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                function1 = null;
            }
            if ((i & 8) != 0) {
                function0 = null;
            }
            anchorShelfContextService.modifyShelf(shelfInfo, z, function1, function0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: modifyShelf");
    }
}
