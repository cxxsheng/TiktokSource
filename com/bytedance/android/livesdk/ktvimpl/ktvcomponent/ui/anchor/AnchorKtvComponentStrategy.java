package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.anchor;

import X.AbstractC1443570nYm;
import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.C0C5T;
import X.C0C62;
import X.C0CCE;
import X.C0PVZ;
import X.C0PWP;
import X.C0PWW;
import X.C0PWZ;
import X.C1927107Zy;
import X.C268680AYd;
import X.C271180AdF;
import X.C313670CBe;
import X.C650330PWa;
import X.C650350PWc;
import X.C668970Q5s;
import X.C909610ZfY;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import X.InterfaceC312270C5u;
import X.InterfaceC649360PSh;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import Y.AObjectS72S0200000_15;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.midi.KtvComponentProgressView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class AnchorKtvComponentStrategy implements C0PWZ, Observer<KVData> {
    public C650350PWc a;
    public TextView b;
    public View c;
    public final CompositeDisposable d = new CompositeDisposable();
    public LiveWidget e;
    public Function2<? super String, ? super JSONObject, Unit> f;
    public boolean g;
    public Integer h;
    public Integer i;
    public long j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Function1<? super Long, Unit> f6724m;

    @Override // X.C0PWZ
    public final void LIZJ() {
    }

    @Override // X.C0PWZ
    public final void LJ() {
    }

    @Override // X.C0PWZ
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3d7f;
    }

    @Override // X.C0PWZ
    public final void LJI() {
        if (this.g) {
            C271180AdF.LJ("sing_song", false);
        }
        this.g = false;
    }

    @Override // X.C0PWZ
    public final Context getContext() {
        LiveWidget liveWidget = this.e;
        if (liveWidget != null) {
            return liveWidget.context;
        }
        return null;
    }

    @Override // X.C0PWZ
    public final DataCenter getDataCenter() {
        LiveWidget liveWidget = this.e;
        if (liveWidget != null) {
            return liveWidget.getDataCenter();
        }
        return null;
    }

    @Override // X.C0PWZ
    public final void onDestroy() {
        DataCenter dataCenter;
        this.d.dispose();
        LiveWidget liveWidget = this.e;
        if (liveWidget != null && (dataCenter = liveWidget.dataCenter) != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // X.C0PWZ
    public final void LIZ() {
        String str;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        long jLongValue;
        if (this.g) {
            str = "score";
        } else {
            str = "sing_song";
        }
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        long jLongValue2 = 0;
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null) {
            Long value2 = value.e.getValue();
            if (value2 != null) {
                jLongValue = value2.longValue();
            } else {
                jLongValue = 0;
            }
            Long lZk1 = value.Zk1();
            if (lZk1 != null) {
                jLongValue2 = lZk1.longValue();
            }
            jLongValue2 += jLongValue;
        }
        C271180AdF.LIZLLL(str, this.g, Long.valueOf(jLongValue2), null, 16);
    }

    @Override // X.C0PWZ
    public final void LJFF(Function1<? super Long, Unit> function1) {
        this.f6724m = function1;
    }

    @Override // X.C0PWZ
    public final void LJIIIIZZ(int i) {
        if (!this.g) {
            C271180AdF.LJ("score", false);
            this.g = true;
        }
    }

    @Override // X.C0PWZ
    public final void LIZIZ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
        HSImageView hSImageView;
        Intrinsics.checkNotNullParameter(valid, "valid");
        C650350PWc c650350PWc = this.a;
        if (c650350PWc != null && (hSImageView = c650350PWc.LJIIIZ) != null) {
            hSImageView.setVisibility(0);
        }
    }

    @Override // X.C0PWZ
    public final void LJII(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
        HSImageView hSImageView;
        Intrinsics.checkNotNullParameter(valid, "valid");
        C650350PWc c650350PWc = this.a;
        if (c650350PWc != null && (hSImageView = c650350PWc.LJIIIZ) != null) {
            hSImageView.setVisibility(0);
        }
    }

    @Override // X.C0PWZ
    public final void LJIIIZ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
        HSImageView hSImageView;
        Intrinsics.checkNotNullParameter(valid, "valid");
        C650350PWc c650350PWc = this.a;
        if (c650350PWc != null && (hSImageView = c650350PWc.LJIIIZ) != null) {
            hSImageView.setVisibility(8);
        }
    }

    @Override // X.C0PWZ
    public final void LJIIJ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
        HSImageView hSImageView;
        Intrinsics.checkNotNullParameter(valid, "valid");
        C650350PWc c650350PWc = this.a;
        if (c650350PWc != null && (hSImageView = c650350PWc.LJIIIZ) != null) {
            hSImageView.setVisibility(8);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -774172322 && key.equals("cmd_dismiss_dialog_end")) {
            this.k = true;
        }
    }

    public final void LJIILIIL(long j) {
        DataCenter dataCenter;
        KtvContext.L1.getClass();
        if (C0PWP.LJII()) {
            View view = this.c;
            if (view != null) {
                view.setVisibility(0);
            }
            TextView textView = this.b;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = this.c;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        if (j == 0) {
            TextView textView2 = this.b;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            TextView textView3 = this.b;
            if (textView3 != null) {
                textView3.setText(String.valueOf(j));
            }
            TextView textView4 = this.b;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
        }
        LiveWidget liveWidget = this.e;
        if (liveWidget != null && (dataCenter = liveWidget.dataCenter) != null) {
            dataCenter.lambda$put$1("data_ksong_unread_count", Integer.valueOf((int) j));
        }
    }

    public final void onAudienceInteractChangedEvent(C0C5T c0c5t) {
        Integer num;
        Integer num2;
        if (c0c5t.LIZ == 1) {
            num = 0;
            num2 = 4;
        } else {
            num = 4;
            num2 = 0;
        }
        int iIntValue = num2.intValue();
        num.intValue();
        int currentUiLayout = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentUiLayout();
        LJIIL(num, Integer.valueOf(currentUiLayout));
        LJIIJJI(num2, Integer.valueOf(currentUiLayout));
        this.h = Integer.valueOf(iIntValue);
        this.i = Integer.valueOf(currentUiLayout);
    }

    public final void LJIIJJI(Integer num, Integer num2) {
        Boolean value;
        boolean z;
        String str;
        String str2;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyGl1;
        Integer value2;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
        String strLJJIIJZLJL = KtvLoggerHelper.LJJIIJZLJL(this.h, this.i);
        String strLJJIIJZLJL2 = KtvLoggerHelper.LJJIIJZLJL(num, num2);
        if (!Intrinsics.areEqual(strLJJIIJZLJL, strLJJIIJZLJL2)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.j = jCurrentTimeMillis;
            Function1<? super Long, Unit> function1 = this.f6724m;
            if (function1 != null) {
                function1.invoke(Long.valueOf(jCurrentTimeMillis));
            }
            C650330PWa.n.getClass();
            C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
            if (c650330PWaLIZ != null && (interfaceC1162704ZyJl1 = c650330PWaLIZ.jl1()) != null) {
                value = interfaceC1162704ZyJl1.getValue();
            } else {
                value = null;
            }
            C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
            if (c650330PWaLIZ2 != null && (interfaceC1162704ZyGl1 = c650330PWaLIZ2.gl1()) != null && (value2 = interfaceC1162704ZyGl1.getValue()) != null && value2.intValue() == 2) {
                z = true;
            } else {
                z = false;
            }
            if (Intrinsics.areEqual(value, Boolean.TRUE)) {
                str = "on";
            } else {
                str = "off";
            }
            if (z) {
                str2 = "auto";
            } else {
                str2 = "function_switch";
            }
            C271180AdF.LJFF(str2, str, strLJJIIJZLJL2, strLJJIIJZLJL2);
        }
    }

    public final void LJIIL(Integer num, Integer num2) {
        Boolean value;
        boolean z;
        String str;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyGl1;
        Integer value2;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
        String strLJJIIJZLJL = KtvLoggerHelper.LJJIIJZLJL(num, num2);
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.j) / 1000;
        if (jCurrentTimeMillis > 0) {
            C650330PWa.n.getClass();
            C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
            String str2 = null;
            if (c650330PWaLIZ != null && (interfaceC1162704ZyJl1 = c650330PWaLIZ.jl1()) != null) {
                value = interfaceC1162704ZyJl1.getValue();
            } else {
                value = null;
            }
            C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
            if (c650330PWaLIZ2 != null && (interfaceC1162704ZyGl1 = c650330PWaLIZ2.gl1()) != null && (value2 = interfaceC1162704ZyGl1.getValue()) != null && value2.intValue() == 2) {
                z = true;
            } else {
                z = false;
            }
            if (Intrinsics.areEqual(value, Boolean.TRUE)) {
                str = "on";
            } else {
                str = "off";
            }
            if (z) {
                str2 = "auto";
            }
            C271180AdF.LIZJ(jCurrentTimeMillis, "function_switch", str, strLJJIIJZLJL, strLJJIIJZLJL, str2);
        }
    }

    @Override // X.C0PWZ
    public final void LIZLLL(LiveWidget widget, C0PWW c0pww, C650350PWc ktvComponentCommonUIViewHolder, Function2<? super String, ? super JSONObject, Unit> seiSender) {
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2;
        InterfaceC312270C5u value2;
        BehaviorSubject behaviorSubjectLIZ;
        Disposable disposableSubscribe2;
        Integer numValueOf;
        InterfaceC649360PSh value3;
        Observable observableObserveOn;
        Disposable disposableSubscribe3;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value4;
        BehaviorSubject behaviorSubjectFj;
        Disposable disposableSubscribe4;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2;
        C0CCE value5;
        BehaviorSubject behaviorSubjectJj;
        Disposable disposableSubscribe5;
        ViewParent parent;
        ViewGroup viewGroup;
        HSImageView hSImageView;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
        Observable<AbstractC1443570nYm<Boolean>> observableOnValueChanged;
        Disposable disposableSubscribe6;
        InterfaceC1162704Zy<Long> interfaceC1162704ZyHl1;
        Observable<AbstractC1443570nYm<Long>> observableOnValueChanged2;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(ktvComponentCommonUIViewHolder, "ktvComponentCommonUIViewHolder");
        Intrinsics.checkNotNullParameter(seiSender, "seiSender");
        this.j = System.currentTimeMillis();
        this.a = ktvComponentCommonUIViewHolder;
        this.f = seiSender;
        this.e = widget;
        widget.dataCenter.observe("cmd_dismiss_dialog_end", this);
        this.b = (TextView) widget.findViewById(R.id.nx8);
        this.c = widget.findViewById(R.id.nzp);
        ImageView imageView = (ImageView) widget.findViewById(R.id.n0r);
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f086dc5);
        }
        if (c0pww != null) {
            NextLiveData<Long> nextLiveData = c0pww.d;
            if (nextLiveData != null) {
                nextLiveData.observe(widget, new AObjectS153S0100000_15(this, 150));
            }
            NextLiveData<Long> nextLiveData2 = c0pww.e;
            if (nextLiveData2 != null) {
                nextLiveData2.observe(widget, new AObjectS72S0200000_15(c0pww, this, 9));
            }
            MutableLiveData<Long> mutableLiveData = c0pww.f;
            if (mutableLiveData != null) {
                mutableLiveData.observe(widget, new AObjectS72S0200000_15(c0pww, this, 10));
            }
        }
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162704ZyHl1 = ktvContextLJI.hl1()) != null && (observableOnValueChanged2 = interfaceC1162704ZyHl1.onValueChanged()) != null) {
            observableOnValueChanged2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(c0pww, this, 99), 246));
        }
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyJl1 = c650330PWaLIZ.jl1()) != null && (observableOnValueChanged = interfaceC1162704ZyJl1.onValueChanged()) != null && (disposableSubscribe6 = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(c0pww, 562), 246))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe6, this.d);
        }
        ViewGroup viewGroup2 = ktvComponentCommonUIViewHolder.LJFF;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
        KtvComponentProgressView ktvComponentProgressView = ktvComponentCommonUIViewHolder.LJI;
        if (ktvComponentProgressView != null) {
            ktvComponentProgressView.setProgress(100.0f);
        }
        float score = DeviceScoreHelper.getScore(true);
        Integer numValueOf2 = null;
        if (score > 0.0f && score < ((Number) C668970Q5s.LLLLZIL.getValue(null, C668970Q5s.LIZ[207])).floatValue()) {
            HSImageView hSImageView2 = ktvComponentCommonUIViewHolder.LJIIIZ;
            if (hSImageView2 != null) {
                parent = hSImageView2.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null && (hSImageView = ktvComponentCommonUIViewHolder.LJIIIZ) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, hSImageView);
            }
        } else {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(C1927107Zy.LIZ((String) C668970Q5s.LLIIJLIL.getValue(null, C668970Q5s.LIZ[114]))));
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            HSImageView hSImageView3 = ktvComponentCommonUIViewHolder.LJIIIZ;
            if (hSImageView3 != null) {
                hSImageView3.setController(abstractDraweeControllerBuild);
            }
        }
        C271180AdF.LJ("sing_song", false);
        if (C0PWP.LJIIJ()) {
            C0C62 c0c62LIZJ = C313670CBe.LIZJ();
            if (c0c62LIZJ != null && (interfaceC1702406epLLIIZ2 = c0c62LIZJ.LLIIZ()) != null && (value5 = interfaceC1702406epLLIIZ2.getValue()) != null && (behaviorSubjectJj = value5.jj()) != null && (disposableSubscribe5 = behaviorSubjectJj.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 563), 246))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe5, this.d);
            }
            C0C62 c0c62LIZJ2 = C313670CBe.LIZJ();
            if (c0c62LIZJ2 != null && (interfaceC1702406epLLIIZ = c0c62LIZJ2.LLIIZ()) != null && (value4 = interfaceC1702406epLLIIZ.getValue()) != null && (behaviorSubjectFj = value4.fj()) != null && (disposableSubscribe4 = behaviorSubjectFj.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 564), 246))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe4, this.d);
            }
        } else {
            C0C62 c0c62LIZJ3 = C313670CBe.LIZJ();
            if (c0c62LIZJ3 != null && (interfaceC1702406epLJJ2 = c0c62LIZJ3.LJJ()) != null && (value2 = interfaceC1702406epLJJ2.getValue()) != null && (behaviorSubjectLIZ = value2.LIZ()) != null && (disposableSubscribe2 = behaviorSubjectLIZ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 560), 246))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.d);
            }
            C0C62 c0c62LIZJ4 = C313670CBe.LIZJ();
            if (c0c62LIZJ4 != null && (interfaceC1702406epLJJ = c0c62LIZJ4.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 561), 246))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.d);
            }
        }
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C0C5T.class);
        if (observableLIZIZ != null && (observableObserveOn = observableLIZIZ.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe3 = observableObserveOn.subscribe(new AConsumerS102S0100000_15((Function1) new AnchorKtvComponentStrategy$onWidgetCreate$12(this), 246))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.d);
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            numValueOf = Integer.valueOf(iInteractService.getCurrentScene());
        } else {
            numValueOf = null;
        }
        this.h = numValueOf;
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 != null) {
            numValueOf2 = Integer.valueOf(iInteractService2.getCurrentUiLayout());
        }
        this.i = numValueOf2;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1 = C0PWP.LJI().ol1();
        if (interfaceC1162704ZyOl1 != null && (value3 = interfaceC1162704ZyOl1.getValue()) != null) {
            value3.Yg0(widget, new Observer() { // from class: X.0AdJ
                /* JADX WARN: Code restructure failed: missing block: B:26:0x003b, code lost:
                
                    if ((r1 instanceof X.C0PWA) != false) goto L27;
                 */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
                @Override // androidx.lifecycle.Observer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onChanged(java.lang.Object r3) {
                    /*
                        r2 = this;
                        X.0ZfY r3 = (X.C909610ZfY) r3
                        X.0Aaa r0 = X.C307620Buv.f
                        r0.getClass()
                        boolean r0 = X.C269530Aaa.LIZLLL()
                        if (r0 == 0) goto L46
                        int r1 = X.C269530Aaa.LIZ()
                        r0 = 2
                        if (r1 != r0) goto L46
                        r0 = 0
                        if (r3 == 0) goto L61
                        STATE r1 = r3.LIZ
                    L19:
                        boolean r1 = r1 instanceof X.C0PWE
                        if (r1 != 0) goto L25
                        if (r3 == 0) goto L5f
                        STATE r1 = r3.LIZJ
                    L21:
                        boolean r1 = r1 instanceof X.C0PWE
                        if (r1 != 0) goto L3d
                    L25:
                        if (r3 == 0) goto L5d
                        STATE r1 = r3.LIZ
                    L29:
                        boolean r1 = r1 instanceof X.C0PWA
                        if (r1 != 0) goto L4b
                        if (r3 == 0) goto L49
                        STATE r1 = r3.LIZ
                    L31:
                        boolean r1 = r1 instanceof X.C0PWB
                        if (r1 != 0) goto L4b
                        if (r3 == 0) goto L47
                        STATE r1 = r3.LIZJ
                    L39:
                        boolean r1 = r1 instanceof X.C0PWA
                        if (r1 == 0) goto L4b
                    L3d:
                        X.0PWu r0 = com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt.LIZLLL()
                        if (r0 == 0) goto L46
                        r0.LIZ()
                    L46:
                        return
                    L47:
                        r1 = r0
                        goto L39
                    L49:
                        r1 = r0
                        goto L31
                    L4b:
                        if (r3 == 0) goto L4f
                        STATE r0 = r3.LIZJ
                    L4f:
                        boolean r0 = r0 instanceof X.C650160PVj
                        if (r0 == 0) goto L46
                        X.0PWu r0 = com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt.LIZLLL()
                        if (r0 == 0) goto L46
                        r0.LJIILL()
                        return
                    L5d:
                        r1 = r0
                        goto L29
                    L5f:
                        r1 = r0
                        goto L21
                    L61:
                        r1 = r0
                        goto L19
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C271220AdJ.onChanged(java.lang.Object):void");
                }
            }, false);
        }
        this.l = true;
    }
}
