package com.bytedance.android.live.broadcastgame.opengame.openapi;

import X.C0ATZ;
import X.C1466130o9A;
import X.C1474340oMP;
import X.C1474650oMu;
import X.C267350ATa;
import X.InterfaceC1466200o9H;
import X.InterfaceC1474630oMs;
import X.InterfaceC1474990oNS;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudExecutor;
import com.bytedance.android.live.broadcastgame.opengame.message.AnchorGameMessageChannel;
import com.bytedance.android.live.broadcastgame.opengame.network.AnchorGameNetApi;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenGameApi;
import com.bytedance.android.live.broadcastgame.opengame.openapi.AnchorOpenApiImpl;
import com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod;
import com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethodUsingCryptData;
import com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo;
import com.bytedance.android.live.broadcastgame.opengame.openapi.UnSubscribeSpecifiedContentCommentMethod;
import com.bytedance.android.live.broadcastgame.opengame.openapi.UnSubscribeSpecifiedUserComment;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AnchorOpenApiImpl extends C1474340oMP {
    public final PluginContext LJII;
    public final AnchorGameMessageChannel LJIIIIZZ;

    @Override // X.C1474340oMP, X.InterfaceC1476480oPr
    public final void LIZ(InterfaceC1474630oMs component, final C1474650oMu param) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(param, "param");
        super.LIZ(component, param);
        final AnchorGameMessageChannel anchorGameMessageChannel = this.LJIIIIZZ;
        if (anchorGameMessageChannel != null) {
            LIZJ(component, "sendMessageToAudiences", new BaseStatefulMethod.Provider() { // from class: X.0o9Q
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    AnchorOpenApiImpl anchorOpenApiImpl = this.a;
                    return new BaseOpenMethod<JSONObject>(anchorOpenApiImpl.LJII, anchorGameMessageChannel, (Queue) ((LinkedHashMap) anchorOpenApiImpl.LJI).get("sendMessageToAudiences")) { // from class: X.0o9M
                        public final AnchorGameMessageChannel h;

                        @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                        public final String getMethodName() {
                            return "sendMessageToAudiences";
                        }

                        @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                        public final void LJIIIZ(JSONObject jSONObject, CallContext context) {
                            String string;
                            long j;
                            Disposable disposableSubscribe;
                            JSONObject param2 = jSONObject;
                            Intrinsics.checkNotNullParameter(param2, "param");
                            Intrinsics.checkNotNullParameter(context, "context");
                            String sendTye = param2.optString("timeliness");
                            JSONArray jSONArrayOptJSONArray = param2.optJSONArray("openUIDs");
                            String message = param2.optString("message");
                            AnchorGameMessageChannel anchorGameMessageChannel2 = this.h;
                            Intrinsics.checkNotNull(message);
                            Intrinsics.checkNotNull(sendTye);
                            if (jSONArrayOptJSONArray != null) {
                                string = jSONArrayOptJSONArray.toString();
                            } else {
                                string = null;
                            }
                            anchorGameMessageChannel2.getClass();
                            Intrinsics.checkNotNullParameter(message, "message");
                            Intrinsics.checkNotNullParameter(sendTye, "sendTye");
                            C1466030o90 c1466030o90 = anchorGameMessageChannel2.LJIIIIZZ;
                            String str = anchorGameMessageChannel2.LIZLLL;
                            long j2 = anchorGameMessageChannel2.LJFF;
                            long andIncrement = anchorGameMessageChannel2.LJIIIZ.LIZIZ.getAndIncrement();
                            long j3 = anchorGameMessageChannel2.LJIIIZ.LIZ;
                            if (Intrinsics.areEqual(sendTye, "follow_av_stream")) {
                                j = 2;
                            } else {
                                j = 1;
                            }
                            Observable<C1466150o9C> observableLJFF = c1466030o90.LJFF(new C1466110o98(j2, andIncrement, str, message, string, j3, j));
                            if (observableLJFF != null && (disposableSubscribe = observableLJFF.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 551), 260), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 552), 260))) != null) {
                                LJIIIIZZ(disposableSubscribe);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(pluginContext, queue);
                            Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                            Intrinsics.checkNotNullParameter(messageChannel, "messageChannel");
                            this.h = messageChannel;
                        }
                    };
                }
            });
        }
        LIZJ(component, "subscribeSpecifiedContentComment", new BaseStatefulMethod.Provider() { // from class: X.0oJl
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                AnchorOpenApiImpl anchorOpenApiImpl = this.a;
                return new BaseOpenMethodUsingCryptData<JSONObject>(anchorOpenApiImpl.LJII, param, (Queue) ((LinkedHashMap) anchorOpenApiImpl.LJI).get("subscribeSpecifiedContentComment")) { // from class: X.0oLt
                    public final C1474650oMu j;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "subscribeSpecifiedContentComment";
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(Object obj, CallContext context) throws JSONException {
                        JSONObject params = (JSONObject) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        JSONArray jSONArrayOptJSONArray = params.optJSONArray("keyWordList");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                            Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                            AnchorGameNetApi anchorGameNetApi = (AnchorGameNetApi) C1458540nwv.LIZ().LIZ(AnchorGameNetApi.class);
                            C1474650oMu c1474650oMu = this.j;
                            String str = c1474650oMu.LIZ;
                            long j = c1474650oMu.LIZIZ;
                            String string = jSONArrayOptJSONArray.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            Disposable disposableSubscribe = anchorGameNetApi.subscribeSpecifiedContentComment(str, j, string).compose(new C1431050nEa(this.b, "/webcast/openapi/comment/subscribe/keyword/")).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 588), 280), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 589), 280));
                            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                            LJIIIIZZ(disposableSubscribe);
                            return;
                        }
                        LJIILIIL(OpenApiErrorInfo.INCORRECT_PARAMS, null);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, param.LIZ, param.LIZIZ, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.j = param;
                    }
                };
            }
        });
        LIZJ(component, "unsubscribeAllSpecifiedContentComment", new BaseStatefulMethod.Provider() { // from class: X.0oJm
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                AnchorOpenApiImpl anchorOpenApiImpl = this.a;
                return new UnSubscribeSpecifiedContentCommentMethod(anchorOpenApiImpl.LJII, param, (Queue) ((LinkedHashMap) anchorOpenApiImpl.LJI).get("unsubscribeAllSpecifiedContentComment"));
            }
        });
        LIZJ(component, "subscribeSpecifiedUserComment", new BaseStatefulMethod.Provider() { // from class: X.0oJn
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                AnchorOpenApiImpl anchorOpenApiImpl = this.a;
                return new BaseOpenMethodUsingCryptData<JSONObject>(anchorOpenApiImpl.LJII, param, (Queue) ((LinkedHashMap) anchorOpenApiImpl.LJI).get("subscribeSpecifiedUserComment")) { // from class: X.0oLu
                    public final C1474650oMu j;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "subscribeSpecifiedUserComment";
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(Object obj, CallContext context) throws JSONException {
                        JSONObject params = (JSONObject) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        JSONArray jSONArrayOptJSONArray = params.optJSONArray("openUIDList");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                            Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                            AnchorGameNetApi anchorGameNetApi = (AnchorGameNetApi) C1458540nwv.LIZ().LIZ(AnchorGameNetApi.class);
                            C1474650oMu c1474650oMu = this.j;
                            String str = c1474650oMu.LIZ;
                            long j = c1474650oMu.LIZIZ;
                            String string = jSONArrayOptJSONArray.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            Disposable disposableSubscribe = anchorGameNetApi.subscribeSpecifiedUserComment(str, j, string).compose(new C1431050nEa(this.b, "/webcast/openapi/comment/subscribe/spec_user/")).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 590), 281), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 591), 281));
                            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                            LJIIIIZZ(disposableSubscribe);
                            return;
                        }
                        LJIILIIL(OpenApiErrorInfo.INCORRECT_PARAMS, null);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, param.LIZ, param.LIZIZ, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.j = param;
                    }
                };
            }
        });
        LIZJ(component, "unsubscribeAllSpecifiedUserComment", new BaseStatefulMethod.Provider() { // from class: X.0oJo
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                AnchorOpenApiImpl anchorOpenApiImpl = this.a;
                return new UnSubscribeSpecifiedUserComment(anchorOpenApiImpl.LJII, param, (Queue) ((LinkedHashMap) anchorOpenApiImpl.LJI).get("unsubscribeAllSpecifiedUserComment"));
            }
        });
        LIZJ(component, "subscribeAudiencesFollowAction", new BaseStatefulMethod.Provider() { // from class: X.0oJp
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                AnchorOpenApiImpl anchorOpenApiImpl = this.a;
                return new BaseOpenMethodUsingCryptData<JSONObject>(anchorOpenApiImpl.LJII, param, (Queue) ((LinkedHashMap) anchorOpenApiImpl.LJI).get("unsubscribeAllSpecifiedUserComment")) { // from class: X.0oLs
                    public final C1474650oMu j;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "subscribeAudiencesFollowAction";
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(Object params, CallContext context) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                        AnchorGameNetApi anchorGameNetApi = (AnchorGameNetApi) C1458540nwv.LIZ().LIZ(AnchorGameNetApi.class);
                        C1474650oMu c1474650oMu = this.j;
                        Disposable disposableSubscribe = anchorGameNetApi.subscribeAudienceFollowAction(c1474650oMu.LIZ, c1474650oMu.LIZIZ).compose(new C1431050nEa(this.b, "/webcast/openapi/follow/subscribe/")).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 586), 279), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 587), 279));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        LJIIIIZZ(disposableSubscribe);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, param.LIZ, param.LIZIZ, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.j = param;
                    }
                };
            }
        });
        LIZJ(component, "unsubscribeAudiencesFollowAction", new BaseStatefulMethod.Provider() { // from class: X.0oJq
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                AnchorOpenApiImpl anchorOpenApiImpl = this.a;
                return new BaseOpenMethod<JSONObject>(anchorOpenApiImpl.LJII, param, (Queue) ((LinkedHashMap) anchorOpenApiImpl.LJI).get("unsubscribeAllSpecifiedUserComment")) { // from class: X.0oLr
                    public final C1474650oMu h;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "unsubscribeAudiencesFollowAction";
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject params, CallContext context) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                        AnchorGameNetApi anchorGameNetApi = (AnchorGameNetApi) C1458540nwv.LIZ().LIZ(AnchorGameNetApi.class);
                        C1474650oMu c1474650oMu = this.h;
                        Disposable disposableSubscribe = anchorGameNetApi.unSubscribeAudienceFollowAction(c1474650oMu.LIZ, c1474650oMu.LIZIZ).compose(new C1431050nEa(this.b, "/webcast/openapi/follow/unsubscribe/")).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 593), 279), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 594), 279));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        LJIIIIZZ(disposableSubscribe);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.h = param;
                    }
                };
            }
        });
        LIZJ(component, "showAllAudienceCornerMark", new BaseStatefulMethod.Provider() { // from class: X.0oJr
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                AnchorOpenApiImpl anchorOpenApiImpl = this.a;
                return new BaseOpenMethodUsingCryptData<JSONObject>(anchorOpenApiImpl.LJII, param, (Queue) ((LinkedHashMap) anchorOpenApiImpl.LJI).get("showAllAudienceCornerMark")) { // from class: X.0oLw
                    public final C1474650oMu j;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "showAllAudienceCornerMark";
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(Object params, CallContext context) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                        AnchorGameNetApi anchorGameNetApi = (AnchorGameNetApi) C1458540nwv.LIZ().LIZ(AnchorGameNetApi.class);
                        C1474650oMu c1474650oMu = this.j;
                        Disposable disposableSubscribe = anchorGameNetApi.showAllAudienceCornerMark(c1474650oMu.LIZ, c1474650oMu.LIZIZ).compose(new C1431050nEa(this.b, "/webcast/openapi/corner_mark/reach/all/")).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 581), 278), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 582), 278));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        LJIIIIZZ(disposableSubscribe);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, param.LIZ, param.LIZIZ, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.j = param;
                    }
                };
            }
        });
        LIZJ(component, "showSpecifiedAudienceCornerMark", new BaseStatefulMethod.Provider() { // from class: X.0oJs
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                AnchorOpenApiImpl anchorOpenApiImpl = this.a;
                return new BaseOpenMethodUsingCryptData<JSONObject>(anchorOpenApiImpl.LJII, param, (Queue) ((LinkedHashMap) anchorOpenApiImpl.LJI).get("showSpecifiedAudienceCornerMark")) { // from class: X.0oLv
                    public final C1474650oMu j;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "showSpecifiedAudienceCornerMark";
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(Object obj, CallContext context) throws JSONException {
                        JSONObject params = (JSONObject) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        JSONArray jSONArrayOptJSONArray = params.optJSONArray("openUIDList");
                        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                            LJIILIIL(OpenApiErrorInfo.INCORRECT_PARAMS, null);
                        }
                        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                        AnchorGameNetApi anchorGameNetApi = (AnchorGameNetApi) C1458540nwv.LIZ().LIZ(AnchorGameNetApi.class);
                        C1474650oMu c1474650oMu = this.j;
                        String str = c1474650oMu.LIZ;
                        long j = c1474650oMu.LIZIZ;
                        String string = jSONArrayOptJSONArray.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        Disposable disposableSubscribe = anchorGameNetApi.showSpecifyAudienceCornerMark(str, j, string).compose(new C1431050nEa(this.b, "/webcast/openapi/corner_mark/reach/spec/")).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 584), 278), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 585), 278));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        LJIIIIZZ(disposableSubscribe);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, param.LIZ, param.LIZIZ, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.j = param;
                    }
                };
            }
        });
        LIZJ(component, "inviteLiveUser", new BaseStatefulMethod.Provider() { // from class: X.0oJf
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                AnchorOpenApiImpl anchorOpenApiImpl = this.a;
                PluginContext pluginContext = anchorOpenApiImpl.LJII;
                C1474650oMu c1474650oMu = param;
                return new BaseOpenMethod<JSONObject>(pluginContext, c1474650oMu.LIZ, c1474650oMu.LIZIZ, (Queue) ((LinkedHashMap) anchorOpenApiImpl.LJI).get("inviteLiveUser")) { // from class: X.0oLP
                    public final String h;
                    public final long i;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "inviteLiveUser";
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject jSONObject, CallContext context) {
                        JSONObject params = jSONObject;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        String strOptString = params.optString("openIds", "[]");
                        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                        OpenGameApi openGameApi = (OpenGameApi) C1458540nwv.LIZ().LIZ(OpenGameApi.class);
                        String str = this.h;
                        long j = this.i;
                        Intrinsics.checkNotNull(strOptString);
                        Disposable disposableSubscribe = openGameApi.inviteLiveUser(str, j, strOptString).compose(new C1431060nEb(this.b, "/webcast/openapi/linkmic/invite/", null)).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS889S0100000_5(this, 17), 271), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 606), 271));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        LJIIIIZZ(disposableSubscribe);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        this.h = appId;
                        this.i = j;
                    }
                };
            }
        });
        LIZJ(component, "kickOffMic", new BaseStatefulMethod.Provider() { // from class: X.0oJg
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                AnchorOpenApiImpl anchorOpenApiImpl = this.a;
                PluginContext pluginContext = anchorOpenApiImpl.LJII;
                C1474650oMu c1474650oMu = param;
                return new BaseOpenMethod<JSONObject>(pluginContext, c1474650oMu.LIZ, c1474650oMu.LIZIZ, (Queue) ((LinkedHashMap) anchorOpenApiImpl.LJI).get("kickOffMic")) { // from class: X.0oLQ
                    public final String h;
                    public final long i;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "kickOffMic";
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject jSONObject, CallContext context) {
                        JSONObject params = jSONObject;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        String strOptString = params.optString("openIds", "[]");
                        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                        OpenGameApi openGameApi = (OpenGameApi) C1458540nwv.LIZ().LIZ(OpenGameApi.class);
                        String str = this.h;
                        long j = this.i;
                        Intrinsics.checkNotNull(strOptString);
                        Disposable disposableSubscribe = openGameApi.kickOutUser(str, j, strOptString).compose(new C1431060nEb(this.b, "/webcast/openapi/linkmic/kickout/", null)).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS889S0100000_5(this, 18), 272), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 607), 272));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        LJIIIIZZ(disposableSubscribe);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        this.h = appId;
                        this.i = j;
                    }
                };
            }
        });
        LIZJ(component, "disableLiveCamera", new BaseStatefulMethod.Provider() { // from class: X.0oJh
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                AnchorOpenApiImpl anchorOpenApiImpl = this.a;
                PluginContext pluginContext = anchorOpenApiImpl.LJII;
                C1474650oMu c1474650oMu = param;
                return new BaseOpenMethod<JSONObject>(pluginContext, c1474650oMu.LIZ, c1474650oMu.LIZIZ, (Queue) ((LinkedHashMap) anchorOpenApiImpl.LJI).get("disableLiveCamera")) { // from class: X.0oLS
                    public final String h;
                    public final long i;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "disableLiveCamera";
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject jSONObject, CallContext context) {
                        JSONObject params = jSONObject;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        String strOptString = params.optString("openIds", "[]");
                        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                        OpenGameApi openGameApi = (OpenGameApi) C1458540nwv.LIZ().LIZ(OpenGameApi.class);
                        String str = this.h;
                        long j = this.i;
                        Intrinsics.checkNotNull(strOptString);
                        Disposable disposableSubscribe = openGameApi.operateUserCamera(str, j, strOptString, 2).compose(new C1431060nEb(this.b, "/webcast/openapi/linkmic/camera/disable/", "disable")).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS889S0100000_5(this, 13), 267), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 602), 267));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        LJIIIIZZ(disposableSubscribe);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        this.h = appId;
                        this.i = j;
                    }
                };
            }
        });
        LIZJ(component, "enableLiveCamera", new BaseStatefulMethod.Provider() { // from class: X.0oJi
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                AnchorOpenApiImpl anchorOpenApiImpl = this.a;
                PluginContext pluginContext = anchorOpenApiImpl.LJII;
                C1474650oMu c1474650oMu = param;
                return new BaseOpenMethod<JSONObject>(pluginContext, c1474650oMu.LIZ, c1474650oMu.LIZIZ, (Queue) ((LinkedHashMap) anchorOpenApiImpl.LJI).get("enableLiveCamera")) { // from class: X.0oLR
                    public final String h;
                    public final long i;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "enableLiveCamera";
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject jSONObject, CallContext context) {
                        JSONObject params = jSONObject;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        String strOptString = params.optString("openIds", "[]");
                        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                        OpenGameApi openGameApi = (OpenGameApi) C1458540nwv.LIZ().LIZ(OpenGameApi.class);
                        String str = this.h;
                        long j = this.i;
                        Intrinsics.checkNotNull(strOptString);
                        Disposable disposableSubscribe = openGameApi.operateUserCamera(str, j, strOptString, 1).compose(new C1431060nEb(this.b, "/webcast/openapi/linkmic/camera/disable/", "enable")).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS889S0100000_5(this, 15), 269), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 604), 269));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        LJIIIIZZ(disposableSubscribe);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        this.h = appId;
                        this.i = j;
                    }
                };
            }
        });
        LIZJ(component, "disableLiveMic", new BaseStatefulMethod.Provider() { // from class: X.0oJj
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                AnchorOpenApiImpl anchorOpenApiImpl = this.a;
                PluginContext pluginContext = anchorOpenApiImpl.LJII;
                C1474650oMu c1474650oMu = param;
                return new BaseOpenMethod<JSONObject>(pluginContext, c1474650oMu.LIZ, c1474650oMu.LIZIZ, (Queue) ((LinkedHashMap) anchorOpenApiImpl.LJI).get("disableLiveMic")) { // from class: X.0oLT
                    public final String h;
                    public final long i;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "disableLiveMic";
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject jSONObject, CallContext context) {
                        JSONObject params = jSONObject;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        String strOptString = params.optString("openIds", "[]");
                        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                        OpenGameApi openGameApi = (OpenGameApi) C1458540nwv.LIZ().LIZ(OpenGameApi.class);
                        String str = this.h;
                        long j = this.i;
                        Intrinsics.checkNotNull(strOptString);
                        Disposable disposableSubscribe = openGameApi.operateUserMicrophone(str, j, strOptString, 2).compose(new C1431060nEb(this.b, "/webcast/openapi/linkmic/microphone/disable/", "disable")).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS889S0100000_5(this, 14), 268), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 603), 268));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        LJIIIIZZ(disposableSubscribe);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        this.h = appId;
                        this.i = j;
                    }
                };
            }
        });
        LIZJ(component, "enableLiveMic", new BaseStatefulMethod.Provider() { // from class: X.0oJk
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                AnchorOpenApiImpl anchorOpenApiImpl = this.a;
                PluginContext pluginContext = anchorOpenApiImpl.LJII;
                C1474650oMu c1474650oMu = param;
                return new BaseOpenMethod<JSONObject>(pluginContext, c1474650oMu.LIZ, c1474650oMu.LIZIZ, (Queue) ((LinkedHashMap) anchorOpenApiImpl.LJI).get("enableLiveCamera")) { // from class: X.0oLU
                    public final String h;
                    public final long i;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "enableLiveMic";
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject jSONObject, CallContext context) {
                        JSONObject params = jSONObject;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        String strOptString = params.optString("openIds", "[]");
                        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                        OpenGameApi openGameApi = (OpenGameApi) C1458540nwv.LIZ().LIZ(OpenGameApi.class);
                        String str = this.h;
                        long j = this.i;
                        Intrinsics.checkNotNull(strOptString);
                        Disposable disposableSubscribe = openGameApi.operateUserMicrophone(str, j, strOptString, 1).compose(new C1431060nEb(this.b, "/webcast/openapi/linkmic/microphone/disable/", "enable")).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS889S0100000_5(this, 16), 270), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 605), 270));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        LJIIIIZZ(disposableSubscribe);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        this.h = appId;
                        this.i = j;
                    }
                };
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorOpenApiImpl(PluginContext pluginContext, InterfaceC1474990oNS networkExecutor, CloudExecutor cloudExecutor) {
        AnchorGameMessageChannel anchorGameMessageChannel;
        Observable observableLIZ;
        Disposable disposableSubscribe;
        Observable observableLIZ2;
        Disposable disposableSubscribe2;
        Observable observableLIZ3;
        Disposable disposableSubscribe3;
        super(pluginContext, networkExecutor, cloudExecutor);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(networkExecutor, "networkExecutor");
        Intrinsics.checkNotNullParameter(cloudExecutor, "cloudExecutor");
        this.LJII = pluginContext;
        InterfaceC1466200o9H messageChannel = pluginContext.getMessageChannel();
        if (messageChannel instanceof AnchorGameMessageChannel) {
            anchorGameMessageChannel = (AnchorGameMessageChannel) messageChannel;
        } else {
            anchorGameMessageChannel = null;
        }
        this.LJIIIIZZ = anchorGameMessageChannel;
        if (anchorGameMessageChannel != null && (observableLIZ3 = anchorGameMessageChannel.LIZ(C1466130o9A.class)) != null && (disposableSubscribe3 = observableLIZ3.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 548), 251), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(56), 251))) != null) {
            this.LIZ.LIZ(disposableSubscribe3);
        }
        InterfaceC1466200o9H messageChannel2 = pluginContext.getMessageChannel();
        if (messageChannel2 != null && (observableLIZ2 = messageChannel2.LIZ(C267350ATa.class)) != null && (disposableSubscribe2 = observableLIZ2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 549), 251), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(57), 251))) != null) {
            this.LIZ.LIZ(disposableSubscribe2);
        }
        if (anchorGameMessageChannel != null && (observableLIZ = anchorGameMessageChannel.LIZ(C0ATZ.class)) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 550), 251), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(58), 251))) != null) {
            this.LIZ.LIZ(disposableSubscribe);
        }
    }
}
