package com.bytedance.android.live.soloktv.midi;

import X.C1989307k0;
import X.C269880Ab9;
import X.C649630PTi;
import X.C652510Pbq;
import X.C653470PdO;
import X.C653490PdQ;
import X.C653580PdZ;
import X.C653720Pdn;
import X.C653890Pe4;
import X.C653900Pe5;
import X.C653970PeC;
import X.C653980PeD;
import X.C656340Pi1;
import X.C668970Q5s;
import X.InterfaceC656350Pi2;
import Y.AConsumerS102S0100000_15;
import Y.AFunctionS448S0100000_15;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.model.api.MidiConfig;
import com.bytedance.android.live.soloktv.model.PracticeSongModel;
import com.bytedance.android.live.soloktv.record.SoloKtvRecordManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytedance.ies.audiorecord.api.IAudioRecorder;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS1S0000200_15;
import kotlin.jvm.internal.ALambdaS20S0000100_15;
import kotlin.jvm.internal.ALambdaS43S0100100_15;
import kotlin.jvm.internal.ALambdaS66S1000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SoloKtvMidiViewModel extends ViewModel implements InterfaceC656350Pi2 {
    public Disposable a;
    public int c;
    public float d;
    public int f;
    public long g;
    public Boolean o;
    public final double[] b = new double[13];
    public final Map<Integer, C1989307k0> e = new LinkedHashMap();
    public int h = -1;
    public final C649630PTi i = new C649630PTi();
    public final MutableLiveData<List<C653970PeC>> j = new MutableLiveData<>();
    public final MutableLiveData<MidiConfig> k = new MutableLiveData<>();
    public final MutableLiveData<Boolean> l = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Pair<Long, C656340Pi1>> f6193m = new MutableLiveData<>();
    public final float n = C668970Q5s.LJJIII();

    @Override // X.InterfaceC656350Pi2
    public final List<C653970PeC> dD0(long j, long j2) {
        return null;
    }

    @Override // X.InterfaceC656350Pi2
    public final C653970PeC vL0(long j) {
        return null;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        Zk1(0.0f);
        this.g = 0L;
        this.h = 0;
        this.i.LIZ();
        this.j.setValue(null);
        Zk1(0.0f);
    }

    public final void Zk1(float f) {
        this.d = f;
        C653580PdZ.G.getClass();
        PracticeSongModel practiceSongModel = C652510Pbq.LIZ().i;
        if ((practiceSongModel instanceof PracticeSongModel) && practiceSongModel != null) {
            practiceSongModel.LIZJ = f;
        }
    }

    @Override // X.InterfaceC656350Pi2
    public final Observable<C653970PeC> bQ(long j) {
        List<C653970PeC> value = this.j.getValue();
        if (value != null && !value.isEmpty()) {
            Observable<C653970PeC> observableFilter = Observable.just(this.j.getValue()).filter(new C653720Pdn(AFLambdaS365S0000000_12.get$arr$(26))).flatMap(new AFunctionS448S0100000_15(AFLambdaS365S0000000_12.get$arr$(27), 6)).filter(new C653720Pdn(new ALambdaS20S0000100_15(j, 2)));
            Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
            return observableFilter;
        }
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("findMidiSegment midiData is null");
        sb.append(", invoke class :");
        sb.append(SoloKtvMidiViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        Observable<C653970PeC> observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }

    @Override // X.InterfaceC656350Pi2
    public final Single<List<C653970PeC>> BW(long j, long j2) {
        List<C653970PeC> value = this.j.getValue();
        if (value != null && !value.isEmpty()) {
            return Observable.just(this.j.getValue()).filter(new C653720Pdn(AFLambdaS365S0000000_12.get$arr$(28))).flatMap(new AFunctionS448S0100000_15(AFLambdaS365S0000000_12.get$arr$(29), 6)).filter(new C653720Pdn(new ALambdaS1S0000200_15(j2, j, 0))).toList();
        }
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("findMidiSegments midiData is null");
        sb.append(", invoke class :");
        sb.append(SoloKtvMidiViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        return null;
    }

    @Override // X.InterfaceC656350Pi2
    public final List<C653970PeC> e81(long j, long j2) {
        boolean z;
        List<C653970PeC> value = this.j.getValue();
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
            sb.append(SoloKtvMidiViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            return null;
        }
        List<C653970PeC> value2 = this.j.getValue();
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

    public final void Yk1(long j, final String midiPath, final String str) {
        C653900Pe5 c653900Pe5;
        C653890Pe4 c653890Pe4LIZIZ;
        C653470PdO c653470PdOLJFF;
        Intrinsics.checkNotNullParameter(midiPath, "midiPath");
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initMidiRes");
        sb.append(", invoke class :");
        sb.append(SoloKtvMidiViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(midiPath)) {
            String strLIZIZ2 = C269880Ab9.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initMidiRes fail, midiPath == null");
            sb2.append(", invoke class :");
            sb2.append(SoloKtvMidiViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ2, StringBuilderCache.release(sb2));
            C653580PdZ.G.getClass();
            C653490PdQ c653490PdQ = C652510Pbq.LIZ().j;
            if (c653490PdQ != null && (c653900Pe5 = c653490PdQ.LIZ) != null && (c653890Pe4LIZIZ = c653900Pe5.LIZIZ()) != null && (c653470PdOLJFF = c653890Pe4LIZIZ.LJFF()) != null) {
                c653470PdOLJFF.LIZIZ = null;
            }
            this.l.setValue(Boolean.TRUE);
            return;
        }
        Disposable disposable = this.a;
        if ((disposable == null || disposable.isDisposed()) && this.j.getValue() == null) {
            this.a = Single.create(new SingleOnSubscribe() { // from class: X.0PdM
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Integer> it) {
                    Integer numValueOf;
                    C653900Pe5 c653900Pe52;
                    C653890Pe4 c653890Pe4LIZIZ2;
                    C653470PdO c653470PdOLJFF2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    int midiRes = 0;
                    if (str != null && midiPath != null) {
                        C653580PdZ.G.getClass();
                        SoloKtvRecordManager soloKtvRecordManager = C652510Pbq.LIZ().n;
                        if (soloKtvRecordManager != null) {
                            String str2 = midiPath;
                            String str3 = str;
                            IAudioRecorder iAudioRecorder = soloKtvRecordManager.LJJIII;
                            if (iAudioRecorder != null) {
                                midiRes = iAudioRecorder.setMidiRes(str2, str3);
                            }
                            numValueOf = Integer.valueOf(midiRes);
                        }
                        it.onError(new Exception("init midi error"));
                    }
                    C653580PdZ.G.getClass();
                    C653490PdQ c653490PdQ2 = C652510Pbq.LIZ().j;
                    if (c653490PdQ2 != null && (c653900Pe52 = c653490PdQ2.LIZ) != null && (c653890Pe4LIZIZ2 = c653900Pe52.LIZIZ()) != null && (c653470PdOLJFF2 = c653890Pe4LIZIZ2.LJFF()) != null) {
                        c653470PdOLJFF2.LIZIZ = null;
                    }
                    numValueOf = 0;
                    if (numValueOf != null && numValueOf.intValue() == 0) {
                        it.onSuccess(numValueOf);
                        return;
                    }
                    it.onError(new Exception("init midi error"));
                }
            }).map(new AFunctionS448S0100000_15(new ALambdaS66S1000000_15(midiPath, 3), 6)).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 340), 149), new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(this, j, 7), 149));
        }
    }
}
