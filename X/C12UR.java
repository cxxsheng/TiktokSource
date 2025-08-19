package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.hamlet.impl.util.HamletPool;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12UR, reason: invalid class name */
/* loaded from: classes35.dex */
public class C12UR extends FrameLayout {
    public final String a;
    public final String b;
    public final String c;
    public AnnieXLynxView d;
    public final String e;
    public InterfaceC2323431FqM[] f;
    public FrameLayout g;
    public final C12US h;
    public final C12UT i;

    public final JsEventSubscriber getSubscriber() {
        return this.h;
    }

    @Override // android.view.View
    public final FrameLayout getRootView() {
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZ(this.a, "onAttachedToWindow");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZ(this.a, "onDetachedFromWindow");
        EventCenter.unregisterJsEventSubscriber("HamletJsEvent", this.h);
        EventCenter.unregisterJsEventSubscriber("HamletLogEvent", this.i);
    }

    public final void setRootView(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.g = frameLayout;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.v.HamletLynxView", "com_ss_android_ugc_aweme_hamlet_impl_view_HamletLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.12UT, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.12US, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
    public C12UR(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.a = "HamletLynxView";
        this.b = "hamletViewId";
        this.c = "data";
        this.e = String.valueOf(View.generateViewId());
        this.f = new InterfaceC2323431FqM[0];
        ?? r3 = new JsEventSubscriber() { // from class: X.12US
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                final XReadableMap map;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                String str = this.a.e;
                XReadableMap params = jsEvent.getParams();
                String string = null;
                if (params != null) {
                    string = params.getString(this.a.b);
                }
                if (Intrinsics.areEqual(str, string)) {
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null && (map = params2.getMap(this.a.c)) != null) {
                        Object value = HamletPool.LIZIZ.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        ((ExecutorService) value).execute(new Runnable() { // from class: X.12RC
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
                            /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void run() throws org.json.JSONException {
                                /*
                                    r7 = this;
                                    org.json.JSONObject r4 = new org.json.JSONObject
                                    com.bytedance.ies.xbridge.XReadableMap r0 = r1
                                    java.util.Map r0 = com.bytedance.ies.xbridge.XCollectionsKt.toObjectMap(r0)
                                    r4.<init>(r0)
                                    java.lang.String r0 = "target"
                                    java.lang.String r5 = r4.optString(r0)
                                    r6 = 1
                                    r3 = 0
                                    if (r5 == 0) goto Lad
                                    java.lang.String r0 = "logPrint"
                                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                                    if (r0 != 0) goto L67
                                    java.lang.String r0 = "recordMove"
                                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                                    if (r0 != 0) goto L67
                                    java.lang.String r0 = "recordRotate"
                                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                                    if (r0 != 0) goto L67
                                    java.lang.String r0 = "recordFOV"
                                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                                    if (r0 != 0) goto L67
                                    java.lang.String r0 = "trackEvent"
                                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                                    if (r0 != 0) goto L67
                                    java.lang.String r0 = "teaEvent"
                                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                                    if (r0 != 0) goto L67
                                    java.lang.String r0 = "onRtcNetworkQuality"
                                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                                    if (r0 != 0) goto L67
                                    java.lang.String r0 = "syncGroupChatMessage"
                                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                                    if (r0 != 0) goto L67
                                    java.lang.String r0 = "splitTimeStatistics"
                                    r2 = 2
                                    r1 = 0
                                    boolean r0 = kotlin.text.StringsKt.endsWith$default(r5, r0, r3, r2, r1)
                                    if (r0 != 0) goto L67
                                    java.lang.String r0 = "monitor"
                                    boolean r0 = kotlin.text.StringsKt.startsWith$default(r5, r0, r3, r2, r1)
                                    if (r0 == 0) goto Lad
                                L67:
                                    boolean r0 = com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper.LIZ()
                                    if (r0 == 0) goto L84
                                    boolean r0 = com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper.LJIIIIZZ
                                    if (r0 == 0) goto L84
                                L71:
                                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                    java.lang.String r0 = "handleMsgFromFe:"
                                    r1.append(r0)
                                    r1.append(r4)
                                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                    com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils.VBridgeLogger.d(r0)
                                L84:
                                    java.lang.String r0 = "transit"
                                    boolean r0 = r4.optBoolean(r0, r3)
                                    if (r0 == 0) goto L92
                                    java.lang.String r0 = com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeManager.TUNNEL_UNITY
                                    com.ss.android.ugc.aweme.hamlet.impl.vbridge.RemoteUtil.callRemoteBridge(r0, r4)
                                L91:
                                    return
                                L92:
                                    java.lang.String r0 = com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeManager.TUNNEL_FE
                                    com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeManager.handleMsgFromRemote(r0, r4)
                                    if (r6 != 0) goto L91
                                    boolean r0 = X.C12TL.LIZJ()
                                    if (r0 == 0) goto L91
                                    java.lang.String r5 = "Recv"
                                    java.lang.String r3 = "FE"
                                    r2 = 0
                                    java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r4)
                                    r0 = 1
                                    com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor.monitorVBridge(r0, r5, r3, r2, r1)
                                    return
                                Lad:
                                    boolean r0 = X.C12R8.LJIIJJI(r4)
                                    if (r0 != 0) goto L67
                                    r6 = 0
                                    goto L71
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C12RC.run():void");
                            }
                        });
                    } else {
                        Lazy lazy = LogUtil.LIZ;
                        LogUtil.LIZIZ(this.a.a, "onReceiveJsEvent dataMap is null");
                    }
                }
            }
        };
        this.h = r3;
        ?? r2 = new JsEventSubscriber() { // from class: X.12UT
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                XReadableMap params;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                String str = this.a.e;
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    string = params2.getString(this.a.b);
                } else {
                    string = null;
                }
                if (!Intrinsics.areEqual(str, string) || (params = jsEvent.getParams()) == null) {
                    return;
                }
                final int i = params.getInt("level");
                final String string2 = params.getString("tag");
                final String string3 = params.getString("msg");
                Object value = HamletPool.LIZIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((ExecutorService) value).execute(new Runnable() { // from class: X.12Rl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Lazy lazy = LogUtil.LIZ;
                        int i2 = i;
                        String str2 = string2;
                        String str3 = string3;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str2);
                        sb.append(": ");
                        sb.append(str3);
                        LogUtil.LJ(i2, "[hamlet_fe]", StringBuilderCache.release(sb));
                    }
                });
            }
        };
        this.i = r2;
        LogUtil.LIZ("HamletLynxView", "initView");
        View.inflate(context, R.layout.__res_0x7f0d1509, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r4d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setRootView((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        AnnieX.INSTANCE.ensureLynxInitialized(context);
        EventCenter.registerJsEventSubscriber("HamletJsEvent", r3);
        EventCenter.registerJsEventSubscriber("HamletLogEvent", r2);
    }
}
