package com.bytedance.android.live.broadcastgame.opengame.debug;

import X.AbstractC1443570nYm;
import X.C0AGM;
import X.C1428370nAG;
import X.C1431240nEt;
import X.C1462300o2z;
import X.C1463530o4y;
import X.C1464280o6B;
import X.C1465090o7U;
import X.C1465310o7q;
import X.C1566205xx;
import X.C1621630sBy;
import X.C2525409oH;
import X.InterfaceC1162704Zy;
import X.InterfaceC1464760o6x;
import X.InterfaceC1465240o7j;
import X.InterfaceC1465380o7x;
import X.InterfaceC1465790o8c;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.LogLevel;
import com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformMiniAppDebugger;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsClient;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes25.dex */
public final class OpenPlatformLiveGameDebugManager extends OpenPlatformBaseDebugger implements InterfaceC1465790o8c, OnMessageListener {
    public boolean b;
    public Room c;
    public IMessageManager e;
    public LynxDebugBridge lynxDebugBridge;
    public final /* synthetic */ C1428370nAG a = new C1428370nAG();
    public final String d = "tt-test_version";
    public PluginType f = PluginType.LYNX;

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger, X.InterfaceC1298404vr
    public final PluginType getPluginType() {
        return this.f;
    }

    @Override // X.InterfaceC1465790o8c
    public final void LIZIZ() {
        ILiveWsClient iLiveWsClient;
        LynxDebugBridge lynxDebugBridge = this.lynxDebugBridge;
        if (lynxDebugBridge != null && (iLiveWsClient = lynxDebugBridge.LIZIZ) != null) {
            iLiveWsClient.disconnect();
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger, X.InterfaceC1465150o7a
    public final void releaseDebug() {
        super.releaseDebug();
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.e = null;
        this.c = null;
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger, X.InterfaceC1465150o7a
    public final void stopDebug() {
        super.stopDebug();
        this.a.LIZIZ();
        RxBus.LIZJ().LIZ(new C1462300o2z(false, null));
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger
    public final boolean onScanFail(int i) {
        ToastUtil.centerToast(R.string.__res_0x7f11a83f);
        return true;
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger
    public final void setPluginType(PluginType pluginType) {
        Intrinsics.checkNotNullParameter(pluginType, "<set-?>");
        this.f = pluginType;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Room room;
        if (iMessage != null && (iMessage instanceof C2525409oH) && (room = this.c) != null) {
            long id = room.getId();
            C2525409oH c2525409oH = (C2525409oH) iMessage;
            String appId = c2525409oH.c;
            Intrinsics.checkNotNullExpressionValue(appId, "appId");
            int i = c2525409oH.b;
            String sign = c2525409oH.d;
            Intrinsics.checkNotNullExpressionValue(sign, "sign");
            Long appKind = c2525409oH.e;
            Intrinsics.checkNotNullExpressionValue(appKind, "appKind");
            if (LJ(i, appId, id, sign, appKind.longValue())) {
                String appId2 = c2525409oH.c;
                Intrinsics.checkNotNullExpressionValue(appId2, "appId");
                setAppId(appId2);
                setGameId(c2525409oH.a);
                createDebugFloatBall();
                InterfaceC1465240o7j initCallback = getInitCallback();
                if (initCallback != null) {
                    initCallback.onInitSuccess();
                }
                setInitCallback(null);
                return;
            }
            InterfaceC1465240o7j initCallback2 = getInitCallback();
            if (initCallback2 == null) {
                return;
            }
            initCallback2.LIZ(new Throwable("Lynx Debug 初始化失败，原因：校验失败"));
        }
    }

    public final void LJFF(String str) {
        boolean z;
        char c;
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            c = 'e';
        } else {
            String queryParameter = Uri.parse(str).getQueryParameter(Constants.APP_ID);
            if (!Intrinsics.areEqual(getAppId(), "") && Intrinsics.areEqual(queryParameter, getAppId())) {
                c = 1;
            } else {
                c = 'f';
            }
        }
        if (c == 1) {
            z2 = true;
        }
        C1465310o7q.LIZIZ("", z2);
        if (c != 1) {
            if (c != 'e') {
                if (c == 'f') {
                    ToastUtil.centerToast(R.string.__res_0x7f11a83c);
                    return;
                }
                return;
            }
            ToastUtil.centerToast(R.string.__res_0x7f11a83d);
            return;
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
        builder.customField("origin_reference", "native_live");
        builder.customField("business_extra", "{\"debugMode\":true}");
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild == null) {
            C1465310o7q.LJI("悬浮球增加 schema 参数失败", "");
            ToastUtil.centerToast("悬浮球增加 schema 参数失败");
        } else {
            IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
            if (iBroadcastService != null) {
                iBroadcastService.openPluginMiniApp(schemaInfoBuild.toSchema(), schemaInfoBuild.getAppId(), null, null);
            }
        }
    }

    public final void LJI(String str) {
        String queryParameter;
        String strRelease;
        InterfaceC1162704Zy<C1465090o7U> interfaceC1162704ZyEl1;
        Observable<AbstractC1443570nYm<C1465090o7U>> observableOnValueChanged;
        Disposable disposableSubscribe;
        int iLIZLLL = LIZLLL(str, true);
        if (iLIZLLL == 1) {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                queryParameter = uri.getQueryParameter("interact_type");
            } else {
                queryParameter = null;
            }
            if (Intrinsics.areEqual("4", queryParameter)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("{\"game_id\":");
                sb.append(getGameId());
                sb.append(",\"game_type\":1,\"business_type\":5,\"group_type\":1,\"need_game_desc\":false,\"rank\":10,\"show_anchor_float_entrance\":true,\"show_audience_float_entrance\":true,\"app_id\":\"");
                sb.append(getAppId());
                sb.append("\",\"app_version\":\"");
                sb.append(this.d);
                sb.append("\"}");
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("{\"game_id\":");
                sb2.append(getGameId());
                sb2.append(",\"game_type\":1,\"group_type\":1,\"need_game_desc\":false,\"rank\":10,\"show_anchor_float_entrance\":true,\"show_audience_float_entrance\":true,\"app_id\":\"");
                sb2.append(getAppId());
                sb2.append("\",\"app_version\":\"");
                sb2.append(this.d);
                sb2.append("\"}");
                strRelease = StringBuilderCache.release(sb2);
            }
            InteractID interactID = InteractID.SonicMiniGame;
            C1463530o4y c1463530o4y = new C1463530o4y(interactID.getValue(), "调试", CollectionsKt__CollectionsKt.emptyList(), 1L, 1L, CollectionsKt__CollectionsKt.emptyList(), strRelease);
            c1463530o4y.i.LIZ = true;
            C1464280o6B c1464280o6BLIZ = c1463530o4y.LIZ();
            if (c1464280o6BLIZ != null) {
                Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_debug", Boolean.TRUE), TuplesKt.to("game", c1463530o4y), TuplesKt.to(Constants.EXTRA_KEY_APP_VERSION, this.d), TuplesKt.to(Constants.APP_ID, getAppId()), TuplesKt.to("game_id", Long.valueOf(getGameId())));
                InterfaceC1464760o6x pluginManager = getPluginManager();
                if (pluginManager != null) {
                    pluginManager.LJIIIZ(c1464280o6BLIZ.LJIILL(), c1464280o6BLIZ.LIZIZ(), str, mapMutableMapOf, true, true);
                }
                int value = interactID.getValue();
                ImageModel imageModel = new ImageModel();
                imageModel.setUrls(CollectionsKt__CollectionsKt.emptyList());
                InteractEntranceCell interactEntranceCell = new InteractEntranceCell(value, "调试", "当前直播间本地调试", imageModel, 1L, new ArrayList(), strRelease, new ArrayList(), null, "", "", null, new ArrayList(), null, new ArrayList(), new ArrayList());
                interactEntranceCell.v.LIZ = true;
                RxBus.LIZJ().LIZ(new C1462300o2z(true, interactEntranceCell));
                InteractGameContext.o.getClass();
                InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
                if (interactGameContextLIZJ != null && (interfaceC1162704ZyEl1 = interactGameContextLIZJ.el1()) != null && (observableOnValueChanged = interfaceC1162704ZyEl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(105), 243))) != null) {
                    this.a.LIZ(disposableSubscribe);
                    return;
                }
                return;
            }
            return;
        }
        if (iLIZLLL != 101) {
            if (iLIZLLL != 102) {
                return;
            }
            ToastUtil.centerToast(R.string.__res_0x7f11a83c);
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11a83d);
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger
    public final boolean onScanSuccess(String str) {
        boolean z;
        Object objCreateFailure;
        Object objCreateFailure2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("扫描成功, schema: ");
        sb.append(str);
        ALogger.d("OpenPlatformLog", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a83d));
            return false;
        }
        Object obj = null;
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("tech_type");
            if (queryParameter != null) {
                objCreateFailure = Integer.valueOf(Integer.parseInt(queryParameter));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.ope.deb.ope59", "oscasu", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        try {
            String queryParameter2 = Uri.parse(str).getQueryParameter("shelled_tech_type");
            if (queryParameter2 != null) {
                objCreateFailure2 = Integer.valueOf(Integer.parseInt(queryParameter2));
            } else {
                objCreateFailure2 = null;
            }
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.bro2.ope.deb.ope59", "oscasu", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
            obj = objCreateFailure2;
        }
        Integer num2 = (Integer) obj;
        if (num != null && num.intValue() == 16 && num2 != null && num2.intValue() == 2) {
            LJFF(str);
            return false;
        }
        PluginType.Companion.getClass();
        if (C1431240nEt.LIZ(str) == PluginType.LYNX) {
            int iLIZLLL = LIZLLL(str, false);
            if (iLIZLLL == 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("{\"game_id\":");
                sb2.append(getGameId());
                sb2.append(",\"game_type\":1,\"group_type\":1,\"need_game_desc\":false,\"rank\":10,\"show_anchor_float_entrance\":true,\"show_audience_float_entrance\":true,\"app_id\":\"");
                sb2.append(getAppId());
                sb2.append("\",\"app_version\":\"");
                sb2.append(this.d);
                sb2.append("\"}");
                C1463530o4y c1463530o4y = new C1463530o4y(1, "test", CollectionsKt__CollectionsKt.emptyList(), 1L, 1L, CollectionsKt__CollectionsKt.emptyList(), StringBuilderCache.release(sb2));
                c1463530o4y.i.LIZ = true;
                C1464280o6B c1464280o6BLIZ = c1463530o4y.LIZ();
                if (c1464280o6BLIZ != null) {
                    Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_debug", Boolean.TRUE), TuplesKt.to("game", c1463530o4y), TuplesKt.to(Constants.EXTRA_KEY_APP_VERSION, this.d), TuplesKt.to(Constants.APP_ID, getAppId()), TuplesKt.to("game_id", Long.valueOf(getGameId())));
                    InterfaceC1464760o6x pluginManager = getPluginManager();
                    if (pluginManager != null) {
                        pluginManager.LJIIIZ(c1464280o6BLIZ.LJIILL(), c1464280o6BLIZ.LIZIZ(), str, mapMutableMapOf, true, true);
                    }
                }
                return false;
            }
            if (iLIZLLL != 101) {
                if (iLIZLLL != 102) {
                    return true;
                }
                ToastUtil.centerToast(R.string.__res_0x7f11a83c);
                return true;
            }
            ToastUtil.centerToast(R.string.__res_0x7f11a83d);
            return true;
        }
        if (C1431240nEt.LIZ(str) == PluginType.SONIC_GAME) {
            LJI(str);
            return false;
        }
        OpenPlatformMiniAppDebugger.Companion.LIZ(str, new InterfaceC1465380o7x() { // from class: X.0o7g
            @Override // X.InterfaceC1465380o7x
            public final void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Context context = this.LIZ.getContextWeakRef().get();
                if (context != null) {
                    Toast toastMakeText = Toast.makeText(context, C1621630sBy.LJJIII(R.string.__res_0x7f11a83d), 0);
                    toastMakeText.setGravity(17, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:41:0x00d6  */
            @Override // X.InterfaceC1465380o7x
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(java.lang.String r10) {
                /*
                    r9 = this;
                    java.lang.String r0 = "httpsLink"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "访问短链，重定向后的 url : "
                    r1.append(r0)
                    r1.append(r10)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = ""
                    X.C1465310o7q.LJI(r1, r0)
                    com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformLiveGameDebugManager r0 = r9.LIZ
                    r0.getClass()
                    int r0 = r10.length()
                    r6 = 1
                    if (r0 != 0) goto Ld9
                    r0 = 1
                L27:
                    r8 = 0
                    r5 = 2
                    java.lang.String r4 = "shelled_tech_type"
                    if (r0 != 0) goto Ld6
                    android.net.Uri r0 = android.net.Uri.parse(r10)
                    java.lang.String r3 = r0.getEncodedQuery()
                    if (r3 == 0) goto Ld6
                    int r0 = r3.length()
                    if (r0 == 0) goto Ld6
                    android.net.Uri r1 = android.net.Uri.parse(r10)
                    java.lang.String r0 = "tech_type"
                    java.lang.String r0 = r1.getQueryParameter(r0)
                    if (r0 == 0) goto Ld3
                    int r0 = java.lang.Integer.parseInt(r0)
                    java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
                L51:
                    android.net.Uri r0 = android.net.Uri.parse(r10)
                    java.lang.String r0 = r0.getQueryParameter(r4)
                    if (r0 == 0) goto L63
                    int r0 = java.lang.Integer.parseInt(r0)
                    java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
                L63:
                    java.lang.String r2 = "sslocal://microapp?"
                    if (r7 == 0) goto La5
                    int r1 = r7.intValue()
                    r0 = 16
                    if (r1 != r0) goto La5
                    if (r8 == 0) goto La5
                    int r0 = r8.intValue()
                    if (r0 != r5) goto La5
                    java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
                    r0.append(r2)
                    r0.append(r3)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
                L85:
                    android.net.Uri r0 = android.net.Uri.parse(r10)
                    java.lang.String r0 = r0.getQueryParameter(r4)
                    if (r0 == 0) goto Ldc
                    int r0 = java.lang.Integer.parseInt(r0)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    if (r0 == 0) goto Ldc
                    int r0 = r0.intValue()
                    if (r0 != r5) goto Ldc
                    com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformLiveGameDebugManager r0 = r9.LIZ
                    r0.LJFF(r1)
                    return
                La5:
                    X.0nEt r1 = com.bytedance.android.live.broadcastgame.api.openplatform.PluginType.Companion
                    if (r7 == 0) goto Ld6
                    int r0 = r7.intValue()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    r1.getClass()
                    com.bytedance.android.live.broadcastgame.api.openplatform.PluginType r0 = X.C1431240nEt.LIZIZ(r0)
                    if (r0 == 0) goto Ld6
                    int[] r1 = X.C1431200nEp.LIZ
                    int r0 = r0.ordinal()
                    r0 = r1[r0]
                    if (r0 != r6) goto Ld6
                    java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
                    r0.append(r2)
                    r0.append(r3)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
                    goto L85
                Ld3:
                    r7 = r8
                    goto L51
                Ld6:
                    java.lang.String r1 = ""
                    goto L85
                Ld9:
                    r0 = 0
                    goto L27
                Ldc:
                    com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformLiveGameDebugManager r0 = r9.LIZ
                    r0.LJI(r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1465210o7g.onSuccess(java.lang.String):void");
            }
        });
        return false;
    }

    @Override // X.InterfaceC1465790o8c
    public final void LIZ(String log, LogLevel level) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(level, "level");
        LynxDebugBridge lynxDebugBridge = this.lynxDebugBridge;
        if (lynxDebugBridge != null) {
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("log", log);
            String strName = level.name();
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strName.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            pairArr[1] = TuplesKt.to("level", lowerCase);
            if (lynxDebugBridge.LIZ) {
                str = "anchor";
            } else {
                str = "audience";
            }
            pairArr[2] = TuplesKt.to("target", str);
            lynxDebugBridge.LIZ("log", null, MapsKt__MapsKt.mutableMapOf(pairArr));
        }
    }

    @Override // X.InterfaceC1465790o8c
    public final void LIZJ(Uri schemaInfo, Function3<? super String, ? super String, ? super String, Unit> openPanel) {
        LynxDebugBridge lynxDebugBridge;
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(openPanel, "openPanel");
        String queryParameter = schemaInfo.getQueryParameter("url");
        String queryParameter2 = schemaInfo.getQueryParameter("room");
        if (queryParameter != null && queryParameter2 != null && (lynxDebugBridge = this.lynxDebugBridge) != null) {
            Context context = getContextWeakRef().get();
            lynxDebugBridge.LJ = queryParameter2;
            lynxDebugBridge.LIZJ = openPanel;
            if (lynxDebugBridge.LIZLLL) {
                lynxDebugBridge.LIZLLL = false;
                ILiveWsClient iLiveWsClient = lynxDebugBridge.LIZIZ;
                if (iLiveWsClient != null) {
                    iLiveWsClient.disconnect();
                }
            }
            if (context != null) {
                lynxDebugBridge.LIZIZ = ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).connectWebsocket(context, queryParameter, lynxDebugBridge, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZLLL(java.lang.String r8, boolean r9) {
        /*
            r7 = this;
            android.net.Uri r6 = android.net.Uri.parse(r8)
            java.lang.String r4 = ""
            r3 = 0
            r2 = 1
            if (r6 == 0) goto L95
            java.lang.String r1 = r6.getScheme()
            java.lang.String r0 = "livegame"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L22
            java.lang.String r1 = r6.getHost()
            java.lang.String r0 = "remote_debug_livegame"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5a
        L22:
            java.lang.String r1 = r6.getScheme()
            java.lang.String r0 = "sslocal"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L95
            java.lang.String r1 = r6.getHost()
            java.lang.String r0 = "microgame"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L95
            java.lang.String r5 = "version_type"
            java.lang.String r1 = r6.getQueryParameter(r5)
            if (r1 != 0) goto L43
            r1 = r4
        L43:
            java.lang.String r0 = "preview"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5a
            java.lang.String r1 = r6.getQueryParameter(r5)
            if (r1 != 0) goto L52
            r1 = r4
        L52:
            java.lang.String r0 = "latest"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L95
        L5a:
            r0 = 1
        L5b:
            if (r0 != 0) goto L5f
            if (r9 == 0) goto L90
        L5f:
            java.lang.String r0 = "app_id"
            java.lang.String r1 = r6.getQueryParameter(r0)
            if (r8 == 0) goto L90
            java.lang.String r0 = r7.getAppId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 != 0) goto L8b
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r4)
            if (r0 != 0) goto L8b
            java.lang.String r0 = r7.getAppId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8b
            r1 = 1
            java.lang.String r0 = "可以调试"
        L84:
            if (r1 != r2) goto L87
            r3 = 1
        L87:
            X.C1465310o7q.LIZIZ(r0, r3)
            return r1
        L8b:
            r1 = 102(0x66, float:1.43E-43)
            java.lang.String r0 = "二维码 appid 与房间的调试 appid 不匹配"
            goto L84
        L90:
            r1 = 101(0x65, float:1.42E-43)
            java.lang.String r0 = "二维码不合法"
            goto L84
        L95:
            r0 = 0
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformLiveGameDebugManager.LIZLLL(java.lang.String, boolean):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ(int r7, java.lang.String r8, long r9, java.lang.String r11, long r12) {
        /*
            r1 = 6
            int r0 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            r4 = 0
            if (r0 == 0) goto L54
            r1 = 9
            int r0 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r0 == 0) goto L54
            r6 = 0
        Le:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r2.append(r9)
            r2.append(r8)
            r2.append(r7)
            java.lang.String r0 = "MWVlMTExZmVjZmZjMTJkMTcxOWE5NzBkZDE3N2UxZGE="
            byte[] r1 = android.util.Base64.decode(r0, r4)
            java.lang.String r5 = "decode(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = new java.lang.String
            java.nio.charset.Charset r3 = kotlin.text.Charsets.UTF_8
            r0.<init>(r1, r3)
            r2.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            if (r6 == 0) goto L51
            java.lang.String r0 = "TUlJQklqQU5CZ2txaGtpRzl3MEJBUUVGQUFPQ0FROEFNSUlCQ2dLQ0FRRUFzY1BaL08vek00MjV3N1BLYXU5cHYzVUtZL0I2VmtzaHhjMlpodW02Vm12Q082dTVHeXl2R0dWUHlsWWF6Wi9lNFQ2a1orOVBEc0V6UHZUbzVRb0ZDaTdkZTZlcktEa0o5VW4wY3NwbWFKKzlnT0JiaHZodEw4d2xYREVVUDBlMzRpdmJXMWw3NGNFelJjT1hNTUJIYVNWNlZWZEJteVZhemdVYzFtZmFKK09rT3BLRFdveDFwOXUvU3BlVXJEQ2pzZXJvajJ1aldwYjArYW92bnd4M2VOSVR5ZnJuN2NkNFlSYnFTMXkwalk3U3BhMTVJaFVWTkdlU1VabGFkbkZmbUZZaXRhb2JEdGttQ2h4UWo1OG5BZ1ZrTnBwZHF1VXBza1g5Zk1tNURINUI4QUppSzJTaGhQNUJQa2FjYUVERllHdkNhdzBQMWVsdkNjbmZnbHlDSHdJREFRQUI="
            byte[] r1 = android.util.Base64.decode(r0, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1, r3)
            boolean r0 = X.C0HPR.LIZ(r2, r0, r11)
            if (r0 == 0) goto L51
            r4 = 1
            java.lang.String r0 = "可以展示调试悬浮球"
        L4d:
            X.C1465310o7q.LIZ(r0, r4)
            return r4
        L51:
            java.lang.String r0 = "无法展示调试悬浮求，签名校验失败，"
            goto L4d
        L54:
            r6 = 1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformLiveGameDebugManager.LJ(int, java.lang.String, long, java.lang.String, long):boolean");
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger, X.InterfaceC1465150o7a
    public final void initDebug(Context context, DataCenter dataCenter, ViewGroup containerView, InterfaceC1464760o6x gameManager, Map<String, ? extends Object> extraParams, InterfaceC1465240o7j callback) throws NumberFormatException {
        String str;
        long j;
        long j2;
        Map<String, String> map;
        String str2;
        Map<String, String> map2;
        String str3;
        Map<String, String> map3;
        String str4;
        Map<String, String> map4;
        String str5;
        Map<String, String> map5;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(gameManager, "gameManager");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.initDebug(context, dataCenter, containerView, gameManager, extraParams, callback);
        Object obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.b = ((Boolean) obj).booleanValue();
        Room room = (Room) dataCenter.get("data_room", (String) null);
        this.c = room;
        if (!this.b) {
            if (room != null) {
                C0AGM c0agm = room.interactOpenExtra;
                if (c0agm == null || (map5 = c0agm.LIZ) == null || (str = map5.get(Constants.APP_ID)) == null) {
                    str = "";
                }
                setAppId(str);
                C0AGM c0agm2 = room.interactOpenExtra;
                if (c0agm2 != null && (map4 = c0agm2.LIZ) != null && (str5 = map4.get("debug_game_id")) != null) {
                    j = Long.parseLong(str5);
                } else {
                    j = 0;
                }
                setGameId(j);
                C0AGM c0agm3 = room.interactOpenExtra;
                if (c0agm3 != null && (map3 = c0agm3.LIZ) != null && (str4 = map3.get("app_kind")) != null) {
                    j2 = Long.parseLong(str4);
                } else {
                    j2 = -1;
                }
                long id = room.getId();
                String appId = getAppId();
                C0AGM c0agm4 = room.interactOpenExtra;
                if (c0agm4 != null && (map = c0agm4.LIZ) != null && (str2 = map.get("develop")) != null) {
                    int i = Integer.parseInt(str2);
                    C0AGM c0agm5 = room.interactOpenExtra;
                    if (c0agm5 != null && (map2 = c0agm5.LIZ) != null && (str3 = map2.get("sign")) != null) {
                        if (LJ(i, appId, id, str3, j2)) {
                            createDebugFloatBall();
                            InterfaceC1465240o7j initCallback = getInitCallback();
                            if (initCallback != null) {
                                initCallback.onInitSuccess();
                            }
                            setInitCallback(null);
                        } else {
                            InterfaceC1465240o7j initCallback2 = getInitCallback();
                            if (initCallback2 != null) {
                                initCallback2.LIZ(new Throwable("Lynx Debug 初始化失败，原因：校验失败"));
                            }
                        }
                    }
                }
            }
        } else {
            IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
            this.e = iMessageManager;
            if (iMessageManager != null) {
                iMessageManager.addMessageListener(MessageType.INTERACT_OPEN_DEVELOP_MESSAGE.getIntType(), this);
            }
        }
        this.lynxDebugBridge = new LynxDebugBridge(this.b);
    }
}
