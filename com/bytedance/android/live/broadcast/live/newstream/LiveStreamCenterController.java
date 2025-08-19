package com.bytedance.android.live.broadcast.live.newstream;

import X.AbstractC638890Ouy;
import X.AbstractC656170Phk;
import X.C0PZG;
import X.C0QCS;
import X.C631200OiZ;
import X.C631820OjZ;
import X.C637700Ot3;
import X.C637880OtL;
import X.C638800Oup;
import X.C638820Our;
import X.C638830Ous;
import X.C638840Out;
import X.C638850Ouu;
import X.C638860Ouv;
import X.C638960Ov5;
import X.C656140Phh;
import X.C672510QJi;
import X.InterfaceC631080OiN;
import X.InterfaceC637760Ot9;
import X.InterfaceC639050OvE;
import X.InterfaceC639450Ovs;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.camera.CameraDirtyCheckController;
import com.bytedance.android.live.broadcast.live.newstream.LiveStreamCenterController;
import com.bytedance.android.live.broadcast.live.newstream.proxy.EffectForPreview;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.utils.TransportContextUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LiveStreamCenterController implements InterfaceC639050OvE {
    public final LiveStream4Holder LIZ;
    public final C0PZG LIZIZ;
    public final CompositeDisposable LIZJ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Ot3] */
    @Override // X.InterfaceC639050OvE
    public final C637700Ot3 LIZ() {
        return new C0QCS(this) { // from class: X.0Ot3
            public final LiveStreamCenterController a;

            public static void LIZ(InterfaceC639450Ovs interfaceC639450Ovs, int i) {
                if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs)) {
                    interfaceC639450Ovs.switchVideoCapture(i);
                    return;
                }
                Object[] objArr = {Integer.valueOf(i)};
                if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs, objArr)) {
                    interfaceC639450Ovs.switchVideoCapture(i);
                    return;
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
                extraInfo.setHashTokenValue(-1513148717);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
                interfaceC639450Ovs.switchVideoCapture(i);
            }

            @Override // X.InterfaceC639670OwE
            public final void LLZILL(int i, int i2) {
            }

            @Override // X.InterfaceC639670OwE
            public final void ge(boolean z) {
            }

            @Override // X.InterfaceC639670OwE
            public final float getPreviewFps() {
                return 0.0f;
            }

            @Override // X.InterfaceC639670OwE
            public final List<Point> LLD() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.InterfaceC639670OwE
            public final void closeCamera() {
                this.a.stop();
            }

            @Override // X.InterfaceC639670OwE
            public final void openCamera() {
                this.a.startCapture();
            }

            @Override // X.InterfaceC639670OwE
            public final View G() {
                InterfaceC639450Ovs interfaceC639450Ovs = this.a.LIZ.LIZ;
                if (interfaceC639450Ovs != null) {
                    return interfaceC639450Ovs.getSurfaceView();
                }
                return null;
            }

            @Override // X.C0QCS
            public final void Nh() {
                InterfaceC639450Ovs interfaceC639450Ovs = this.a.LIZ.LIZ;
                if (interfaceC639450Ovs != null) {
                    interfaceC639450Ovs.r();
                }
            }

            @Override // X.C0QCS
            public final void c() {
                InterfaceC639450Ovs interfaceC639450Ovs = this.a.LIZ.LIZ;
                if (interfaceC639450Ovs != null) {
                    interfaceC639450Ovs.c();
                }
            }

            @Override // X.C0QCS
            public final void kE() {
                InterfaceC639450Ovs interfaceC639450Ovs = this.a.LIZ.LIZ;
                if (interfaceC639450Ovs != null) {
                    interfaceC639450Ovs.w();
                }
            }

            @Override // X.InterfaceC639670OwE
            public final Point LJIILJJIL() {
                InterfaceC639450Ovs interfaceC639450Ovs = this.a.LIZ.LIZ;
                if (interfaceC639450Ovs != null) {
                    return new Point(interfaceC639450Ovs.y(), interfaceC639450Ovs.d0());
                }
                return null;
            }

            @Override // X.InterfaceC639670OwE
            public final boolean LJJJLL() {
                C15863062w c15863062wP0;
                InterfaceC639450Ovs interfaceC639450Ovs = this.a.LIZ.LIZ;
                if (interfaceC639450Ovs == null || (c15863062wP0 = interfaceC639450Ovs.p0()) == null || c15863062wP0.LIZ != 1) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC639670OwE
            public final Point LLIILZL() {
                InterfaceC639450Ovs interfaceC639450Ovs = this.a.LIZ.LIZ;
                if (interfaceC639450Ovs != null) {
                    return new Point(interfaceC639450Ovs.y(), interfaceC639450Ovs.d0());
                }
                return new Point();
            }

            @Override // X.C0QCS
            public final void T() {
                InterfaceC639450Ovs interfaceC639450Ovs = this.a.LIZ.LIZ;
                if (interfaceC639450Ovs != null) {
                    new CameraDirtyCheckController(interfaceC639450Ovs, "live_take_page").LIZJ("live_take_page");
                }
            }

            @Override // X.InterfaceC639670OwE
            public final C637690Ot2 getCameraECInfo() {
                InterfaceC637670Ot0 interfaceC637670Ot0LJFF;
                C629190OfK c629190OfKLIZ;
                InterfaceC639450Ovs interfaceC639450Ovs = this.a.LIZ.LIZ;
                if (interfaceC639450Ovs == null || (interfaceC637670Ot0LJFF = interfaceC639450Ovs.LJFF()) == null || (c629190OfKLIZ = interfaceC637670Ot0LJFF.LIZ()) == null) {
                    return null;
                }
                C637690Ot2 c637690Ot2 = new C637690Ot2();
                c637690Ot2.LIZ = c629190OfKLIZ.LIZ;
                c637690Ot2.LIZJ = c629190OfKLIZ.LIZJ;
                c637690Ot2.LIZIZ = c629190OfKLIZ.LIZIZ;
                return c637690Ot2;
            }

            @Override // X.C0QCS
            public final void switchCamera() {
                InterfaceC639450Ovs interfaceC639450Ovs = this.a.LIZ.LIZ;
                if (interfaceC639450Ovs != null) {
                    if (!HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs)) {
                        Object[] objArr = new Object[0];
                        if (!HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs, objArr)) {
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                            extraInfo.setHashTokenValue(1463746187);
                            extraInfo.psm = 0;
                            if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                                return;
                            }
                        }
                    }
                    interfaceC639450Ovs.M();
                }
            }

            {
                Intrinsics.checkNotNullParameter(this, "liveStreamController");
                this.a = this;
            }

            @Override // X.InterfaceC639670OwE
            public final void startZoom(float f) {
                InterfaceC639450Ovs interfaceC639450Ovs = this.a.LIZ.LIZ;
                if (interfaceC639450Ovs != null) {
                    interfaceC639450Ovs.startZoom(f);
                }
            }

            @Override // X.C0QCS
            public final void LJJLIIJ(int i) {
                if (i == 0) {
                    InterfaceC639450Ovs interfaceC639450Ovs = this.a.LIZ.LIZ;
                    if (interfaceC639450Ovs != null) {
                        LIZ(interfaceC639450Ovs, 2);
                        return;
                    }
                    return;
                }
                InterfaceC639450Ovs interfaceC639450Ovs2 = this.a.LIZ.LIZ;
                if (interfaceC639450Ovs2 == null) {
                    return;
                }
                LIZ(interfaceC639450Ovs2, i);
            }

            @Override // X.InterfaceC639670OwE
            public final void x2(int i) {
                InterfaceC637670Ot0 interfaceC637670Ot0LJFF;
                InterfaceC639450Ovs interfaceC639450Ovs = this.a.LIZ.LIZ;
                if (interfaceC639450Ovs != null && (interfaceC637670Ot0LJFF = interfaceC639450Ovs.LJFF()) != null) {
                    interfaceC637670Ot0LJFF.setExposureCompensation(i);
                }
            }

            @Override // X.InterfaceC639670OwE
            public final void setPreviewSize(int i, int i2) {
                InterfaceC639450Ovs interfaceC639450Ovs = this.a.LIZ.LIZ;
                if (interfaceC639450Ovs != null) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("videoCaptureWidth", i);
                    bundle.putInt("videoCaptureHeight", i2);
                    interfaceC639450Ovs.updateSdkParams(bundle.toString());
                }
            }

            @Override // X.InterfaceC639670OwE
            public final void nI(float f, float f2, float f3, float f4) {
                InterfaceC637670Ot0 interfaceC637670Ot0LJFF;
                InterfaceC639450Ovs interfaceC639450Ovs = this.a.LIZ.LIZ;
                if (interfaceC639450Ovs != null && (interfaceC637670Ot0LJFF = interfaceC639450Ovs.LJFF()) != null) {
                    interfaceC637670Ot0LJFF.setFocusAreas((int) f, (int) f2, (int) f3, (int) f4);
                }
            }
        };
    }

    @Override // X.InterfaceC639050OvE
    public final C637880OtL LIZLLL() {
        return this.LIZ.LIZIZ;
    }

    @Override // X.InterfaceC639050OvE
    public final InterfaceC639450Ovs getLiveStream() {
        return this.LIZ.LIZ;
    }

    @Override // X.InterfaceC639050OvE
    public final void startCapture() {
        this.LIZIZ.LIZ(C638860Ouv.LIZIZ);
    }

    @Override // X.InterfaceC639050OvE
    public final EffectForPreview LJIIIIZZ() {
        LiveStream4Holder liveStream4Holder = this.LIZ;
        return new EffectForPreview(liveStream4Holder.LIZ, liveStream4Holder.LIZIZ);
    }

    @Override // X.InterfaceC639050OvE
    public final void destroy() {
        this.LIZIZ.LIZ(C638850Ouu.LIZIZ);
        this.LIZJ.clear();
    }

    @Override // X.InterfaceC639050OvE
    public final void stop() {
        this.LIZIZ.LIZ(new AbstractC638890Ouy() { // from class: X.0Ouq
        });
    }

    @Override // X.InterfaceC639050OvE
    public final void LJ() {
        LiveStream4Holder liveStream4Holder = this.LIZ;
        liveStream4Holder.getClass();
        ALogger.i("LiveStream4Holder", "refreshEffectBind");
        C637880OtL c637880OtL = liveStream4Holder.LIZIZ;
        InterfaceC637760Ot9 interfaceC637760Ot9 = c637880OtL.a;
        if (interfaceC637760Ot9 != null) {
            interfaceC637760Ot9.LIZ(c637880OtL);
        }
    }

    @Override // X.InterfaceC639050OvE
    public final void pause(String reasonLivePause) {
        Intrinsics.checkNotNullParameter(reasonLivePause, "reasonLivePause");
        this.LIZIZ.LIZ(new C638830Ous(reasonLivePause));
    }

    @Override // X.InterfaceC639050OvE
    public final void resume(String reasonLiveResume) {
        Intrinsics.checkNotNullParameter(reasonLiveResume, "reasonLiveResume");
        this.LIZIZ.LIZ(new C638840Out(reasonLiveResume));
    }

    @Override // X.InterfaceC639050OvE
    public final void LIZJ(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        LiveStream4Holder liveStream4Holder = this.LIZ;
        liveStream4Holder.getClass();
        InterfaceC639450Ovs interfaceC639450Ovs = liveStream4Holder.LIZ;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.X(surfaceView);
        }
    }

    @Override // X.InterfaceC639050OvE
    public final void LJIIJ(InterfaceC631080OiN l) {
        Intrinsics.checkNotNullParameter(l, "l");
        C631200OiZ c631200OiZ = this.LIZ.LJ;
        if (c631200OiZ != null) {
            c631200OiZ.a.add(l);
        }
    }

    public LiveStreamCenterController(Context context) {
        LiveStream4Holder liveStream4Holder = new LiveStream4Holder();
        this.LIZ = liveStream4Holder;
        this.LIZIZ = new C0PZG(liveStream4Holder);
        this.LIZJ = new CompositeDisposable();
        if (context != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update Context ");
            sb.append(context.hashCode());
            ALogger.i("LiveStreamCenterController", StringBuilderCache.release(sb));
            TransportContextUtils.initContext(context);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC639050OvE
    public final void LIZIZ(String sdkParam) {
        if (((AbstractC656170Phk) this.LIZIZ.LIZJ.c).compareTo(C656140Phh.c) >= 0 && sdkParam != null && sdkParam.length() > 0) {
            LiveStream4Holder liveStream4Holder = this.LIZ;
            liveStream4Holder.getClass();
            Intrinsics.checkNotNullParameter(sdkParam, "sdkParam");
            ALogger.i("LiveStream4Holder", "updateSdkParams");
            InterfaceC639450Ovs interfaceC639450Ovs = liveStream4Holder.LIZ;
            if (interfaceC639450Ovs != null) {
                interfaceC639450Ovs.updateSdkParams(sdkParam);
            }
        }
    }

    @Override // X.InterfaceC639050OvE
    public final SurfaceView LJFF(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        SurfaceView surfaceView = new SurfaceView(container.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(surfaceView, new ViewGroup.LayoutParams(-1, -1));
        surfaceView.getHolder().setFormat(-2);
        container.addView(surfaceView);
        LIZJ(surfaceView);
        return surfaceView;
    }

    @Override // X.InterfaceC639050OvE
    public final void LJIIIZ(C672510QJi l) {
        Intrinsics.checkNotNullParameter(l, "l");
        LiveStream4Holder liveStream4Holder = this.LIZ;
        liveStream4Holder.getClass();
        C631820OjZ c631820OjZ = liveStream4Holder.LIZLLL;
        if (c631820OjZ != null) {
            Iterator<Triple<Integer, Integer, Integer>> it = c631820OjZ.b.iterator();
            while (it.hasNext()) {
                Triple<Integer, Integer, Integer> next = it.next();
                if (next != null) {
                    l.onInfo(next.getFirst().intValue(), next.getSecond().intValue(), next.getThird().intValue());
                }
            }
            c631820OjZ.c.add(l);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC639050OvE
    public final Disposable LJI(Function1<? super InterfaceC639050OvE, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (C638800Oup.LIZ.getValue().booleanValue()) {
            PropertyOwner propertyOwner = this.LIZIZ.LJ;
            Observable<T> observableStartWith = propertyOwner.startWith((PropertyOwner) propertyOwner.c);
            final ALambdaS899S0100000_15 aLambdaS899S0100000_15 = new ALambdaS899S0100000_15(this, 9);
            return observableStartWith.filter(new Predicate(aLambdaS899S0100000_15) { // from class: X.0OrW
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS899S0100000_15, "function");
                    this.a = aLambdaS899S0100000_15;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).take(1L).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15((Function1) action, (Function1<? super InterfaceC639050OvE, Unit>) this, (LiveStreamCenterController) 7), 8));
        }
        C656140Phh c656140Phh = C656140Phh.c;
        if (((AbstractC656170Phk) this.LIZIZ.LIZJ.c).compareTo(c656140Phh) >= 0) {
            action.invoke(this);
            return null;
        }
        PropertyOwner propertyOwner2 = this.LIZIZ.LIZJ;
        Observable<T> observableStartWith2 = propertyOwner2.startWith((PropertyOwner) propertyOwner2.c);
        final ALambdaS488S0200000_15 aLambdaS488S0200000_15 = new ALambdaS488S0200000_15((Property) propertyOwner2, (Property<AbstractC656170Phk>) c656140Phh, (AbstractC656170Phk) 5);
        return observableStartWith2.filter(new Predicate(aLambdaS488S0200000_15) { // from class: X.0OrW
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS488S0200000_15, "function");
                this.a = aLambdaS488S0200000_15;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).take(1L).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15((Function1) action, (Function1<? super InterfaceC639050OvE, Unit>) this, (LiveStreamCenterController) 6), 8));
    }

    @Override // X.InterfaceC639050OvE
    public final void LJII(C638960Ov5 c638960Ov5, boolean z) {
        Disposable disposableLJI;
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        Object value = NewStartLiveFragmentConfig.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((Number) value).intValue() == 2 && TextUtils.isEmpty(c638960Ov5.LIZ)) {
            ALogger.i("LiveStreamCenterController", "LiveStream must init with SdkParams.");
        } else if (!this.LIZIZ.LIZ(new C638820Our(c638960Ov5, z)) && (disposableLJI = LJI(new ALambdaS488S0200000_15(this, c638960Ov5, 4))) != null) {
            RxUtilKt.LIZIZ(disposableLJI, this.LIZJ);
        }
    }
}
