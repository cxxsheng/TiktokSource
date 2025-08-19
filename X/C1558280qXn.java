package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.AbsOpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.commercialize.feed.loki.LokiXBridgeMethodServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.ILokiXBridgeMethodService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0qXn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558280qXn extends AbstractC1506330pC0 {
    public final String a;
    public IBridgeMethod.Access b;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.b = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1558280qXn(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "openSchema";
        this.b = IBridgeMethod.Access.PROTECT;
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(final JSONObject params, final InterfaceC537170KvI iReturn) throws NumberFormatException {
        JSONObject jSONObject;
        View viewRealView;
        IKitViewService kitView;
        ILokiXBridgeMethodService iLokiXBridgeMethodServiceLIZLLL;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C1567870qnG c1567870qnG = (C1567870qnG) getContextProviderFactory().provideInstance(C1567870qnG.class);
        if (c1567870qnG != null && c1567870qnG.LIZ()) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILokiXBridgeMethodService.class, false);
            if (serviceFromMap != null) {
                iLokiXBridgeMethodServiceLIZLLL = (ILokiXBridgeMethodService) serviceFromMap;
            } else {
                iLokiXBridgeMethodServiceLIZLLL = LokiXBridgeMethodServiceImpl.LIZLLL();
            }
            iLokiXBridgeMethodServiceLIZLLL.LIZ(getContextProviderFactory(), params, iReturn);
            return;
        }
        final String strOptString = params.optString("reactId");
        final String strOptString2 = params.optString("schema");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObjectOptJSONObject == null || (jSONObject = jSONObjectOptJSONObject.optJSONObject("btm_params")) == null) {
            jSONObject = new JSONObject();
        }
        String strOptString3 = jSONObject.optString("btm");
        if (strOptString3 != null && strOptString3.length() != 0) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("bcm");
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmModel btmModel = new BtmModel();
            btmModel.setBtm(strOptString3);
            IBulletContainer kitContainerApi = getKitContainerApi();
            if (kitContainerApi != null && (kitView = kitContainerApi.getKitView()) != null) {
                viewRealView = kitView.realView();
            } else {
                viewRealView = null;
            }
            PageFinder pageFinderVia = PageFinder.via(viewRealView);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            btmModel.setPageFinder(pageFinderVia);
            btmModel.setBcm(BcmParams.Companion.fromJSON(jSONObjectOptJSONObject2));
            btmModel.setUseTopPageWhenNotFindPage(true);
            String strCreateJumpSourceBtmTokenForJSB = btmSDK.createJumpSourceBtmTokenForJSB(btmModel);
            if (strCreateJumpSourceBtmTokenForJSB != null && strCreateJumpSourceBtmTokenForJSB.length() != 0) {
                Uri.Builder builderBuildUpon = Uri.parse(strOptString2).buildUpon();
                builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmTokenForJSB);
                strOptString2 = builderBuildUpon.build().toString();
            }
        }
        int i = C1170070gRe.LIZ[getHybridType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    iReturn.onFailed(-1, "hybrid type invalid");
                    return;
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "OpenSchemaMethod_openSchemaRN");
                transmitHandler.post(new Runnable() { // from class: X.0qXp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Activity activityById;
                        String strReplace$default;
                        IBulletService iBulletServiceCreateIBulletServicebyMonsterPlugin = BulletService.createIBulletServicebyMonsterPlugin(false);
                        if (iBulletServiceCreateIBulletServicebyMonsterPlugin != null) {
                            String str = strOptString;
                            if (str == null) {
                                str = "";
                            }
                            activityById = iBulletServiceCreateIBulletServicebyMonsterPlugin.getActivityById(str);
                        } else {
                            activityById = null;
                        }
                        if (!TextUtils.isEmpty(strOptString2) && activityById != null) {
                            String str2 = strOptString2;
                            if (str2 != null && StringsKt__StringsJVMKt.startsWith$default(str2, "aweme://live/", false, 2, null)) {
                                Uri uri = Uri.parse(strOptString2);
                                String queryParameter = uri.getQueryParameter("room_id");
                                String queryParameter2 = uri.getQueryParameter("user_id");
                                if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2)) {
                                    iReturn.onFailed(-1, "");
                                    return;
                                } else {
                                    C1558360qXv.LIZIZ(activityById, StringsKt__StringsJVMKt.replace$default(strOptString2, "aweme:", "sslocal:", false, 4, (Object) null), null);
                                    iReturn.onSuccess(new JSONObject());
                                    return;
                                }
                            }
                            if (C0BA6.LIZ(strOptString2)) {
                                if (LiveOuterService.LLLLLLIL().getLive().openLiveRecordBySchema(strOptString2)) {
                                    iReturn.onSuccess(new JSONObject());
                                    return;
                                } else {
                                    iReturn.onFailed(-1, "");
                                    return;
                                }
                            }
                            if (C21613419bV.LIZ(null, strOptString2)) {
                                iReturn.onSuccess(new JSONObject());
                                return;
                            }
                            if (!this.LIZJ(activityById, strOptString2, params)) {
                                String str3 = strOptString2;
                                if (str3 != null) {
                                    strReplace$default = StringsKt__StringsJVMKt.replace$default(str3, "aweme", "sslocal", false, 4, (Object) null);
                                } else {
                                    strReplace$default = null;
                                }
                                if (!C1558360qXv.LIZIZ(activityById, strReplace$default, null)) {
                                    iReturn.onFailed(-1, "");
                                    return;
                                }
                            }
                            iReturn.onSuccess(new JSONObject());
                            return;
                        }
                        iReturn.onFailed(-1, "schema is not legal");
                    }
                });
                return;
            }
            LIZIZ(iReturn, strOptString2, params);
            return;
        }
        LIZIZ(iReturn, strOptString2, params);
    }

    public final boolean LIZJ(Context context, String str, JSONObject jSONObject) {
        Iterator<String> itKeys;
        if (str != null) {
            Uri uri = Uri.parse(str);
            if (StringsKt__StringsJVMKt.startsWith$default(str, "aweme://aweme/detaillist/", false, 2, null)) {
                if (Intrinsics.areEqual(uri.getQueryParameter("load_ecommerce_feed"), ProfileManager.VERSION)) {
                    C1027220cjF.LIZIZ().setECommerceListModel(str);
                } else if (Intrinsics.areEqual(uri.getQueryParameter("load_live_video_hybrid"), ProfileManager.VERSION)) {
                    C1027220cjF.LIZIZ().setCommerceHybridListModel(str);
                }
            }
        }
        if (jSONObject != null && jSONObject.optBoolean("has_extra")) {
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str);
            smartRouteBuildRoute.withCallback(new AbsOpenResultCallback() { // from class: X.0qXr
                @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                public final void onSuccess() {
                    booleanRef.element = true;
                }

                @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                public final void onFail(String str2, String str3) {
                    booleanRef.element = false;
                }
            });
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
            if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    smartRouteBuildRoute.withParam(next, jSONObjectOptJSONObject.optString(next));
                }
            }
            smartRouteBuildRoute.open();
            return booleanRef.element;
        }
        if (context instanceof Activity) {
            C2249061Cth.LIZLLL();
            return C2249061Cth.LJFF.LJI((Activity) context, str);
        }
        C2249061Cth.LIZLLL();
        return C2249061Cth.LJFF.LJIIJJI(null, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.InterfaceC537170KvI r17, java.lang.String r18, org.json.JSONObject r19) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1558280qXn.LIZIZ(X.0KvI, java.lang.String, org.json.JSONObject):void");
    }
}
