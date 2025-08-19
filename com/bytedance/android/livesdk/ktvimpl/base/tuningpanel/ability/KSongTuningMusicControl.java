package com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.ability;

import X.C0AYH;
import X.C0C07;
import X.C0PQ6;
import X.C0PS0;
import X.C0PS7;
import X.C0PSE;
import X.C0PU0;
import X.C0PWP;
import X.C0PWW;
import X.C1621630sBy;
import X.C268680AYd;
import X.C269190Aa2;
import X.C269530Aaa;
import X.C289910BHu;
import X.C307620Buv;
import X.C403620FlN;
import X.C649690PTo;
import X.C650040PUx;
import X.C650330PWa;
import X.C651350PZy;
import X.C651920Pat;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC649360PSh;
import X.InterfaceC651310PZu;
import X.InterfaceC651360PZz;
import X.InterfaceC655010Pfs;
import Y.AConsumerS102S0100000_15;
import Y.AConsumerS89S0100000_1;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.ordersong.feedback.KtvMusicFeedbackDialog;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.dialog.KtvRoomFeedbackGuideDialog;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KSongTuningMusicControl implements InterfaceC651310PZu {
    public final InterfaceC655010Pfs LIZ;
    public MusicPanel LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(166));
    public final MutableLiveData<Boolean> LIZLLL = new MutableLiveData<>();
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 396));

    @Override // X.InterfaceC651310PZu
    public final MusicPanel LJIIJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC651310PZu
    public final boolean LJIIJJI() {
        MusicPanel musicPanel = this.LIZIZ;
        if (musicPanel == null || !KtvUtilsKt.LJJIIZI(musicPanel)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC651310PZu
    public final boolean LJIIIIZZ() {
        KtvContext.L1.getClass();
        InterfaceC649360PSh value = C0PWP.LJI().ol1().getValue();
        if (value != null && value.isPaused()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC651310PZu
    public final boolean LJIIL() {
        MusicPanel musicPanel = this.LIZIZ;
        if (musicPanel != null && KtvUtilsKt.LJJIIJZLJL(musicPanel)) {
            C307620Buv.f.getClass();
            if (!C269530Aaa.LIZLLL() && !C0PSE.LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC651310PZu
    public final long LJIILL() {
        KtvContext.L1.getClass();
        KtvCoreController value = C0PWP.LJI().nl1().getValue();
        if (value != null) {
            return value.LIZIZ();
        }
        return 0L;
    }

    @Override // X.InterfaceC651310PZu
    public final boolean LIZ() {
        KtvContext.L1.getClass();
        if (C0PWP.LJIIIZ()) {
            Boolean boolLIZ = C0C07.LJJJJI.LIZ();
            Intrinsics.checkNotNull(boolLIZ);
            return boolLIZ.booleanValue();
        }
        Boolean boolLIZ2 = C0C07.LJJIZ.LIZ();
        Intrinsics.checkNotNull(boolLIZ2);
        return boolLIZ2.booleanValue();
    }

    @Override // X.InterfaceC651310PZu
    public final long LIZIZ() {
        Long lLJFF;
        KtvContext.L1.getClass();
        KtvCoreController value = C0PWP.LJI().nl1().getValue();
        if (value != null && (lLJFF = value.LJFF()) != null) {
            return lLJFF.longValue();
        }
        return 0L;
    }

    @Override // X.InterfaceC651310PZu
    public final boolean LIZJ() {
        C307620Buv.f.getClass();
        if (C269530Aaa.LIZLLL()) {
            ToastUtil.centerToast(R.string.__res_0x7f119de4);
            return false;
        }
        if (C0PSE.LIZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f119da9);
            return false;
        }
        MusicPanel musicPanel = this.LIZIZ;
        if (musicPanel != null && KtvUtilsKt.LJJIIJZLJL(musicPanel)) {
            return true;
        }
        ToastUtil.centerToast(R.string.__res_0x7f119e83);
        return false;
    }

    @Override // X.InterfaceC651310PZu
    public final void LJ() {
        InterfaceC651360PZz interfaceC651360PZz = C651350PZy.LIZ;
        if (interfaceC651360PZz != null) {
            interfaceC651360PZz.LJIILLIIL("tuning_panel", "", "tuning_panel", null, "0");
        }
        KtvContext.L1.getClass();
        C0PWP.LJI().zl1().LIZ(new C0PU0("tone_tuning", false, null));
        RxBus.LIZJ().LIZ(new C403620FlN("go_order_song"));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    @Override // X.InterfaceC651310PZu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            r3 = this;
            X.0PWP r0 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
            r0.getClass()
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            X.04Zy r0 = r0.ol1()
            java.lang.Object r0 = r0.getValue()
            X.0PSh r0 = (X.InterfaceC649360PSh) r0
            if (r0 == 0) goto L2d
            boolean r2 = r0.isPaused()
            if (r2 != 0) goto L2e
            java.lang.String r0 = "pause"
        L1d:
            com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt.LIZJ(r0)
            boolean r0 = X.C0PSE.LIZ()
            if (r0 == 0) goto L31
            r0 = 2131860902(0x7f119da6, float:1.9355662E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            return
        L2d:
            r2 = 1
        L2e:
            java.lang.String r0 = "resume"
            goto L1d
        L31:
            X.0Pfs r1 = r3.LIZ
            if (r1 == 0) goto L3a
            r0 = r2 ^ 1
            r1.n5(r0)
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.ability.KSongTuningMusicControl.LJFF():void");
    }

    @Override // X.InterfaceC651310PZu
    public final void LJIILIIL() {
        KtvContext.L1.getClass();
        InterfaceC649360PSh value = C0PWP.LJI().ol1().getValue();
        if (value != null) {
            value.oZ0(CollectionsKt__CollectionsKt.arrayListOf("effect", "state"), (C649690PTo) this.LJ.getValue(), false);
        }
    }

    @Override // X.InterfaceC651310PZu
    public final boolean LJIILJJIL() {
        if (com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt.LJIIIIZZ(this.LIZIZ)) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f114fb5));
            return false;
        }
        if (LJIIJJI()) {
            return true;
        }
        MusicPanel musicPanel = this.LIZIZ;
        if (musicPanel != null && KtvUtilsKt.LJIILL(musicPanel)) {
            ToastUtil.centerToast(R.string.__res_0x7f119e80);
        } else {
            MusicPanel musicPanel2 = this.LIZIZ;
            if (musicPanel2 != null && KtvUtilsKt.LJIILJJIL(musicPanel2)) {
                ToastUtil.centerToast(R.string.__res_0x7f119e82);
                return false;
            }
        }
        return false;
    }

    @Override // X.InterfaceC651310PZu
    public final void clearData() {
        KtvContext.L1.getClass();
        InterfaceC649360PSh value = C0PWP.LJI().ol1().getValue();
        if (value != null) {
            value.M61((C649690PTo) this.LJ.getValue());
        }
        ((CompositeDisposable) this.LIZJ.getValue()).clear();
    }

    @Override // X.InterfaceC651310PZu
    public final void LJI(MusicPanel musicPanel) {
        this.LIZIZ = musicPanel;
    }

    public KSongTuningMusicControl(InterfaceC655010Pfs interfaceC655010Pfs) {
        this.LIZ = interfaceC655010Pfs;
    }

    @Override // X.InterfaceC651310PZu
    public final Disposable LJII(Consumer<C0PQ6> observer) {
        PublishSubject<C0PQ6> publishSubject;
        Intrinsics.checkNotNullParameter(observer, "observer");
        ALogger.d("ttlive_ktv_realTimeChorus_KSongTuningMusicControl", "observePlayProgressEvent");
        KtvContext.L1.getClass();
        KtvCoreController value = C0PWP.LJI().nl1().getValue();
        if (value != null && (publishSubject = value.LJIIIZ) != null) {
            return publishSubject.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(observer, (Consumer<BackendGeneratedData>) 489), 205));
        }
        return null;
    }

    @Override // X.InterfaceC651310PZu
    public final void LJIILLIIL(boolean z) {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Boolean> mutableLiveData;
        int i;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        KtvContext.L1.getClass();
        if (C0PWP.LJIIIZ()) {
            C650040PUx.o.getClass();
            C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
            if (c650040PUxLIZ != null && (interfaceC1162204ZtHl1 = c650040PUxLIZ.hl1()) != null) {
                interfaceC1162204ZtHl1.setValue(Boolean.valueOf(z));
            }
            PluginProperty<Boolean> pluginProperty = C0C07.LJJJJI;
            Boolean boolValueOf = Boolean.valueOf(z);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, boolValueOf);
        } else {
            C650330PWa.n.getClass();
            C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
            if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.n) != null) {
                mutableLiveData.setValue(Boolean.valueOf(z));
            }
            PluginProperty<Boolean> pluginProperty2 = C0C07.LJJIZ;
            Boolean boolValueOf2 = Boolean.valueOf(z);
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, boolValueOf2);
        }
        if (z) {
            i = R.string.__res_0x7f119ef0;
        } else {
            i = R.string.__res_0x7f119eef;
        }
        ToastUtil.centerToast(i);
    }

    @Override // X.InterfaceC651310PZu
    public final void LJIJ(Context context) {
        boolean z;
        String strLJIJJ;
        KtvMusic music;
        String strLJIIJ;
        KtvMusic music2;
        Intrinsics.checkNotNullParameter(context, "context");
        long jLJIILL = LJIILL();
        if (0 <= jLJIILL && jLJIILL < 30001) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            KSongTuningPanelHelperKt.LIZJ("cut");
            InterfaceC655010Pfs interfaceC655010Pfs = this.LIZ;
            if (interfaceC655010Pfs != null) {
                interfaceC655010Pfs.eh();
            }
            C651920Pat c651920Pat = KtvRoomFeedbackGuideDialog.Companion;
            MusicPanel musicPanel = this.LIZIZ;
            String str = "";
            if (musicPanel == null || (music2 = musicPanel.getMusic()) == null || (strLJIJJ = music2.LJIJJ()) == null) {
                strLJIJJ = "";
            }
            MusicPanel musicPanel2 = this.LIZIZ;
            if (musicPanel2 != null && (music = musicPanel2.getMusic()) != null && (strLJIIJ = music.LJIIJ()) != null) {
                str = strLJIIJ;
            }
            C0PS7 c0ps7 = new C0PS7(strLJIJJ, str);
            KtvMusicFeedbackDialog.FeedbackType feedbackType = KtvMusicFeedbackDialog.FeedbackType.KSONG_SONG_INFO;
            c651920Pat.getClass();
            C651920Pat.LIZ(c0ps7, feedbackType).show(context);
        } else {
            KSongTuningPanelHelperKt.LIZJ("cut");
            InterfaceC655010Pfs interfaceC655010Pfs2 = this.LIZ;
            if (interfaceC655010Pfs2 != null) {
                interfaceC655010Pfs2.eh();
            }
        }
        RxBus.LIZJ().LIZ(new C403620FlN("cut_song"));
    }

    @Override // X.InterfaceC651310PZu
    public final void LJIIIZ(LifecycleOwner owner, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZLLL.observe(owner, observer);
    }

    @Override // X.InterfaceC651310PZu
    public final void LIZLLL(LifecycleOwner owner, Observer<Boolean> observer) {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Boolean> mutableLiveData;
        NextLiveData nextLiveData;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        KtvContext.L1.getClass();
        if (C0PWP.LJIIIZ()) {
            C0AYH value2 = C0PWP.LJI().al1().getValue();
            if (value2 != null && (nextLiveData = value2.g) != null) {
                nextLiveData.observe(owner, observer);
                return;
            }
            return;
        }
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ == null || (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) == null || (value = interfaceC1162704ZyEl1.getValue()) == null || (mutableLiveData = value.o) == null) {
            return;
        }
        mutableLiveData.observe(owner, observer);
    }

    @Override // X.InterfaceC651310PZu
    public final void LJIIZILJ(LifecycleOwner owner, Observer<Boolean> observer) {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Boolean> mutableLiveData;
        C0PS0 c0ps0Ij1;
        Disposable disposableLl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        KtvContext.L1.getClass();
        if (C0PWP.LJIIIZ()) {
            C650040PUx.o.getClass();
            C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
            if (c650040PUxLIZ != null && (interfaceC1162204ZtHl1 = c650040PUxLIZ.hl1()) != null && (observableOnValueChanged = interfaceC1162204ZtHl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS893S0100000_9(observer, (Observer<Boolean>) 15), 205))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, (CompositeDisposable) this.LIZJ.getValue());
            }
        } else {
            C650330PWa.n.getClass();
            C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
            if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.n) != null) {
                mutableLiveData.observe(owner, observer);
            }
        }
        InterfaceC655010Pfs interfaceC655010Pfs = this.LIZ;
        if (interfaceC655010Pfs != null && (c0ps0Ij1 = interfaceC655010Pfs.ij1()) != null && (disposableLl1 = c0ps0Ij1.ll1(null, false, new AConsumerS89S0100000_1(observer, (Observer<Boolean>) 2))) != null) {
            RxUtilKt.LIZIZ(disposableLl1, (CompositeDisposable) this.LIZJ.getValue());
        }
    }
}
