package com.bytedance.android.live.soloktv.fragment;

import X.AbstractC653280Pd5;
import X.AbstractC653340PdB;
import X.C04AE;
import X.C0C07;
import X.C0Q6W;
import X.C1621630sBy;
import X.C307640Bux;
import X.C442650HHg;
import X.C652510Pbq;
import X.C652710PcA;
import X.C653110Pco;
import X.C653200Pcx;
import X.C653210Pcy;
import X.C653220Pcz;
import X.C653240Pd1;
import X.C653250Pd2;
import X.C653270Pd4;
import X.C653310Pd8;
import X.C653350PdC;
import X.C653430PdK;
import X.C653500PdR;
import X.C653560PdX;
import X.C653580PdZ;
import X.C653650Pdg;
import X.C653670Pdi;
import X.C653680Pdj;
import X.C653750Pdq;
import X.C653970PeC;
import X.C656340Pi1;
import X.C656890Piu;
import X.C657820PkP;
import X.C668970Q5s;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.InterfaceC653090Pcm;
import X.InterfaceC653400PdH;
import X.InterfaceC653610Pdc;
import Y.ACListenerS52S0100000_15;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import Y.AObjectS72S0200000_15;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.midi.v2.KtvRoomMidiViewV2;
import com.bytedance.android.live.soloktv.controller.PlayRecordHandler;
import com.bytedance.android.live.soloktv.fragment.PracticeSongFragment;
import com.bytedance.android.live.soloktv.midi.SoloKtvMidiViewModel;
import com.bytedance.android.live.soloktv.record.SoloKtvRecordManager;
import com.bytedance.android.live.soloktv.view.LyricSeekLine;
import com.bytedance.android.live.soloktv.view.MusicControlItem;
import com.bytedance.android.live.soloktv.view.MusicStartButton;
import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import com.bytedance.android.live.soloktv.view.SoloKtvMusicTimeInfoBar;
import com.bytedance.android.live.soloktv.view.SoloKtvTopBar;
import com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel;
import com.bytedance.android.livesdk.config.SoloUiKtvConfig;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicInterval;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytedance.ies.audiorecord.api.IAudioRecorder;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS128S0110000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KClass;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class PracticeSongFragment extends BaseSoloKtvFragment {
    public static final /* synthetic */ int K = 0;
    public final InterfaceC653400PdH C;
    public final Lazy D;
    public final C653650Pdg E;
    public final C653680Pdj F;
    public LyricSeekLine G;
    public C653750Pdq H;
    public ViewGroup I;

    /* renamed from: J, reason: collision with root package name */
    public Function1<? super C653750Pdq, Unit> f6182J;
    public PracticeSongViewModel g;
    public SoloKtvMusicTimeInfoBar j;
    public MusicStartButton k;
    public MusicControlItem l;

    /* renamed from: m, reason: collision with root package name */
    public MusicControlItem f6183m;
    public MusicControlItem n;
    public MusicControlItem o;
    public TextView p;
    public boolean q;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6184t;
    public InterfaceC653090Pcm u;
    public Surface x;
    public SoloKtvMidiViewModel z;
    public final SoloUiKtvConfig d = C668970Q5s.LJJJZ();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(102));
    public final int f = 10;
    public final CompositeDisposable h = new CompositeDisposable();
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 215));
    public final View s = new View(IV(), null);
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 219));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 218));
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 217));
    public final Lazy A = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 213));
    public final Lazy B = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 214));

    @Override // com.bytedance.android.live.soloktv.fragment.BaseSoloKtvFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/soloktv/fragment/PracticeSongFragment";
    }

    @Override // com.bytedance.android.live.soloktv.fragment.BaseSoloKtvFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PracticeSongFragment";
    }

    public final KtvRoomMidiViewV2 EV() {
        return (KtvRoomMidiViewV2) this.A.getValue();
    }

    public final InterfaceC653610Pdc FV() {
        return (InterfaceC653610Pdc) this.B.getValue();
    }

    public final C04AE GV() {
        return (C04AE) this.r.getValue();
    }

    public final MusicPanel HV() {
        return (MusicPanel) this.e.getValue();
    }

    public final Context IV() {
        Context context = getContext();
        if (context == null) {
            Application applicationLIZ = C442650HHg.LIZ();
            Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
            return applicationLIZ;
        }
        return context;
    }

    public final FrameLayout JV() {
        return (FrameLayout) this.w.getValue();
    }

    public final void CV() {
        MusicPanel musicPanelHV;
        SoloKtvMidiViewModel soloKtvMidiViewModel;
        MutableLiveData<List<C653970PeC>> mutableLiveData;
        SoloKtvMidiViewModel soloKtvMidiViewModel2 = this.z;
        if ((soloKtvMidiViewModel2 == null || (mutableLiveData = soloKtvMidiViewModel2.j) == null || mutableLiveData.getValue() == null) && (musicPanelHV = HV()) != null && (soloKtvMidiViewModel = this.z) != null) {
            soloKtvMidiViewModel.Yk1(musicPanelHV.getMusic().LJIILIIL(), musicPanelHV.getMidiLocalPath(), musicPanelHV.getLrcLocalPath());
        }
    }

    public final void MV() {
        C653580PdZ.G.getClass();
        SoloKtvRecordManager soloKtvRecordManager = C652510Pbq.LIZ().n;
        if (soloKtvRecordManager != null) {
            soloKtvRecordManager.LJI();
            soloKtvRecordManager.LJIIZILJ = null;
            IAudioRecorder iAudioRecorder = soloKtvRecordManager.LJJIII;
            if (iAudioRecorder != null) {
                iAudioRecorder.release();
            }
            ((ArrayList) soloKtvRecordManager.LJJIIJZLJL).clear();
            soloKtvRecordManager.LJII.dispose();
        }
        C652510Pbq.LIZ().n = null;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.bytedance.android.live.soloktv.fragment.BaseSoloKtvFragment
    public final void wV() {
        PracticeSongViewModel practiceSongViewModel = this.g;
        if (practiceSongViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel = null;
        }
        AbstractC653280Pd5 abstractC653280Pd5 = practiceSongViewModel.B;
        if (abstractC653280Pd5 instanceof C653220Pcz) {
            practiceSongViewModel.gl1(new C653110Pco());
        } else if (abstractC653280Pd5 instanceof C653500PdR) {
            practiceSongViewModel.gl1(new C653310Pd8(true, 2));
        }
        practiceSongViewModel.B = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        super.onDestroy();
        InterfaceC653400PdH interfaceC653400PdH = this.C;
        if (interfaceC653400PdH != null) {
            interfaceC653400PdH.setDisplay(null);
        }
        C653580PdZ.G.getClass();
        InterfaceC653400PdH interfaceC653400PdH2 = C652510Pbq.LIZ().r;
        if (interfaceC653400PdH2 != null) {
            interfaceC653400PdH2.release();
        }
        C652510Pbq.LIZ().r = null;
        InterfaceC653610Pdc interfaceC653610PdcFV = FV();
        if (interfaceC653610PdcFV != null) {
            interfaceC653610PdcFV.reset();
        }
        this.h.dispose();
        C653650Pdg c653650Pdg = this.E;
        WeakReference<FragmentActivity> weakReference = c653650Pdg.LIZIZ;
        if (weakReference != null && (fragmentActivity = weakReference.get()) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            supportFragmentManager.unregisterFragmentLifecycleCallbacks(c653650Pdg.LJ);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        this.f6184t = true;
        InterfaceC653400PdH interfaceC653400PdH = this.C;
        if (interfaceC653400PdH != null) {
            interfaceC653400PdH.LIZIZ(0);
        }
        PracticeSongViewModel practiceSongViewModel = this.g;
        AbstractC653280Pd5 abstractC653280Pd5 = null;
        if (practiceSongViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel = null;
        }
        practiceSongViewModel.cl1();
        PracticeSongViewModel practiceSongViewModel2 = this.g;
        if (practiceSongViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel2 = null;
        }
        C653240Pd1 value = practiceSongViewModel2.g.getValue();
        if (value != null) {
            abstractC653280Pd5 = value.LIZ;
        }
        if (abstractC653280Pd5 instanceof C653500PdR) {
            C653580PdZ.G.getClass();
            SoloKtvRecordManager soloKtvRecordManager = C652510Pbq.LIZ().n;
            if (soloKtvRecordManager != null) {
                soloKtvRecordManager.LJJIIZ = true;
                IAudioRecorder iAudioRecorder = soloKtvRecordManager.LJJIII;
                if (iAudioRecorder != null) {
                    iAudioRecorder.pauseBGM();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c2 A[PHI: r0
      0x00c2: PHI (r0v22 X.0PdH) = (r0v21 X.0PdH), (r0v38 X.0PdH) binds: [B:3:0x0087, B:9:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0Pdj] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PracticeSongFragment() {
        /*
            r5 = this;
            r5.<init>()
            com.bytedance.android.livesdk.config.SoloUiKtvConfig r0 = X.C668970Q5s.LJJJZ()
            r5.d = r0
            r0 = 102(0x66, float:1.43E-43)
            kotlin.jvm.internal.AFLambdaS312S0000000_15 r0 = kotlin.jvm.internal.AFLambdaS312S0000000_15.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS312S0000000_15 r0 = (kotlin.jvm.internal.AFLambdaS312S0000000_15) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            r5.e = r0
            r0 = 10
            r5.f = r0
            io.reactivex.disposables.CompositeDisposable r0 = new io.reactivex.disposables.CompositeDisposable
            r0.<init>()
            r5.h = r0
            kotlin.jvm.internal.ALambdaS846S0100000_15 r1 = new kotlin.jvm.internal.ALambdaS846S0100000_15
            r0 = 215(0xd7, float:3.01E-43)
            r1.<init>(r5, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r5.r = r0
            android.view.View r1 = new android.view.View
            android.content.Context r0 = r5.IV()
            r4 = 0
            r1.<init>(r0, r4)
            r5.s = r1
            kotlin.jvm.internal.ALambdaS846S0100000_15 r1 = new kotlin.jvm.internal.ALambdaS846S0100000_15
            r0 = 219(0xdb, float:3.07E-43)
            r1.<init>(r5, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r5.v = r0
            kotlin.jvm.internal.ALambdaS846S0100000_15 r1 = new kotlin.jvm.internal.ALambdaS846S0100000_15
            r0 = 218(0xda, float:3.05E-43)
            r1.<init>(r5, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r5.w = r0
            kotlin.jvm.internal.ALambdaS846S0100000_15 r1 = new kotlin.jvm.internal.ALambdaS846S0100000_15
            r0 = 217(0xd9, float:3.04E-43)
            r1.<init>(r5, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r5.y = r0
            kotlin.jvm.internal.ALambdaS846S0100000_15 r1 = new kotlin.jvm.internal.ALambdaS846S0100000_15
            r0 = 213(0xd5, float:2.98E-43)
            r1.<init>(r5, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r5.A = r0
            kotlin.jvm.internal.ALambdaS846S0100000_15 r1 = new kotlin.jvm.internal.ALambdaS846S0100000_15
            r0 = 214(0xd6, float:3.0E-43)
            r1.<init>(r5, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r5.B = r0
            X.0Pbq r0 = X.C653580PdZ.G
            r0.getClass()
            X.0PdZ r3 = X.C652510Pbq.LIZ()
            X.0PdH r0 = r3.r
            if (r0 != 0) goto Lc2
            java.lang.Class<com.bytedance.android.livesdk.ktvapi.IKtvService> r0 = com.bytedance.android.livesdk.ktvapi.IKtvService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livesdk.ktvapi.IKtvService r0 = (com.bytedance.android.livesdk.ktvapi.IKtvService) r0
            X.0Pds r0 = r0.prepareMvService()
            if (r0 == 0) goto Lc6
            X.0Pdk r2 = r0.LIZ()
            if (r2 == 0) goto Lc6
            r0 = 2147483647(0x7fffffff, double:1.060997895E-314)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.LIZIZ = r0
            r0 = 0
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.LIZ = r0
            X.0PdX r0 = X.C653560PdX.LIZ
            r0.getClass()
            java.lang.String r0 = X.C653560PdX.LJ()
            r2.LIZJ(r0)
            com.bytedance.android.livesdk.ktvimpl.mv.MvServiceImpl r0 = r2.LIZIZ()
            r3.r = r0
            if (r0 == 0) goto Lc6
        Lc2:
            r0.LIZ()
            r4 = r0
        Lc6:
            r5.C = r4
            kotlin.jvm.internal.ALambdaS846S0100000_15 r1 = new kotlin.jvm.internal.ALambdaS846S0100000_15
            r0 = 216(0xd8, float:3.03E-43)
            r1.<init>(r5, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r5.D = r0
            X.0Pdg r0 = new X.0Pdg
            r0.<init>()
            r5.E = r0
            X.0Pdj r0 = new X.0Pdj
            r0.<init>()
            r5.F = r0
            kotlin.jvm.internal.ALambdaS899S0100000_15 r1 = new kotlin.jvm.internal.ALambdaS899S0100000_15
            r0 = 328(0x148, float:4.6E-43)
            r1.<init>(r5, r0)
            r5.f6182J = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.soloktv.fragment.PracticeSongFragment.<init>():void");
    }

    public final void BV() {
        AbstractC653280Pd5 abstractC653280Pd5;
        AbstractC653280Pd5 abstractC653280Pd52;
        AbstractC653280Pd5 abstractC653280Pd53;
        PracticeSongViewModel practiceSongViewModel = this.g;
        PracticeSongViewModel practiceSongViewModel2 = null;
        if (practiceSongViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel = null;
        }
        C653240Pd1 value = practiceSongViewModel.g.getValue();
        if (value != null) {
            abstractC653280Pd5 = value.LIZ;
        } else {
            abstractC653280Pd5 = null;
        }
        if (!(abstractC653280Pd5 instanceof C653500PdR)) {
            PracticeSongViewModel practiceSongViewModel3 = this.g;
            if (practiceSongViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                practiceSongViewModel3 = null;
            }
            C653240Pd1 value2 = practiceSongViewModel3.g.getValue();
            if (value2 != null) {
                abstractC653280Pd52 = value2.LIZ;
            } else {
                abstractC653280Pd52 = null;
            }
            if (!(abstractC653280Pd52 instanceof C653430PdK)) {
                PracticeSongViewModel practiceSongViewModel4 = this.g;
                if (practiceSongViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    practiceSongViewModel4 = null;
                }
                C653240Pd1 value3 = practiceSongViewModel4.g.getValue();
                if (value3 != null) {
                    abstractC653280Pd53 = value3.LIZ;
                } else {
                    abstractC653280Pd53 = null;
                }
                boolean z = abstractC653280Pd53 instanceof C653220Pcz;
                if (z) {
                    PracticeSongViewModel practiceSongViewModel5 = this.g;
                    if (practiceSongViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        practiceSongViewModel2 = practiceSongViewModel5;
                    }
                    practiceSongViewModel2.cl1();
                }
                C653560PdX c653560PdX = C653560PdX.LIZ;
                Context context = getContext();
                if (context == null) {
                    context = getActivity();
                }
                String string = getString(R.string.__res_0x7f11afa9);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = getString(R.string.__res_0x7f11afb3);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = getString(R.string.__res_0x7f11afa8);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                ALambdaS128S0110000_15 aLambdaS128S0110000_15 = new ALambdaS128S0110000_15(z, this, 0);
                ALambdaS846S0100000_15 aLambdaS846S0100000_15 = new ALambdaS846S0100000_15(this, 212);
                c653560PdX.getClass();
                C653560PdX.LJIIJJI(context, string, string2, string3, "return", aLambdaS128S0110000_15, aLambdaS846S0100000_15);
                return;
            }
        }
        MV();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        AbstractC653280Pd5 abstractC653280Pd5;
        AbstractC653280Pd5 abstractC653280Pd52;
        SoloKtvRecordManager soloKtvRecordManager;
        InterfaceC653400PdH interfaceC653400PdH;
        InterfaceC653400PdH interfaceC653400PdH2;
        C657820PkP c657820PkPLJI;
        View view;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        super.onResume();
        PracticeSongViewModel practiceSongViewModel = this.g;
        AbstractC653280Pd5 abstractC653280Pd53 = null;
        if (practiceSongViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel = null;
        }
        practiceSongViewModel.p.observe(this, new AObjectS153S0100000_15(this, 71));
        PracticeSongViewModel practiceSongViewModel2 = this.g;
        if (practiceSongViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel2 = null;
        }
        practiceSongViewModel2.o.observe(this, new AObjectS153S0100000_15(this, 72));
        PracticeSongViewModel practiceSongViewModel3 = this.g;
        if (practiceSongViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel3 = null;
        }
        C307640Bux.LIZ(practiceSongViewModel3.g, this, new PropertyReference1Impl() { // from class: com.bytedance.android.live.soloktv.fragment.PracticeSongFragment$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C653240Pd1) obj).LIZ;
            }
        }, new AObjectS153S0100000_15(this, 75));
        C652510Pbq c652510Pbq = C653580PdZ.G;
        AConsumerS102S0100000_15 aConsumerS102S0100000_15 = new AConsumerS102S0100000_15(this, 146);
        c652510Pbq.getClass();
        C653580PdZ c653580PdZLIZ = C652510Pbq.LIZ();
        InterfaceC1162704Zy interfaceC1162704Zy = (InterfaceC1162704Zy) c653580PdZLIZ.A.LIZ(c653580PdZLIZ, C653580PdZ.H[7]);
        if (interfaceC1162704Zy != null && (observableOnValueChanged = interfaceC1162704Zy.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(aConsumerS102S0100000_15)) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.h);
        }
        PracticeSongViewModel practiceSongViewModel4 = this.g;
        if (practiceSongViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel4 = null;
        }
        practiceSongViewModel4.i = new ALambdaS899S0100000_15(this, 327);
        ViewGroup viewGroup = this.I;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0Pdd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams;
                    ViewGroup viewGroup2 = this.a.I;
                    int width = 0;
                    if (viewGroup2 != null) {
                        viewGroup2.scrollBy(0, UtilityKotlinExtentionsKt.LJIIJ(20));
                    }
                    ViewGroup viewGroup3 = this.a.I;
                    if (viewGroup3 != null) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup3, new View.OnTouchListener() { // from class: X.0Pdp
                            @Override // android.view.View.OnTouchListener
                            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                                return true;
                            }
                        });
                    }
                    PracticeSongFragment practiceSongFragment = this.a;
                    ViewGroup viewGroup4 = practiceSongFragment.I;
                    if (viewGroup4 != null) {
                        width = viewGroup4.getWidth();
                    }
                    ViewGroup viewGroup5 = practiceSongFragment.I;
                    if (viewGroup5 != null && (layoutParams = viewGroup5.getLayoutParams()) != null) {
                        int i = (width * 260) / 375;
                        layoutParams.height = i;
                        ViewGroup viewGroup6 = practiceSongFragment.I;
                        if (viewGroup6 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup6, layoutParams);
                        }
                        ViewGroup.LayoutParams layoutParams2 = ((View) practiceSongFragment.y.getValue()).getLayoutParams();
                        if (layoutParams2 != null && layoutParams2.height <= 0) {
                            layoutParams2.height = i;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) practiceSongFragment.y.getValue(), layoutParams2);
                        }
                    }
                }
            });
        }
        InterfaceC653610Pdc interfaceC653610PdcFV = FV();
        if (interfaceC653610PdcFV != null) {
            interfaceC653610PdcFV.LJIIJJI(new ALambdaS952S0100000_15(this, 23));
        }
        if (!this.q && (interfaceC653400PdH2 = this.C) != null && (c657820PkPLJI = interfaceC653400PdH2.LJI()) != null && (view = getView()) != null) {
            view.setBackground(c657820PkPLJI);
        }
        Surface surface = this.x;
        if (surface != null && (interfaceC653400PdH = this.C) != null) {
            interfaceC653400PdH.setDisplay(surface);
        }
        if (this.f6184t && (!C0Q6W.LJI() || !this.E.LIZJ)) {
            PracticeSongViewModel practiceSongViewModel5 = this.g;
            if (practiceSongViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                practiceSongViewModel5 = null;
            }
            practiceSongViewModel5.onPageResume();
            this.f6184t = false;
        }
        PracticeSongViewModel practiceSongViewModel6 = this.g;
        if (practiceSongViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel6 = null;
        }
        C653240Pd1 value = practiceSongViewModel6.g.getValue();
        if (value != null) {
            abstractC653280Pd5 = value.LIZ;
        } else {
            abstractC653280Pd5 = null;
        }
        if (abstractC653280Pd5 instanceof C653500PdR) {
            InterfaceC653400PdH interfaceC653400PdH3 = this.C;
            if (interfaceC653400PdH3 != null) {
                interfaceC653400PdH3.LIZIZ(1);
            }
        } else {
            PracticeSongViewModel practiceSongViewModel7 = this.g;
            if (practiceSongViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                practiceSongViewModel7 = null;
            }
            C653240Pd1 value2 = practiceSongViewModel7.g.getValue();
            if (value2 != null) {
                abstractC653280Pd52 = value2.LIZ;
            } else {
                abstractC653280Pd52 = null;
            }
            if (abstractC653280Pd52 instanceof C653210Pcy) {
                InterfaceC653400PdH interfaceC653400PdH4 = this.C;
                if (interfaceC653400PdH4 != null) {
                    interfaceC653400PdH4.LIZIZ(1);
                }
                TimonTransmit.android_view_View_postDelayed((View) this.y.getValue(), new Runnable() { // from class: X.0Pdm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC653400PdH interfaceC653400PdH5 = this.a.C;
                        if (interfaceC653400PdH5 != null) {
                            interfaceC653400PdH5.LIZIZ(0);
                        }
                    }
                }, 10L);
            }
        }
        PracticeSongViewModel practiceSongViewModel8 = this.g;
        if (practiceSongViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel8 = null;
        }
        C653240Pd1 value3 = practiceSongViewModel8.g.getValue();
        if (value3 != null) {
            abstractC653280Pd53 = value3.LIZ;
        }
        if ((abstractC653280Pd53 instanceof C653500PdR) && (soloKtvRecordManager = C652510Pbq.LIZ().n) != null) {
            soloKtvRecordManager.LJJIIZ = false;
            IAudioRecorder iAudioRecorder = soloKtvRecordManager.LJJIII;
            if (iAudioRecorder != null) {
                iAudioRecorder.resumeBGM();
            }
        }
    }

    @Override // com.bytedance.android.live.soloktv.fragment.BaseSoloKtvFragment
    public final void uV(View view) {
        super.uV(view);
        BV();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C653560PdX.LIZ.getClass();
        this.q = C653560PdX.LJIIIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof InterfaceC653090Pcm) {
            this.u = (InterfaceC653090Pcm) context;
        }
    }

    @Override // com.bytedance.android.live.soloktv.fragment.BaseSoloKtvFragment
    public final void zV(SoloKtvTopBar view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.zV(view);
        if (view.getRightMenuTyp() == 2) {
            C652710PcA.LJJIJIL("clip");
            InterfaceC653090Pcm interfaceC653090Pcm = this.u;
            if (interfaceC653090Pcm != null) {
                interfaceC653090Pcm.LLZLLIL(2);
            }
        }
    }

    public final void OV(boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        if (z) {
            C653580PdZ.G.getClass();
            SoloKtvRecordManager soloKtvRecordManager = C652510Pbq.LIZ().n;
            if ((soloKtvRecordManager != null && (mutableLiveData = soloKtvRecordManager.LJIJ) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) || C0C07.LJJJLL.LIZ().booleanValue()) {
                UtilityKotlinExtentionsKt.LJIL(EV());
                return;
            }
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(EV());
    }

    public final void NV(SegmentSelectResult segmentSelectResult) {
        String strLJIJJ;
        String strLJIIJ;
        Intrinsics.checkNotNullParameter(segmentSelectResult, "segmentSelectResult");
        PracticeSongViewModel practiceSongViewModel = this.g;
        if (practiceSongViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel = null;
        }
        practiceSongViewModel.getClass();
        practiceSongViewModel.f6202m = segmentSelectResult;
        long jLIZIZ = segmentSelectResult.LIZIZ() - segmentSelectResult.LIZLLL();
        MutableLiveData<C653670Pdi> mutableLiveData = practiceSongViewModel.o;
        KtvMusic ktvMusic = practiceSongViewModel.s;
        String str = "";
        if (ktvMusic == null || (strLJIJJ = ktvMusic.LJIJJ()) == null) {
            strLJIJJ = "";
        }
        String strAl1 = practiceSongViewModel.al1(jLIZIZ - (jLIZIZ % 1000));
        Intrinsics.checkNotNullExpressionValue(strAl1, "formatTime(...)");
        KtvMusic ktvMusic2 = practiceSongViewModel.s;
        if (ktvMusic2 != null && (strLJIIJ = ktvMusic2.LJIIJ()) != null) {
            str = strLJIIJ;
        }
        mutableLiveData.setValue(new C653670Pdi(strLJIJJ, strAl1, str));
        practiceSongViewModel.gl1(new C653250Pd2(Long.valueOf(segmentSelectResult.LIZLLL()), false, segmentSelectResult, 2));
    }

    @Override // com.bytedance.android.live.soloktv.fragment.BaseSoloKtvFragment
    public final void xV(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        PracticeSongViewModel practiceSongViewModel = this.g;
        AbstractC653280Pd5 abstractC653280Pd5 = null;
        if (practiceSongViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel = null;
        }
        C653240Pd1 value = practiceSongViewModel.g.getValue();
        if (value != null) {
            abstractC653280Pd5 = value.LIZ;
        }
        if (abstractC653280Pd5 instanceof C653220Pcz) {
            practiceSongViewModel.B = abstractC653280Pd5;
            practiceSongViewModel.gl1(new C653200Pcx(false, false));
        } else {
            if (!(abstractC653280Pd5 instanceof C653500PdR)) {
                return;
            }
            AbstractC653340PdB value2 = practiceSongViewModel.v.getValue();
            if (!(value2 instanceof C653350PdC) || value2 == null) {
                return;
            }
            practiceSongViewModel.B = abstractC653280Pd5;
            practiceSongViewModel.gl1(new C653310Pd8(false, 2));
        }
    }

    public final void KV(String pageFrom, String pageStatus) {
        Intrinsics.checkNotNullParameter(pageFrom, "pageFrom");
        Intrinsics.checkNotNullParameter(pageStatus, "pageStatus");
        MusicPanel musicPanelHV = HV();
        if (musicPanelHV != null) {
            C652710PcA.LJJIJL(musicPanelHV, pageFrom, pageStatus, "");
        }
    }

    @Override // com.bytedance.android.live.soloktv.fragment.BaseSoloKtvFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup viewGroup;
        FragmentActivity activity;
        MutableLiveData<Pair<Long, C656340Pi1>> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<List<C653970PeC>> mutableLiveData3;
        PublishSubject publishSubjectOnEvent;
        InterfaceC653610Pdc interfaceC653610PdcFV;
        C656890Piu renderView;
        ViewGroup viewGroup2;
        MusicPanel value;
        Long lValueOf;
        KtvMusic music;
        KtvMusic music2;
        List<String> listLJIILLIIL;
        KtvMusic music3;
        List<MusicInterval> listLJIIZILJ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.q) {
            view.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0871ca));
        }
        if (this.q) {
            C653580PdZ.G.getClass();
            InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
            if (interfaceC1162704ZyAl1 != null) {
                value = interfaceC1162704ZyAl1.getValue();
                if (value == null || (music2 = value.getMusic()) == null || (listLJIILLIIL = music2.LJIILLIIL()) == null || listLJIILLIIL.isEmpty() || value == null || (music3 = value.getMusic()) == null || (listLJIIZILJ = music3.LJIIZILJ()) == null || listLJIIZILJ.isEmpty()) {
                }
            } else {
                value = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SegmentSing Entry none, mid=");
            if (value != null && (music = value.getMusic()) != null) {
                lValueOf = Long.valueOf(music.getId());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            sb.append(", cause lyrics or climax is null");
            ALogger.e("PracticeSongFragment", StringBuilderCache.release(sb));
            SoloKtvTopBar soloKtvTopBar = this.c;
            if (soloKtvTopBar != null) {
                soloKtvTopBar.setRightMenuType(0);
            }
            vV(getView());
        }
        ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b___res_0x7f0a12ce);
        ViewGroup viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0z9_res_0x7f0aaf99);
        this.I = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._00q_res_0x7f0aafae);
        this.G = (LyricSeekLine) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qbe);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qbj);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            PracticeSongViewModel practiceSongViewModel = this.g;
            if (practiceSongViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                practiceSongViewModel = null;
            }
            practiceSongViewModel.h.observe(this, new AObjectS72S0200000_15(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 3));
        }
        LyricSeekLine lyricSeekLine = this.G;
        if (lyricSeekLine != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(lyricSeekLine, new ACListenerS52S0100000_15(this, 14));
        }
        PracticeSongViewModel practiceSongViewModel2 = this.g;
        if (practiceSongViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel2 = null;
        }
        practiceSongViewModel2.u = FV();
        PlayRecordHandler playRecordHandler = practiceSongViewModel2.n;
        if (playRecordHandler != null) {
            practiceSongViewModel2.hl1(playRecordHandler);
        }
        ViewGroup viewGroup5 = this.I;
        if (viewGroup5 != null) {
            viewGroup5.setFadingEdgeLength(300);
        }
        ViewGroup viewGroup6 = this.I;
        if (viewGroup6 != null) {
            viewGroup6.setVerticalFadingEdgeEnabled(true);
        }
        viewGroup3.addView(JV());
        if (this.q) {
            if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null) {
                viewGroup2.addView((View) this.y.getValue(), 0);
            }
        } else {
            viewGroup4.addView((View) this.y.getValue());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.s, new ViewGroup.LayoutParams(-1, -1));
        if (!this.q) {
            this.s.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
            viewGroup4.addView(this.s);
            C04AE c04aeGV = GV();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            viewGroup4.addView(c04aeGV, layoutParams);
        } else {
            this.s.setBackgroundResource(R.drawable.__res_0x7f0871cf);
            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                viewGroup.addView(this.s, 1);
            }
        }
        ViewGroup mAuditionContainer = GV().getMAuditionContainer();
        if (mAuditionContainer != null) {
            mAuditionContainer.setClickable(false);
        }
        viewGroup4.addView(EV());
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0zu_res_0x7f0aaf8a);
        this.p = textView;
        if (textView != null) {
            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            textView.setMaxLines(1);
            textView.setSingleLine(true);
            textView.setMaxEms(7);
            textView.setSelected(true);
            textView.setFocusable(true);
            textView.setFocusableInTouchMode(true);
        }
        ViewGroup viewGroup7 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e5i);
        if (viewGroup7 != null && (interfaceC653610PdcFV = FV()) != null && (renderView = interfaceC653610PdcFV.getRenderView()) != null) {
            viewGroup7.addView(renderView, 0, new ViewGroup.MarginLayoutParams(-1, -1));
        }
        EV().getClass();
        SoloKtvMidiViewModel soloKtvMidiViewModel = (SoloKtvMidiViewModel) new ViewModelProvider(this, new ViewModelProvider.Factory() { // from class: X.0BMM
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                if (modelClass.isAssignableFrom(SoloKtvMidiViewModel.class)) {
                    return new SoloKtvMidiViewModel();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("unknown model ");
                sb2.append(modelClass.getName());
                throw new IllegalArgumentException(StringBuilderCache.release(sb2));
            }
        }).get(SoloKtvMidiViewModel.class);
        this.z = soloKtvMidiViewModel;
        if (soloKtvMidiViewModel != null) {
            EV().H1(soloKtvMidiViewModel);
        }
        C653580PdZ.G.getClass();
        C653580PdZ c653580PdZLIZ = C652510Pbq.LIZ();
        InterfaceC1616790s4A interfaceC1616790s4A = (InterfaceC1616790s4A) c653580PdZLIZ.y.LIZ(c653580PdZLIZ, C653580PdZ.H[6]);
        if (interfaceC1616790s4A != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null) {
            publishSubjectOnEvent.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 326), 144));
        }
        PracticeSongViewModel practiceSongViewModel3 = this.g;
        if (practiceSongViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel3 = null;
        }
        C307640Bux.LIZ(practiceSongViewModel3.g, this, new PropertyReference1Impl() { // from class: com.bytedance.android.live.soloktv.fragment.PracticeSongFragment$initMidiView$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C653240Pd1) obj).LIZ;
            }
        }, new AObjectS153S0100000_15(this, 67));
        PracticeSongViewModel practiceSongViewModel4 = this.g;
        if (practiceSongViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel4 = null;
        }
        C307640Bux.LIZ(practiceSongViewModel4.w, this, new PropertyReference1Impl() { // from class: com.bytedance.android.live.soloktv.fragment.PracticeSongFragment$initMidiView$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C653270Pd4) obj).LIZ;
            }
        }, new Observer() { // from class: X.0Pda
            /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
            @Override // androidx.lifecycle.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onChanged(java.lang.Object r14) {
                /*
                    Method dump skipped, instructions count: 483
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C653590Pda.onChanged(java.lang.Object):void");
            }
        });
        SoloKtvMidiViewModel soloKtvMidiViewModel2 = this.z;
        if (soloKtvMidiViewModel2 != null && (mutableLiveData3 = soloKtvMidiViewModel2.j) != null) {
            mutableLiveData3.observe(this, new AObjectS153S0100000_15(this, 68));
        }
        SoloKtvMidiViewModel soloKtvMidiViewModel3 = this.z;
        if (soloKtvMidiViewModel3 != null && (mutableLiveData2 = soloKtvMidiViewModel3.l) != null) {
            mutableLiveData2.observe(this, new AObjectS153S0100000_15(this, 69));
        }
        SoloKtvMidiViewModel soloKtvMidiViewModel4 = this.z;
        if (soloKtvMidiViewModel4 != null && (mutableLiveData = soloKtvMidiViewModel4.f6193m) != null) {
            mutableLiveData.observe(this, new AObjectS153S0100000_15(this, 70));
        }
        this.D.getValue();
        PracticeSongViewModel practiceSongViewModel5 = this.g;
        if (practiceSongViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel5 = null;
        }
        practiceSongViewModel5.bl1(this);
        if (((Boolean) C668970Q5s.LJJIJ.getValue(null, C668970Q5s.LIZ[31])).booleanValue() && (activity = getActivity()) != null) {
            C653650Pdg c653650Pdg = this.E;
            c653650Pdg.getClass();
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            if (supportFragmentManager != null) {
                supportFragmentManager.registerFragmentLifecycleCallbacks(c653650Pdg.LJ, false);
            }
            c653650Pdg.LIZIZ = new WeakReference<>(activity);
            C653650Pdg c653650Pdg2 = this.E;
            C653680Pdj callback = this.F;
            c653650Pdg2.getClass();
            Intrinsics.checkNotNullParameter(callback, "callback");
            c653650Pdg2.LIZLLL = new WeakReference<>(callback);
        }
    }

    public static void AV(float f, MusicControlItem musicControlItem, boolean z) {
        if (musicControlItem != null) {
            musicControlItem.setAlpha(f);
            musicControlItem.setClickable(z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C653580PdZ.G.getClass();
        C652510Pbq.LIZ().fl1("middle");
        PracticeSongViewModel practiceSongViewModel = (PracticeSongViewModel) new ViewModelProvider(this, new ViewModelProvider.NewInstanceFactory()).get(PracticeSongViewModel.class);
        this.g = practiceSongViewModel;
        if (practiceSongViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel = null;
        }
        WeakReference<Context> weakReference = new WeakReference<>(getContext());
        practiceSongViewModel.getClass();
        practiceSongViewModel.a = weakReference;
        if (this.q) {
            i = R.layout.__res_0x7f0d12a4;
        } else {
            i = R.layout.__res_0x7f0d12a2;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
    }
}
