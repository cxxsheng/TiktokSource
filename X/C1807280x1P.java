package X;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendDataFetchListenerWrapper;
import com.bytedance.bdp.appbase.service.protocol.share.ShareParamHelper;
import com.bytedance.bdp.appbase.service.protocol.share.ShareService;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.bdp.appbase.service.protocol.share.entity.ShareAppMessageEntity;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.signature.SignatureContextService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x1P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1807280x1P extends AbstractC1807250x1M {
    public final List<String> LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1807280x1P(final IApiRuntime apiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(apiRuntime, apiInfoEntity) { // from class: X.0x1M
            public final BdpAppContext LIZ;

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) throws JSONException {
                String str;
                String str2;
                String str3;
                JSONObject jsonObjectCustomField;
                String strOptString;
                C1807260x1N c1807260x1N = new C1807260x1N(apiInvokeInfo);
                C1807280x1P c1807280x1P = (C1807280x1P) this;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                String str4 = c1807260x1N.LIZ;
                JSONObject jSONObject = c1807260x1N.LJIILLIIL;
                String str5 = c1807260x1N.LJIIIIZZ;
                if (CollectionsKt___CollectionsKt.contains(c1807280x1P.LIZIZ, str4)) {
                    c1807280x1P.callbackData(ApiCallbackData.Builder.createFail(c1807280x1P.getApiName(), String.format("channel %s is not supported", str4), 21122, 22, "D").build());
                    return;
                }
                if ((Intrinsics.areEqual(c1807260x1N.LIZIZ, "menu") || Intrinsics.areEqual(c1807260x1N.LIZIZ, "quick_share") || Intrinsics.areEqual(c1807260x1N.LIZIZ, "quick_share_more")) && jSONObject != null && jSONObject.optInt("isDefaultShare") == 1) {
                    str = "platform";
                    str5 = "";
                } else {
                    str = "cp";
                }
                SignatureContextService signatureContextService = (SignatureContextService) c1807280x1P.LIZ.getService(SignatureContextService.class);
                if (str5 == null) {
                    str2 = "";
                } else {
                    str2 = str5;
                }
                signatureContextService.requestGenerateSchemaSign(str2);
                String str6 = c1807260x1N.LIZIZ;
                if (Intrinsics.areEqual(str6, "menu") || Intrinsics.areEqual(str6, "quick_share") || Intrinsics.areEqual(str6, "quick_share_more") || Intrinsics.areEqual(str6, "rewardVideo") || Intrinsics.areEqual(str6, "button")) {
                    BdpAppContext bdpAppContext = c1807280x1P.LIZ;
                    if (str4 == null) {
                        str3 = "";
                    } else {
                        str3 = str4;
                    }
                    InnerEventHelper.mpShareClickRequest(bdpAppContext, str3, c1807260x1N.LIZIZ, str, c1807260x1N.LJIILIIL);
                }
                SchemaInfo schemeInfo = c1807280x1P.LIZ.getAppInfo().getSchemeInfo();
                if (schemeInfo != null && (jsonObjectCustomField = schemeInfo.getJsonObjectCustomField(MiPushMessage.KEY_EXTRA)) != null && (strOptString = jsonObjectCustomField.optString("extra_game_launch_from")) != null && jSONObject != null) {
                    jSONObject.put("extra_game_launch_from", strOptString);
                }
                ShareService shareService = (ShareService) c1807280x1P.LIZ.getService(ShareService.class);
                String str7 = c1807260x1N.LIZIZ;
                String str8 = c1807260x1N.LIZJ;
                String str9 = c1807260x1N.LIZLLL;
                String str10 = c1807260x1N.LJ;
                String str11 = c1807260x1N.LJI;
                String str12 = c1807260x1N.LJII;
                String str13 = c1807260x1N.LJIIJ;
                String str14 = c1807260x1N.LJIIJJI;
                Boolean bool = c1807260x1N.LJIIL;
                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.withShareTicket");
                boolean zBooleanValue = bool.booleanValue();
                Integer num = c1807260x1N.LJFF;
                if (num == null) {
                    num = 0;
                }
                int iIntValue = num.intValue();
                JSONArray jSONArray = c1807260x1N.LJIILIIL;
                JSONObject jSONObjectCompatibleWithExtra = ShareParamHelper.INSTANCE.compatibleWithExtra(jSONObject);
                JSONObject jSONObject2 = c1807260x1N.LJIILJJIL;
                JSONObject jSONObject3 = c1807260x1N.LJIILL;
                String str15 = c1807260x1N.LJIIIZ;
                if (str15 == null) {
                    str15 = "";
                }
                shareService.shareAppMessageV2(new ShareAppMessageEntity(str4, str7, str, str8, str9, str10, str11, str12, str5, str13, str14, zBooleanValue, iIntValue, jSONArray, jSONObjectCompatibleWithExtra, jSONObject2, jSONObject3, str15), apiInvokeInfo.getJsonParams().toString(), new ExtendDataFetchListenerWrapper<SandboxJsonObject, ShareAppMsgError>(str4) { // from class: X.0JGw
                    public final /* synthetic */ String LIZJ;

                    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.helper.callback.ExtendDataFetchListenerWrapper, com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                    public final void onCommonError(ExtendDataFetchResult<SandboxJsonObject, ShareAppMsgError> operateResult) {
                        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                        if (operateResult.isUserCancelError()) {
                            this.LIZIZ.callbackFailCancel();
                        } else {
                            super.onCommonError(operateResult);
                        }
                    }

                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                    public final void onSuccess(Object obj) {
                        SandboxJsonObject data = (SandboxJsonObject) obj;
                        Intrinsics.checkNotNullParameter(data, "data");
                        data.remove("share_num");
                        data.remove("share_type");
                        data.remove("to_user_id");
                        data.remove("to_sec_user_id");
                        data.remove("is_friendlist_shown");
                        this.LIZIZ.callbackOk(data);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this.LIZIZ);
                        this.LIZJ = str4;
                    }

                    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                    public final void onBusinessError(Enum r8, ExtendDataFetchResult operateResult) {
                        ShareAppMsgError failType = (ShareAppMsgError) r8;
                        Intrinsics.checkNotNullParameter(failType, "failType");
                        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                        int i = C493520JGx.LIZ[failType.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    this.LIZIZ.callbackUnknownError("onBusinessError unknown biz error");
                                    return;
                                } else {
                                    C1807280x1P c1807280x1P2 = this.LIZIZ;
                                    c1807280x1P2.callbackData(ApiCallbackData.Builder.createFail(c1807280x1P2.getApiName(), "user has no permission", 21113, 13, "U").build());
                                    return;
                                }
                            }
                            C1807280x1P c1807280x1P3 = this.LIZIZ;
                            c1807280x1P3.callbackData(ApiCallbackData.Builder.createFail(c1807280x1P3.getApiName(), "share permission forbidden", 21111, 11, "D").build());
                            return;
                        }
                        C1807280x1P c1807280x1P4 = this.LIZIZ;
                        c1807280x1P4.callbackData(ApiCallbackData.Builder.createFail(c1807280x1P4.getApiName(), String.format("permission denied,channel: %s", this.LIZJ), 21101, 1, "D").build());
                    }
                });
            }

            {
                super(apiRuntime, apiInfoEntity);
                this.LIZ = apiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{UGCMonitor.TYPE_VIDEO, "anchor", "live_anchor"});
    }
}
