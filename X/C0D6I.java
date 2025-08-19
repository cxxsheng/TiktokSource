package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D6I, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D6I extends FrameLayout implements InterfaceC2163308Su {
    public static final /* synthetic */ int f = 0;
    public C332620Cu9 a;
    public ECLynxCard b;
    public AnchorV4VM c;
    public int d;
    public final C0D6J e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0D6J] */
    public C0D6I(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = -1;
        SystemClock.elapsedRealtime();
        this.e = new IECLynxCardLifeCycle.Base() { // from class: X.0D6J
            /* JADX WARN: Removed duplicated region for block: B:18:0x0041 A[Catch: Exception -> 0x0046, TRY_LEAVE, TryCatch #0 {Exception -> 0x0046, blocks: (B:18:0x0041, B:16:0x0037), top: B:26:0x0037 }] */
            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onRuntimeReady() throws org.json.JSONException, java.lang.IllegalAccessException, java.lang.InstantiationException {
                /*
                    r13 = this;
                    X.0D6I r0 = r13.a
                    com.bytedance.android.ec.hybrid.card.impl.ECLynxCard r0 = r0.b
                    if (r0 == 0) goto L9
                    r0.onShow()
                L9:
                    java.lang.String r1 = "AnchorV3GuessULikeLynxView"
                    java.lang.String r0 = "onRuntimeReady IECLynxCardLifeCycle onRuntimeReady"
                    com.bytedance.android.bst.api.ext.ExtKt.bstLog(r1, r0)
                    X.0Ckm r1 = X.C326810Ckm.LIZ
                    X.0D6I r0 = r13.a
                    com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r0.c
                    r1.getClass()
                    com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl r7 = X.C326810Ckm.LIZIZ(r0)
                    if (r7 == 0) goto L89
                    X.0D6I r0 = r13.a
                    X.0Cu9 r0 = r0.a
                    r5 = 0
                    if (r0 == 0) goto L35
                    com.bytedance.android.shopping.anchorv3.guessulike.model.LynxCommonCard r0 = r0.LIZJ()
                    if (r0 == 0) goto L35
                    java.lang.String r1 = r0.getLynxTrack()
                L30:
                    java.lang.Class<java.lang.String> r6 = java.lang.String.class
                    if (r1 == 0) goto L41
                    goto L37
                L35:
                    r1 = r5
                    goto L30
                L37:
                    com.google.gson.Gson r0 = com.bytedance.android.ec.core.utils.GsonHelper.get()     // Catch: java.lang.Exception -> L46
                    java.lang.Object r0 = r0.fromJson(r1, r6)     // Catch: java.lang.Exception -> L46
                    if (r0 != 0) goto L5d
                L41:
                    java.lang.Object r0 = r6.newInstance()     // Catch: java.lang.Exception -> L46
                    goto L5d
                L46:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.a.sh.anc.v.AnchorV3GuessULikeLynxView$cardLifeCycle$1"
                    java.lang.String r2 = "orunrea2"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.String r0 = r4.toString()
                    com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r0)
                    java.lang.Object r0 = r6.newInstance()
                L5d:
                    java.lang.String r0 = (java.lang.String) r0
                    org.json.JSONObject r0 = com.bytedance.android.ec.core.utils.StringExtensionsKt.toJSONObjectOrNull(r0)
                    if (r0 == 0) goto L7d
                    java.util.HashMap r5 = X.C0NYP.LJFF(r0)
                    X.0D6I r0 = r13.a
                    int r0 = r0.d
                    java.lang.String r1 = java.lang.String.valueOf(r0)
                    java.lang.String r0 = "outflow_order"
                    r5.put(r0, r1)
                    java.lang.String r1 = "mall_enter_from"
                    java.lang.String r0 = "product_detail_guessyoulike"
                    r5.put(r1, r0)
                L7d:
                    r7.LIZLLL = r5
                    java.lang.String r8 = "show_ecom_module"
                    r11 = 0
                    r12 = 0
                    r9 = 1
                    java.lang.String r10 = ""
                    r7.LIZ(r8, r9, r10, r11, r12)
                L89:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0D6J.onRuntimeReady():void");
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onTimingSetup(Map<String, ? extends Object> map) {
                super.onTimingSetup(map);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTimingSetup AnchorV4LynxAirNodeView onTimingSetup timingInfo:");
                sb.append(map);
                ExtKt.bstLog("AnchorV3GuessULikeLynxView", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) {
                Intrinsics.checkNotNullParameter(type, "type");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadFailed IECLynxCardLifeCycle onLoadFailed: type:");
                sb.append(type.name());
                sb.append(", errorCode: ");
                sb.append(num);
                sb.append(", errorMsg: ");
                sb.append(str);
                ExtKt.bstLog("AnchorV3GuessULikeLynxView", StringBuilderCache.release(sb));
            }
        };
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.v.anc114", "com_bytedance_android_shopping_anchorv3_view_AnchorV3GuessULikeLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0074 A[Catch: Exception -> 0x0079, TRY_LEAVE, TryCatch #0 {Exception -> 0x0079, blocks: (B:26:0x0074, B:24:0x006a), top: B:39:0x006a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C332620Cu9 r11, int r12, com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r13) {
        /*
            r10 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.bytedance.android.shopping.anchorv3.guessulike.model.LynxCommonCard r0 = r11.LIZJ()
            if (r0 != 0) goto L16
            r0 = 8
            r10.setVisibility(r0)
            return
        L16:
            r10.a = r11
            r10.d = r12
            r10.c = r13
            com.bytedance.android.shopping.anchorv3.guessulike.model.LynxCommonCard r0 = r11.LIZJ()
            com.bytedance.android.shopping.anchorv3.guessulike.model.LynxConfig r0 = r0.getLynxConfig()
            java.lang.String r4 = "AnchorV3GuessULikeLynxView"
            if (r0 == 0) goto Lda
            java.lang.String r5 = r0.getLynxSchema()
            if (r5 == 0) goto Lda
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            if (r0 == 0) goto L3a
            java.lang.String r0 = "bind: lynxSchema is empty"
            com.bytedance.android.bst.api.ext.ExtKt.bstLog(r4, r0)
            return
        L3a:
            com.bytedance.android.ec.hybrid.card.impl.ECLynxCard r0 = r10.b
            if (r0 != 0) goto L45
            com.bytedance.android.ec.hybrid.card.impl.ECLynxCard r0 = new com.bytedance.android.ec.hybrid.card.impl.ECLynxCard
            r0.<init>()
            r10.b = r0
        L45:
            com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam$Builder r7 = new com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam$Builder
            android.content.Context r1 = r10.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r7.<init>(r1, r5, r10)
            r0 = 2000(0x7d0, double:9.88E-321)
            r7.timeoutThreshold(r0)
            com.bytedance.android.shopping.anchorv3.guessulike.model.LynxCommonCard r0 = r11.LIZJ()
            r3 = 0
            if (r0 == 0) goto L68
            java.lang.String r1 = r0.getLynxData()
        L63:
            java.lang.Class<java.lang.String> r9 = java.lang.String.class
            if (r1 == 0) goto L74
            goto L6a
        L68:
            r1 = r3
            goto L63
        L6a:
            com.google.gson.Gson r0 = com.bytedance.android.ec.core.utils.GsonHelper.get()     // Catch: java.lang.Exception -> L79
            java.lang.Object r0 = r0.fromJson(r1, r9)     // Catch: java.lang.Exception -> L79
            if (r0 != 0) goto L90
        L74:
            java.lang.Object r0 = r9.newInstance()     // Catch: java.lang.Exception -> L79
            goto L90
        L79:
            r8 = move-exception
            java.lang.String r6 = "c.b.a.sh.anc.v.anc114"
            java.lang.String r2 = "clycarandlo"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r6, r2, r1, r0)
            java.lang.String r0 = r8.toString()
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r0)
            java.lang.Object r0 = r9.newInstance()
        L90:
            java.lang.String r0 = (java.lang.String) r0
            r7.initData(r0)
            X.0D6J r0 = r10.e
            r7.lifecycle(r0)
            r0 = 1
            kotlin.Pair[] r6 = new kotlin.Pair[r0]
            com.bytedance.android.ec.hybrid.bridge.LynxStatefulBridgeProxy r2 = new com.bytedance.android.ec.hybrid.bridge.LynxStatefulBridgeProxy
            kotlin.jvm.internal.ALambdaS891S0100000_7 r1 = new kotlin.jvm.internal.ALambdaS891S0100000_7
            r0 = 97
            r1.<init>(r10, r0)
            java.lang.String r0 = "ec.mallOpenSchema"
            r2.<init>(r1, r0)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r2)
            r0 = 0
            r6[r0] = r1
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r6)
            r7.ecBridgeMap(r0)
            com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam r1 = r7.build()
            com.bytedance.android.ec.hybrid.card.impl.ECLynxCard r0 = r10.b
            if (r0 == 0) goto Lc4
            r0.load(r1)
        Lc4:
            java.lang.String r2 = "createLynxCardAndLoad: schema: "
            java.lang.String r1 = ", meta: "
            com.bytedance.android.shopping.anchorv3.guessulike.model.LynxCommonCard r0 = r11.LIZJ()
            if (r0 == 0) goto Ld2
            java.lang.String r3 = r0.getLynxData()
        Ld2:
            java.lang.String r0 = O.O.C(r2, r5, r1, r3)
            com.bytedance.android.bst.api.ext.ExtKt.bstLog(r4, r0)
            return
        Lda:
            java.lang.String r0 = "bind: lynxSchema is null"
            com.bytedance.android.bst.api.ext.ExtKt.bstLog(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0D6I.LIZ(X.0Cu9, int, com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM):void");
    }
}
