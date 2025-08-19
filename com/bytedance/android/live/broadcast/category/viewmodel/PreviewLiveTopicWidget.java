package com.bytedance.android.live.broadcast.category.viewmodel;

import X.AbstractC1444290nZw;
import X.AbstractC1444760nah;
import X.C1442900nXh;
import X.C1443010nXs;
import X.C1443760nZ5;
import X.C1444370na4;
import X.C1444690naa;
import X.C1444700nab;
import X.C1444740naf;
import X.C1606520rnb;
import X.C1954007eJ;
import X.C2359291HGy;
import X.C280670AsY;
import X.C289910BHu;
import X.C668970Q5s;
import X.C669020Q5x;
import X.InterfaceC1162204Zt;
import X.InterfaceC1443060nXx;
import X.InterfaceC1443210nYC;
import X.InterfaceC1445080nbD;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS117S0100000_30;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.api.BubblePosition;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.api.model.component.LiveTopicComponent;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.settings.config.LiveAnchorTopicConfig;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemBubbleInfo;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewLiveTopicWidget extends AbsPreviewWidget {
    public final String p = "PreviewLiveTagWidget";
    public final CompositeDisposable q = new CompositeDisposable();
    public final Lazy r = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 112));
    public final Lazy s = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(126));

    /* renamed from: t, reason: collision with root package name */
    public final Set<Integer> f5597t = SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 2, 3, 5, 11, 12, 3, 109});
    public final C1444700nab u = new C1444700nab(this);
    public TextView v;
    public HSImageView w;
    public View x;
    public View y;
    public Disposable z;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d388a;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    public final C1444690naa us() {
        return (C1444690naa) this.r.getValue();
    }

    public final boolean Bh() {
        ViewGroup viewGroup;
        View view = this.contentView;
        if (view != null && view.getVisibility() == 0 && (viewGroup = this.containerView) != null && viewGroup.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void Ah() {
        Map<String, String> mapIK;
        if (!Bh()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1444700nab c1444700nab = this.u;
        if (c1444700nab != null && (mapIK = c1444700nab.IK()) != null) {
            linkedHashMap.putAll(mapIK);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_pm_live_takepage_module_show", linkedHashMap, new Object[0]);
        Ch();
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        C280670AsY c280670AsYLIZIZ;
        super.onDestroy();
        this.q.clear();
        Disposable disposable = this.z;
        if (disposable != null) {
            disposable.dispose();
        }
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && (c280670AsYLIZIZ = interfaceC1445080nbD.LIZIZ()) != null) {
            c280670AsYLIZIZ.LIZIZ(InterfaceC1443060nXx.class);
        }
        C1444690naa c1444690naaUs = us();
        if (c1444690naaUs != null) {
            c1444690naaUs.n = null;
            c1444690naaUs.o = null;
            if (Intrinsics.areEqual(c1444690naaUs.f3334m, Boolean.FALSE)) {
                PluginProperty<Integer> pluginProperty = c1444690naaUs.k;
                C289910BHu.LJ(pluginProperty, Integer.valueOf(pluginProperty.LIZ().intValue() + 1));
            }
            c1444690naaUs.b.clear();
        }
    }

    public final void Ch() {
        ItemBubbleInfo itemBubbleInfo;
        View view = this.x;
        C1444690naa c1444690naaUs = us();
        if (c1444690naaUs != null) {
            Boolean boolLIZ = c1444690naaUs.l.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            if (!boolLIZ.booleanValue() && view != null && Bh()) {
                Disposable disposable = this.z;
                if (disposable != null) {
                    disposable.dispose();
                }
                RoomCreateInfo value = Jg().kl1().getValue();
                if (value == null) {
                    this.z = Jg().kl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 120), 76));
                    return;
                }
                Map<String, ItemBubbleInfo> map = value.K;
                if (map != null && (itemBubbleInfo = map.get("LiveTopic")) != null) {
                    C1954007eJ.LIZ.LIZ(this.context, view, itemBubbleInfo, itemBubbleInfo.b, BubblePosition.Bottom);
                    C1444690naa c1444690naaUs2 = us();
                    if (c1444690naaUs2 != null) {
                        PluginProperty<Boolean> pluginProperty = c1444690naaUs2.l;
                        Boolean bool = Boolean.TRUE;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, bool);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Dh() {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.category.viewmodel.PreviewLiveTopicWidget.Dh():void");
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C1442900nXh c1442900nXh;
        LiveTopicComponent liveTopicComponent;
        C1606520rnb c1606520rnb;
        Observable<T> observableLIZIZ;
        Disposable disposableSubscribe;
        C1606520rnb c1606520rnb2;
        Observable<T> observableLIZIZ2;
        Disposable disposableSubscribe2;
        C280670AsY c280670AsYLIZIZ;
        C1443760nZ5 c1443760nZ5;
        PropertyOwner<AbstractC1444760nah> propertyOwner;
        Disposable disposableSubscribe3;
        C280670AsY c280670AsYLIZIZ2;
        C1444370na4 c1444370na4;
        Observable<AbstractC1444290nZw> observableLIZ;
        Disposable disposableSubscribe4;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtIm1;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe5;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        IBrowserService iBrowserService;
        Observable<Unit> observableRegisterExternalMethodFactory;
        Disposable disposableSubscribe6;
        C280670AsY c280670AsYLIZIZ3;
        super.onCreate();
        this.v = (TextView) findViewById(R.id._1is_res_0x7f0ab320);
        this.w = (HSImageView) findViewById(R.id.mg_);
        this.x = findViewById(R.id.pb9);
        Long l = null;
        if (((C669020Q5x) C668970Q5s.N1.getValue(null, C668970Q5s.LIZ[376])).LIZ()) {
            this.y = findViewById(R.id._1bs_res_0x7f0ab208);
        }
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && (c280670AsYLIZIZ3 = interfaceC1445080nbD.LIZIZ()) != null) {
            c280670AsYLIZIZ3.LIZ(InterfaceC1443060nXx.class, this.u);
        }
        InterfaceC1443210nYC interfaceC1443210nYC = this.d;
        if ((interfaceC1443210nYC instanceof C1442900nXh) && (c1442900nXh = (C1442900nXh) interfaceC1443210nYC) != null && (liveTopicComponent = c1442900nXh.LIZIZ) != null && liveTopicComponent.isValidTopic()) {
            C1444690naa c1444690naaUs = us();
            if (c1444690naaUs != null) {
                c1444690naaUs.al1().setValue(Boolean.TRUE);
            }
            C1444690naa c1444690naaUs2 = us();
            if (c1444690naaUs2 != null) {
                InterfaceC1445080nbD interfaceC1445080nbD2 = this.f;
                PreviewWidgetContext dataContext = Jg();
                Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                c1444690naaUs2.n = interfaceC1445080nbD2;
                c1444690naaUs2.o = dataContext;
                c1444690naaUs2.f3334m = Boolean.FALSE;
                C1443010nXs c1443010nXs = c1444690naaUs2.c;
                if (c1443010nXs != null && (iBrowserService = (IBrowserService) ServiceManager.getService(IBrowserService.class)) != null && (observableRegisterExternalMethodFactory = iBrowserService.registerExternalMethodFactory(c1443010nXs)) != null && (disposableSubscribe6 = observableRegisterExternalMethodFactory.subscribe()) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe6, c1444690naaUs2.b);
                }
            }
            C1444690naa c1444690naaUs3 = us();
            if (c1444690naaUs3 != null) {
                c1444690naaUs3.bl1().setValue(liveTopicComponent);
                if (liveTopicComponent != null) {
                    ImageModel imageModel = liveTopicComponent.icon;
                    if (imageModel != null) {
                        c1444690naaUs3.f.LIZJ(imageModel);
                    }
                    str = liveTopicComponent.schema;
                } else {
                    str = null;
                }
                c1444690naaUs3.j = str;
                if (liveTopicComponent != null) {
                    Long l2 = liveTopicComponent.topicFrom;
                    if (l2 != null && l2.longValue() == 1) {
                        int iIntValue = c1444690naaUs3.k.LIZ().intValue();
                        LiveAnchorTopicConfig value = LiveAnchorTopicConfig.LIZJ.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        if (iIntValue >= value.LIZIZ()) {
                            c1444690naaUs3.h.LIZJ(new C1444740naf(true, null, null, c1444690naaUs3.j));
                        } else {
                            if (liveTopicComponent != null) {
                                str5 = liveTopicComponent.shortTopicContent;
                                str6 = liveTopicComponent.topicContent;
                            } else {
                                str5 = null;
                                str6 = null;
                            }
                            C1444740naf c1444740naf = new C1444740naf(false, str5, str6, c1444690naaUs3.j);
                            if (liveTopicComponent != null) {
                                str7 = liveTopicComponent.id;
                            } else {
                                str7 = null;
                            }
                            c1444740naf.LJ = String.valueOf(str7);
                            if (liveTopicComponent != null) {
                                l = liveTopicComponent.topicType;
                            }
                            c1444740naf.LJFF = l;
                            c1444740naf.LJII = true;
                            c1444690naaUs3.h.LIZJ(c1444740naf);
                        }
                    } else {
                        Long l3 = liveTopicComponent.topicFrom;
                        if (l3 != null && l3.longValue() == 2) {
                            if (liveTopicComponent != null) {
                                str2 = liveTopicComponent.shortTopicContent;
                                str3 = liveTopicComponent.topicContent;
                            } else {
                                str2 = null;
                                str3 = null;
                            }
                            C1444740naf c1444740naf2 = new C1444740naf(true, str2, str3, c1444690naaUs3.j);
                            if (liveTopicComponent != null) {
                                str4 = liveTopicComponent.id;
                            } else {
                                str4 = null;
                            }
                            c1444740naf2.LJ = String.valueOf(str4);
                            if (liveTopicComponent != null) {
                                l = liveTopicComponent.topicType;
                            }
                            c1444740naf2.LJFF = l;
                            c1444740naf2.LJI = true;
                            c1444690naaUs3.h.LIZJ(c1444740naf2);
                        }
                    }
                }
            }
            StartLiveViewModel startLiveViewModel = (StartLiveViewModel) this.s.getValue();
            if (startLiveViewModel != null && (interfaceC1162204ZtIm1 = startLiveViewModel.im1()) != null && (observableOnValueChanged = interfaceC1162204ZtIm1.onValueChanged()) != null && (disposableSubscribe5 = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 115), 76))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe5, this.q);
            }
            InterfaceC1445080nbD interfaceC1445080nbD3 = this.f;
            if (interfaceC1445080nbD3 != null && (c280670AsYLIZIZ2 = interfaceC1445080nbD3.LIZIZ()) != null && (c1444370na4 = (C1444370na4) c280670AsYLIZIZ2.getAbility(C1444370na4.class)) != null && (observableLIZ = c1444370na4.LIZ()) != null && (disposableSubscribe4 = observableLIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 116), 76))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe4, this.q);
            }
            InterfaceC1445080nbD interfaceC1445080nbD4 = this.f;
            if (interfaceC1445080nbD4 != null && (c280670AsYLIZIZ = interfaceC1445080nbD4.LIZIZ()) != null && (c1443760nZ5 = (C1443760nZ5) c280670AsYLIZIZ.getAbility(C1443760nZ5.class)) != null && (propertyOwner = c1443760nZ5.b) != null && (disposableSubscribe3 = propertyOwner.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 117), 76))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe3, this.q);
            }
            C1444690naa c1444690naaUs4 = us();
            if (c1444690naaUs4 != null && (c1606520rnb2 = c1444690naaUs4.g) != null && (observableLIZIZ2 = c1606520rnb2.LIZIZ()) != 0 && (disposableSubscribe2 = observableLIZIZ2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 118), 76))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.q);
            }
            C1444690naa c1444690naaUs5 = us();
            if (c1444690naaUs5 != null && (c1606520rnb = c1444690naaUs5.i) != null && (observableLIZIZ = c1606520rnb.LIZIZ()) != 0 && (disposableSubscribe = observableLIZIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 119), 76))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.q);
            }
            View view = this.x;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS43S0100000_6(this, 38));
            }
            View view2 = this.y;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 177));
                return;
            }
            return;
        }
        dc();
        C1444690naa c1444690naaUs6 = us();
        if (c1444690naaUs6 != null) {
            c1444690naaUs6.al1().setValue(Boolean.FALSE);
        }
    }

    public final void zh(boolean z) {
        int i;
        float f;
        if (z) {
            i = -1;
        } else {
            i = -1711276033;
        }
        TextView textView = this.v;
        if (textView != null) {
            textView.setTextColor(i);
        }
        HSImageView hSImageView = this.w;
        if (hSImageView != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            hSImageView.setAlpha(f);
        }
    }
}
