package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cnj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030000cnj extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1030000cnj(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "asyncGoodsEditInfo";
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Unit] */
    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Object objCreateFailure;
        AnchorTransData anchorTransData;
        String string;
        UrlModel urlModel;
        boolean booleanValue;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive asyncGoodsEditInfo, params:");
            sb.append(params);
            ALog.i("EcomAnchorInfo", StringBuilderCache.release(sb));
            AnchorTransData anchorTransData2 = null;
            if (params.optInt("is_mark_anchor") == 1) {
                try {
                    String strOptString = params.optString("spu_id");
                    String strOptString2 = params.optString(MiPushMessage.KEY_TITLE);
                    String strOptString3 = params.optString("anchor_icon");
                    JSONObject jSONObject = new JSONObject();
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0) {
                        jSONObject.put("anchor_id", strOptString);
                    }
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0) {
                        int type = AnchorBusinessType.EC_MARK_ANCHOR.getTYPE();
                        Context context = getContext();
                        if (context != null) {
                            string = context.getString(R.string.__res_0x7f112993);
                        } else {
                            string = null;
                        }
                        Intrinsics.checkNotNull(strOptString3);
                        if (strOptString3.length() > 0) {
                            urlModel = new UrlModel();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(strOptString3);
                            urlModel.setUrlList(arrayList);
                            urlModel.setWidth(Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W));
                            urlModel.setHeight(Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W));
                        } else {
                            urlModel = null;
                        }
                        anchorTransData = new AnchorTransData("user_click", type, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strOptString2, string, 1, strOptString, urlModel, null);
                    } else {
                        anchorTransData = null;
                    }
                    objCreateFailure = new C16YH(anchorTransData);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.com2.AsyncGoodsEditInfoMethod", "getMarkAnchorEvent", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    String message = thM1869exceptionOrNullimpl.getMessage();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getMarkAnchorEvent onFailure: ");
                    sb2.append(message);
                    ALog.e("EcomAnchorInfo", StringBuilderCache.release(sb2));
                }
                C16YH c16yh = new C16YH(null);
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = c16yh;
                }
                EventBusWrapper.post(objCreateFailure);
            } else {
                try {
                    booleanValue = SettingsManager.getInstance().getBooleanValue("enable_async_goods_edit_info_opt", true);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ab.asy20", "enaasgooediopt", "java/lang/Throwable", ProfileManager.VERSION);
                    booleanValue = false;
                }
                if (booleanValue) {
                    try {
                        String strOptString4 = params.optString("draftId");
                        String strOptString5 = params.optString(MiPushMessage.KEY_TITLE);
                        String strOptString6 = params.optString("product_id");
                        JSONObject jSONObjectOptJSONObject = params.optJSONObject("anchor_extra");
                        JSONObject jSONObject2 = new JSONObject();
                        Intrinsics.checkNotNull(strOptString4);
                        if (strOptString4.length() > 0) {
                            jSONObject2.put("shop_draft_id", strOptString4);
                        }
                        if (jSONObjectOptJSONObject != null) {
                            jSONObject2.put("anchor_extra", jSONObjectOptJSONObject);
                        }
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                        if (C207000kD.LIZ()) {
                            Intrinsics.checkNotNull(strOptString4);
                            if (strOptString4.length() > 0 && StringExtKt.isNotNullOrEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2)) {
                                anchorTransData2 = new AnchorTransData("user_click", AnchorBusinessType.SHOP.getTYPE(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, strOptString5, "", 1, strOptString6, null, null);
                            }
                            EventBusWrapper.postSticky(new C1030040cnn(anchorTransData2));
                        } else {
                            Intrinsics.checkNotNull(strOptString4);
                            if (strOptString4.length() > 0 && StringExtKt.isNotNullOrEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2)) {
                                anchorTransData2 = new AnchorTransData("user_click", AnchorBusinessType.SHOP.getTYPE(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, strOptString5, "", 1, strOptString6, null, null);
                            }
                            EventBusWrapper.post(new C16YH(anchorTransData2));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com2.AsyncGoodsEditInfoMethod", "constructEventAndPostOpt", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("receive asyncGoodsEditInfo, ConstructEventAndPostOpt Exception: ");
                        sb3.append(e);
                        ALog.e("EcomAnchorInfo", StringBuilderCache.release(sb3));
                    }
                } else {
                    String strOptString7 = params.optString("draftId");
                    String strOptString8 = params.optString(MiPushMessage.KEY_TITLE);
                    HashMap map = new HashMap();
                    map.put("shop_draft_id", strOptString7);
                    if (C207000kD.LIZ()) {
                        Intrinsics.checkNotNull(strOptString7);
                        if (strOptString7.length() > 0) {
                            int type2 = AnchorBusinessType.SHOP.getTYPE();
                            String json = GsonProtectorUtils.toJson(new Gson(), map);
                            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                            anchorTransData2 = new AnchorTransData("user_click", type2, json, strOptString8, "", 1, "", null, null);
                        }
                        EventBusWrapper.postSticky(new C1030040cnn(anchorTransData2));
                    } else {
                        Intrinsics.checkNotNull(strOptString7);
                        if (strOptString7.length() != 0) {
                            int type3 = AnchorBusinessType.SHOP.getTYPE();
                            String json2 = GsonProtectorUtils.toJson(new Gson(), map);
                            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
                            anchorTransData2 = new AnchorTransData("user_click", type3, json2, strOptString8, "", 1, "", null, null);
                        }
                        EventBusWrapper.post(new C16YH(anchorTransData2));
                    }
                }
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
