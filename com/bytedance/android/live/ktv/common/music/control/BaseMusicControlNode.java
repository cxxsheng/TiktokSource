package com.bytedance.android.live.ktv.common.music.control;

import X.C668970Q5s;
import X.InterfaceC652430Pbi;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.model.ModeType;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public abstract class BaseMusicControlNode implements IMusicControlNode {
    public final MusicPanel LIZ;
    public ModeType LIZIZ;
    public final CompositeDisposable LIZJ;
    public Disposable LIZLLL;
    public InterfaceC652430Pbi LJ;

    public abstract void LIZJ();

    public void LIZLLL() {
        InterfaceC652430Pbi interfaceC652430Pbi = this.LJ;
        if (interfaceC652430Pbi != null) {
            interfaceC652430Pbi.LIZIZ(this);
        }
    }

    @Override // com.bytedance.android.live.ktv.common.music.control.IMusicControlNode
    public void LIZ() {
        Disposable disposable;
        Disposable disposable2;
        this.LIZJ.clear();
        this.LJ = null;
        if (C668970Q5s.LJIILL() && (disposable = this.LIZLLL) != null && !disposable.isDisposed() && (disposable2 = this.LIZLLL) != null) {
            disposable2.dispose();
        }
    }

    @Override // com.bytedance.android.live.ktv.common.music.control.IMusicControlNode
    public void LIZIZ(InterfaceC652430Pbi callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJ = callback;
        Disposable disposableSubscribe = Observable.timer(10L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 89), 57));
        RxUtilKt.LIZIZ(disposableSubscribe, this.LIZJ);
        this.LIZLLL = disposableSubscribe;
        LIZJ();
    }

    public BaseMusicControlNode(MusicPanel musicPanel, ModeType modeType) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(modeType, "modeType");
        this.LIZ = musicPanel;
        this.LIZIZ = modeType;
        this.LIZJ = new CompositeDisposable();
    }
}
