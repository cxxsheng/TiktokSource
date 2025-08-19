package com.bytedance.android.live.broadcast.widget;

import X.C05B5;
import X.C062V;
import X.C0A22;
import X.C0B66;
import X.C0C7G;
import X.C1423190n1u;
import X.C1441520nVT;
import X.C1444670naY;
import X.C1445860ncT;
import X.C1445950ncc;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C280670AsY;
import X.C944660aa5;
import X.C945200aax;
import X.InterfaceC1162204Zt;
import X.InterfaceC1445080nbD;
import X.InterfaceC1445980ncf;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC639670OwE;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.model.AudioInteractMode;
import com.bytedance.android.live.broadcast.model.VideoInteractMode;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.v2.mediacore.VideoAudioEffectCoreManager;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.broadcast.viewmodel.PreviewAudioInteractModeViewModel;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public final class StartLiveWidget extends StartLiveWidgetBase implements C0B66 {
    public static final /* synthetic */ int I = 0;
    public final Lazy F = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(BuildConfig.VERSION_CODE));
    public C1445860ncT G;
    public LiveDialog H;

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase
    public final void Hh() {
    }

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase
    public final String Kh() {
        return "live_take_page";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "StartLiveWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d43a9;
    }

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase, X.AbstractC1421000myN, com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.C0B66
    public final void C1() {
        ui();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x06cb  */
    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ai(java.lang.String r47, com.bytedance.android.livesdkapi.depend.model.live.Room r48, com.bytedance.android.livesdkapi.depend.model.live.LiveMode r49, com.bytedance.android.live.broadcast.model.Challenge r50, java.lang.String r51, boolean r52) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.StartLiveWidget.ai(java.lang.String, com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.android.livesdkapi.depend.model.live.LiveMode, com.bytedance.android.live.broadcast.model.Challenge, java.lang.String, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ca, code lost:
    
        if (r13 != false) goto L90;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1421000myN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zh(java.lang.String r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.StartLiveWidget.zh(java.lang.String):void");
    }

    @Override // X.C0B66
    public final void br() {
        zh("live_take_preview");
    }

    public final PreviewWidgetContext Ai() {
        return (PreviewWidgetContext) this.F.getValue();
    }

    public final boolean zi() {
        String enterFrom;
        PreviewSourceParam value;
        InterfaceC1702406ep<PreviewSourceParam> interfaceC1702406epVl1 = Oh().Vl1();
        if (interfaceC1702406epVl1 != null && (value = interfaceC1702406epVl1.getValue()) != null) {
            enterFrom = value.getEnterFrom();
        } else {
            enterFrom = null;
        }
        return Intrinsics.areEqual(enterFrom, "chat_group_live");
    }

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase, com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        LiveDialog liveDialog;
        super.onDestroy();
        LiveDialog liveDialog2 = this.H;
        if (liveDialog2 != null && liveDialog2.isShowing() && C1445950ncc.LIZ.getValue().LIZ() && (liveDialog = this.H) != null) {
            liveDialog.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Di() {
        String string;
        PropertyOwner propertyOwner;
        AudioInteractMode audioInteractMode;
        if (Jg().gl1().getValue() == LiveMode.AUDIO) {
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_GUIDE_LIVE_SUBTYPE, null, Jg().gl1().getValue(), null);
            c944660aa5LIZJ.LJIILIIL(0);
            PreviewAudioInteractModeViewModel previewAudioInteractModeViewModel = this.C;
            if (previewAudioInteractModeViewModel == null || (propertyOwner = previewAudioInteractModeViewModel.b) == null || (audioInteractMode = (AudioInteractMode) propertyOwner.c) == null || (string = Integer.valueOf(audioInteractMode.getId()).toString()) == null) {
                string = "0";
            }
            c944660aa5LIZJ.LIZJ(string);
            c944660aa5LIZJ.LIZ().LIZ();
        }
    }

    public final void Ii() {
        boolean z;
        boolean z2 = false;
        if (Oh().Rl1().getValue().intValue() == 5 && Intrinsics.areEqual(C05B5.LIZ.getValue(), Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        if (Oh().Fl1().getValue().intValue() == 1 && z) {
            if (Oh().Rl1().getValue().intValue() != 0) {
                Oh().Rl1().setValue(0);
            }
        } else {
            z2 = z;
        }
        if (z2) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.cc7);
            textView.setText(R.string.__res_0x7f11a4de);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0622a8));
            textView.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0862f6));
            return;
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.cc7);
        textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0623a8));
        textView2.setTypeface(Typeface.DEFAULT);
        textView2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0862f5));
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0nce] */
    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase
    public final void oi() {
        InterfaceC639670OwE interfaceC639670OwE;
        View viewG;
        if (!C062V.LIZ.getValue().booleanValue()) {
            return;
        }
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1 = Oh().vl1();
        LiveMode value = null;
        if (interfaceC1162204ZtVl1 != null) {
            value = interfaceC1162204ZtVl1.getValue();
        }
        if (value == LiveMode.VIDEO && Oh().gm1().getValue().intValue() <= 0) {
            InterfaceC1445080nbD interfaceC1445080nbD = this.f;
            Intrinsics.checkNotNull(interfaceC1445080nbD, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene");
            VideoAudioEffectCoreManager videoAudioEffectCoreManager = ((StartLiveScene) interfaceC1445080nbD).g;
            if (videoAudioEffectCoreManager != null) {
                if (VideoAudioEffectCoreManager.LJIILL()) {
                    interfaceC639670OwE = videoAudioEffectCoreManager.n;
                } else {
                    interfaceC639670OwE = videoAudioEffectCoreManager.g;
                }
                if (interfaceC639670OwE != null && (viewG = interfaceC639670OwE.G()) != null) {
                    final ?? r5 = new InterfaceC1445980ncf() { // from class: X.0nce
                        @Override // X.InterfaceC1445980ncf
                        public final void onFail() {
                        }

                        @Override // X.InterfaceC1445980ncf
                        public final void onSuccess(Bitmap bitmap) {
                            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                            Bitmap bitmap2 = C1445990ncg.LIZ;
                            if (bitmap2 != null) {
                                bitmap2.recycle();
                            }
                            C1445990ncg.LIZ = bitmap;
                        }
                    };
                    if (viewG instanceof SurfaceView) {
                        SurfaceView surfaceView = (SurfaceView) viewG;
                        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
                        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(surfaceView.getWidth(), surfaceView.getHeight(), Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                        if (Build.VERSION.SDK_INT >= 26) {
                            PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0ncd
                                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                                public final void onPixelCopyFinished(int i) {
                                    if (i == 0) {
                                        r5.onSuccess(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                    } else {
                                        r5.onFail();
                                    }
                                }
                            };
                            Handler handlerLIZIZ = GlobalHandler.LIZIZ();
                            if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
                                Object[] objArr = {surfaceView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, handlerLIZIZ};
                                if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
                                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
                                    extraInfo.setHashTokenValue(1753122390);
                                    extraInfo.psm = 0;
                                    if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
                                        return;
                                    }
                                }
                            }
                            PixelCopy.request(surfaceView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, handlerLIZIZ);
                            return;
                        }
                        return;
                    }
                    if (!(viewG instanceof TextureView)) {
                        return;
                    }
                    TextureView textureView = (TextureView) viewG;
                    Intrinsics.checkNotNullParameter(textureView, "textureView");
                    Bitmap bitmap = textureView.getBitmap();
                    if (bitmap == null) {
                        return;
                    }
                    r5.onSuccess(bitmap);
                }
            }
        }
    }

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase, com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        LiveMode value;
        long jLongValue;
        C280670AsY c280670AsYLIZIZ;
        StartLiveViewModel startLiveViewModelOh;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtAl1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtAl12;
        super.onCreate();
        Disposable disposableSubscribe = new C945200aax(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.cc7)).throttleFirst(1000L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS117S0100000_30(this, 211));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        StartLiveEventViewModel startLiveEventViewModelNh = Nh();
        Disposable disposableSubscribe2 = ((InterfaceC1616790s4A) startLiveEventViewModelNh.o.LIZ(startLiveEventViewModelNh, StartLiveEventViewModel.q[0])).onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 488), 212));
        if (disposableSubscribe2 != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe2);
        }
        IPreviewWidget.DefaultImpls.LIZ(this, Jg().bl1(new ALambdaS890S0100000_6(this, 57)));
        Disposable disposableSubscribe3 = Oh().Fl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 489), 212));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe3);
        Disposable disposableSubscribe4 = Oh().Rl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS890S0100000_6(this, 58), 212));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe4, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe4);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1 = Oh().vl1();
        if (interfaceC1162204ZtVl1 != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.MEDIA) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.cc7);
            if (textView != null) {
                textView.setText(this.context.getResources().getText(R.string.__res_0x7f11939d));
            }
            IPreviewWidget.DefaultImpls.LIZ(this, DataContextExtensionKt.LIZ(Oh().fl1(), new ALambdaS253S0300000_30(booleanRef2, booleanRef, this, 12)));
            IPreviewWidget.DefaultImpls.LIZ(this, DataContextExtensionKt.LIZ(Oh().cm1(), new ALambdaS253S0300000_30(booleanRef, booleanRef2, this, 13)));
        }
        if (!C1441520nVT.LIZJ().booleanValue()) {
            C1423190n1u.LIZ();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StartLiveViewModel startLiveViewModelOh2 = Oh();
        if (startLiveViewModelOh2 != null && (interfaceC1162204ZtAl12 = startLiveViewModelOh2.Al1()) != null) {
            jLongValue = interfaceC1162204ZtAl12.getValue().longValue();
        } else {
            jLongValue = 0;
        }
        if (jCurrentTimeMillis > jLongValue && (startLiveViewModelOh = Oh()) != null && (interfaceC1162204ZtAl1 = startLiveViewModelOh.Al1()) != null) {
            interfaceC1162204ZtAl1.setValue(Long.valueOf(System.currentTimeMillis()));
        }
        this.G = new C1445860ncT(Oh(), Jg());
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && (c280670AsYLIZIZ = interfaceC1445080nbD.LIZIZ()) != null) {
            c280670AsYLIZIZ.LIZ(C0B66.class, this);
        }
    }

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase
    public final void Sh(StartLiveViewModel context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.Sh(context);
        IPreviewWidget.DefaultImpls.LIZ(this, DataContextExtensionKt.LIZ(context.zl1(), new ALambdaS890S0100000_6(this, 55)));
        Disposable disposableSubscribe = ((InterfaceC1162204Zt) context.W.LIZ(context, StartLiveViewModel.B4[43])).onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new Function1<Room, Unit>() { // from class: com.bytedance.android.live.broadcast.widget.StartLiveWidget$initStartLiveViewModel$2
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:139:0x0492  */
            /* JADX WARN: Removed duplicated region for block: B:182:0x05b0  */
            /* JADX WARN: Type inference failed for: r0v18, types: [T, java.util.LinkedHashMap] */
            /* JADX WARN: Type inference failed for: r7v12 */
            /* JADX WARN: Type inference failed for: r7v13 */
            /* JADX WARN: Type inference failed for: r7v14 */
            /* JADX WARN: Type inference failed for: r7v15 */
            /* JADX WARN: Type inference failed for: r7v16 */
            /* JADX WARN: Type inference failed for: r7v17 */
            /* JADX WARN: Type inference failed for: r7v6, types: [T, java.util.Map] */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.android.livesdkapi.depend.model.live.Room r21) throws org.json.JSONException, java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 1536
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.StartLiveWidget$initStartLiveViewModel$2.invoke(java.lang.Object):java.lang.Object");
            }
        }, 212));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        context.al1().LIZ(new ALambdaS914S0100000_30(this, 487));
        IPreviewWidget.DefaultImpls.LIZ(this, DataContextExtensionKt.LIZ(context.Sl1(), new ALambdaS890S0100000_6(this, 56)));
        Context context2 = this.context;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        context.uB0(context2, Nh());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uh(X.AbstractC1444290nZw r4) {
        /*
            r3 = this;
            java.lang.String r0 = "titleType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.0nbD r0 = r3.f
            r2 = 0
            if (r0 == 0) goto L52
            X.0AsY r1 = r0.LIZIZ()
            if (r1 == 0) goto L52
            java.lang.Class<X.0na4> r0 = X.C1444370na4.class
            X.0nb7 r0 = r1.getAbility(r0)
            X.0na4 r0 = (X.C1444370na4) r0
            if (r0 == 0) goto L52
            X.0nZw r1 = r0.getValue()
        L1e:
            X.0na2 r0 = X.C1444350na2.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4e
            X.0nbD r1 = r3.f
            if (r1 == 0) goto L4f
            r0 = 2131403437(0x7f0aa2ad, float:1.8427812E38)
            android.view.View r1 = r1.findViewById(r0)
            if (r1 == 0) goto L50
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
        L37:
            boolean r0 = r0 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r0 == 0) goto L4e
            if (r1 == 0) goto L4b
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            if (r2 == 0) goto L4b
            r0 = 1129512960(0x43530000, float:211.0)
            int r0 = X.C1621630sBy.LIZJ(r0)
            r2.width = r0
        L4b:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r1, r2)
        L4e:
            return
        L4f:
            r1 = r2
        L50:
            r0 = r2
            goto L37
        L52:
            r1 = r2
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.StartLiveWidget.uh(X.0nZw):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045 A[PHI: r1
      0x0045: PHI (r1v5 boolean) = (r1v0 boolean), (r1v7 boolean) binds: [B:36:0x009b, B:18:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1 A[PHI: r1
      0x00a1: PHI (r1v3 boolean) = (r1v0 boolean), (r1v6 boolean), (r1v7 boolean), (r1v7 boolean) binds: [B:36:0x009b, B:30:0x006b, B:16:0x003f, B:18:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Hi(com.bytedance.android.live.broadcast.api.model.RoomCreateInfo r5) {
        /*
            r4 = this;
            r2 = 1
            if (r5 == 0) goto La3
            int r0 = r5.f5570J
            if (r0 != 0) goto La3
            r0 = 1
        L8:
            java.lang.String r3 = "mode"
            if (r0 != 0) goto L6e
            if (r5 == 0) goto L4b
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r4.Jg()
            X.04Zt r0 = r0.gl1()
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveMode) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)
            com.bytedance.android.live.broadcast.api.model.RoomCreateInfo$BlockDetail r0 = X.C1444630naU.LIZ(r5, r0)
            if (r0 == 0) goto L6a
            int r0 = r0.b
            if (r0 == 0) goto L6a
            r1 = 0
        L2a:
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r4.Jg()
            X.04Zt r0 = r0.gl1()
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveMode) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)
            com.bytedance.android.live.broadcast.api.model.RoomCreateInfo$BlockDetail r0 = X.C1444630naU.LIZ(r5, r0)
            if (r0 == 0) goto La1
            boolean r0 = r0.g
            if (r0 != r2) goto La1
        L45:
            r0 = 1
        L46:
            if (r1 != 0) goto L4b
            if (r0 != 0) goto L4b
            r2 = 0
        L4b:
            android.view.View r0 = r4.contentView
            r1 = 2131366844(0x7f0a13bc, float:1.8353593E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0.setEnabled(r2)
            android.view.View r0 = r4.contentView
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r1)
            if (r2 == 0) goto L67
            r0 = 1065353216(0x3f800000, float:1.0)
        L63:
            r1.setAlpha(r0)
            return
        L67:
            r0 = 1056964608(0x3f000000, float:0.5)
            goto L63
        L6a:
            r1 = 1
            if (r5 == 0) goto La1
            goto L2a
        L6e:
            if (r5 == 0) goto L4b
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r4.Jg()
            X.04Zt r0 = r0.gl1()
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveMode) r0
            boolean r1 = X.C1445770ncK.LIZ(r5, r0)
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r4.Jg()
            X.04Zt r0 = r0.gl1()
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveMode) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)
            com.bytedance.android.live.broadcast.api.model.RoomCreateInfo$BlockDetail r0 = X.C1445770ncK.LIZIZ(r5, r0)
            if (r0 == 0) goto L9e
            boolean r0 = r0.g
        L9b:
            if (r0 != r2) goto La1
            goto L45
        L9e:
            boolean r0 = r5.L
            goto L9b
        La1:
            r0 = 0
            goto L46
        La3:
            r0 = 0
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.StartLiveWidget.Hi(com.bytedance.android.live.broadcast.api.model.RoomCreateInfo):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        C1445860ncT c1445860ncT;
        String strLIZIZ;
        LiveMode value;
        PropertyOwner propertyOwner;
        T t2;
        RoomCreateInfo value2;
        PropertyOwner propertyOwner2;
        AudioInteractMode audioInteractMode;
        Hi(Jg().kl1().getValue());
        Ki(liveMode);
        Context context = this.context;
        if (context != null && (c1445860ncT = this.G) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C0C7G.LIZ(c1445860ncT.LIZIZ.gl1().getValue()));
            sb.append('-');
            LiveMode value3 = c1445860ncT.LIZIZ.gl1().getValue();
            PreviewAudioInteractModeViewModel value4 = c1445860ncT.LIZ.al1().getValue();
            String str = "live";
            if (value4 == null || (propertyOwner2 = value4.b) == null || (audioInteractMode = (AudioInteractMode) propertyOwner2.c) == null) {
                strLIZIZ = "live";
            } else {
                strLIZIZ = C1444670naY.LIZIZ(audioInteractMode);
            }
            PreviewAudioInteractModeViewModel value5 = c1445860ncT.LIZ.al1().getValue();
            if (value5 != null && (propertyOwner = value5.b) != null && (t2 = propertyOwner.c) != 0 && t2 == AudioInteractMode.Chat && (value2 = c1445860ncT.LIZIZ.kl1().getValue()) != null && C0A22.LIZ(value2)) {
                strLIZIZ = "party";
            }
            LiveMode liveMode2 = LiveMode.VIDEO;
            if (value3 == liveMode2) {
                VideoInteractMode value6 = c1445860ncT.LIZ.Sl1().getValue();
                InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1 = c1445860ncT.LIZ.vl1();
                if (interfaceC1162204ZtVl1 != null) {
                    value = interfaceC1162204ZtVl1.getValue();
                } else {
                    value = null;
                }
                if (value != liveMode2) {
                    str = strLIZIZ;
                }
                if (value6 != VideoInteractMode.KTV && value6 != VideoInteractMode.CHATROOM) {
                    strLIZIZ = str;
                } else {
                    strLIZIZ = "radio";
                }
            }
            sb.append(strLIZIZ);
            String strRelease = StringBuilderCache.release(sb);
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "js_kv_methods_20191113", 0).edit();
            Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
            editorEdit.putString("live_guide_panel_current_selected_subscene", strRelease).commit();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("saved value:");
            sb2.append(strRelease);
            ALogger.i("PreviewFunctionTypeStorage", StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ki(com.bytedance.android.livesdkapi.depend.model.live.LiveMode r10) {
        /*
            Method dump skipped, instructions count: 559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.StartLiveWidget.Ki(com.bytedance.android.livesdkapi.depend.model.live.LiveMode):void");
    }

    public static void Gi(String str, Map map) {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "click";
        c274780Aj3.LIZIZ = "live_take_page";
        iLiveLoggerLIZLLL.sendLog(str, map, c274780Aj3);
    }

    public static final void Ci(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, StartLiveWidget startLiveWidget) {
        if (booleanRef.element && booleanRef2.element) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(startLiveWidget.contentView, R.id.cc7).setAlpha(1.0f);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(startLiveWidget.contentView, R.id.cc7).setAlpha(0.34f);
        }
    }
}
