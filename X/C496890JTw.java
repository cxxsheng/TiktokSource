package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.account.AccountHelper;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.im.ImService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinConversationCallback;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JTw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496890JTw extends AbstractC496850JTs {
    public final String LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C496890JTw(final IApiRuntime sandboxAppApiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(sandboxAppApiRuntime, apiInfoEntity) { // from class: X.0JTs
            public final BdpAppContext LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v0, types: [X.0JTv, com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinConversationCallback] */
            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
                final BdpUserInfo bdpUserInfo;
                final C496860JTt c496860JTt = new C496860JTt(apiInvokeInfo);
                ApiCallbackData apiCallbackData = c496860JTt.LIZ;
                if (apiCallbackData != null) {
                    callbackData(apiCallbackData);
                    return;
                }
                final C496890JTw c496890JTw = (C496890JTw) this;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                String appId = c496890JTw.LIZ.getAppInfo().getAppId();
                if (appId == null || (bdpUserInfo = AccountHelper.INSTANCE.getUserInfo(appId)) == null) {
                    bdpUserInfo = new BdpUserInfo();
                }
                if (!bdpUserInfo.isLogin) {
                    c496890JTw.callbackHostNotLoginError();
                    return;
                }
                String str = c496860JTt.LIZJ;
                Intrinsics.checkNotNullExpressionValue(str, "paramParser.group_name");
                Boolean bool = c496860JTt.LIZLLL;
                Intrinsics.checkNotNullExpressionValue(bool, "paramParser.is_in_conversation");
                boolean zBooleanValue = bool.booleanValue();
                final ?? r7 = new JoinConversationCallback() { // from class: X.0JTv
                    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinConversationCallback
                    public final void onSuccess() {
                        c496890JTw.callbackOk();
                    }

                    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinConversationCallback
                    public final void onFail(JSONObject data, JoinConversationCallback.Type failType) throws JSONException {
                        Intrinsics.checkNotNullParameter(data, "data");
                        Intrinsics.checkNotNullParameter(failType, "failType");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("data", data);
                        String strOptString = data.optString("err_tips");
                        switch (C1CFM.LIZ[failType.ordinal()]) {
                            case 1:
                                C496890JTw c496890JTw2 = c496890JTw;
                                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject(jSONObject);
                                ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(c496890JTw2.getApiName(), "joinChat request failed", 21100, 1, "U");
                                builderCreateFail.responseData(sandboxJsonObject);
                                c496890JTw2.callbackData(builderCreateFail.build());
                                break;
                            case 2:
                                C496890JTw c496890JTw3 = c496890JTw;
                                SandboxJsonObject sandboxJsonObject2 = new SandboxJsonObject(jSONObject);
                                ApiCallbackData.Builder builderCreateFail2 = ApiCallbackData.Builder.createFail(c496890JTw3.getApiName(), "Group is full", 21101, 2, "U");
                                builderCreateFail2.responseData(sandboxJsonObject2);
                                c496890JTw3.callbackData(builderCreateFail2.build());
                                break;
                            case 3:
                                C496890JTw c496890JTw4 = c496890JTw;
                                SandboxJsonObject sandboxJsonObject3 = new SandboxJsonObject(jSONObject);
                                ApiCallbackData.Builder builderCreateFail3 = ApiCallbackData.Builder.createFail(c496890JTw4.getApiName(), "Jump group fail", 21103, 4, "F");
                                builderCreateFail3.responseData(sandboxJsonObject3);
                                c496890JTw4.callbackData(builderCreateFail3.build());
                                break;
                            case 4:
                                C496890JTw c496890JTw5 = c496890JTw;
                                SandboxJsonObject sandboxJsonObject4 = new SandboxJsonObject(jSONObject);
                                ApiCallbackData.Builder builderCreateFail4 = ApiCallbackData.Builder.createFail(c496890JTw5.getApiName(), "User is not authenticated", 21102, 3, "U");
                                builderCreateFail4.responseData(sandboxJsonObject4);
                                c496890JTw5.callbackData(builderCreateFail4.build());
                                break;
                            case 5:
                                C496890JTw c496890JTw6 = c496890JTw;
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data);
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "data.toString()");
                                c496890JTw6.callbackInternalError(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                break;
                            case 6:
                                C496890JTw c496890JTw7 = c496890JTw;
                                SandboxJsonObject sandboxJsonObject5 = new SandboxJsonObject(jSONObject);
                                ApiCallbackData.Builder builderCreateFail5 = ApiCallbackData.Builder.createFail(c496890JTw7.getApiName(), String.format("%s", strOptString), 21107, 5, "F");
                                builderCreateFail5.responseData(sandboxJsonObject5);
                                c496890JTw7.callbackData(builderCreateFail5.build());
                                break;
                        }
                        BdpLogger.i(c496890JTw.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data));
                    }
                };
                final ImService imService = (ImService) c496890JTw.LIZ.getService(ImService.class);
                if (zBooleanValue) {
                    String str2 = c496860JTt.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(str2, "paramParser.conversation_short_id");
                    if (imService.joinConversation(str2, r7, bdpUserInfo)) {
                        return;
                    }
                    c496890JTw.callbackFeatureNotSupport();
                    return;
                }
                BasicUiService basicUiService = (BasicUiService) c496890JTw.LIZ.getService(BasicUiService.class);
                BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                builder.setTitle("加入群聊");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("加入 ");
                sb.append(str);
                sb.append(" 群");
                builder.setContent(StringBuilderCache.release(sb));
                builder.showCancel(true);
                builder.cancelable(true);
                builder.setCancelText("取消");
                builder.setConfirmText("确认加入");
                BdpModalConfig modalConfig = builder.build();
                Intrinsics.checkNotNullExpressionValue(modalConfig, "modalConfig");
                basicUiService.showModal(modalConfig, new BdpShowModalCallback() { // from class: X.0JTu
                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onConfirmClickWithContent(String str3) {
                        BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str3);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onShow() {
                        BdpShowModalCallback.CC.$default$onShow(this);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final void onCancelClick() {
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d(c496890JTw.LIZIZ, "click cancel");
                        }
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final void onConfirmClick() {
                        ImService imService2 = imService;
                        String str3 = c496860JTt.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(str3, "paramParser.conversation_short_id");
                        if (!imService2.joinConversation(str3, r7, bdpUserInfo)) {
                            c496890JTw.callbackFeatureNotSupport();
                        }
                    }
                });
            }

            {
                super(sandboxAppApiRuntime, apiInfoEntity);
                this.LIZ = sandboxAppApiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = "JoinAwemeConversationApiHandler";
    }
}
