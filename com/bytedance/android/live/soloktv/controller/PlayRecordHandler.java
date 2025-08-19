package com.bytedance.android.live.soloktv.controller;

import X.C307640Bux;
import X.C652510Pbq;
import X.C653240Pd1;
import X.C653320Pd9;
import X.C653580PdZ;
import X.C668970Q5s;
import X.InterfaceC1162704Zy;
import X.InterfaceC268810AYq;
import X.InterfaceC653400PdH;
import X.InterfaceC653610Pdc;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.soloktv.record.SoloKtvRecordManager;
import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.bytedance.ies.audiorecord.api.IAudioRecorder;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS43S0100100_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes8.dex */
public final class PlayRecordHandler extends SingActionHandler {
    public static final C653320Pd9 Companion = new Object() { // from class: X.0Pd9
    };
    public final Context activityContext;
    public final CompositeDisposable compositeDisposable;
    public final MusicPanel currentMusic;
    public final long delayStartBGM;
    public boolean isStoped;
    public InterfaceC653610Pdc lyricService;
    public InterfaceC268810AYq model;
    public final PracticeSongViewModel practiceSongViewModel;
    public Function1<? super Long, Unit> progressListener;
    public SoloKtvRecordManager soloKtvRecordManager;

    public final Context getActivityContext() {
        return this.activityContext;
    }

    public final InterfaceC653610Pdc getLyricService() {
        return this.lyricService;
    }

    public final PracticeSongViewModel getPracticeSongViewModel() {
        return this.practiceSongViewModel;
    }

    public final Function1<Long, Unit> getProgressListener() {
        return this.progressListener;
    }

    public final SoloKtvRecordManager getSoloKtvRecordManager() {
        return this.soloKtvRecordManager;
    }

    public final boolean isStoped() {
        return this.isStoped;
    }

    public final void stopRecord() {
        SoloKtvRecordManager soloKtvRecordManager = this.soloKtvRecordManager;
        if (soloKtvRecordManager != null) {
            soloKtvRecordManager.LJIILIIL();
        }
        SoloKtvRecordManager soloKtvRecordManager2 = this.soloKtvRecordManager;
        if (soloKtvRecordManager2 != null) {
            soloKtvRecordManager2.LJIILL();
        }
    }

    private final String getEarMonitorSupportType() {
        if (this.soloKtvRecordManager.LJFF()) {
            return "hardware";
        }
        IAudioRecorder iAudioRecorder = this.soloKtvRecordManager.LJJIII;
        if (iAudioRecorder != null && iAudioRecorder.isSoftWareEarMonitorEnable()) {
            return "software";
        }
        return "not_support";
    }

    @Override // com.bytedance.android.live.soloktv.controller.SingActionHandler, com.bytedance.android.live.soloktv.controller.AbsMultiSingActionHandler
    public void initFuntionView() {
        super.initFuntionView();
        C307640Bux.LIZ(getPageUiState(), getOwner(), new PropertyReference1Impl() { // from class: com.bytedance.android.live.soloktv.controller.PlayRecordHandler.initFuntionView.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C653240Pd1) obj).LIZ;
            }
        }, new AObjectS153S0100000_15(this, 58));
    }

    @Override // com.bytedance.android.live.soloktv.controller.MultiActionHandler, X.InterfaceC653150Pcs
    public void onClear() {
        SoloKtvRecordManager soloKtvRecordManager = this.soloKtvRecordManager;
        if (soloKtvRecordManager != null) {
            soloKtvRecordManager.LJIILIIL();
        }
        SoloKtvRecordManager soloKtvRecordManager2 = this.soloKtvRecordManager;
        if (soloKtvRecordManager2 != null) {
            soloKtvRecordManager2.LJIILL();
        }
        SoloKtvRecordManager soloKtvRecordManager3 = this.soloKtvRecordManager;
        if (soloKtvRecordManager3 != null) {
            soloKtvRecordManager3.LIZ();
        }
        SoloKtvRecordManager soloKtvRecordManager4 = this.soloKtvRecordManager;
        if (soloKtvRecordManager4 != null) {
            soloKtvRecordManager4.LJI();
            soloKtvRecordManager4.LJIIZILJ = null;
            IAudioRecorder iAudioRecorder = soloKtvRecordManager4.LJJIII;
            if (iAudioRecorder != null) {
                iAudioRecorder.release();
            }
            ((ArrayList) soloKtvRecordManager4.LJJIIJZLJL).clear();
            soloKtvRecordManager4.LJII.dispose();
        }
        this.compositeDisposable.dispose();
    }

    public final void setLyricService(InterfaceC653610Pdc interfaceC653610Pdc) {
        this.lyricService = interfaceC653610Pdc;
    }

    public final void setProgressListener(Function1<? super Long, Unit> function1) {
        this.progressListener = function1;
    }

    public final void setSoloKtvRecordManager(SoloKtvRecordManager soloKtvRecordManager) {
        Intrinsics.checkNotNullParameter(soloKtvRecordManager, "<set-?>");
        this.soloKtvRecordManager = soloKtvRecordManager;
    }

    private final void checkDelayToStartBGM(long j) {
        long j2 = this.delayStartBGM;
        if (j2 > 0) {
            this.compositeDisposable.add(Observable.timer(j2, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(this, j, 5), 143)));
        } else {
            this.soloKtvRecordManager.LJIIJJI(0L);
        }
    }

    private final void forwardCheckDelayToStartBGM(long j) {
        long j2 = this.delayStartBGM;
        if (j2 > 0) {
            Disposable disposableSubscribe = Observable.timer(j2, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(this, j, 6), 143));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.compositeDisposable);
                return;
            }
            return;
        }
        this.soloKtvRecordManager.LIZJ(j);
    }

    private final void onTogglePause(boolean z) {
        SoloKtvRecordManager soloKtvRecordManager = this.soloKtvRecordManager;
        if (soloKtvRecordManager != null) {
            soloKtvRecordManager.LJJIIZ = true;
            IAudioRecorder iAudioRecorder = soloKtvRecordManager.LJJIII;
            if (iAudioRecorder != null) {
                iAudioRecorder.pauseBGM();
            }
        }
        if (z) {
            SoloKtvRecordManager soloKtvRecordManager2 = this.soloKtvRecordManager;
            if (soloKtvRecordManager2 != null) {
                soloKtvRecordManager2.LJIILL();
            }
        } else {
            SoloKtvRecordManager soloKtvRecordManager3 = this.soloKtvRecordManager;
            if (soloKtvRecordManager3 != null) {
                IAudioRecorder iAudioRecorder2 = soloKtvRecordManager3.LJJIII;
                if (iAudioRecorder2 != null) {
                    iAudioRecorder2.stopWriteFile();
                }
                soloKtvRecordManager3.LJIILLIIL();
            }
        }
        C653580PdZ.G.getClass();
        InterfaceC653400PdH interfaceC653400PdH = C652510Pbq.LIZ().r;
        if (interfaceC653400PdH != null) {
            interfaceC653400PdH.LIZIZ(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018a  */
    @Override // com.bytedance.android.live.soloktv.controller.SingActionHandler, com.bytedance.android.live.soloktv.controller.AbsMultiSingActionHandler, com.bytedance.android.live.soloktv.controller.MultiActionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handle(X.AbstractC653120Pcp r23) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.soloktv.controller.PlayRecordHandler.handle(X.0Pcp):void");
    }

    private final void repeatSingCurrentSong(long j, long j2) throws IOException {
        SoloKtvRecordManager soloKtvRecordManager = this.soloKtvRecordManager;
        if (soloKtvRecordManager != null) {
            soloKtvRecordManager.LIZ();
        }
        SoloKtvRecordManager soloKtvRecordManager2 = this.soloKtvRecordManager;
        if (soloKtvRecordManager2 != null) {
            soloKtvRecordManager2.LJIILIIL();
        }
        SoloKtvRecordManager soloKtvRecordManager3 = this.soloKtvRecordManager;
        if (soloKtvRecordManager3 != null) {
            IAudioRecorder iAudioRecorder = soloKtvRecordManager3.LJJIII;
            if (iAudioRecorder != null) {
                iAudioRecorder.stopWriteFile();
            }
            soloKtvRecordManager3.LJIILLIIL();
        }
        SoloKtvRecordManager soloKtvRecordManager4 = this.soloKtvRecordManager;
        if (soloKtvRecordManager4 != null) {
            soloKtvRecordManager4.LJII(j2, j);
        }
        SoloKtvRecordManager soloKtvRecordManager5 = this.soloKtvRecordManager;
        if (soloKtvRecordManager5 != null) {
            soloKtvRecordManager5.LJIIL(j);
        }
        checkDelayToStartBGM(j2);
    }

    public final float calculateProgress(long j, long j2) {
        float f;
        float f2;
        C653580PdZ.G.getClass();
        SegmentSelectResult segmentSelectResultBl1 = C652510Pbq.LIZ().bl1();
        if (segmentSelectResultBl1 == null) {
            f = j;
            f2 = j2;
        } else {
            long jLIZLLL = segmentSelectResultBl1.LIZLLL();
            long jLIZIZ = segmentSelectResultBl1.LIZIZ() - jLIZLLL;
            long j3 = j - jLIZLLL;
            if (j3 < 0) {
                j3 = 0;
            }
            f = j3;
            f2 = jLIZIZ;
        }
        return f / f2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayRecordHandler(SoloKtvRecordManager soloKtvRecordManager, Context context, LifecycleOwner owner, ViewGroup container, MutableLiveData<C653240Pd1> uistate, PracticeSongViewModel practiceSongViewModel) {
        MusicPanel value;
        super(owner, container, uistate);
        Intrinsics.checkNotNullParameter(soloKtvRecordManager, "soloKtvRecordManager");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(uistate, "uistate");
        Intrinsics.checkNotNullParameter(practiceSongViewModel, "practiceSongViewModel");
        this.soloKtvRecordManager = soloKtvRecordManager;
        this.activityContext = context;
        this.practiceSongViewModel = practiceSongViewModel;
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null) {
            value = interfaceC1162704ZyAl1.getValue();
        } else {
            value = null;
        }
        this.currentMusic = value;
        this.model = C652510Pbq.LIZ().i;
        this.delayStartBGM = ((Number) C668970Q5s.LJJIZ.getValue(null, C668970Q5s.LIZ[38])).longValue();
        this.compositeDisposable = new CompositeDisposable();
    }
}
