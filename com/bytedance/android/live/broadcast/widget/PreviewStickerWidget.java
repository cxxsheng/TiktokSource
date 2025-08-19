package com.bytedance.android.live.broadcast.widget;

import X.C0POQ;
import X.C1360670lP4;
import X.C1430760nE7;
import X.C1431480nFH;
import X.C1431860nFt;
import X.C1432260nGX;
import X.C1435400nLb;
import X.C1438100nPx;
import X.C1441490nVQ;
import X.C1441520nVT;
import X.C1454900nr3;
import X.C1484910odS;
import X.C1486070ofK;
import X.C15B6;
import X.C1621630sBy;
import X.C280530AsK;
import X.C280670AsY;
import X.C289910BHu;
import X.C303170Bnk;
import X.C672490QJg;
import X.C785730UlE;
import X.C951570alE;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1438000nPn;
import X.InterfaceC1438650nQq;
import X.InterfaceC1439630nSQ;
import X.InterfaceC1445080nbD;
import X.InterfaceC1445130nbI;
import X.InterfaceC1447900nfl;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS117S0100000_30;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.model.InsertEffectType;
import com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.StickerType;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

@ToolAreaItem(key = "STICKER")
/* loaded from: classes25.dex */
public final class PreviewStickerWidget extends AbsPreviewWidget implements C15B6, InterfaceC1438650nQq {
    public static final /* synthetic */ KProperty<Object>[] H;
    public InsertEffectType A = InsertEffectType.Other;
    public final Lazy B = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveEventViewModel.class);
    public final Lazy C = IPreviewWidget.DefaultImpls.LIZIZ(this, C0POQ.class);
    public final Lazy D = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    public final Map<Long, IBaseUser> E = new LinkedHashMap();
    public final C1431480nFH F = new C1431480nFH(LiveEffectContextFactoryDelegate$Type.DEFAULT, LiveEffectScene.Preview);
    public InterfaceC1447900nfl G;
    public boolean p;
    public Sticker q;
    public int r;
    public InterfaceC1445130nbI s;

    /* renamed from: t, reason: collision with root package name */
    public InsertStickerInfo f5696t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public InterfaceC1438000nPn z;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewStickerWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38a8;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a236";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        this.F.LIZIZ(true);
        super.onPause();
    }

    @Override // X.InterfaceC1438650nQq
    public final void LF() {
        C1441490nVQ c1441490nVQ;
        this.f5696t = null;
        if (!this.w && (c1441490nVQ = this.h) != null) {
            c1441490nVQ.LJIIL(null, R.drawable.__res_0x7f086bbb, null, false);
        }
        C1431480nFH c1431480nFH = this.F;
        LiveStickerDialog liveStickerDialog = c1431480nFH.LIZJ;
        if (liveStickerDialog != null) {
            liveStickerDialog.setInsertEffectInfo(null);
        }
        c1431480nFH.LJFF = null;
        this.v = false;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1439630nSQ interfaceC1439630nSQHostStickerViewService = ((ILiveSDKService) ServiceManager.LJIIJ(ILiveSDKService.class)).hostStickerViewService();
        if (interfaceC1439630nSQHostStickerViewService != null) {
            interfaceC1439630nSQHostStickerViewService.removeStickerFilter(this);
        }
        super.onDestroy();
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Map<String, String> qc() {
        String str;
        if (this.p) {
            str = "content_guide";
        } else {
            str = "normal_type";
        }
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("content_type", str));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewStickerWidget.class, "eventViewModel", "getEventViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveEventViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PreviewStickerWidget.class, "previewStickerContext", "getPreviewStickerContext()Lcom/bytedance/android/live/broadcast/viewmodel/PreviewStickerContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PreviewStickerWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl3);
        H = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public PreviewStickerWidget() {
        BroadcastService.Companion.getClass();
        this.G = ((C1454900nr3) BroadcastService.diComponent).LIZJ().LIZ.LIZIZ.get();
    }

    @Override // X.InterfaceC1438650nQq
    public final void DO0() {
        Sticker value;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        InterfaceC1162704Zy<Sticker> interfaceC1162704ZyEl1;
        InterfaceC1445130nbI interfaceC1445130nbI;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        InterfaceC1162704Zy<Sticker> interfaceC1162704ZyEl12;
        List<String> list = LiveEffectContext.LJII;
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ();
        String str = C1431860nFt.LIZJ;
        iLiveEffectComposerManagerLIZ.LLLLLLL(str, "", null);
        PreviewWidgetContext previewWidgetContextJg = Jg();
        if (previewWidgetContextJg != null && (interfaceC1162704ZyEl12 = previewWidgetContextJg.el1()) != null) {
            value = interfaceC1162704ZyEl12.getValue();
        } else {
            value = null;
        }
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("sticker");
        View view = this.contentView;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y2h);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f086bbb);
        }
        C1441490nVQ c1441490nVQ = this.h;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIIL(null, R.drawable.__res_0x7f086bbb, null, false);
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setContentDescription(C1621630sBy.LJJIII(R.string.__res_0x7f11b009));
        }
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.dsq)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setContentDescription(C1621630sBy.LJJIII(R.string.__res_0x7f11b009));
        }
        C1441490nVQ c1441490nVQ2 = this.h;
        if (c1441490nVQ2 != null) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b009);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            BasePreviewToolbarItem.LJIIJJI(c1441490nVQ2, strLJJIII);
        }
        if (value != null && (interfaceC1445130nbI = this.s) != null) {
            interfaceC1445130nbI.dt(value, str);
        }
        InterfaceC1445130nbI interfaceC1445130nbI2 = this.s;
        if (interfaceC1445130nbI2 != null) {
            interfaceC1445130nbI2.a8();
        }
        PreviewWidgetContext previewWidgetContextJg2 = Jg();
        if (previewWidgetContextJg2 != null && (interfaceC1162704ZyEl1 = previewWidgetContextJg2.el1()) != null) {
            interfaceC1162704ZyEl1.setValue(null);
        }
        if (C785730UlE.LIZ.getValue().booleanValue()) {
            RxBus.LIZJ().LIZ(new C1360670lP4(false, (String) null, (String) null, 14));
        }
    }

    public final void Dh() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ImageModel imageModel;
        IImageModel iImageModelLJ;
        PreviewWidgetContext previewWidgetContextJg;
        InterfaceC1162704Zy<Sticker> interfaceC1162704ZyEl1;
        InterfaceC1162304Zu interfaceC1162304Zu;
        Sticker sticker = this.q;
        if (sticker != null) {
            Lazy lazy = this.C;
            KProperty<Object>[] kPropertyArr = H;
            C0POQ c0poq = (C0POQ) IPreviewWidget.DefaultImpls.LIZLLL(lazy, this, kPropertyArr[1]);
            if (c0poq != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c0poq.e.LIZ(c0poq, C0POQ.f[0])) != null) {
                interfaceC1162304Zu.setValue(sticker);
            }
            if (this.r == 2 && (previewWidgetContextJg = Jg()) != null && (interfaceC1162704ZyEl1 = previewWidgetContextJg.el1()) != null) {
                interfaceC1162704ZyEl1.setValue(sticker);
            }
            ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.D, this, kPropertyArr[2])).Vl1().LIZ(new ALambdaS503S0200000_30(this, sticker, 43));
            this.p = true;
            if (sticker.isBlessing()) {
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.STICKER_TIPS_PREVIEW_ENABLE;
                if (pluginProperty.LIZ().booleanValue()) {
                    View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.__res_0x7f0d4180, (ViewGroup) null);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3a1_res_0x7f0abe81);
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ab83);
                    if (textView != null) {
                        textView.setText(strLJJIII);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS40S0100000_2(this, 253));
                    C1438100nPx c1438100nPx = new C1438100nPx(this.context);
                    c1438100nPx.d = viewInflate;
                    c1438100nPx.e = 0;
                    c1438100nPx.f6901m = 5L;
                    c1438100nPx.l = true;
                    c1438100nPx.LIZ();
                    View view = this.contentView;
                    if (view != null) {
                        c1438100nPx.LJIIIIZZ(view, 0, 1, C1621630sBy.LIZJ(-10.0f), C1621630sBy.LIZJ(-10.0f));
                    }
                    C289910BHu.LJ(pluginProperty, Boolean.FALSE);
                }
            }
            View view2 = this.contentView;
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.y2h);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (imageView != null) {
                C1484910odS icon = sticker.getIcon();
                if (icon != null) {
                    iImageModelLJ = icon.LJ();
                } else {
                    iImageModelLJ = null;
                }
                ImageUtil.LJ(imageView, iImageModelLJ, R.drawable.__res_0x7f086bbb);
            }
            C1441490nVQ c1441490nVQ = this.h;
            if (c1441490nVQ != null) {
                C1484910odS icon2 = sticker.getIcon();
                if (icon2 != null) {
                    imageModel = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, icon2.LJ());
                } else {
                    imageModel = null;
                }
                c1441490nVQ.LJIIL(imageModel, R.drawable.__res_0x7f086bbb, null, false);
            }
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1162704Zy interfaceC1162704Zy;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        C280670AsY c280670AsYLIZIZ;
        InterfaceC1162704Zy interfaceC1162704Zy2;
        Disposable disposableLIZIZ;
        super.onCreate();
        Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(C672490QJg.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 464), 205));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe2);
        if (new SSettingKey<Boolean>() { // from class: X.0OmV
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            PreviewWidgetContext.H.getClass();
            PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
            if (previewWidgetContextLIZ != null && (interfaceC1162704Zy2 = (InterfaceC1162704Zy) previewWidgetContextLIZ.C.LIZ(previewWidgetContextLIZ, PreviewWidgetContext.I[26])) != null && (disposableLIZIZ = DataContextExtensionKt.LIZIZ(interfaceC1162704Zy2, new ALambdaS914S0100000_30(this, 465))) != null) {
                IPreviewWidget.DefaultImpls.LIZ(this, disposableLIZIZ);
            }
        } else {
            PreviewWidgetContext.H.getClass();
            PreviewWidgetContext previewWidgetContextLIZ2 = C303170Bnk.LIZ();
            if (previewWidgetContextLIZ2 != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) previewWidgetContextLIZ2.C.LIZ(previewWidgetContextLIZ2, PreviewWidgetContext.I[26])) != null && (observableOnValueChanged = interfaceC1162704Zy.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 466), 205))) != null) {
                IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
            }
        }
        this.k = new ALambdaS886S0100000_2(this, 28);
        this.l = new ALambdaS833S0100000_2(this, 47);
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b009);
        C1621630sBy.LJJIII(R.string.__res_0x7f11b008);
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.dsq);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._3az_res_0x7f0abe7f);
        } else {
            textView = null;
        }
        LiveAccessibilityHelper.LIZ(this.containerView, strLJJIII);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(strLJJIII);
        }
        if (textView != null) {
            textView.setText(strLJJIII);
        }
        Dh();
        this.x = true;
        if (this.y && this.z != null) {
            Ch(this.f5696t, this.A);
            InterfaceC1438000nPn interfaceC1438000nPn = this.z;
            if (interfaceC1438000nPn != null) {
                interfaceC1438000nPn.LIZ(0);
            }
            this.y = false;
            this.z = null;
        }
        if (C1441520nVT.LJIIIZ(false, Jg().sl1().getValue().booleanValue())) {
            PreviewWidgetContext previewWidgetContextJg = Jg();
            C951570alE c951570alE = previewWidgetContextJg.q;
            KProperty<?>[] kPropertyArr = PreviewWidgetContext.I;
            this.s = (InterfaceC1445130nbI) ((InterfaceC1162304Zu) c951570alE.LIZ(previewWidgetContextJg, kPropertyArr[13])).getValue();
            PreviewWidgetContext previewWidgetContextJg2 = Jg();
            Disposable disposableSubscribe3 = ((InterfaceC1162704Zy) previewWidgetContextJg2.q.LIZ(previewWidgetContextJg2, kPropertyArr[13])).onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 467), 205));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe3);
        }
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && (c280670AsYLIZIZ = interfaceC1445080nbD.LIZIZ()) != null) {
            c280670AsYLIZIZ.LIZ(InterfaceC1438650nQq.class, this);
        }
    }

    @Override // X.InterfaceC1438650nQq
    public final void Bj0(String eventPage) {
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        Bh(eventPage);
    }

    public static boolean Ah(Sticker sticker) {
        Effect effect;
        String designerEncryptedId;
        Effect effect2 = sticker.getEffect();
        String designerId = null;
        if (effect2 != null) {
            designerId = effect2.getDesignerId();
        }
        if (designerId == null || designerId.length() == 0 || (effect = sticker.getEffect()) == null || (designerEncryptedId = effect.getDesignerEncryptedId()) == null || designerEncryptedId.length() == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Bh(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.PreviewStickerWidget.Bh(java.lang.String):void");
    }

    @Override // X.InterfaceC1438650nQq
    public final void LLII(int i, Sticker sticker) {
        this.q = sticker;
        this.r = i;
        if (isViewValid()) {
            Dh();
        }
    }

    @Override // X.InterfaceC1438650nQq
    public final void L8(InsertStickerInfo insertStickerInfo, InterfaceC1438000nPn listener) {
        Intrinsics.checkNotNullParameter(insertStickerInfo, "insertStickerInfo");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.x) {
            this.f5696t = insertStickerInfo;
            this.z = listener;
            this.y = true;
        } else if (this.w) {
            listener.LIZ(1003);
        } else {
            Ch(insertStickerInfo, insertStickerInfo.getInsertType());
            listener.LIZ(0);
        }
    }

    @Override // X.C15B6
    public final boolean LLLJ(Effect sticker, String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        List<String> tags = sticker.getTags();
        if (tags == null) {
            tags = new ArrayList<>();
        }
        if (tags.contains("filtered_by_preview_live")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sticker was filted, name:");
            sb.append(sticker.getName());
            sb.append("  effectId:");
            sb.append(sticker.getEffectId());
            sb.append("  unzipPath:");
            sb.append(sticker.getUnzipPath());
            ALogger.d("PreviewStickerWidget", StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    public final void zh(Sticker sticker, Function1<? super IBaseUser, Unit> function1) {
        String designerId;
        Effect effect;
        String designerEncryptedId;
        Single<C1430760nE7<IBaseUser, UserExtra>> singleLLILZIL;
        Disposable disposableSubscribe;
        if (this.E.containsKey(Long.valueOf(sticker.getId()))) {
            Object obj = ((LinkedHashMap) this.E).get(Long.valueOf(sticker.getId()));
            if (obj != 0) {
                function1.invoke(obj);
                return;
            }
            return;
        }
        Effect effect2 = sticker.getEffect();
        if (effect2 == null || (designerId = effect2.getDesignerId()) == null || !C280530AsK.LIZIZ(designerId) || (effect = sticker.getEffect()) == null || (designerEncryptedId = effect.getDesignerEncryptedId()) == null || (singleLLILZIL = ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).LLILZIL(designerId, designerEncryptedId)) == null || (disposableSubscribe = singleLLILZIL.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30(this, (PreviewStickerWidget) sticker, (Sticker) function1, (Function1<? super IBaseUser, Unit>) 9), 205), new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, sticker, 41), 205))) == null) {
            return;
        }
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
    }

    public final void Ch(InsertStickerInfo insertStickerInfo, InsertEffectType insertEffectType) {
        Effect effect;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String effectId;
        Sticker sticker;
        StickerType stickerType;
        String typeName;
        Effect effect2;
        this.f5696t = insertStickerInfo;
        if (insertStickerInfo != null && (effect = insertStickerInfo.getEffect()) != null) {
            this.A = insertEffectType;
            ImageModel imageModel = new ImageModel(effect.getIconUrl().getUri(), effect.getIconUrl().getUrlList());
            View view = this.contentView;
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y2h);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (imageView != null) {
                ImageUtil.LJ(imageView, imageModel, R.drawable.__res_0x7f086bbb);
            }
            IPreviewWidget.DefaultImpls.LJ(this, new ALambdaS555S0200000_30(this, imageModel, 21));
            C1431480nFH c1431480nFH = this.F;
            LiveStickerDialog liveStickerDialog = c1431480nFH.LIZJ;
            if (liveStickerDialog != null) {
                liveStickerDialog.setInsertEffectInfo(insertStickerInfo);
            }
            c1431480nFH.LJFF = insertStickerInfo;
            this.v = true;
            HashMap map = new HashMap();
            InsertStickerInfo insertStickerInfo2 = this.f5696t;
            String str = "";
            if (insertStickerInfo2 == null || (effect2 = insertStickerInfo2.getEffect()) == null || (effectId = effect2.getEffectId()) == null) {
                effectId = "";
            }
            map.put("sticker_id", effectId);
            InsertStickerInfo insertStickerInfo3 = this.f5696t;
            if (insertStickerInfo3 != null && (sticker = insertStickerInfo3.getSticker()) != null && (stickerType = sticker.getStickerType()) != null && (typeName = stickerType.getTypeName()) != null) {
                str = typeName;
            }
            map.put("sticker_type", str);
            C1432260nGX.LJI("livesdk_live_sticker_prior_disclosure_icon_show", "live_take_page", map);
        }
    }
}
