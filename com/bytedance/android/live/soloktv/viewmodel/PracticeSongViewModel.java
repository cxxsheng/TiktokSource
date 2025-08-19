package com.bytedance.android.live.soloktv.viewmodel;

import X.AbstractC1443570nYm;
import X.AbstractC652560Pbv;
import X.AbstractC653120Pcp;
import X.AbstractC653280Pd5;
import X.AbstractC653340PdB;
import X.C0AJX;
import X.C12M5;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C269880Ab9;
import X.C307640Bux;
import X.C652460Pbl;
import X.C652470Pbm;
import X.C652510Pbq;
import X.C652520Pbr;
import X.C652530Pbs;
import X.C652540Pbt;
import X.C652570Pbw;
import X.C652580Pbx;
import X.C653110Pco;
import X.C653130Pcq;
import X.C653200Pcx;
import X.C653210Pcy;
import X.C653230Pd0;
import X.C653240Pd1;
import X.C653270Pd4;
import X.C653300Pd7;
import X.C653350PdC;
import X.C653380PdF;
import X.C653390PdG;
import X.C653500PdR;
import X.C653550PdW;
import X.C653560PdX;
import X.C653580PdZ;
import X.C653670Pdi;
import X.C656730Pie;
import X.C657670PkA;
import X.C668970Q5s;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import X.InterfaceC652420Pbh;
import X.InterfaceC653150Pcs;
import X.InterfaceC653400PdH;
import X.InterfaceC653610Pdc;
import X.InterfaceC918970Zue;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.soloktv.api.SoloKtvApi;
import com.bytedance.android.live.soloktv.controller.PlayRecordHandler;
import com.bytedance.android.live.soloktv.controller.SkipPreludeActionHandler;
import com.bytedance.android.live.soloktv.model.TemplateListResponseData;
import com.bytedance.android.live.soloktv.music.download.DownloadServiceImpl;
import com.bytedance.android.live.soloktv.record.SoloKtvRecordManager;
import com.bytedance.android.live.soloktv.tuningpanel.manager.SoloKtvTuningDataContext;
import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicInterval;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.MusicPanelKt;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS160S0101000_15;
import kotlin.jvm.internal.ALambdaS289S0300000_15;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class PracticeSongViewModel extends ViewModel {
    public static final int C = ((Number) KtvSettingHelper.LJLLJ.getValue()).intValue() * 1000;
    public long A;
    public AbstractC653280Pd5 B;
    public Disposable c;
    public boolean d;
    public Pair<SoloKtvTuningDataContext, ? extends Disposable> e;
    public final MutableLiveData<C653240Pd1> g;
    public final MutableLiveData<Boolean> h;
    public Function1<? super Integer, Unit> i;
    public LifecycleOwner j;
    public final String k;
    public SkipPreludeActionHandler l;

    /* renamed from: m, reason: collision with root package name */
    public SegmentSelectResult f6202m;
    public PlayRecordHandler n;
    public final MutableLiveData<C653670Pdi> o;
    public final MutableLiveData<String> p;
    public C653390PdG q;
    public MusicPanel r;
    public KtvMusic s;

    /* renamed from: t, reason: collision with root package name */
    public final SimpleDateFormat f6203t;
    public InterfaceC653610Pdc u;
    public final MutableLiveData<AbstractC653340PdB> v;
    public final MutableLiveData<C653270Pd4> w;
    public final CompositeDisposable x;
    public final MutableLiveData<Boolean> y;
    public int z;
    public WeakReference<Context> a = new WeakReference<>(null);
    public int b = 1;
    public final C653130Pcq f = new C653130Pcq();

    public final void Zk1() {
        Disposable disposable = this.c;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Disposable second;
        super.onCleared();
        Zk1();
        Iterator<InterfaceC653150Pcs<?>> it = this.f.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().onClear();
        }
        Pair<SoloKtvTuningDataContext, ? extends Disposable> pair = this.e;
        if (pair != null && (second = pair.getSecond()) != null && !second.isDisposed()) {
            second.dispose();
        }
        this.x.clear();
    }

    public final void cl1() {
        boolean zIsStoped;
        AbstractC653280Pd5 abstractC653280Pd5;
        PlayRecordHandler playRecordHandler = this.n;
        if (playRecordHandler != null) {
            zIsStoped = playRecordHandler.isStoped();
        } else {
            zIsStoped = false;
        }
        C653240Pd1 value = this.g.getValue();
        AbstractC653280Pd5 abstractC653280Pd52 = null;
        if (value != null) {
            abstractC653280Pd5 = value.LIZ;
        } else {
            abstractC653280Pd5 = null;
        }
        if (abstractC653280Pd5 instanceof C653300Pd7) {
            this.d = true;
            return;
        }
        C653240Pd1 value2 = this.g.getValue();
        if (value2 != null) {
            abstractC653280Pd52 = value2.LIZ;
        }
        if (!(abstractC653280Pd52 instanceof C653210Pcy) && !zIsStoped) {
            PlayRecordHandler playRecordHandler2 = this.n;
            if (playRecordHandler2 == null) {
                return;
            }
            playRecordHandler2.sendAction(new C653200Pcx(true, true));
            return;
        }
        C653580PdZ.G.getClass();
        SoloKtvRecordManager soloKtvRecordManager = C652510Pbq.LIZ().n;
        if (soloKtvRecordManager == null) {
            return;
        }
        soloKtvRecordManager.LJIILL();
    }

    public final MutableLiveData<Boolean> el1() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.y.setValue(Boolean.TRUE);
        Observable<C12M5<TemplateListResponseData>> karaokeLyricTemplateList = ((SoloKtvApi) LiveClient.get().getService(SoloKtvApi.class)).getKaraokeLyricTemplateList();
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = karaokeLyricTemplateList.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS34S0100100_5(jCurrentTimeMillis, this, 48), 163), new AConsumerS102S0100000_15((Function1) new ALambdaS34S0100100_5(jCurrentTimeMillis, this, 49), 163));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.x);
        }
        return this.y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel$preparePracticeResource$3] */
    public final void fl1() {
        Zk1();
        this.c = Observable.interval(((Number) C668970Q5s.a.getValue(null, C668970Q5s.LIZ[233])).longValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 374), 163), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(109), 163));
        C653580PdZ.G.getClass();
        DownloadServiceImpl downloadServiceImpl = C652510Pbq.LIZ().s;
        if (downloadServiceImpl != 0) {
            downloadServiceImpl.LIZLLL(new InterfaceC652420Pbh() { // from class: com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel$preparePracticeResource$3
                @Override // X.InterfaceC652420Pbh
                public final void LIZLLL(MusicPanel musicPanel) {
                    Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDownloadFailed: musicPanel: ");
                    sb.append(musicPanel.getMusic().LJIJJ());
                    String strRelease = StringBuilderCache.release(sb);
                    String strLIZIZ = C269880Ab9.LIZIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("PracticeSongViewModel");
                    sb2.append(" :");
                    sb2.append(strRelease);
                    sb2.append(", invoke class :");
                    sb2.append(PracticeSongViewModel$preparePracticeResource$3.class.getSimpleName());
                    ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
                    PracticeSongViewModel practiceSongViewModel = this.LIZ;
                    practiceSongViewModel.z = -1;
                    Function1<? super Integer, Unit> function1 = practiceSongViewModel.i;
                    if (function1 != null) {
                        function1.invoke(-1);
                    }
                    this.LIZ.Zk1();
                }

                @Override // X.InterfaceC652420Pbh
                public final void LJ(MusicPanel musicPanel) {
                    Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDownloadSuccess: musicPanel: ");
                    sb.append(musicPanel.getMusic().LJIJJ());
                    String strRelease = StringBuilderCache.release(sb);
                    String strLIZIZ = C269880Ab9.LIZIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("PracticeSongViewModel");
                    sb2.append(" :");
                    sb2.append(strRelease);
                    sb2.append(", invoke class :");
                    sb2.append(PracticeSongViewModel$preparePracticeResource$3.class.getSimpleName());
                    ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS289S0300000_15(this, musicPanel, this.LIZ, 10));
                }

                @Override // X.InterfaceC652420Pbh
                public final void LIZ(int i, MusicPanel musicPanel) {
                    Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS160S0101000_15(this.LIZ, i, 1));
                }

                @Override // X.InterfaceC652420Pbh
                public final void LIZJ(final AbstractC652560Pbv resType, final MusicPanel musicPanel, final String str, final long j) {
                    Intrinsics.checkNotNullParameter(resType, "resType");
                    final PracticeSongViewModel practiceSongViewModel = this.LIZ;
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel$preparePracticeResource$3$onSingTaskSuccess$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                            String strLJIJJ;
                            KtvMusic music;
                            String strLJIJJ2;
                            String midiLocalPath;
                            MusicPanel musicPanel2;
                            MusicPanel value;
                            KtvMusic music2;
                            C653380PdF c653380PdFLJFF;
                            String str2;
                            String str3;
                            List<C0AJX> list;
                            String strLJJIFFI;
                            IMiddlewareUserCenter iMiddlewareUserCenterUser;
                            KtvMusic music3;
                            String strLJIJJ3;
                            KtvMusic music4;
                            String strLJIJJ4;
                            KtvMusic music5;
                            String strLJIJJ5;
                            KtvMusic music6;
                            String strLJIJJ6;
                            Integer numValueOf;
                            KtvMusic music7;
                            Long lValueOf;
                            Long lValueOf2;
                            String str4;
                            int iLJIILL;
                            KtvMusic music8;
                            List<String> listLJIILLIIL;
                            List<MusicInterval> listLJIIZILJ;
                            Long lValueOf3;
                            Long lValueOf4;
                            MusicInterval musicInterval;
                            MusicInterval musicInterval2;
                            String lrcLocalPath;
                            KtvMusic music9;
                            List<String> listLJIILLIIL2;
                            KtvMusic music10;
                            AbstractC652560Pbv abstractC652560Pbv = resType;
                            long jLJIILIIL = 0;
                            String str5 = "";
                            String midiLocalPath2 = null;
                            if (abstractC652560Pbv instanceof C652570Pbw) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onSingTaskSuccess: LyricsRes   musicPanel: ");
                                MusicPanel musicPanel3 = musicPanel;
                                if (musicPanel3 != null && (music10 = musicPanel3.getMusic()) != null) {
                                    strLJIJJ6 = music10.LJIJJ();
                                } else {
                                    strLJIJJ6 = null;
                                }
                                sb.append(strLJIJJ6);
                                sb.append("  lyric: ");
                                MusicPanel musicPanel4 = musicPanel;
                                if (musicPanel4 != null && (music9 = musicPanel4.getMusic()) != null && (listLJIILLIIL2 = music9.LJIILLIIL()) != null) {
                                    numValueOf = Integer.valueOf(listLJIILLIIL2.size());
                                } else {
                                    numValueOf = null;
                                }
                                sb.append(numValueOf);
                                String strRelease = StringBuilderCache.release(sb);
                                String strLIZIZ = C269880Ab9.LIZIZ();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("PracticeSongViewModel");
                                sb2.append(" :");
                                sb2.append(strRelease);
                                sb2.append(", invoke class :");
                                sb2.append(PracticeSongViewModel$preparePracticeResource$3.class.getSimpleName());
                                ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
                                MusicPanel musicPanel5 = musicPanel;
                                if (musicPanel5 != null) {
                                    music7 = musicPanel5.getMusic();
                                } else {
                                    music7 = null;
                                }
                                MusicPanel musicPanel6 = musicPanel;
                                if (musicPanel6 != null && (lrcLocalPath = musicPanel6.getLrcLocalPath()) != null) {
                                    str5 = lrcLocalPath;
                                }
                                if (TextUtils.isEmpty(str5)) {
                                    practiceSongViewModel.h.setValue(Boolean.FALSE);
                                } else {
                                    practiceSongViewModel.h.setValue(Boolean.TRUE);
                                    MusicPanel musicPanel7 = musicPanel;
                                    if (musicPanel7 != null && MusicPanelKt.isDangerousCopyrightSong(musicPanel7) && music7 != null && (listLJIIZILJ = music7.LJIIZILJ()) != null && (!listLJIIZILJ.isEmpty())) {
                                        List<MusicInterval> listLJIIZILJ2 = music7.LJIIZILJ();
                                        if (listLJIIZILJ2 != null && (musicInterval2 = (MusicInterval) CollectionsKt___CollectionsKt.getOrNull(listLJIIZILJ2, 0)) != null) {
                                            lValueOf3 = Long.valueOf(musicInterval2.getStartMs());
                                        } else {
                                            lValueOf3 = null;
                                        }
                                        List<MusicInterval> listLJIIZILJ3 = music7.LJIIZILJ();
                                        if (listLJIIZILJ3 != null && (musicInterval = (MusicInterval) CollectionsKt___CollectionsKt.getOrNull(listLJIIZILJ3, 0)) != null) {
                                            lValueOf4 = Long.valueOf(musicInterval.getEnd());
                                        } else {
                                            lValueOf4 = null;
                                        }
                                        if (lValueOf3 != null && lValueOf4 != null) {
                                            long jLongValue = lValueOf4.longValue();
                                            long jLongValue2 = lValueOf3.longValue();
                                            long j2 = jLongValue - jLongValue2;
                                            long j3 = PracticeSongViewModel.C;
                                            if (j2 > j3) {
                                                lValueOf = Long.valueOf(jLongValue2);
                                                lValueOf2 = Long.valueOf(jLongValue2 + j3);
                                            } else {
                                                lValueOf = Long.valueOf(jLongValue2);
                                                lValueOf2 = Long.valueOf(jLongValue);
                                            }
                                        } else {
                                            lValueOf = null;
                                            lValueOf2 = null;
                                        }
                                    } else {
                                        lValueOf = null;
                                        lValueOf2 = null;
                                    }
                                    InterfaceC653610Pdc interfaceC653610Pdc = practiceSongViewModel.u;
                                    if (interfaceC653610Pdc != null) {
                                        MusicPanel musicPanel8 = musicPanel;
                                        if (musicPanel8 != null && (music8 = musicPanel8.getMusic()) != null && (listLJIILLIIL = music8.LJIILLIIL()) != null) {
                                            str4 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIILLIIL);
                                        } else {
                                            str4 = null;
                                        }
                                        if (music7 != null) {
                                            jLJIILIIL = music7.LJIILIIL();
                                            iLJIILL = music7.LJIILL();
                                        } else {
                                            iLJIILL = 3;
                                        }
                                        MusicPanel musicPanel9 = musicPanel;
                                        if (musicPanel9 != null) {
                                            midiLocalPath2 = musicPanel9.getLrcLocalPath();
                                        }
                                        interfaceC653610Pdc.LJIILL(new C656730Pie(jLJIILIIL, iLJIILL, lValueOf, lValueOf2, str4, midiLocalPath2));
                                    }
                                }
                            } else if (abstractC652560Pbv instanceof C652540Pbt) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onSingTaskSuccess: FullTrackRes   musicPanel: ");
                                MusicPanel musicPanel10 = musicPanel;
                                if (musicPanel10 != null && (music6 = musicPanel10.getMusic()) != null) {
                                    strLJIJJ5 = music6.LJIJJ();
                                } else {
                                    strLJIJJ5 = null;
                                }
                                sb3.append(strLJIJJ5);
                                sb3.append("  full_track: ");
                                MusicPanel musicPanel11 = musicPanel;
                                if (musicPanel11 != null) {
                                    midiLocalPath2 = musicPanel11.getFullTrackLocalPath();
                                }
                                sb3.append(midiLocalPath2);
                                String strRelease2 = StringBuilderCache.release(sb3);
                                String strLIZIZ2 = C269880Ab9.LIZIZ();
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("PracticeSongViewModel");
                                sb4.append(" :");
                                sb4.append(strRelease2);
                                sb4.append(", invoke class :");
                                sb4.append(PracticeSongViewModel$preparePracticeResource$3.class.getSimpleName());
                                ALogger.i(strLIZIZ2, StringBuilderCache.release(sb4));
                            } else if (abstractC652560Pbv instanceof C652530Pbs) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("onSingTaskSuccess: AccompanimentTrackRes   musicPanel: ");
                                MusicPanel musicPanel12 = musicPanel;
                                if (musicPanel12 != null && (music5 = musicPanel12.getMusic()) != null) {
                                    strLJIJJ4 = music5.LJIJJ();
                                } else {
                                    strLJIJJ4 = null;
                                }
                                sb5.append(strLJIJJ4);
                                sb5.append("  accompaniment_track: ");
                                MusicPanel musicPanel13 = musicPanel;
                                if (musicPanel13 != null) {
                                    midiLocalPath2 = musicPanel13.getAccompanimentTrackLocalPath();
                                }
                                sb5.append(midiLocalPath2);
                                String strRelease3 = StringBuilderCache.release(sb5);
                                String strLIZIZ3 = C269880Ab9.LIZIZ();
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("PracticeSongViewModel");
                                sb6.append(" :");
                                sb6.append(strRelease3);
                                sb6.append(", invoke class :");
                                sb6.append(PracticeSongViewModel$preparePracticeResource$3.class.getSimpleName());
                                ALogger.i(strLIZIZ3, StringBuilderCache.release(sb6));
                            } else if (abstractC652560Pbv instanceof C652580Pbx) {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("onSingTaskSuccess: MidiFileRes   musicPanel: ");
                                MusicPanel musicPanel14 = musicPanel;
                                if (musicPanel14 != null && (music4 = musicPanel14.getMusic()) != null) {
                                    strLJIJJ3 = music4.LJIJJ();
                                } else {
                                    strLJIJJ3 = null;
                                }
                                sb7.append(strLJIJJ3);
                                sb7.append("  midi: ");
                                MusicPanel musicPanel15 = musicPanel;
                                if (musicPanel15 != null) {
                                    midiLocalPath2 = musicPanel15.getMidiLocalPath();
                                }
                                sb7.append(midiLocalPath2);
                                String strRelease4 = StringBuilderCache.release(sb7);
                                String strLIZIZ4 = C269880Ab9.LIZIZ();
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("PracticeSongViewModel");
                                sb8.append(" :");
                                sb8.append(strRelease4);
                                sb8.append(", invoke class :");
                                sb8.append(PracticeSongViewModel$preparePracticeResource$3.class.getSimpleName());
                                ALogger.i(strLIZIZ4, StringBuilderCache.release(sb8));
                                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS846S0100000_15(practiceSongViewModel, 254));
                            } else if (abstractC652560Pbv instanceof C652460Pbl) {
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append("onSingTaskSuccess: MvRes   musicPanel: ");
                                MusicPanel musicPanel16 = musicPanel;
                                if (musicPanel16 != null && (music3 = musicPanel16.getMusic()) != null) {
                                    strLJIJJ2 = music3.LJIJJ();
                                } else {
                                    strLJIJJ2 = null;
                                }
                                sb9.append(strLJIJJ2);
                                sb9.append("  midi: ");
                                MusicPanel musicPanel17 = musicPanel;
                                if (musicPanel17 != null) {
                                    midiLocalPath = musicPanel17.getMidiLocalPath();
                                } else {
                                    midiLocalPath = null;
                                }
                                sb9.append(midiLocalPath);
                                String strRelease5 = StringBuilderCache.release(sb9);
                                String strLIZIZ5 = C269880Ab9.LIZIZ();
                                StringBuilder sb10 = StringBuilderCache.get();
                                sb10.append("PracticeSongViewModel");
                                sb10.append(" :");
                                sb10.append(strRelease5);
                                sb10.append(", invoke class :");
                                sb10.append(PracticeSongViewModel$preparePracticeResource$3.class.getSimpleName());
                                ALogger.i(strLIZIZ5, StringBuilderCache.release(sb10));
                                C653580PdZ.G.getClass();
                                SoloKtvRecordManager soloKtvRecordManager = C652510Pbq.LIZ().n;
                                if (soloKtvRecordManager != null) {
                                    InterfaceC653400PdH interfaceC653400PdH = C652510Pbq.LIZ().r;
                                    InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
                                    if (interfaceC1162704ZyAl1 != null && (value = interfaceC1162704ZyAl1.getValue()) != null && (music2 = value.getMusic()) != null) {
                                        if (interfaceC653400PdH != null) {
                                            long jLJIILIIL2 = music2.LJIILIIL();
                                            String strLJIJJ7 = music2.LJIJJ();
                                            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                                            if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (strLJJIFFI = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
                                                strLJJIFFI = music2.LJJIFFI();
                                            }
                                            c653380PdFLJFF = interfaceC653400PdH.LJFF(new C657670PkA(jLJIILIIL2, strLJIJJ7, strLJJIFFI, null, 0, 56));
                                        } else {
                                            c653380PdFLJFF = null;
                                        }
                                        C653550PdW c653550PdW = soloKtvRecordManager.LIZIZ.LIZIZ;
                                        if (c653380PdFLJFF == null || (str2 = c653380PdFLJFF.LIZ) == null) {
                                            str2 = "";
                                        }
                                        c653550PdW.LJIIIZ(str2);
                                        if (c653380PdFLJFF != null) {
                                            str3 = c653380PdFLJFF.LIZJ;
                                        } else {
                                            str3 = null;
                                        }
                                        c653550PdW.LJIIIIZZ(str3);
                                        if (c653380PdFLJFF != null) {
                                            jLJIILIIL = c653380PdFLJFF.LIZLLL;
                                        }
                                        c653550PdW.LJII(jLJIILIIL);
                                        c653550PdW.LJIIJ();
                                        if (c653380PdFLJFF != null) {
                                            list = c653380PdFLJFF.LIZIZ;
                                        } else {
                                            list = null;
                                        }
                                        c653550PdW.LJI(list);
                                        StringBuilder sb11 = StringBuilderCache.get();
                                        sb11.append("updateMvResourcePath success ;; videoFilePath == ");
                                        if (c653380PdFLJFF != null) {
                                            midiLocalPath2 = c653380PdFLJFF.LIZJ;
                                        }
                                        sb11.append(midiLocalPath2);
                                        ALogger.i("solo_ktv_download_opt_tag", StringBuilderCache.release(sb11));
                                    }
                                }
                                InterfaceC653400PdH interfaceC653400PdH2 = C652510Pbq.LIZ().r;
                                if (interfaceC653400PdH2 != null && interfaceC653400PdH2.getPlayState() == 0 && (musicPanel2 = musicPanel) != null) {
                                    practiceSongViewModel.dl1(musicPanel2);
                                }
                                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                                C652520Pbr c652520Pbr = C652520Pbr.LIZ;
                                MusicPanel musicPanel18 = musicPanel;
                                String str6 = str;
                                if (str6 != null) {
                                    str5 = str6;
                                }
                                c652520Pbr.LIZIZ(jCurrentTimeMillis, musicPanel18, "mv", str5);
                            } else if (abstractC652560Pbv instanceof C652470Pbm) {
                                StringBuilder sb12 = StringBuilderCache.get();
                                sb12.append("onSingTaskSuccess: ParamsRes   musicPanel: ");
                                MusicPanel musicPanel19 = musicPanel;
                                if (musicPanel19 != null && (music = musicPanel19.getMusic()) != null) {
                                    strLJIJJ = music.LJIJJ();
                                } else {
                                    strLJIJJ = null;
                                }
                                sb12.append(strLJIJJ);
                                sb12.append("  midi: ");
                                MusicPanel musicPanel20 = musicPanel;
                                if (musicPanel20 != null) {
                                    midiLocalPath2 = musicPanel20.getMidiLocalPath();
                                }
                                sb12.append(midiLocalPath2);
                                String strRelease6 = StringBuilderCache.release(sb12);
                                String strLIZIZ6 = C269880Ab9.LIZIZ();
                                StringBuilder sb13 = StringBuilderCache.get();
                                sb13.append("PracticeSongViewModel");
                                sb13.append(" :");
                                sb13.append(strRelease6);
                                sb13.append(", invoke class :");
                                sb13.append(PracticeSongViewModel$preparePracticeResource$3.class.getSimpleName());
                                ALogger.i(strLIZIZ6, StringBuilderCache.release(sb13));
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                                C652520Pbr c652520Pbr2 = C652520Pbr.LIZ;
                                MusicPanel musicPanel21 = musicPanel;
                                String str7 = str;
                                if (str7 != null) {
                                    str5 = str7;
                                }
                                c652520Pbr2.LIZIZ(jCurrentTimeMillis2, musicPanel21, "param_res", str5);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }

                @Override // X.InterfaceC652420Pbh
                public final void LIZIZ(AbstractC652560Pbv resType, MusicPanel musicPanel, int i, String str, String str2) {
                    String strLJIJJ;
                    KtvMusic music;
                    String str3 = str2;
                    Intrinsics.checkNotNullParameter(resType, "resType");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSingTaskFailed: resType: ");
                    sb.append(resType);
                    sb.append("   musicPanel: ");
                    if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
                        strLJIJJ = music.LJIJJ();
                    } else {
                        strLJIJJ = null;
                    }
                    sb.append(strLJIJJ);
                    String strRelease = StringBuilderCache.release(sb);
                    String strLIZIZ = C269880Ab9.LIZIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("PracticeSongViewModel");
                    sb2.append(" :");
                    sb2.append(strRelease);
                    sb2.append(", invoke class :");
                    sb2.append(PracticeSongViewModel$preparePracticeResource$3.class.getSimpleName());
                    ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
                    C652520Pbr c652520Pbr = C652520Pbr.LIZ;
                    String str4 = resType.LIZ;
                    String str5 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    if (str != null) {
                        str5 = str;
                    }
                    c652520Pbr.LJIIIIZZ(musicPanel, str4, str3, i, str5);
                }
            });
        }
        C653560PdX.LIZ.getClass();
        if (C653560PdX.LJIIIZ()) {
            el1();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PracticeSongViewModel() {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel.<init>():void");
    }

    public final void onPageResume() {
        AbstractC653280Pd5 abstractC653280Pd5;
        AbstractC653280Pd5 abstractC653280Pd52;
        PlayRecordHandler playRecordHandler;
        C653210Pcy c653210Pcy;
        boolean zIsStoped;
        PlayRecordHandler playRecordHandler2;
        C653240Pd1 value = this.g.getValue();
        AbstractC653280Pd5 abstractC653280Pd53 = null;
        if (value != null) {
            abstractC653280Pd5 = value.LIZ;
        } else {
            abstractC653280Pd5 = null;
        }
        if ((abstractC653280Pd5 instanceof C653210Pcy) && (c653210Pcy = (C653210Pcy) abstractC653280Pd5) != null) {
            PlayRecordHandler playRecordHandler3 = this.n;
            if (playRecordHandler3 != null) {
                zIsStoped = playRecordHandler3.isStoped();
            } else {
                zIsStoped = false;
            }
            if (c653210Pcy.LIZ && !zIsStoped && (playRecordHandler2 = this.n) != null) {
                playRecordHandler2.sendAction(new C653110Pco());
            }
        }
        C653240Pd1 value2 = this.g.getValue();
        if (value2 != null) {
            abstractC653280Pd52 = value2.LIZ;
        } else {
            abstractC653280Pd52 = null;
        }
        if ((abstractC653280Pd52 instanceof C653500PdR) && abstractC653280Pd52 != null && (this.v.getValue() instanceof C653350PdC)) {
            C653580PdZ.G.getClass();
            InterfaceC653400PdH interfaceC653400PdH = C652510Pbq.LIZ().r;
            if (interfaceC653400PdH != null) {
                interfaceC653400PdH.LIZIZ(1);
            }
        }
        C653240Pd1 value3 = this.g.getValue();
        if (value3 != null) {
            abstractC653280Pd53 = value3.LIZ;
        }
        if ((abstractC653280Pd53 instanceof C653300Pd7) && abstractC653280Pd53 != null && (playRecordHandler = this.n) != null) {
            playRecordHandler.sendAction(new C653230Pd0());
        }
    }

    public final String al1(long j) {
        return this.f6203t.format(Long.valueOf(j));
    }

    public final void gl1(AbstractC653120Pcp action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.f.LIZ(action);
    }

    public final void hl1(PlayRecordHandler playRecordHandler) {
        this.n = playRecordHandler;
        playRecordHandler.setLyricService(this.u);
        playRecordHandler.setProgressListener(new ALambdaS899S0100000_15(this, 372));
    }

    public final void dl1(MusicPanel musicPanel) {
        int i;
        long jLJIILIIL;
        String strLJIJJ;
        C653560PdX.LIZ.getClass();
        if (C653560PdX.LJIIIZ()) {
            i = 2;
        } else {
            i = 1;
        }
        C653580PdZ.G.getClass();
        InterfaceC653400PdH interfaceC653400PdH = C652510Pbq.LIZ().r;
        if (interfaceC653400PdH != null) {
            KtvMusic music = musicPanel.getMusic();
            if (music != null) {
                jLJIILIIL = music.LJIILIIL();
            } else {
                jLJIILIIL = 0;
            }
            KtvMusic music2 = musicPanel.getMusic();
            if (music2 != null) {
                strLJIJJ = music2.LJIJJ();
            } else {
                strLJIJJ = null;
            }
            String strLJJIFFI = this.k;
            if (strLJJIFFI == null) {
                strLJJIFFI = musicPanel.getMusic().LJJIFFI();
            }
            interfaceC653400PdH.LIZJ(new C657670PkA(jLJIILIIL, strLJIJJ, strLJJIFFI, null, i, 40));
        }
    }

    public final void il1(MusicPanel musicPanel) {
        long jLJIIJJI;
        this.r = musicPanel;
        KtvMusic music = musicPanel.getMusic();
        this.s = music;
        if (music != null) {
            if (MusicPanelKt.isDangerousCopyrightSong(music)) {
                jLJIIJJI = RangesKt___RangesKt.coerceAtMost(music.LJII().getEnd() - music.LJII().getStartMs(), C);
            } else {
                jLJIIJJI = music.LJIIJJI() * 1000;
            }
            MutableLiveData<C653670Pdi> mutableLiveData = this.o;
            String strLJIJJ = music.LJIJJ();
            String str = "";
            if (strLJIJJ == null) {
                strLJIJJ = "";
            }
            String strAl1 = al1(jLJIIJJI - (jLJIIJJI % 1000));
            Intrinsics.checkNotNullExpressionValue(strAl1, "formatTime(...)");
            String strLJIIJ = music.LJIIJ();
            if (strLJIIJ != null) {
                str = strLJIIJ;
            }
            mutableLiveData.setValue(new C653670Pdi(strLJIJJ, strAl1, str));
            this.p.setValue(al1(0L));
        }
        C307640Bux.LIZIZ(this.g, new ALambdaS899S0100000_15(musicPanel, 373));
    }

    public final void bl1(LifecycleOwner owner) {
        MusicPanel value;
        Observable<AbstractC1443570nYm<MusicPanel>> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.j = owner;
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PracticeSongViewModel");
        sb.append(" :");
        sb.append("onInitLifeCycle");
        sb.append(", invoke class :");
        sb.append(PracticeSongViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        C307640Bux.LIZ(this.g, owner, new PropertyReference1Impl() { // from class: com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel$onInitLifeCycle$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C653240Pd1) obj).LIZ;
            }
        }, new AObjectS153S0100000_15(this, 90));
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null && (observableOnValueChanged = interfaceC1162704ZyAl1.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(C1634230sWI.LJFF(owner))) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 371), 163));
        }
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl12 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl12 != null && (value = interfaceC1162704ZyAl12.getValue()) != null) {
            il1(value);
        }
        C652510Pbq.LIZ().F = System.currentTimeMillis();
        fl1();
    }

    public static void Yk1(PracticeSongViewModel practiceSongViewModel, Long l, int i) {
        Integer num;
        Integer numValueOf;
        if ((i & 2) != 0) {
            num = 2;
        } else {
            num = null;
        }
        if ((i & 4) != 0) {
            l = null;
        }
        InterfaceC653610Pdc interfaceC653610Pdc = practiceSongViewModel.u;
        if (interfaceC653610Pdc != null && (numValueOf = Integer.valueOf(interfaceC653610Pdc.LJIIZILJ(num, l))) != null) {
            practiceSongViewModel.getClass();
            int iIntValue = numValueOf.intValue();
            InterfaceC653610Pdc interfaceC653610Pdc2 = practiceSongViewModel.u;
            if (interfaceC653610Pdc2 != null) {
                interfaceC653610Pdc2.LIZJ(iIntValue, 3000);
            }
        }
        InterfaceC653610Pdc interfaceC653610Pdc3 = practiceSongViewModel.u;
        if (interfaceC653610Pdc3 != null) {
            interfaceC653610Pdc3.LIZ();
        }
    }
}
