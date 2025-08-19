package com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.stage;

import X.AbstractC650230PVq;
import X.C0PPY;
import X.C0PRG;
import X.C0PSW;
import X.C0PT8;
import X.C0PTU;
import X.C0PV5;
import X.C0PV8;
import X.C0PVV;
import X.C0PVZ;
import X.C0PWA;
import X.C0PXP;
import X.C0PYK;
import X.C0Q6W;
import X.C12M5;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C269190Aa2;
import X.C269880Ab9;
import X.C309360Bxj;
import X.C648510PPa;
import X.C648520PPb;
import X.C648540PPd;
import X.C649570PTc;
import X.C649630PTi;
import X.C649780PTx;
import X.C650040PUx;
import X.C650240PVr;
import X.C652880PcR;
import X.C653970PeC;
import X.C653980PeD;
import X.C656340Pi1;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702306eo;
import X.InterfaceC648530PPc;
import X.InterfaceC649360PSh;
import X.InterfaceC650010PUu;
import X.InterfaceC656350Pi2;
import X.InterfaceC918970Zue;
import Y.AConsumerS102S0100000_15;
import Y.AFunctionS448S0100000_15;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.api.GetMidiConfigResponse;
import com.bytedance.android.live.ktv.common.model.api.MidiConfig;
import com.bytedance.android.live.ktv.common.model.api.ReportMidiScoreResponse;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.MultiSceneInnerDrawPreloadConfig;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvRoomApi;
import com.bytedance.android.livesdk.ktvimpl.base.sei.KtvSeiProcessor;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.stage.KtvMidiStageViewModel;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS1S0000200_15;
import kotlin.jvm.internal.ALambdaS20S0000100_15;
import kotlin.jvm.internal.ALambdaS43S0100100_15;
import kotlin.jvm.internal.ALambdaS66S1000000_15;
import kotlin.jvm.internal.ALambdaS6S0200001_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class KtvMidiStageViewModel extends C0PTU implements InterfaceC656350Pi2, C0PXP {
    public int A;
    public List<C653970PeC> B;
    public int C;
    public final MutableLiveData<MidiConfig> D;
    public final MutableLiveData<Boolean> E;
    public final MutableLiveData<Pair<Long, C656340Pi1>> F;
    public final MutableLiveData<Boolean> G;
    public final Set<Integer> H;
    public final float I;

    /* renamed from: J, reason: collision with root package name */
    public final long f6760J;
    public final int K;
    public final boolean L;
    public final C0PSW M;
    public final C0PV5 h;
    public final CompositeDisposable i;
    public Disposable j;
    public Disposable k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public final double[] f6761m;
    public float n;
    public long o;
    public boolean p;
    public long q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6762t;
    public float u;
    public final C649630PTi v;
    public Pair<Long, String> w;
    public Disposable x;
    public final MutableLiveData<List<C653970PeC>> y;
    public int z;

    @Override // X.C0PTU
    public final void Yk1() {
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final Pair<Integer, Integer> cl1() {
        List<C653970PeC> value = this.y.getValue();
        int iMax = 0;
        int iMin = 100;
        if (value != null) {
            for (C653970PeC c653970PeC : value) {
                iMin = Math.min(iMin, c653970PeC.LIZIZ);
                iMax = Math.max(iMax, c653970PeC.LIZIZ);
            }
        }
        return TuplesKt.to(Integer.valueOf(iMin), Integer.valueOf(iMax));
    }

    public final void jl1() {
        if (this.f6762t) {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryHideFeedback");
            sb.append(", invoke class :");
            sb.append(KtvMidiStageViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            this.G.setValue(Boolean.TRUE);
            this.f6762t = false;
        }
    }

    public final void il1() {
        Disposable disposable = this.l;
        if (disposable == null || disposable.isDisposed()) {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startFeedBackShowTimer");
            sb.append(", invoke class :");
            sb.append(KtvMidiStageViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            this.l = Observable.timer(C0Q6W.LJJL(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 618), 277));
        }
    }

    @Override // X.C0PTU, androidx.lifecycle.ViewModel
    public final void onCleared() throws JSONException {
        InterfaceC1702306eo<KtvSeiProcessor> interfaceC1702306eoCl1;
        KtvSeiProcessor value;
        super.onCleared();
        Disposable disposable = this.x;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.k;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.l;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        Disposable disposable4 = this.j;
        if (disposable4 != null) {
            disposable4.dispose();
        }
        this.o = 0L;
        hl1("onDetach");
        this.q = 0L;
        this.r = -1;
        this.v.LIZ();
        this.s = false;
        this.f6762t = false;
        this.y.setValue(null);
        this.z = -1;
        this.A = -1;
        this.B = null;
        KtvContext ktvContext = this.a;
        if (ktvContext != null && (interfaceC1702306eoCl1 = ktvContext.Cl1()) != null && (value = interfaceC1702306eoCl1.getValue()) != null) {
            value.LJI(this);
        }
        if (MultiSceneInnerDrawPreloadConfig.INSTANCE.fixMemoryLeak()) {
            Iterator<Integer> it = this.H.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                C648520PPb.LIZ.getClass();
                Downloader.getInstance(C1621630sBy.LJI()).cancel(iIntValue);
            }
            this.H.clear();
        }
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportScore: onCleared, compositeDispose.dispose()");
        sb.append(", invoke class :");
        sb.append(KtvMidiStageViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        this.i.dispose();
    }

    public final void hl1(String from) throws JSONException {
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.L && !this.p) {
            C0PRG c0prg = C0PRG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Ktv resetMidiRecord, is from: ");
            sb.append(from);
            String strRelease = StringBuilderCache.release(sb);
            c0prg.getClass();
            C0PRG.LJJJIL(null, strRelease);
        }
        this.p = false;
    }

    @Override // X.C0PTU
    public final void Zk1(C0PVV ktvCoreDataModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(ktvCoreDataModel, "ktvCoreDataModel");
        MusicPanel musicPanel = ktvCoreDataModel.LIZ;
        if (musicPanel == null) {
            return;
        }
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        this.y.setValue(null);
        this.z = -1;
        this.A = -1;
        this.B = null;
        if (KtvUtilsKt.LJJI(musicPanel.getMusic())) {
            long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
            String midiLocalPath = musicPanel.getMidiLocalPath();
            String lrcLocalPath = musicPanel.getLrcLocalPath();
            if (musicPanel.getMusic().LJIILL() == 2) {
                z = true;
            } else {
                z = false;
            }
            fl1(jLJIILIIL, midiLocalPath, lrcLocalPath, true, z);
        } else {
            Disposable disposable2 = this.k;
            if (disposable2 != null) {
                disposable2.dispose();
            }
        }
        jl1();
    }

    @Override // X.InterfaceC656350Pi2
    public final Observable<C653970PeC> bQ(long j) {
        List<C653970PeC> value = this.y.getValue();
        if (value != null && !value.isEmpty()) {
            Observable<C653970PeC> observableFilter = Observable.just(this.y.getValue()).filter(new C649570PTc(AFLambdaS365S0000000_12.get$arr$(57))).flatMap(new AFunctionS448S0100000_15(AFLambdaS365S0000000_12.get$arr$(58), 14)).filter(new C649570PTc(new ALambdaS20S0000100_15(j, 9)));
            Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
            return observableFilter;
        }
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("findMidiSegment midiData is null");
        sb.append(", invoke class :");
        sb.append(KtvMidiStageViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        Observable<C653970PeC> observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }

    @Override // X.C0PTU
    public final void bl1(C0PVV ktvCoreDataModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(ktvCoreDataModel, "ktvCoreDataModel");
        MusicPanel musicPanel = ktvCoreDataModel.LIZ;
        if (musicPanel != null && KtvUtilsKt.LJJI(musicPanel.getMusic()) && this.y.getValue() == null && KtvUtilsKt.LJJIIJZLJL(musicPanel)) {
            long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
            String midiLocalPath = musicPanel.getMidiLocalPath();
            String lrcLocalPath = musicPanel.getLrcLocalPath();
            if (musicPanel.getMusic().LJIILL() == 2) {
                z = true;
            } else {
                z = false;
            }
            fl1(jLJIILIIL, midiLocalPath, lrcLocalPath, true, z);
        }
    }

    @Override // X.C0PXP
    public final boolean je1(C650240PVr result) {
        Intrinsics.checkNotNullParameter(result, "result");
        AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
        if (abstractC650230PVq instanceof C649780PTx) {
            String strLIZ = abstractC650230PVq.LIZ();
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            currentUserIdStr.toString();
            currentUserIdStr.toString();
            if (!Intrinsics.areEqual(strLIZ, currentUserIdStr)) {
                return true;
            }
        }
        AbstractC650230PVq abstractC650230PVq2 = result.LIZIZ;
        if (abstractC650230PVq2 instanceof C0PV8) {
            String strLIZ2 = abstractC650230PVq2.LIZ();
            String currentUserIdStr2 = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            currentUserIdStr2.toString();
            currentUserIdStr2.toString();
            if (!Intrinsics.areEqual(strLIZ2, currentUserIdStr2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void dl1(String str) throws JSONException {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl12;
        Integer value;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl13;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl14;
        Integer value2 = null;
        if (this.L && !this.p && this.n != 0.0f) {
            C650040PUx.o.getClass();
            C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
            if (c650040PUxLIZ == null || (interfaceC1162204ZtAl14 = c650040PUxLIZ.al1()) == null || interfaceC1162204ZtAl14.getValue().intValue() != 0) {
                C0PRG c0prg = C0PRG.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Ktv clearScore, is from: ");
                sb.append(str);
                sb.append("; curScore: ");
                sb.append(this.n);
                sb.append(", real lyric count: ");
                C650040PUx c650040PUxLIZ2 = C269190Aa2.LIZ();
                if (c650040PUxLIZ2 != null && (interfaceC1162204ZtAl13 = c650040PUxLIZ2.al1()) != null) {
                    value = interfaceC1162204ZtAl13.getValue();
                } else {
                    value = null;
                }
                sb.append(value);
                String strRelease = StringBuilderCache.release(sb);
                c0prg.getClass();
                C0PRG.LJJJIL(null, strRelease);
            }
        }
        this.n = 0.0f;
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ3 = C269190Aa2.LIZ();
        if (c650040PUxLIZ3 != null && (interfaceC1162204ZtAl12 = c650040PUxLIZ3.al1()) != null) {
            interfaceC1162204ZtAl12.setValue(0);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Ktv clearScore, real lyric count: ");
        C650040PUx c650040PUxLIZ4 = C269190Aa2.LIZ();
        if (c650040PUxLIZ4 != null && (interfaceC1162204ZtAl1 = c650040PUxLIZ4.al1()) != null) {
            value2 = interfaceC1162204ZtAl1.getValue();
        }
        sb2.append(value2);
        sb2.append(' ');
        String strRelease2 = StringBuilderCache.release(sb2);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append(", invoke class :");
        sb3.append(KtvMidiStageViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb3));
    }

    public final void el1(C0PV8 sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (sei.LJIIIZ() > 0 && !this.a.Fl1() && sei.LJIIIZ() != this.o && sei.LJJIFFI() == 1 && sei.LJIILIIL() != 2) {
            String strLJIJI = sei.LJIJI();
            if (strLJIJI != null && strLJIJI.length() != 0) {
                String strLIZIZ = C269880Ab9.LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onKtvSeiModelCompat sei.midiUrl is not null");
                sb.append(", invoke class :");
                sb.append(KtvMidiStageViewModel.class.getSimpleName());
                ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
                this.o = sei.LJIIIZ();
                String strLJI = C648540PPd.LJI(this.o, sei.LJIJI());
                if (new File(strLJI).exists()) {
                    fl1(this.o, strLJI, null, false, false);
                    return;
                }
                C0PPY c0ppy = C648520PPb.LIZ;
                long j = this.o;
                String strLJIJI2 = sei.LJIJI();
                Intrinsics.checkNotNull(strLJIJI2);
                C648510PPa c648510PPa = new C648510PPa(j, strLJIJI2, strLJI);
                WeakReference weakReference = new WeakReference(this.M);
                c0ppy.getClass();
                C0PPY.LIZ(c648510PPa, weakReference);
                return;
            }
            this.E.setValue(Boolean.TRUE);
        }
    }

    public final void onCreate(LifecycleOwner lifecycleOwner) {
        InterfaceC649360PSh value;
        long roomId;
        InterfaceC650010PUu roomEntity;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        KtvContext ktvContext = this.a;
        if (ktvContext != null && (interfaceC1162704ZyOl1 = ktvContext.ol1()) != null) {
            value = interfaceC1162704ZyOl1.getValue();
        } else {
            value = null;
        }
        BaseCoreViewModel baseCoreViewModel = (BaseCoreViewModel) value;
        this.f = baseCoreViewModel;
        if (baseCoreViewModel != null) {
            baseCoreViewModel.oZ0(CollectionsKt__CollectionsKt.arrayListOf("state", "core_data_model", "sing_progress"), this.g, false);
        }
        ((InterfaceC918970Zue) this.a.ol1().onValueChanged().as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15((C0PTU) this, 620), 278));
        BaseCoreViewModel baseCoreViewModel2 = this.f;
        if (baseCoreViewModel2 != null) {
            baseCoreViewModel2.o = new ALambdaS952S0100000_15(this, 81);
        }
        try {
            C0PT8.LIZ(null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ktv.ktv1.vie1.sta65.ktv19", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MediaEngineFactory.loadLibrary fail");
            sb.append(", invoke class :");
            sb.append(KtvMidiStageViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        }
        C0PV5 c0pv5 = this.h;
        if (c0pv5 != null && (roomEntity = c0pv5.getRoomEntity()) != null) {
            roomId = roomEntity.getRoomId();
        } else {
            roomId = 0;
        }
        Observable<C941030aUE<GetMidiConfigResponse>> midiConfig = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).getMidiConfig(roomId);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = midiConfig.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 615), 277), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 616), 277));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.i);
        }
        this.a.Cl1().getValue().LIZJ(this, 5.0f);
    }

    @Override // X.InterfaceC656350Pi2
    public final C653970PeC vL0(long j) {
        boolean z;
        C653970PeC c653970PeC;
        C653970PeC c653970PeC2;
        List<C653970PeC> value = this.y.getValue();
        if (value != null && !value.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("findMidiSegmentOpt midiData is null");
            sb.append(", invoke class :");
            sb.append(KtvMidiStageViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            return null;
        }
        if (this.C >= 0) {
            List<C653970PeC> value2 = this.y.getValue();
            if (value2 != null && (c653970PeC2 = (C653970PeC) CollectionsKt___CollectionsKt.getOrNull(value2, this.C)) != null) {
                C653980PeD c653980PeD = c653970PeC2.LIZ;
                if (c653980PeD.LIZ < j && c653980PeD.LIZIZ >= j) {
                    return c653970PeC2;
                }
            }
            List<C653970PeC> value3 = this.y.getValue();
            if (value3 != null && (c653970PeC = (C653970PeC) CollectionsKt___CollectionsKt.getOrNull(value3, this.C + 1)) != null) {
                C653980PeD c653980PeD2 = c653970PeC.LIZ;
                if (c653980PeD2.LIZ < j && c653980PeD2.LIZIZ >= j) {
                    this.C++;
                    return c653970PeC;
                }
            }
        }
        List<C653970PeC> value4 = this.y.getValue();
        if (value4 != null) {
            Iterator<C653970PeC> it = value4.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    C653980PeD c653980PeD3 = it.next().LIZ;
                    if (c653980PeD3.LIZ < j && c653980PeD3.LIZIZ >= j) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            this.C = i;
        }
        List<C653970PeC> value5 = this.y.getValue();
        if (value5 == null) {
            return null;
        }
        return (C653970PeC) CollectionsKt___CollectionsKt.getOrNull(value5, this.C);
    }

    public final void kl1(Long l) {
        boolean z;
        boolean z2;
        C0PVZ curState;
        List<C653970PeC> value = this.y.getValue();
        if (value != null && !value.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("KtvMidiStageViewModel");
            sb.append(" :");
            sb.append("tryStartGetScoreInfoTimer midiData is null");
            sb.append(", invoke class :");
            sb.append(KtvMidiStageViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            return;
        }
        Disposable disposable = this.k;
        if (disposable != null && !disposable.isDisposed()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            if (l != null && Math.abs(this.q - l.longValue()) > 1000) {
                this.q = l.longValue();
                long jLongValue = l.longValue();
                KtvCoreController value2 = this.a.nl1().getValue();
                if (value2 != null) {
                    value2.LJIILJJIL(jLongValue);
                    return;
                }
                return;
            }
            return;
        }
        Disposable disposable2 = this.k;
        if ((disposable2 == null || disposable2.isDisposed()) && l != null) {
            BaseCoreViewModel baseCoreViewModel = this.f;
            if (baseCoreViewModel != null) {
                curState = baseCoreViewModel.getCurState();
            } else {
                curState = null;
            }
            if (curState instanceof C0PWA) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryStartGetScoreInfoTimer, progress = ");
                sb2.append(l);
                String strRelease = StringBuilderCache.release(sb2);
                String strLIZIZ2 = C269880Ab9.LIZIZ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("KtvMidiStageViewModel");
                sb3.append(" :");
                sb3.append(strRelease);
                sb3.append(", invoke class :");
                sb3.append(KtvMidiStageViewModel.class.getSimpleName());
                ALogger.i(strLIZIZ2, StringBuilderCache.release(sb3));
                this.q = l.longValue();
                if (l.longValue() > 1000) {
                    long jLongValue2 = l.longValue();
                    KtvCoreController value3 = this.a.nl1().getValue();
                    if (value3 != null) {
                        value3.LJIILJJIL(jLongValue2);
                    }
                }
                this.k = C1631590sS2.LIZLLL(this.f6760J, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 619), 277));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0105, code lost:
    
        if (r1.longValue() == r4) goto L74;
     */
    @Override // X.C0PXP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ad(X.C650240PVr r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.stage.KtvMidiStageViewModel.ad(X.0PVr):void");
    }

    @Override // X.InterfaceC656350Pi2
    public final Single<List<C653970PeC>> BW(long j, long j2) {
        List<C653970PeC> value = this.y.getValue();
        if (value != null && !value.isEmpty()) {
            return Observable.just(this.y.getValue()).filter(new C649570PTc(AFLambdaS365S0000000_12.get$arr$(59))).flatMap(new AFunctionS448S0100000_15(AFLambdaS365S0000000_12.get$arr$(60), 14)).filter(new C649570PTc(new ALambdaS1S0000200_15(j2, j, 6))).toList();
        }
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("findMidiSegments midiData is null");
        sb.append(", invoke class :");
        sb.append(KtvMidiStageViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        return null;
    }

    @Override // X.C0PTU
    public final void al1(MusicPanel musicPanel, boolean z) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSingFinish: musicPanel：");
        sb.append(musicPanel);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("KtvMidiStageViewModel");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(KtvMidiStageViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        if (musicPanel != null) {
            if (z) {
                Disposable disposable = this.k;
                if (disposable != null) {
                    disposable.dispose();
                }
                Disposable disposable2 = this.j;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                this.q = 0L;
            }
            if (this.L) {
                if (!this.p) {
                    gl1(musicPanel, "onSingFinish");
                }
                hl1("onSingFinish");
            }
            dl1("onSingFinish");
        }
        this.y.setValue(null);
        this.z = -1;
        this.A = -1;
        this.B = null;
        this.s = false;
        this.r = -1;
        this.v.LIZ();
        this.o = 0L;
        jl1();
    }

    @Override // X.InterfaceC656350Pi2
    public final List<C653970PeC> e81(long j, long j2) {
        boolean z;
        List<C653970PeC> value = this.y.getValue();
        if (value != null && !value.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        ArrayList arrayList = null;
        if (z) {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("findMidiSegmentsNew midiData is null");
            sb.append(", invoke class :");
            sb.append(KtvMidiStageViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            return null;
        }
        List<C653970PeC> value2 = this.y.getValue();
        if (value2 != null) {
            arrayList = new ArrayList();
            for (Object obj : value2) {
                C653980PeD c653980PeD = ((C653970PeC) obj).LIZ;
                if (c653980PeD.LIZ < j2 && c653980PeD.LIZIZ > j) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0PSW] */
    public KtvMidiStageViewModel(KtvContext ktvContext, KtvRoomViewModel vm) {
        boolean zIsAnchor;
        super(ktvContext, vm);
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(vm, "vm");
        C0PV5 value = ktvContext.fl1().getValue();
        this.h = value;
        this.i = new CompositeDisposable();
        this.f6761m = new double[13];
        this.r = -1;
        this.u = -1.0f;
        this.v = new C649630PTi();
        this.y = new MutableLiveData<>();
        this.z = -1;
        this.A = -1;
        this.C = -1;
        this.D = new MutableLiveData<>();
        this.E = new MutableLiveData<>();
        this.F = new MutableLiveData<>();
        this.G = new MutableLiveData<>();
        this.H = new LinkedHashSet();
        this.I = ((Number) KtvSettingHelper.LJJLL.getValue()).floatValue();
        this.f6760J = KtvSettingHelper.LJIILJJIL();
        this.K = ((Number) KtvSettingHelper.LJLI.getValue()).intValue();
        Lazy lazy = KtvCommonSettingHelper.LIZ;
        if (value != null) {
            zIsAnchor = value.isAnchor();
        } else {
            zIsAnchor = false;
        }
        this.L = zIsAnchor;
        this.M = new InterfaceC648530PPc() { // from class: X.0PSW
            @Override // X.InterfaceC648530PPc
            public final void onFailed(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                if (i != -1) {
                    this.LIZ.H.remove(Integer.valueOf(i));
                }
                String strLIZIZ = C269880Ab9.LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("midiDownloadCallback onFailed");
                sb.append(", invoke class :");
                sb.append(C0PSW.class.getSimpleName());
                ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC648530PPc
            public final void LIZ(int i, long j, String midiSavePath) {
                Intrinsics.checkNotNullParameter(midiSavePath, "midiSavePath");
                if (i != -1) {
                    this.LIZ.H.remove(Integer.valueOf(i));
                }
                String strLIZIZ = C269880Ab9.LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("midiDownloadCallback onSuccess");
                sb.append(", invoke class :");
                sb.append(C0PSW.class.getSimpleName());
                ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
                KtvMidiStageViewModel ktvMidiStageViewModel = this.LIZ;
                if (ktvMidiStageViewModel.o == j) {
                    ktvMidiStageViewModel.fl1(j, midiSavePath, null, false, false);
                }
            }
        };
    }

    @Override // X.InterfaceC656350Pi2
    public final List<C653970PeC> dD0(long j, long j2) {
        boolean z;
        C653970PeC c653970PeC;
        List<C653970PeC> list;
        List<C653970PeC> value = this.y.getValue();
        int i = 0;
        if (value != null && !value.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("findMidiSegmentsOpt midiData is null");
            sb.append(", invoke class :");
            sb.append(KtvMidiStageViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            return null;
        }
        int i2 = this.A;
        if (i2 >= this.z && i2 >= 0) {
            List<C653970PeC> list2 = this.B;
            if (list2 != null && (c653970PeC = (C653970PeC) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) != null && c653970PeC.LIZ.LIZIZ < j && (list = this.B) != null) {
                ((ArrayList) list).remove(c653970PeC);
            }
            int i3 = this.A + 1;
            if (i3 >= 0 && i3 < value.size() && value.get(i3).LIZ.LIZ <= j2) {
                this.A = i3;
                List<C653970PeC> list3 = this.B;
                if (list3 != null) {
                    ((ArrayList) list3).add(value.get(i3));
                }
            }
            return this.B;
        }
        C653970PeC c653970PeC2 = (C653970PeC) CollectionsKt___CollectionsKt.getOrNull(value, 0);
        if (c653970PeC2 != null && j2 <= c653970PeC2.LIZ.LIZ) {
            return null;
        }
        Iterator<T> it = value.iterator();
        int i4 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (((C653970PeC) next).LIZ.LIZIZ >= j) {
                this.z = i4;
                break;
            }
            i4 = i5;
        }
        Iterator<T> it2 = value.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            int i6 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (((C653970PeC) next2).LIZ.LIZ >= j2) {
                this.A = i;
                break;
            }
            i = i6;
        }
        ArrayList arrayList = new ArrayList();
        int i7 = this.z;
        int i8 = this.A;
        if (i8 > i7 && i7 >= 0 && (!value.isEmpty()) && i8 < value.size()) {
            arrayList.addAll(value.subList(i7, i8));
        }
        this.B = arrayList;
        return arrayList;
    }

    public final void gl1(MusicPanel musicPanel, String isFrom) {
        String idString;
        String idString2;
        int size;
        List<C652880PcR> listLIZ;
        long roomId;
        String idString3;
        Integer value;
        Integer numValueOf;
        List<C652880PcR> listLIZ2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl1;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl12;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(isFrom, "isFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportScore: isReported: ");
        sb.append(this.p);
        sb.append(" userId: ");
        InteractiveSongUserInfo topUser = musicPanel.getTopUser();
        String idString4 = null;
        if (topUser != null) {
            idString = topUser.getIdString();
        } else {
            idString = null;
        }
        sb.append(idString);
        sb.append(" isFrom: ");
        sb.append(isFrom);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("KtvMidiStageViewModel");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(KtvMidiStageViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        if (!this.p) {
            InteractiveSongUserInfo topUser2 = musicPanel.getTopUser();
            if (topUser2 != null) {
                idString2 = topUser2.getIdString();
            } else {
                idString2 = null;
            }
            if (!TextUtils.isEmpty(idString2)) {
                float f = this.n;
                C650040PUx.o.getClass();
                C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
                int iIntValue = 0;
                if (c650040PUxLIZ != null && (interfaceC1162204ZtBl12 = c650040PUxLIZ.bl1()) != null) {
                    size = interfaceC1162204ZtBl12.getValue().intValue();
                } else {
                    C0PYK value3 = this.a.R.getValue();
                    if (value3 != null && (listLIZ = value3.LIZ()) != null) {
                        size = listLIZ.size();
                    } else {
                        size = 0;
                    }
                }
                C650040PUx c650040PUxLIZ2 = C269190Aa2.LIZ();
                if (c650040PUxLIZ2 != null && (interfaceC1162204ZtAl1 = c650040PUxLIZ2.al1()) != null) {
                    iIntValue = interfaceC1162204ZtAl1.getValue().intValue();
                }
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value2 = room.getValue()) != null) {
                    roomId = value2.getRoomId();
                } else {
                    roomId = 0;
                }
                if (!this.p) {
                    C0PRG c0prg = C0PRG.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Ktv reportScore api start. isFrom: ");
                    sb3.append(isFrom);
                    sb3.append(", score: ");
                    sb3.append(f);
                    sb3.append("  realLyricsCount: ");
                    sb3.append(iIntValue);
                    sb3.append("  totalLyricCount: ");
                    sb3.append(size);
                    sb3.append(" (midiTotalLyricsSize: ");
                    C650040PUx c650040PUxLIZ3 = C269190Aa2.LIZ();
                    if (c650040PUxLIZ3 != null && (interfaceC1162204ZtBl1 = c650040PUxLIZ3.bl1()) != null) {
                        value = interfaceC1162204ZtBl1.getValue();
                    } else {
                        value = null;
                    }
                    sb3.append(value);
                    sb3.append("  lyricsChangeLiveData#LyricsSize: ");
                    C0PYK value4 = this.a.R.getValue();
                    if (value4 != null && (listLIZ2 = value4.LIZ()) != null) {
                        numValueOf = Integer.valueOf(listLIZ2.size());
                    } else {
                        numValueOf = null;
                    }
                    sb3.append(numValueOf);
                    String strRelease2 = StringBuilderCache.release(sb3);
                    c0prg.getClass();
                    C0PRG.LJJJIL(musicPanel, strRelease2);
                }
                this.p = true;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("reportScore api start：");
                sb4.append(f);
                sb4.append("---totalLyricCount:");
                sb4.append(size);
                sb4.append("--realLyricsCount:");
                sb4.append(iIntValue);
                ALogger.i("midi-check", StringBuilderCache.release(sb4));
                KtvRoomApi ktvRoomApi = (KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class);
                long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
                double d = f;
                InteractiveSongUserInfo topUser3 = musicPanel.getTopUser();
                if (topUser3 != null) {
                    idString3 = topUser3.getIdString();
                } else {
                    idString3 = null;
                }
                long j = KtExtFunsKt.parseLong(idString3);
                InteractiveSongUserInfo topUser4 = musicPanel.getTopUser();
                if (topUser4 != null) {
                    idString4 = topUser4.getIdString();
                }
                Observable<C12M5<ReportMidiScoreResponse>> observableReportMidiScore = ktvRoomApi.reportMidiScore(jLJIILIIL, roomId, d, j, idString4, size, iIntValue);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.x = observableReportMidiScore.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS6S0200001_15(musicPanel, f, this, 2), 277), new AConsumerS102S0100000_15((Function1) new ALambdaS6S0200001_15(musicPanel, f, this, 3), 277));
                dl1("reportScore");
            }
        }
    }

    public final void fl1(long j, final String str, final String str2, final boolean z, boolean z2) {
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initMidiRes");
        sb.append(", invoke class :");
        sb.append(KtvMidiStageViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str) && !z2) {
            Disposable disposable = this.j;
            if ((disposable == null || disposable.isDisposed()) && this.y.getValue() == null) {
                Single map = Single.create(new SingleOnSubscribe() { // from class: X.0PQA
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter<Integer> it) {
                        Integer numLJIJI;
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (z && str2 != null) {
                            KtvCoreController value = this.a.nl1().getValue();
                            if (value != null) {
                                String str3 = str;
                                String str4 = str2;
                                Intrinsics.checkNotNull(str4);
                                numLJIJI = value.LJIJI(str3, str4);
                            } else {
                                numLJIJI = null;
                            }
                        } else {
                            numLJIJI = 0;
                        }
                        if (it.isDisposed()) {
                            return;
                        }
                        if (numLJIJI != null && numLJIJI.intValue() == 0) {
                            it.onSuccess(numLJIJI);
                        } else {
                            it.onError(new Exception("init midi error"));
                        }
                    }
                }).map(new AFunctionS448S0100000_15(new ALambdaS66S1000000_15(str, 9), 14));
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.j = map.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 617), 277), new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(this, j, 21), 277));
                return;
            }
            return;
        }
        String strLIZIZ2 = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initMidiRes fail, midiPath == null || isLrcLyric");
        sb2.append(", invoke class :");
        sb2.append(KtvMidiStageViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ2, StringBuilderCache.release(sb2));
        this.E.setValue(Boolean.TRUE);
    }
}
