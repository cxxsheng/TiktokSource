package X;

import Y.AConsumerS117S0100000_30;
import Y.AOSubscribeS371S0200000_30;
import android.graphics.BitmapFactory;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.broadcastgame.opengame.LogLevel;
import com.bytedance.android.live.broadcastgame.opengame.auth.OpenBaseAuthService;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudExecutor;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenGameApi;
import com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod;
import com.bytedance.android.live.broadcastgame.opengame.openapi.CloudCallContainerMethod;
import com.bytedance.android.live.broadcastgame.opengame.openapi.GetCurrentUserInfoMethod;
import com.bytedance.android.live.broadcastgame.opengame.openapi.GetRoomInfoMethod;
import com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo;
import com.bytedance.android.live.broadcastgame.opengame.openapi.PayMethod;
import com.bytedance.android.live.broadcastgame.opengame.panel.PanelType;
import com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.broadcastgame.opengame.service.CloudGameService;
import com.bytedance.android.live.broadcastgame.opengame.sonicgame.SonicGamePlugin;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.lynx.api.IOpenLynxComponent;
import com.bytedance.android.live.profit.scoreboard.LinkMode;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.IGameCPCloudGameService;
import com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.LiveCloudGameCloseStatus;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.bdp.live.livecontainer.sonicgame.SettingCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oMP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1474340oMP implements InterfaceC1476480oPr {
    public final /* synthetic */ C1428370nAG LIZ;
    public final PluginContext LIZIZ;
    public final InterfaceC1474990oNS LIZJ;
    public final CloudExecutor LIZLLL;
    public final List<String> LJ;
    public final List<InterfaceC1474630oMs> LJFF;
    public final Map<String, Queue<Long>> LJI;

    @Override // X.InterfaceC1476480oPr
    public final void release() {
        ((ArrayList) this.LJ).clear();
        ((LinkedHashMap) this.LJI).clear();
        this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC1476480oPr
    public final void LIZIZ(IOpenLynxComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            component.LJ((String) it.next());
        }
        ((ArrayList) this.LJFF).remove(component);
    }

    @Override // X.InterfaceC1476480oPr
    public void LIZ(InterfaceC1474630oMs component, final C1474650oMu param) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(param, "param");
        LIZJ(component, "log", new BaseStatefulMethod.Provider() { // from class: X.0o9a
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new BaseOpenMethod<JSONObject>(this.a.LIZIZ) { // from class: X.0o9P
                    public static final Map<String, LogLevel> i;
                    public final InterfaceC1465790o8c h;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "log";
                    }

                    static {
                        LogLevel[] logLevelArrValues = LogLevel.values();
                        ArrayList arrayList = new ArrayList(logLevelArrValues.length);
                        for (LogLevel logLevel : logLevelArrValues) {
                            arrayList.add(TuplesKt.to(logLevel.name(), logLevel));
                        }
                        i = MapsKt__MapsKt.toMap(arrayList);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, null);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                        InterfaceC1465150o7a pluginDebugger = pluginContext.getPluginDebugger();
                        this.h = pluginDebugger instanceof InterfaceC1465790o8c ? (InterfaceC1465790o8c) pluginDebugger : null;
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject jSONObject, CallContext context) throws JSONException {
                        JSONObject params = jSONObject;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        String strOptString = params.optString("log");
                        LogLevel logLevel = i.get(params.optString("level"));
                        if (logLevel == null) {
                            logLevel = LogLevel.DEBUG;
                        }
                        InterfaceC1465790o8c interfaceC1465790o8c = this.h;
                        if (interfaceC1465790o8c != null) {
                            Intrinsics.checkNotNull(strOptString);
                            interfaceC1465790o8c.LIZ(strOptString, logLevel);
                        }
                        LJIIZILJ(null);
                    }
                };
            }
        });
        LIZJ(component, "getRoomInfo", new BaseStatefulMethod.Provider() { // from class: X.0oMI
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                PluginContext pluginContext = c1474340oMP.LIZIZ;
                C1474650oMu c1474650oMu = param;
                return new GetRoomInfoMethod(pluginContext, c1474650oMu.LIZ, c1474650oMu.LIZIZ, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("getRoomInfo"));
            }
        });
        LIZJ(component, "getUserInfo", new BaseStatefulMethod.Provider() { // from class: X.0oLz
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                PluginContext pluginContext = c1474340oMP.LIZIZ;
                C1474650oMu c1474650oMu = param;
                return new GetCurrentUserInfoMethod(pluginContext, c1474650oMu.LIZ, c1474650oMu.LIZIZ, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("getUserInfo"));
            }
        });
        LIZJ(component, "navigateTo", new BaseStatefulMethod.Provider() { // from class: X.0oMm
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                final PluginContext pluginContext = c1474340oMP.LIZIZ;
                final Queue queue = (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("navigateTo");
                return new BaseOpenMethod<C2015307oC>(pluginContext, queue) { // from class: X.0oMw
                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "navigateTo";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:14:0x005a A[PHI: r6
                      0x005a: PHI (r6v3 java.lang.String) = (r6v1 java.lang.String), (r6v4 java.lang.String), (r6v5 java.lang.String) binds: [B:27:0x00af, B:13:0x0058, B:25:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJIIIZ(X.C2015307oC r20, com.bytedance.ies.web.jsbridge2.CallContext r21) throws org.json.JSONException {
                        /*
                            r19 = this;
                            r3 = r20
                            X.07oC r3 = (X.C2015307oC) r3
                            java.lang.String r0 = "params"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                            java.lang.String r0 = "context"
                            r1 = r21
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            java.util.HashMap r2 = new java.util.HashMap
                            r2.<init>()
                            java.lang.String r0 = r3.LIZ()
                            android.net.Uri r6 = android.net.Uri.parse(r0)
                            java.lang.String r13 = r6.getQuery()
                            java.lang.String r5 = r6.getPath()
                            r4 = 2
                            r1 = 1
                            r12 = 0
                            r9 = 0
                            r3 = r19
                            if (r5 == 0) goto Lab
                            java.lang.String r0 = "index"
                            boolean r0 = kotlin.text.StringsKt.endsWith$default(r5, r0, r9, r4, r12)
                            if (r0 != r1) goto Lab
                            java.lang.String r5 = r6.getPath()
                            if (r5 == 0) goto La9
                            java.lang.String r7 = r6.getPath()
                            if (r7 == 0) goto La7
                            java.lang.String r8 = "/"
                            r11 = 6
                            r10 = r9
                            int r0 = kotlin.text.StringsKt.lastIndexOf$default(r7, r8, r9, r10, r11, r12)
                        L49:
                            java.lang.String r6 = r5.substring(r9, r0)
                            java.lang.String r0 = "substring(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
                        L52:
                            java.lang.String r0 = ""
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                            if (r0 == 0) goto L5f
                        L5a:
                            com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo.INCORRECT_PARAMS
                            r3.LJIILIIL(r0, r12)
                        L5f:
                            if (r13 == 0) goto Lb2
                            int r0 = r13.length()
                            if (r0 <= 0) goto Lb2
                            java.lang.String r0 = "&"
                            java.lang.String[] r14 = new java.lang.String[]{r0}
                            r17 = 6
                            r18 = 0
                            r15 = r9
                            r16 = r9
                            java.util.List r0 = kotlin.text.StringsKt.split$default(r13, r14, r15, r16, r17, r18)
                            java.util.Iterator r8 = r0.iterator()
                        L7c:
                            boolean r0 = r8.hasNext()
                            if (r0 == 0) goto Lb2
                            java.lang.Object r13 = r8.next()
                            java.lang.String r13 = (java.lang.String) r13
                            java.lang.String r0 = "="
                            java.lang.String[] r14 = new java.lang.String[]{r0}
                            r15 = r9
                            r16 = r9
                            java.util.List r7 = kotlin.text.StringsKt.split$default(r13, r14, r15, r16, r17, r18)
                            int r0 = r7.size()
                            if (r0 != r4) goto L7c
                            java.lang.Object r5 = r7.get(r9)
                            java.lang.Object r0 = r7.get(r1)
                            r2.put(r5, r0)
                            goto L7c
                        La7:
                            r0 = 0
                            goto L49
                        La9:
                            r6 = r12
                            goto L5a
                        Lab:
                            java.lang.String r6 = r6.getPath()
                            if (r6 == 0) goto L5a
                            goto L52
                        Lb2:
                            X.0oMv r0 = new X.0oMv
                            r0.<init>()
                            com.lynx.tasm.utils.UIThreadUtils.runOnUiThread(r0)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1474670oMw.LJIIIZ(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
                    }
                };
            }
        });
        LIZJ(component, "navigateBack", new BaseStatefulMethod.Provider() { // from class: X.0oMn
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                final PluginContext pluginContext = c1474340oMP.LIZIZ;
                final Queue queue = (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("navigateBack");
                return new BaseOpenMethod<C958670awg>(pluginContext, queue) { // from class: X.0oMo
                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "navigateBack";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(C958670awg c958670awg, CallContext context) {
                        C958670awg params = c958670awg;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS555S0200000_30(params, this, 38));
                    }
                };
            }
        });
        LIZJ(component, "showLoading", new BaseStatefulMethod.Provider() { // from class: X.0oMb
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                return new BaseOpenMethod<JSONObject>(c1474340oMP.LIZIZ, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("showLoading")) { // from class: X.0oN3
                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "showLoading";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject params, CallContext context) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        RxBus.LIZJ().LIZ(new C1474760oN5(0, this, new ALambdaS914S0100000_30(this, 583)));
                    }
                };
            }
        });
        LIZJ(component, "hideLoading", new BaseStatefulMethod.Provider() { // from class: X.0oMc
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                return new BaseOpenMethod<JSONObject>(c1474340oMP.LIZIZ, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("hideLoading")) { // from class: X.0oN4
                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "hideLoading";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject params, CallContext context) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        RxBus.LIZJ().LIZ(new C1474760oN5(8, this, new ALambdaS914S0100000_30(this, 568)));
                    }
                };
            }
        });
        LIZJ(component, "login", new BaseStatefulMethod.Provider() { // from class: X.0oMQ
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                return new C1475880oOt(c1474340oMP.LIZIZ, c1474340oMP.LIZLLL, param.LIZJ, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("login"));
            }
        });
        LIZJ(component, "request", new BaseStatefulMethod.Provider() { // from class: X.0oMR
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                return new C1475110oNe(c1474340oMP.LIZIZ, c1474340oMP.LIZJ, param.LIZLLL, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("request"));
            }
        });
        LIZJ(component, "payDiamonds", new BaseStatefulMethod.Provider() { // from class: X.0oMT
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                return new PayMethod(c1474340oMP.LIZIZ, param, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("payDiamonds"));
            }
        });
        LIZJ(component, "payDiamondsV3", new BaseStatefulMethod.Provider() { // from class: X.0oMU
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                return new C1475040oNX(c1474340oMP.LIZIZ, param, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("payDiamondsV3"));
            }
        });
        LIZJ(component, "drawOpenNickName", new BaseStatefulMethod.Provider() { // from class: X.0oMd
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                return new BaseOpenMethod<JSONObject>(c1474340oMP.LIZIZ, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("drawOpenNickName")) { // from class: X.0oN1
                    public Disposable h;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "drawOpenNickName";
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIJJI() {
                        super.LJIIJJI();
                        Disposable disposable = this.h;
                        if (disposable != null && !disposable.isDisposed()) {
                            disposable.dispose();
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject jSONObject, CallContext context) {
                        JSONObject params = jSONObject;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.h = Observable.create(new AOSubscribeS371S0200000_30(params, this, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 577), 273), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 578), 273));
                    }
                };
            }
        });
        LIZJ(component, "drawOpenAvatar", new BaseStatefulMethod.Provider() { // from class: X.0oMV
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                return new BaseOpenMethod<JSONObject>(c1474340oMP.LIZIZ, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("drawOpenAvatar")) { // from class: X.0oMx
                    public Disposable h;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "drawOpenAvatar";
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIJJI() {
                        super.LJIIJJI();
                        Disposable disposable = this.h;
                        if (disposable != null && !disposable.isDisposed()) {
                            disposable.dispose();
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject jSONObject, CallContext context) {
                        JSONObject params = jSONObject;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        String strOptString = params.optString("src");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        final String strLIZIZ = ((BootInfoService) this.b.getService(BootInfoService.class)).LIZIZ(strOptString);
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        C1465310o7q.LJFF("SecretOpenAvatarMethod", "src: ", strOptString, ", decryptSrc: ", strLIZIZ);
                        this.h = Observable.create(new ObservableOnSubscribe() { // from class: X.0oTw
                            @Override // io.reactivex.ObservableOnSubscribe
                            public final void subscribe(ObservableEmitter<JSONObject> it) throws JSONException, IOException {
                                Intrinsics.checkNotNullParameter(it, "it");
                                URLConnection uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(strLIZIZ));
                                Intrinsics.checkNotNull(uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection;
                                httpURLConnection.connect();
                                int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("response code: ");
                                sb.append(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
                                C1465310o7q.LJFF("SecretOpenAvatarMethod", StringBuilderCache.release(sb));
                                if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode / 100 == 2) {
                                    byte[] bArrLIZ = C1259750imI.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection));
                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                    options.inJustDecodeBounds = true;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrLIZ, 0, bArrLIZ.length, options);
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("data", Base64.encodeToString(bArrLIZ, 2));
                                    jSONObject2.put("width", options.outWidth);
                                    jSONObject2.put("height", options.outHeight);
                                    it.onNext(jSONObject2);
                                    it.onComplete();
                                    return;
                                }
                                it.onError(new NetworkErrorException(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode, "network error"));
                            }
                        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 575), 266), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 576), 266));
                    }
                };
            }
        });
        LIZJ(component, "checkIndividualPlayer", new BaseStatefulMethod.Provider() { // from class: X.0oMW
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                return new C1474420oMX(c1474340oMP.LIZIZ, param, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("checkIndividualPlayer"));
            }
        });
        LIZJ(component, "checkIntermediateIndividualPlayer", new BaseStatefulMethod.Provider() { // from class: X.0oMO
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                return new C1474320oMN(c1474340oMP.LIZIZ, param, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("checkIntermediateIndividualPlayer"));
            }
        });
        LIZJ(component, "switchScreen", new BaseStatefulMethod.Provider() { // from class: X.0oMe
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                return new BaseOpenMethod<JSONObject>(c1474340oMP.LIZIZ, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("switchScreen")) { // from class: X.0oNB
                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "switchScreen";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject jSONObject, CallContext context) throws JSONException {
                        SonicGamePlugin sonicGamePlugin;
                        JSONObject params = jSONObject;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        C1474860oNF c1474860oNF = PanelType.Companion;
                        String strOptString = params.optString("screenType");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        c1474860oNF.getClass();
                        for (PanelType panelType : PanelType.values()) {
                            if (Intrinsics.areEqual(strOptString, panelType.getType())) {
                                InterfaceC1465410o80 plugin = this.b.getPlugin();
                                if ((plugin instanceof SonicGamePlugin) && (sonicGamePlugin = (SonicGamePlugin) plugin) != null) {
                                    sonicGamePlugin.LJJIFFI(panelType, new ALambdaS503S0200000_30(context, this, 68), new ALambdaS914S0100000_30(this, 592));
                                    return;
                                } else {
                                    LJIILIIL(OpenApiErrorInfo.INTERNAL_ERROR, null);
                                    return;
                                }
                            }
                        }
                        LJIILIIL(OpenApiErrorInfo.INCORRECT_PARAMS, null);
                    }
                };
            }
        });
        LIZJ(component, "getScreenType", new BaseStatefulMethod.Provider() { // from class: X.0oMf
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                final PluginContext pluginContext = c1474340oMP.LIZIZ;
                final Queue queue = (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("getScreenType");
                return new BaseOpenMethod<JSONObject>(pluginContext, queue) { // from class: X.0oMg
                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "getScreenType";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject params, CallContext context) throws JSONException {
                        SonicGamePlugin sonicGamePlugin;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        InterfaceC1465410o80 plugin = this.b.getPlugin();
                        if ((plugin instanceof SonicGamePlugin) && (sonicGamePlugin = (SonicGamePlugin) plugin) != null) {
                            sonicGamePlugin.LJIJJ(new ALambdaS503S0200000_30(context, this, 66));
                        } else {
                            LJIILIIL(OpenApiErrorInfo.INTERNAL_ERROR, null);
                        }
                    }
                };
            }
        });
        LIZJ(component, "callContainer", new BaseStatefulMethod.Provider() { // from class: X.0oMS
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                return new CloudCallContainerMethod(c1474340oMP.LIZIZ, c1474340oMP.LIZLLL, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("callContainer"));
            }
        });
        LIZJ(component, "getUserInfoV2", new BaseStatefulMethod.Provider() { // from class: X.0oLc
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                PluginContext pluginContext = c1474340oMP.LIZIZ;
                C1474650oMu c1474650oMu = param;
                return new C1473820oLZ(pluginContext, c1474650oMu.LIZ, c1474650oMu.LIZIZ, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("getUserInfoV2"));
            }
        });
        LIZJ(component, "getSetting", new BaseStatefulMethod.Provider() { // from class: X.0oCi
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                return new BaseOpenMethod<JSONObject>(c1474340oMP.LIZIZ, param.LIZ, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("getSetting")) { // from class: X.0oCg
                    public final String h;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "getSetting";
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v3, types: [X.0oCh] */
                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject params, CallContext context) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        ((OpenBaseAuthService) this.b.getService(OpenBaseAuthService.class)).LIZ(this.h, new SettingCallback() { // from class: X.0oCh
                            @Override // com.bytedance.bdp.live.livecontainer.sonicgame.SettingCallback
                            public final void onFail(String errMsg) {
                                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                            }

                            @Override // com.bytedance.bdp.live.livecontainer.sonicgame.SettingCallback
                            public final void onStatus(String status, JSONObject data) {
                                Intrinsics.checkNotNullParameter(status, "status");
                                Intrinsics.checkNotNullParameter(data, "data");
                            }

                            @Override // com.bytedance.bdp.live.livecontainer.sonicgame.SettingCallback
                            public final void onSuccess(JSONObject result) throws JSONException {
                                Intrinsics.checkNotNullParameter(result, "result");
                                try {
                                    C1468310oCg c1468310oCg = this.LIZ;
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("authSetting", result);
                                    c1468310oCg.LJIIZILJ(jSONObject);
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.ope9.GetSettingMethod$call$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                                    LJIILJJIL(e);
                                }
                            }
                        });
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        this.h = appId;
                    }
                };
            }
        });
        LIZJ(component, "openSetting", new BaseStatefulMethod.Provider() { // from class: X.0oCp
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                return new BaseOpenMethod<JSONObject>(c1474340oMP.LIZIZ, param.LIZ, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("openSetting")) { // from class: X.0oCo
                    public final String h;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "openSetting";
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject params, CallContext context) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        ((OpenBaseAuthService) this.b.getService(OpenBaseAuthService.class)).LIZIZ(this.h, new SettingCallback() { // from class: X.0oCn
                            @Override // com.bytedance.bdp.live.livecontainer.sonicgame.SettingCallback
                            public final void onStatus(String status, JSONObject data) {
                                Intrinsics.checkNotNullParameter(status, "status");
                                Intrinsics.checkNotNullParameter(data, "data");
                            }

                            @Override // com.bytedance.bdp.live.livecontainer.sonicgame.SettingCallback
                            public final void onFail(String errMsg) throws JSONException {
                                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                                LJIILJJIL(new Throwable(errMsg));
                            }

                            @Override // com.bytedance.bdp.live.livecontainer.sonicgame.SettingCallback
                            public final void onSuccess(JSONObject result) throws JSONException {
                                Intrinsics.checkNotNullParameter(result, "result");
                                try {
                                    C1468390oCo c1468390oCo = this.LIZ;
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("authSetting", result);
                                    c1468390oCo.LJIIZILJ(jSONObject);
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.ope9.OpenSettingMethod$call$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                                    LJIILJJIL(e);
                                }
                            }
                        });
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        this.h = appId;
                    }
                };
            }
        });
        LIZJ(component, "getUserPropInfo", new BaseStatefulMethod.Provider() { // from class: X.0oLf
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                PluginContext pluginContext = c1474340oMP.LIZIZ;
                C1474650oMu c1474650oMu = param;
                return new BaseOpenMethod<JSONObject>(pluginContext, c1474650oMu.LIZ, c1474650oMu.LIZIZ, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("getUserPropInfo")) { // from class: X.0oLe
                    public final String h;
                    public final long i;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "getUserPropInfo";
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject jSONObject, CallContext context) throws JSONException {
                        String str;
                        JSONObject params = jSONObject;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("on call, params: ");
                        sb.append(params);
                        C1465310o7q.LJFF("GetUserPropInfoMethod", StringBuilderCache.release(sb));
                        String str2 = "[]";
                        String strOptString = params.optString("propIds", "[]");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        try {
                            JSONArray jSONArray = new JSONArray(strOptString);
                            JSONArray jSONArray2 = new JSONArray();
                            int length = jSONArray.length();
                            for (int i = 0; i < length; i++) {
                                Object obj = jSONArray.get(i);
                                if (obj instanceof String) {
                                    str = (String) obj;
                                } else {
                                    str = null;
                                }
                                jSONArray2.put(C918490Zts.LJI(str, 0L));
                            }
                            String string = jSONArray2.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            str2 = string;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.ope9.pro10.get94", "forpro4ids", "org/json/JSONException", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("format json error, propIds=");
                            sb2.append(strOptString);
                            C1465310o7q.LJIIJ("GetUserPropInfoMethod", StringBuilderCache.release(sb2));
                        }
                        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                        Disposable disposableSubscribe = ((OpenGameApi) C1458540nwv.LIZ().LIZ(OpenGameApi.class)).getUserPropInfo(this.h, this.i, str2).compose(new C1431060nEb(this.b, "/webcast/openapi/game_prop/player/query/", null)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS889S0100000_5(this, 20), 276), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 609), 276));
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
        LIZJ(component, "createPropUsageOrder", new BaseStatefulMethod.Provider() { // from class: X.0oLi
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                PluginContext pluginContext = c1474340oMP.LIZIZ;
                C1474650oMu c1474650oMu = param;
                return new BaseOpenMethod<JSONObject>(pluginContext, c1474650oMu.LIZ, c1474650oMu.LIZIZ, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("createPropUsageOrder")) { // from class: X.0oLh
                    public final String h;
                    public final long i;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "createPropUsageOrder";
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject jSONObject, CallContext context) {
                        JSONObject params = jSONObject;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("on call, params=");
                        sb.append(params);
                        C1465310o7q.LJFF("CreatePropUsageOrderMethod", StringBuilderCache.release(sb));
                        long jLJI = C918490Zts.LJI(params.optString("propId", "0"), 0L);
                        long jLJI2 = C918490Zts.LJI(params.optString("num", "0"), 0L);
                        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                        Disposable disposableSubscribe = ((OpenGameApi) C1458540nwv.LIZ().LIZ(OpenGameApi.class)).createPropUsageOrder(this.h, this.i, jLJI, jLJI2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(new C1431060nEb(this.b, "/webcast/openapi/game_prop/usage_order/create/", null)).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS889S0100000_5(this, 19), 275), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 608), 275));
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
        LIZJ(component, "openCloudGame", new BaseStatefulMethod.Provider() { // from class: X.0oMY
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                return new BaseOpenMethod<JSONObject>(c1474340oMP.LIZIZ, param, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("openCloudGame")) { // from class: X.0oNL
                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "openCloudGame";
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:11:0x009e  */
                    /* JADX WARN: Removed duplicated region for block: B:28:0x013e  */
                    /* JADX WARN: Removed duplicated region for block: B:40:0x021a  */
                    /* JADX WARN: Removed duplicated region for block: B:43:0x0237  */
                    /* JADX WARN: Removed duplicated region for block: B:59:0x02d5  */
                    /* JADX WARN: Removed duplicated region for block: B:9:0x009a A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:7:0x0090, B:9:0x009a, B:12:0x009f), top: B:64:0x0090 }] */
                    /* JADX WARN: Type inference failed for: r0v15, types: [X.0oNL, com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod] */
                    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame.LiveGameOrientation] */
                    /* JADX WARN: Type inference failed for: r0v5, types: [kotlin.jvm.internal.Ref$ObjectRef] */
                    /* JADX WARN: Type inference failed for: r0v8 */
                    /* JADX WARN: Type inference failed for: r1v29, types: [T, java.lang.Object, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v31, types: [T, java.lang.Object, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v33, types: [T, java.lang.Object, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v35, types: [T, java.lang.String] */
                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJIIIZ(org.json.JSONObject r32, com.bytedance.ies.web.jsbridge2.CallContext r33) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 844
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1474920oNL.LJIIIZ(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                        Intrinsics.checkNotNullParameter(openApi, "openApi");
                    }
                };
            }
        });
        LIZJ(component, "closeCloudGame", new BaseStatefulMethod.Provider() { // from class: X.0oMZ
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                final PluginContext pluginContext = c1474340oMP.LIZIZ;
                final C1474650oMu c1474650oMu = param;
                final Queue queue = (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("closeCloudGame");
                return new BaseOpenMethod<JSONObject>(pluginContext, c1474650oMu, queue) { // from class: X.0oNG
                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "closeCloudGame";
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject params, CallContext context) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        C1474880oNH.LIZ("CloseCloudGameMethod", "Cloud game closed.");
                        CloudGameService cloudGameService = (CloudGameService) this.b.getService(CloudGameService.class);
                        if (!C0JUG.LIZ(cloudGameService.b.getContext())) {
                            C1474880oNH.LIZ("CloudGameService", "closeCloudGame isAppBackground");
                            cloudGameService.e.postValue(new Runnable() { // from class: X.0oNJ
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                }
                            });
                        } else {
                            IGameCPCloudGameService cloudGameService2 = ((IHostGameCP) ServiceManager.LJIIJ(IHostGameCP.class)).getCloudGameService();
                            if (cloudGameService2 != null) {
                                cloudGameService2.closeGame(cloudGameService.c, "developer_close", LiveCloudGameCloseStatus.FORCE_STOP.getStatus());
                            }
                        }
                        C1474880oNH.LIZ("CloseCloudGameMethod", "Cloud game closed.");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                        Intrinsics.checkNotNullParameter(c1474650oMu, "openApi");
                    }
                };
            }
        });
        LIZJ(component, "changeScene", new BaseStatefulMethod.Provider() { // from class: X.0oMa
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                final PluginContext pluginContext = c1474340oMP.LIZIZ;
                final C1474650oMu c1474650oMu = param;
                final Queue queue = (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("changeScene");
                return new BaseOpenMethod<JSONObject>(pluginContext, c1474650oMu, queue) { // from class: X.0oNM
                    public final C1474650oMu h;

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "changeScene";
                    }

                    /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJIIIZ(org.json.JSONObject r16, com.bytedance.ies.web.jsbridge2.CallContext r17) {
                        /*
                            Method dump skipped, instructions count: 413
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1474930oNM.LJIIIZ(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                        Intrinsics.checkNotNullParameter(c1474650oMu, "openApi");
                        this.h = c1474650oMu;
                    }
                };
            }
        });
        LIZJ(component, "getCounterRuleInfo", new BaseStatefulMethod.Provider() { // from class: X.0oMh
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                final PluginContext pluginContext = c1474340oMP.LIZIZ;
                final Queue queue = (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("getCounterRuleInfo");
                return new BaseOpenMethod<JSONObject>(pluginContext, queue) { // from class: X.0oMi
                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "getCounterRuleInfo";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject params, CallContext context) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        ((InterfaceC1474600oMp) C1486650ogG.LIZJ(InterfaceC1474600oMp.class)).LLJJIII(this.b.getPluginInfo().LIZIZ, this.b.getRoomId(), new C1474540oMj(this));
                    }
                };
            }
        });
        LIZJ(component, "startCounter", new BaseStatefulMethod.Provider() { // from class: X.0oAF
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                return new BaseOpenMethod<JSONObject>(c1474340oMP.LIZIZ, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("startCounter")) { // from class: X.0oAD
                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final String getMethodName() {
                        return "startCounter";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pluginContext, queue);
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                    }

                    @Override // com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod
                    public final void LJIIIZ(JSONObject jSONObject, CallContext context) throws JSONException {
                        LinkMode linkMode;
                        String str;
                        String str2;
                        Map<String, String> mapLIZLLL;
                        C1464590o6g pluginInfo;
                        InterfaceC1162204Zt<Room> room;
                        Room value;
                        JSONObject params = jSONObject;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        int iOptInt = params.optInt("duration", 0);
                        params.optLong("other_room_id", 0L);
                        JSONObject jSONObjectOptJSONObject = params.optJSONObject("counter_settings");
                        String strOptString = params.optString("prev_counter_id", "0");
                        int iOptInt2 = params.optInt("link_mode", 0);
                        if (iOptInt2 != 1) {
                            if (iOptInt2 != 2) {
                                linkMode = LinkMode.UN_KNOW;
                            } else {
                                linkMode = LinkMode.TWIN;
                            }
                        } else {
                            linkMode = LinkMode.SINGlE;
                        }
                        String ownerUserIdString = null;
                        if (jSONObjectOptJSONObject == null && Intrinsics.areEqual(strOptString, "0")) {
                            LJIIL(-1, null, "counter_settings is null and prev_counter_id = 0");
                            return;
                        }
                        C1466810oAG c1466810oAG = new C1466810oAG(this);
                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.b.getDataCenter(), 0L, 2);
                        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                            ownerUserIdString = value.getOwnerUserIdString();
                        }
                        String userId = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString();
                        if (!Intrinsics.areEqual(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentSwitchSceneSource(), "accepted_tool_invited")) {
                            String roomId = String.valueOf(this.b.getPluginInfo().LJIIIZ);
                            boolean zIsAnchor = this.b.isAnchor();
                            String anchorId = String.valueOf(ownerUserIdString);
                            String gameId = String.valueOf(this.b.getPluginInfo().LIZ);
                            String gameName = this.b.getPluginInfo().LIZIZ(this.b.isAnchor());
                            String gameCategory = ((BootInfoService) this.b.getService(BootInfoService.class)).LJ();
                            PluginContext pluginContext = this.b;
                            if (pluginContext != null && (pluginInfo = pluginContext.getPluginInfo()) != null) {
                                str = pluginInfo.LIZIZ;
                            } else {
                                str = null;
                            }
                            Intrinsics.checkNotNullParameter(roomId, "roomId");
                            Intrinsics.checkNotNullParameter(anchorId, "anchorId");
                            Intrinsics.checkNotNullParameter(userId, "userId");
                            Intrinsics.checkNotNullParameter(gameId, "gameId");
                            Intrinsics.checkNotNullParameter(gameName, "gameName");
                            Intrinsics.checkNotNullParameter(gameCategory, "gameCategory");
                            if (Intrinsics.areEqual(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentSwitchSceneSource(), "accepted_tool_invited")) {
                                str2 = "invited";
                            } else {
                                str2 = "self_start";
                            }
                            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                            Boolean boolValueOf = Boolean.valueOf(zIsAnchor);
                            InterfaceC21058917Mi revLinkControlService = ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getRevLinkControlService();
                            if (revLinkControlService != null) {
                                mapLIZLLL = revLinkControlService.LIZLLL();
                            } else {
                                mapLIZLLL = null;
                            }
                            iLiveLoggerLIZLLL.sendLog("livesdk_game_half_screen_click", C1456670ntu.LIZ(anchorId, userId, gameId, gameName, gameCategory, roomId, boolValueOf, str, str2, mapLIZLLL), C274780Aj3.class, Room.class);
                        }
                        if (jSONObjectOptJSONObject != null) {
                            ((InterfaceC1474600oMp) C1486650ogG.LIZJ(InterfaceC1474600oMp.class)).LJJIIZ(this.b.getPluginInfo().LIZIZ, linkMode, iOptInt, (C346701Gc) GsonProtectorUtils.fromJson(GsonHelper.get(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), C346701Gc.class), "0", c1466810oAG);
                        }
                        if (Intrinsics.areEqual(strOptString, "0")) {
                            return;
                        }
                        InterfaceC1474600oMp interfaceC1474600oMp = (InterfaceC1474600oMp) C1486650ogG.LIZJ(InterfaceC1474600oMp.class);
                        String str3 = this.b.getPluginInfo().LIZIZ;
                        LinkMode linkMode2 = LinkMode.UN_KNOW;
                        Intrinsics.checkNotNull(strOptString);
                        interfaceC1474600oMp.LJJIIZ(str3, linkMode2, iOptInt, null, strOptString, c1466810oAG);
                    }
                };
            }
        });
        LIZJ(component, "getCounterRank", new BaseStatefulMethod.Provider() { // from class: X.0oMk
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C1474340oMP c1474340oMP = this.a;
                return new C1474560oMl(c1474340oMP.LIZIZ, (Queue) ((LinkedHashMap) c1474340oMP.LJI).get("getCounterRank"));
            }
        });
    }

    public C1474340oMP(PluginContext pluginContext, InterfaceC1474990oNS networkExecutor, CloudExecutor cloudExecutor) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(networkExecutor, "networkExecutor");
        Intrinsics.checkNotNullParameter(cloudExecutor, "cloudExecutor");
        this.LIZ = new C1428370nAG();
        this.LIZIZ = pluginContext;
        this.LIZJ = networkExecutor;
        this.LIZLLL = cloudExecutor;
        this.LJ = new ArrayList();
        this.LJFF = new ArrayList();
        this.LJI = new LinkedHashMap();
    }

    public final void LIZJ(InterfaceC1474630oMs component, String name, BaseStatefulMethod.Provider method) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        if (!((ArrayList) this.LJ).contains(name)) {
            ((ArrayList) this.LJ).add(name);
            this.LJI.put(name, new LinkedList());
        }
        if (!((ArrayList) this.LJFF).contains(component)) {
            ((ArrayList) this.LJFF).add(component);
        }
        component.registerMethod(name, method);
    }
}
