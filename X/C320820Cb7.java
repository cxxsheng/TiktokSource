package X;

import X.C320820Cb7;
import X.C326080Cjb;
import X.C343870DTi;
import X.InterfaceC330420Cqb;
import android.app.Activity;
import android.content.Context;
import android.text.ClipboardManager;
import android.text.TextUtils;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.host.api.info.IECHostAppInfo;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionExtensionKt;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$14;
import com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$2;
import com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$3;
import com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$5;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0Cb7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320820Cb7 {
    public final AnchorV4VM LIZ;
    public final Map<String, IECJsEventSubscriber> LIZIZ;

    public final void LIZ() {
        for (Map.Entry entry : ((HashMap) this.LIZIZ).entrySet()) {
            ECLiveHybridUtil.unregisterJsEventSubscriber((String) entry.getKey(), (IECJsEventSubscriber) entry.getValue());
        }
    }

    public C320820Cb7(AnchorV4VM viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        this.LIZIZ = new HashMap(2);
    }

    public final void LIZIZ(final Object obj) {
        for (Map.Entry entry : MapsKt__MapsKt.mapOf(TuplesKt.to("updateGoodsDetail", new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                if (Intrinsics.areEqual(params.optString("identifier"), this.this$0.LIZ.c)) {
                    this.this$0.LIZ.cm1("jsb_trigger_refresh", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("jsb_name", "updateGoodsDetail")));
                    this.this$0.LIZ.Zl1(false);
                }
                return Unit.INSTANCE;
            }
        }), TuplesKt.to("deleteAddress", (JSEventHandler$handleSubscribeEvent$eventMap$2) new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                return Unit.INSTANCE;
            }
        }), TuplesKt.to("formDeleteAddress", (JSEventHandler$handleSubscribeEvent$eventMap$3) new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                return Unit.INSTANCE;
            }
        }), TuplesKt.to("updateAddress", new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                JSONObject jSONObjectOptJSONObject;
                String strOptString;
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                C320820Cb7 c320820Cb7 = this.this$0;
                AnchorV4VM anchorV4VM = c320820Cb7.LIZ;
                c320820Cb7.getClass();
                JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("data");
                if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("data")) == null) {
                    jSONObjectOptJSONObject = params.optJSONObject("data");
                }
                anchorV4VM.getClass();
                Integer intOrNull = null;
                if (jSONObjectOptJSONObject != null) {
                    strOptString = jSONObjectOptJSONObject.optString("id");
                    String strOptString2 = jSONObjectOptJSONObject.optString("address_type");
                    if (strOptString2 != null) {
                        intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strOptString2);
                    }
                } else {
                    strOptString = null;
                }
                anchorV4VM.vl1().LIZ = strOptString;
                anchorV4VM.vl1().LIZJ = intOrNull;
                anchorV4VM.u1 = true;
                if (ECExperiments.LJJIIJ() && !anchorV4VM.b1) {
                    anchorV4VM.b1 = true;
                }
                if (anchorV4VM.pl1().LJJI) {
                    anchorV4VM.jm1();
                }
                return Unit.INSTANCE;
            }
        }), TuplesKt.to("ecom_address_selectRegion", (JSEventHandler$handleSubscribeEvent$eventMap$5) new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$5
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                return Unit.INSTANCE;
            }
        }), TuplesKt.to("ecom_coupon_exchange_success", new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                this.this$0.LIZ.Zl1(false);
                return Unit.INSTANCE;
            }
        }), TuplesKt.to("MemberJoinResult", new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$7
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                this.this$0.LIZ.cm1("jsb_trigger_refresh", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("jsb_name", "MemberJoinResult")));
                this.this$0.LIZ.Zl1(false);
                return Unit.INSTANCE;
            }
        }), TuplesKt.to("triggerPdpEvent", new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$8
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                C326080Cjb c326080CjbG5;
                SlcContext slcContext;
                ActionContext actionContext;
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                try {
                    InterfaceC330420Cqb interfaceC330420CqbMl1 = this.this$0.LIZ.ml1();
                    if (interfaceC330420CqbMl1 != null && (c326080CjbG5 = interfaceC330420CqbMl1.G5()) != null && (slcContext = c326080CjbG5.LIZJ) != null && (actionContext = slcContext.getActionContext()) != null) {
                        Object objFromJson = GsonHelper.get().fromJson(params.optString("action"), IAction.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        ActionUIContext actionUIContext = new ActionUIContext(null, null, null, 4, null);
                        ActionExtensionKt.setSlcContext(actionUIContext, slcContext);
                        actionContext.handleAction((IAction) objFromJson, actionUIContext, null);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.ev.JSEventHandler$handleSubscribeEvent$eventMap$8", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(th);
                    ECLogService eCLogService = ECLogService.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("JSEventHandler   triggerPdpEvent error \n ");
                    sb.append(th);
                    eCLogService.tag(StringBuilderCache.release(sb));
                }
                return Unit.INSTANCE;
            }
        }), TuplesKt.to("lynxCardSendLog", new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0041 A[Catch: all -> 0x00af, TryCatch #0 {all -> 0x00af, blocks: (B:3:0x000d, B:9:0x001d, B:11:0x0023, B:12:0x0027, B:14:0x002d, B:16:0x0037, B:17:0x003b, B:30:0x00a9, B:19:0x0041, B:21:0x0054, B:24:0x005e, B:25:0x0065, B:29:0x00a4, B:8:0x0019), top: B:35:0x000d }] */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(org.json.JSONObject r14) {
                /*
                    r13 = this;
                    org.json.JSONObject r14 = (org.json.JSONObject) r14
                    java.lang.String r5 = "btm_id"
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    X.0Cb7 r3 = r13.this$0
                    java.lang.Object r6 = r3
                    org.json.JSONObject r2 = r14.optJSONObject(r0)     // Catch: java.lang.Throwable -> Laf
                    java.lang.String r7 = "identifier"
                    r4 = 0
                    if (r2 == 0) goto L17
                    goto L19
                L17:
                    r1 = r4
                    goto L1d
                L19:
                    java.lang.Object r1 = r2.remove(r7)     // Catch: java.lang.Throwable -> Laf
                L1d:
                    com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r3.LIZ     // Catch: java.lang.Throwable -> Laf
                    com.bytedance.android.shopping.anchorv4.params.AnchorV4Param r0 = r0.e     // Catch: java.lang.Throwable -> Laf
                    if (r0 == 0) goto L5a
                    java.lang.String r0 = r0.getSessionId()     // Catch: java.lang.Throwable -> Laf
                L27:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> Laf
                    if (r0 != 0) goto L41
                    java.lang.String r1 = r14.optString(r7)     // Catch: java.lang.Throwable -> Laf
                    com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r3.LIZ     // Catch: java.lang.Throwable -> Laf
                    com.bytedance.android.shopping.anchorv4.params.AnchorV4Param r0 = r0.e     // Catch: java.lang.Throwable -> Laf
                    if (r0 == 0) goto L3b
                    java.lang.String r4 = r0.getSessionId()     // Catch: java.lang.Throwable -> Laf
                L3b:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)     // Catch: java.lang.Throwable -> Laf
                    if (r0 == 0) goto La9
                L41:
                    java.lang.String r0 = "duplicate_key"
                    java.lang.String r10 = r14.optString(r0)     // Catch: java.lang.Throwable -> Laf
                    X.0Ckm r1 = X.C326810Ckm.LIZ     // Catch: java.lang.Throwable -> Laf
                    com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r3.LIZ     // Catch: java.lang.Throwable -> Laf
                    r1.getClass()     // Catch: java.lang.Throwable -> Laf
                    com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl r7 = X.C326810Ckm.LIZIZ(r0)     // Catch: java.lang.Throwable -> Laf
                    if (r7 == 0) goto La9
                    java.util.LinkedHashMap r4 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> Laf
                    r4.<init>()     // Catch: java.lang.Throwable -> Laf
                    goto L5c
                L5a:
                    r0 = r4
                    goto L27
                L5c:
                    if (r2 == 0) goto L65
                    java.util.Map r0 = X.C396401Zf.LIZIZ(r2)     // Catch: java.lang.Throwable -> Laf
                    r4.putAll(r0)     // Catch: java.lang.Throwable -> Laf
                L65:
                    java.lang.String r3 = r14.optString(r5)     // Catch: java.lang.Throwable -> Laf
                    java.lang.String r0 = "is_click"
                    boolean r0 = r14.optBoolean(r0)     // Catch: java.lang.Throwable -> Laf
                    com.bytedance.android.btm.api.BtmSDK r2 = com.bytedance.android.btm.api.BtmSDK.INSTANCE     // Catch: java.lang.Throwable -> Laf
                    com.bytedance.android.btm.api.model.BtmItemBuilder r1 = new com.bytedance.android.btm.api.model.BtmItemBuilder     // Catch: java.lang.Throwable -> Laf
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: java.lang.Throwable -> Laf
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> Laf
                    r1.<init>(r3, r0)     // Catch: java.lang.Throwable -> Laf
                    r1.withBtmPage(r6)     // Catch: java.lang.Throwable -> Laf
                    com.bytedance.android.btm.api.model.BtmItem r0 = r1.build()     // Catch: java.lang.Throwable -> Laf
                    java.lang.String r0 = r2.createBtmId(r0)     // Catch: java.lang.Throwable -> Laf
                    r4.put(r5, r0)     // Catch: java.lang.Throwable -> Laf
                    r7.LIZLLL = r4     // Catch: java.lang.Throwable -> Laf
                    java.lang.String r0 = "eventName"
                    java.lang.String r8 = r14.optString(r0)     // Catch: java.lang.Throwable -> Laf
                    java.lang.String r0 = "optString(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)     // Catch: java.lang.Throwable -> Laf
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r10)     // Catch: java.lang.Throwable -> Laf
                    int r0 = r10.length()     // Catch: java.lang.Throwable -> Laf
                    if (r0 != 0) goto La3
                    r9 = 1
                    goto La4
                La3:
                    r9 = 0
                La4:
                    r11 = 0
                    r12 = 0
                    r7.LIZ(r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> Laf
                La9:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Laf
                    kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Laf
                    goto Lc2
                Laf:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.a.sh.anc1.ev.JSEventHandler$handleSubscribeEvent$eventMap$9"
                    java.lang.String r2 = "inv1"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r0)
                Lc2:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$9.invoke(java.lang.Object):java.lang.Object");
            }
        }), TuplesKt.to("lynxPendantClose", new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$10
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                String sessionId;
                Function1<? super String, Unit> function1;
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                C320820Cb7 c320820Cb7 = this.this$0;
                try {
                    Object objRemove = params.remove("identifier");
                    AnchorV4Param anchorV4Param = c320820Cb7.LIZ.e;
                    if (anchorV4Param != null) {
                        sessionId = anchorV4Param.getSessionId();
                    } else {
                        sessionId = null;
                    }
                    if (Intrinsics.areEqual(objRemove, sessionId) && (function1 = c320820Cb7.LIZ.P0) != null) {
                        String strOptString = params.optString("pendant_key");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        function1.invoke(strOptString);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.ev.JSEventHandler$handleSubscribeEvent$eventMap$10", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
        }), TuplesKt.to("goodsDetailPauseScreenShot", new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$11
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                String sessionId;
                CommonMeta commonMetaBl1;
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                C320820Cb7 c320820Cb7 = this.this$0;
                try {
                    String strOptString = params.optString("identifier");
                    AnchorV4Param anchorV4Param = c320820Cb7.LIZ.e;
                    if (anchorV4Param != null) {
                        sessionId = anchorV4Param.getSessionId();
                    } else {
                        sessionId = null;
                    }
                    if (Intrinsics.areEqual(strOptString, sessionId) && (commonMetaBl1 = c320820Cb7.LIZ.bl1()) != null) {
                        boolean z = true;
                        if (params.optInt("pauseScreenShot") != 1) {
                            z = false;
                        }
                        commonMetaBl1.setScreenShotPaused(z);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.ev.JSEventHandler$handleSubscribeEvent$eventMap$11", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
        }), TuplesKt.to("addBottomFindGoodsTip", new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$12
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                String sessionId;
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                C320820Cb7 c320820Cb7 = this.this$0;
                try {
                    String strOptString = params.optString("identifier");
                    AnchorV4Param anchorV4Param = c320820Cb7.LIZ.e;
                    if (anchorV4Param != null) {
                        sessionId = anchorV4Param.getSessionId();
                    } else {
                        sessionId = null;
                    }
                    if (Intrinsics.areEqual(strOptString, sessionId)) {
                        c320820Cb7.LIZ.getClass();
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.ev.JSEventHandler$handleSubscribeEvent$eventMap$12", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
        }), TuplesKt.to("instant_cart_list_visible_change", new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$13
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                String sessionId;
                boolean z;
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                C320820Cb7 c320820Cb7 = this.this$0;
                try {
                    String strOptString = params.optString("identifier");
                    AnchorV4Param anchorV4Param = c320820Cb7.LIZ.e;
                    if (anchorV4Param != null) {
                        sessionId = anchorV4Param.getSessionId();
                    } else {
                        sessionId = null;
                    }
                    if (Intrinsics.areEqual(strOptString, sessionId)) {
                        AnchorV4VM anchorV4VM = c320820Cb7.LIZ;
                        if (!params.optBoolean("is_visible")) {
                            z = true;
                        } else {
                            z = false;
                        }
                        anchorV4VM.km1(Boolean.valueOf(z));
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.ev.JSEventHandler$handleSubscribeEvent$eventMap$13", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
        }), TuplesKt.to("apt_copy", (JSEventHandler$handleSubscribeEvent$eventMap$14) new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$14
            public static void LIZ(ClipboardManager clipboardManager, CharSequence charSequence) {
                if (HeliosOptimize.shouldSkip(101812, clipboardManager)) {
                    clipboardManager.setText(charSequence);
                    return;
                }
                Object[] objArr = {charSequence};
                if (HeliosOptimize.shouldSkip(101812, clipboardManager, objArr)) {
                    clipboardManager.setText(charSequence);
                    return;
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/CharSequence;)V");
                extraInfo.setHashTokenValue(-1466278263);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(101812, "android/text/ClipboardManager", "setText", clipboardManager, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
                clipboardManager.setText(charSequence);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                Context applicationContext;
                IECHostAppInfo iECHostAppInfo;
                IECHostAppInfo iECHostAppInfo2;
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                try {
                    ECSdk eCSdk = ECSdk.INSTANCE;
                    IECHostService iECHostService = (IECHostService) eCSdk.getService(IECHostService.class);
                    Activity currentActivity = null;
                    if (iECHostService != null && (iECHostAppInfo2 = iECHostService.getIECHostAppInfo()) != null) {
                        applicationContext = iECHostAppInfo2.getApplicationContext();
                    } else {
                        applicationContext = null;
                    }
                    String strOptString = params.optString(MiPushMessage.KEY_CONTENT);
                    if (applicationContext != null && !TextUtils.isEmpty(strOptString) && (applicationContext.getSystemService("clipboard") instanceof ClipboardManager)) {
                        Object systemService = applicationContext.getSystemService("clipboard");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.text.ClipboardManager");
                        LIZ((ClipboardManager) systemService, strOptString);
                    }
                    IECHostService iECHostService2 = (IECHostService) eCSdk.getService(IECHostService.class);
                    if (iECHostService2 != null && (iECHostAppInfo = iECHostService2.getIECHostAppInfo()) != null) {
                        currentActivity = iECHostAppInfo.getCurrentActivity();
                    }
                    UIUtils.displayToast(currentActivity, "已复制到剪贴板");
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.ev.JSEventHandler$handleSubscribeEvent$eventMap$14", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
        }), TuplesKt.to("goodsScreenshotShare", new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.event.JSEventHandler$handleSubscribeEvent$eventMap$15
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                String sessionId;
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                C320820Cb7 c320820Cb7 = this.this$0;
                try {
                    String strOptString = params.optString("identifier");
                    AnchorV4Param anchorV4Param = c320820Cb7.LIZ.e;
                    if (anchorV4Param != null) {
                        sessionId = anchorV4Param.getSessionId();
                    } else {
                        sessionId = null;
                    }
                    if (Intrinsics.areEqual(strOptString, sessionId)) {
                        C343870DTi c343870DTi = C343870DTi.LIZIZ;
                        String strOptString2 = params.optString("ecParams");
                        String strOptString3 = params.optString("shareType");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        c343870DTi.reportECShareSuccess(strOptString2, "good", strOptString3, "qr_code", null);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.ev.JSEventHandler$handleSubscribeEvent$eventMap$15", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
        }), TuplesKt.to("updateSelectedCarModel", new ALambdaS891S0100000_7(this, 154)), TuplesKt.to("closePDPHalfPanel", new ALambdaS891S0100000_7(this, 155)), TuplesKt.to("pdp_update_head_tab_fold", new ALambdaS891S0100000_7(this, 156)), TuplesKt.to("pdp_questionnaire_entrance_close", new ALambdaS891S0100000_7(this, 157))).entrySet()) {
            final C320840Cb9 c320840Cb9 = new C320840Cb9((String) entry.getKey(), (Function1) entry.getValue());
            IECJsEventSubscriber iECJsEventSubscriber = new IECJsEventSubscriber() { // from class: X.0Cb8
                @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
                public void onReceiveJsEvent(JSONObject params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Function1<JSONObject, Unit> function1 = c320840Cb9.LIZIZ;
                    if (function1 != null) {
                        function1.invoke(params);
                    }
                }
            };
            ((HashMap) this.LIZIZ).put(c320840Cb9.LIZ, iECJsEventSubscriber);
            ECLiveHybridUtil.registerJsEventSubscriber(c320840Cb9.LIZ, iECJsEventSubscriber);
        }
    }
}
