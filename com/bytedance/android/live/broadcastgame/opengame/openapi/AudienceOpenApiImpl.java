package com.bytedance.android.live.broadcastgame.opengame.openapi;

import X.C1466010o8y;
import X.C1466110o98;
import X.C1474340oMP;
import X.C1474650oMu;
import X.InterfaceC1466200o9H;
import X.InterfaceC1474630oMs;
import X.InterfaceC1474990oNS;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudExecutor;
import com.bytedance.android.live.broadcastgame.opengame.openapi.AddToFavoriteMethod;
import com.bytedance.android.live.broadcastgame.opengame.openapi.AudienceOpenApiImpl;
import com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod;
import com.bytedance.android.live.broadcastgame.opengame.openapi.FollowStatusMethod;
import com.bytedance.android.live.broadcastgame.opengame.openapi.IsFavoriteGameMethod;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Queue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AudienceOpenApiImpl extends C1474340oMP {
    public final PluginContext LJII;
    public final C1466010o8y LJIIIIZZ;

    @Override // X.C1474340oMP, X.InterfaceC1476480oPr
    public final void LIZ(InterfaceC1474630oMs component, final C1474650oMu param) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(param, "param");
        super.LIZ(component, param);
        if (this.LJIIIIZZ != null) {
            LIZJ(component, "sendMessageToAnchor", new BaseStatefulMethod.Provider() { // from class: X.0o9R
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    AudienceOpenApiImpl audienceOpenApiImpl = this.a;
                    return new BaseOpenMethod<JSONObject>(audienceOpenApiImpl.LJII, audienceOpenApiImpl.LJIIIIZZ, (Queue) ((LinkedHashMap) audienceOpenApiImpl.LJI).get("sendMessageToAnchor")) { // from class: X.0o9N
                        public final C1466010o8y h;

                        @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                        public final String getMethodName() {
                            return "sendMessageToAnchor";
                        }

                        @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                        public final void LJIIIZ(JSONObject jSONObject, CallContext context) {
                            Disposable disposableSubscribe;
                            JSONObject param2 = jSONObject;
                            Intrinsics.checkNotNullParameter(param2, "param");
                            Intrinsics.checkNotNullParameter(context, "context");
                            String data = param2.optString("message");
                            C1466010o8y c1466010o8y = this.h;
                            Intrinsics.checkNotNull(data);
                            c1466010o8y.getClass();
                            Intrinsics.checkNotNullParameter(data, "data");
                            Observable<C1466150o9C> observableLJFF = c1466010o8y.LJFF.LJFF(new C1466130o9A(c1466010o8y.LJ.getId(), c1466010o8y.LIZIZ, c1466010o8y.LIZJ, data));
                            if (observableLJFF != null && (disposableSubscribe = observableLJFF.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 579), 274), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 580), 274))) != null) {
                                LJIIIIZZ(disposableSubscribe);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(pluginContext, queue);
                            Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                            Intrinsics.checkNotNullParameter(messageChanel, "messageChanel");
                            this.h = messageChanel;
                        }
                    };
                }
            });
            LIZJ(component, "getSelfCommentCountDuringPluginRunning", new BaseStatefulMethod.Provider() { // from class: X.0o9S
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    AudienceOpenApiImpl audienceOpenApiImpl = this.a;
                    return new BaseOpenMethod<Object>(audienceOpenApiImpl.LJII, audienceOpenApiImpl.LJIIIIZZ, (Queue) ((LinkedHashMap) audienceOpenApiImpl.LJI).get("getSelfCommentCountDuringPluginRunning")) { // from class: X.0o9O
                        public final C1466010o8y h;

                        @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                        public final String getMethodName() {
                            return "getSelfCommentCountDuringPluginRunning";
                        }

                        @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                        public final void LJIIIZ(Object params, CallContext context) throws JSONException {
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(context, "context");
                            String str = LivePluginProperties.LIVE_OPEN_AUDIENCE_COMMENT_COUNT.LIZ().get(String.valueOf(this.h.LIZJ));
                            if (str != null) {
                                try {
                                    int iOptInt = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str).optInt("count", 0);
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("commentCount", iOptInt);
                                    LJIIZILJ(jSONObject);
                                    if (Unit.INSTANCE != null) {
                                        return;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.ope9.get124", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("commentCount", 0);
                            LJIIZILJ(jSONObject2);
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
        LIZJ(component, "isFollowingAnchor", new BaseStatefulMethod.Provider() { // from class: X.0o9m
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                AudienceOpenApiImpl audienceOpenApiImpl = this.a;
                return new FollowStatusMethod(audienceOpenApiImpl.LJII, param, (Queue) ((LinkedHashMap) audienceOpenApiImpl.LJI).get("isFollowingAnchor"));
            }
        });
        LIZJ(component, "isFavoriteGame", new BaseStatefulMethod.Provider() { // from class: X.0o9n
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                AudienceOpenApiImpl audienceOpenApiImpl = this.a;
                return new IsFavoriteGameMethod(audienceOpenApiImpl.LJII, param, (Queue) ((LinkedHashMap) audienceOpenApiImpl.LJI).get("isFavoriteGame"));
            }
        });
        LIZJ(component, "addToFavorites", new BaseStatefulMethod.Provider() { // from class: X.0o9o
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                AudienceOpenApiImpl audienceOpenApiImpl = this.a;
                return new AddToFavoriteMethod(audienceOpenApiImpl.LJII, param.LIZ, (Queue) ((LinkedHashMap) audienceOpenApiImpl.LJI).get("addToFavorites"));
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceOpenApiImpl(PluginContext pluginContext, InterfaceC1474990oNS networkExecutor, CloudExecutor cloudExecutor) {
        C1466010o8y c1466010o8y;
        Observable observableLIZ;
        Disposable disposableSubscribe;
        super(pluginContext, networkExecutor, cloudExecutor);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(networkExecutor, "networkExecutor");
        Intrinsics.checkNotNullParameter(cloudExecutor, "cloudExecutor");
        this.LJII = pluginContext;
        InterfaceC1466200o9H messageChannel = pluginContext.getMessageChannel();
        if (messageChannel instanceof C1466010o8y) {
            c1466010o8y = (C1466010o8y) messageChannel;
        } else {
            c1466010o8y = null;
        }
        this.LJIIIIZZ = c1466010o8y;
        InterfaceC1466200o9H messageChannel2 = pluginContext.getMessageChannel();
        if (messageChannel2 != null && (observableLIZ = messageChannel2.LIZ(C1466110o98.class)) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 553), 252), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(59), 252))) != null) {
            this.LIZ.LIZ(disposableSubscribe);
        }
    }
}
