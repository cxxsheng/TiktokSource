package com.bytedance.android.live.soloktv.tuningpanel.ability;

import X.C0C07;
import X.C0PD6;
import X.C0PRB;
import X.C0PRD;
import X.C289910BHu;
import X.C652270PbS;
import X.C652510Pbq;
import X.C652520Pbr;
import X.C652710PcA;
import X.C653560PdX;
import X.C653580PdZ;
import X.C668970Q5s;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC650530PWu;
import X.InterfaceC652300PbV;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MiddleWareToolUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem;
import com.bytedance.android.live.ktv.common.tuningpanel.model.TuningButtonType;
import com.bytedance.android.live.ktv.common.tuningpanel.model.TuningVolumeType;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.soloktv.record.SoloKtvRecordManager;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.bytedance.ies.audiorecord.api.IAudioRecorder;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;

/* loaded from: classes8.dex */
public final class SoloKtvTuningCore implements InterfaceC650530PWu {
    public final WeakReference<Context> LIZ;
    public final SoloKtvRecordManager LIZIZ;
    public final boolean LIZJ;
    public final C652270PbS LIZLLL;
    public final Lazy LJ;
    public InterfaceC652300PbV LJFF;
    public final MutableLiveData<List<TuningEffectItem>> LJI;
    public final CompositeDisposable LJII;
    public final C0PRD LJIIIIZZ;
    public final Lazy LJIIIZ;

    @Override // X.InterfaceC650530PWu
    public final void LIZ() {
    }

    @Override // X.InterfaceC650530PWu
    public final void LJII(boolean z) {
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJIIL() {
        return false;
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJIJI() {
        return false;
    }

    @Override // X.InterfaceC650530PWu
    public final int LJIL() {
        return 100;
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJJIFFI() {
        return false;
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJIIZ(float f) {
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJIIZI() {
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJIJIIJI(float f) {
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJJIJIL() {
        return false;
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJJIJL() {
        return false;
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJIL() {
    }

    @Override // X.InterfaceC650530PWu
    public final int LJJJ() {
        return 0;
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJJJI() {
        return false;
    }

    @Override // X.InterfaceC650530PWu
    public final int LJJJJIZL() {
        return 0;
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJJJJL() {
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJJJZ() {
    }

    @Override // X.InterfaceC650530PWu
    public final int LJJJLIIL() {
        return 100;
    }

    @Override // X.InterfaceC650530PWu
    public final float LJJL() {
        return 0.0f;
    }

    @Override // X.InterfaceC650530PWu
    public final float LJJLI() {
        return 0.0f;
    }

    @Override // X.InterfaceC650530PWu
    public final void LLJ() {
    }

    @Override // X.InterfaceC650530PWu
    public final boolean isInRealTimeChorus() {
        return false;
    }

    @Override // X.InterfaceC650530PWu
    public final void onPageCreate() {
    }

    @Override // X.InterfaceC650530PWu
    public final void onPageResume() {
    }

    @Override // X.InterfaceC650530PWu
    public final void LJIILL() {
        SoloKtvRecordManager soloKtvRecordManager = this.LIZIZ;
        if (soloKtvRecordManager != null) {
            soloKtvRecordManager.LJIILJJIL();
        }
    }

    @Override // X.InterfaceC650530PWu
    public final float LIZJ() {
        if (this.LIZIZ != null) {
            return r0.LJIJI;
        }
        return 100.0f;
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LIZLLL() {
        SoloKtvRecordManager soloKtvRecordManager = this.LIZIZ;
        if (soloKtvRecordManager == null || !soloKtvRecordManager.LJFF()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC650530PWu
    public final float LJ() {
        if (this.LIZIZ != null) {
            return r0.LJIJJLI;
        }
        return 50.0f;
    }

    @Override // X.InterfaceC650530PWu
    public final MutableLiveData<Boolean> LJIILLIIL() {
        SoloKtvRecordManager soloKtvRecordManager = this.LIZIZ;
        if (soloKtvRecordManager != null) {
            return soloKtvRecordManager.LIZLLL;
        }
        return null;
    }

    @Override // X.InterfaceC650530PWu
    public final Boolean LJIIZILJ() {
        return this.LIZLLL.LIZ.getValue();
    }

    @Override // X.InterfaceC650530PWu
    public final int LJIJ() {
        return C668970Q5s.LJJIJL().LJ();
    }

    @Override // X.InterfaceC650530PWu
    public final int LJJJIL() {
        return C668970Q5s.LJJIJL().getMaxVoiceVolume();
    }

    @Override // X.InterfaceC650530PWu
    public final float LJJJJ() {
        if (this.LIZIZ != null) {
            return r0.LJIJJ;
        }
        return 30.0f;
    }

    @Override // X.InterfaceC650530PWu
    public final void LJFF() {
        C0PRD c0prd = this.LJIIIIZZ;
        ((CompositeDisposable) c0prd.LIZLLL.getValue()).clear();
        DownloadTask downloadTask = c0prd.LJ;
        if (downloadTask != null) {
            downloadTask.mainThreadListener(null);
        }
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJI() {
        if (this.LIZIZ != null) {
            Boolean boolLIZ = C0C07.LJIIL.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            return boolLIZ.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJIIJ() {
        SoloKtvRecordManager soloKtvRecordManager = this.LIZIZ;
        if (soloKtvRecordManager != null && soloKtvRecordManager.LIZJ) {
            if (LIZLLL() || LJJJLL()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJIJJLI() {
        C653560PdX c653560PdX = C653560PdX.LIZ;
        MusicPanel musicPanel = (MusicPanel) this.LJ.getValue();
        c653560PdX.getClass();
        return C653560PdX.LIZ(musicPanel);
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJJJLL() {
        IAudioRecorder iAudioRecorder;
        SoloKtvRecordManager soloKtvRecordManager = this.LIZIZ;
        if (soloKtvRecordManager == null || (iAudioRecorder = soloKtvRecordManager.LJJIII) == null || !iAudioRecorder.isSoftWareEarMonitorEnable()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJLIIIIJ() {
        if (!LIZIZ(false)) {
            LJJJJI(false);
        } else {
            LJIILJJIL(this.LJI.getValue());
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void clearData() {
        LJIILL();
        LJFF();
        this.LJII.clear();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy ;; hashCode == ");
        sb.append(hashCode());
        ALogger.i("SoloKtvTuningCore", StringBuilderCache.release(sb));
    }

    public final void LJJ() {
        boolean zBooleanValue;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        Observable observableOnValueChanged2;
        Disposable disposableSubscribe2;
        Observable<Boolean> observableOnValueChanged3;
        Disposable disposableSubscribe3;
        C653580PdZ.G.getClass();
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1 = C652510Pbq.LIZ().cl1();
        if (interfaceC1162204ZtCl1 != null) {
            zBooleanValue = interfaceC1162204ZtCl1.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        LJJJJLL(zBooleanValue);
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl12 = C652510Pbq.LIZ().cl1();
        if (interfaceC1162204ZtCl12 != null && (observableOnValueChanged3 = interfaceC1162204ZtCl12.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 359), BalanceExecutionNormalLow.ID))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.LJII);
        }
        C653580PdZ c653580PdZLIZ = C652510Pbq.LIZ();
        C951570alE c951570alE = c653580PdZLIZ.w;
        KProperty<?>[] kPropertyArr = C653580PdZ.H;
        InterfaceC1162204Zt interfaceC1162204Zt = (InterfaceC1162204Zt) c951570alE.LIZ(c653580PdZLIZ, kPropertyArr[4]);
        if (interfaceC1162204Zt != null && (observableOnValueChanged2 = interfaceC1162204Zt.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 360), BalanceExecutionNormalLow.ID))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.LJII);
        }
        C653580PdZ c653580PdZLIZ2 = C652510Pbq.LIZ();
        InterfaceC1162204Zt interfaceC1162204Zt2 = (InterfaceC1162204Zt) c653580PdZLIZ2.x.LIZ(c653580PdZLIZ2, kPropertyArr[5]);
        if (interfaceC1162204Zt2 != null && (observableOnValueChanged = interfaceC1162204Zt2.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 361), BalanceExecutionNormalLow.ID))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LJII);
        }
        if (KtvSettingHelper.LJFF().getLiveKtvTuningEnable()) {
            List<TuningEffectItem> value = this.LJI.getValue();
            if (value != null && !value.isEmpty()) {
                LJJLIIIIJ();
            } else {
                this.LJIIIIZZ.LJI((C0PRB) this.LJIIIZ.getValue());
                this.LJIIIIZZ.LJIIJ((C0PRB) this.LJIIIZ.getValue());
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate ;; hashCode == ");
        sb.append(hashCode());
        ALogger.i("SoloKtvTuningCore", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJJIII() {
        boolean z;
        boolean z2;
        Object systemService;
        boolean z3;
        AudioManager audioManager;
        PackageManager packageManager;
        if (!MiddleWareToolUtils.isOppoDevice() && !MiddleWareToolUtils.isOnePlusDevice() && !MiddleWareToolUtils.isRealMeDevice()) {
            z = false;
        } else {
            z = true;
        }
        boolean zExists = new File("/my_product/etc/permissions/oplus.product.feature_ktv.xml").exists();
        Context context = this.LIZ.get();
        if (context != null && (packageManager = context.getPackageManager()) != null && packageManager.hasSystemFeature("oplus.software.audio.karaoke_v2.support")) {
            z2 = true;
        } else {
            z2 = false;
        }
        Context context2 = this.LIZ.get();
        String parameters = null;
        if (context2 != null) {
            systemService = context2.getSystemService("audio");
        } else {
            systemService = null;
        }
        if ((systemService instanceof AudioManager) && (audioManager = (AudioManager) systemService) != null) {
            parameters = audioManager.getParameters("OPLUS_AUDIO_GET_KARAOKE_V2_SUPPORT");
        }
        boolean zAreEqual = Intrinsics.areEqual(parameters, "true");
        if (!z2 && !zAreEqual && !zExists) {
            z3 = false;
        } else {
            z3 = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isOppoDevice == ");
        sb.append(z);
        sb.append(" ;; isSupportOppoEcho = ");
        sb.append(z3);
        sb.append(" ;; hasEchoModeFeature == ");
        sb.append(z2);
        sb.append(" ;; hasOppoKaraokeV2Support == ");
        sb.append(zAreEqual);
        sb.append(" ;; isOppoEchoFileExists == ");
        sb.append(zExists);
        ALogger.i("SoloKtvTuningCore", StringBuilderCache.release(sb));
        if (!z || !z3 || !this.LIZJ) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJIIIIZZ(TuningVolumeType volumeType) {
        Intrinsics.checkNotNullParameter(volumeType, "volumeType");
        return true;
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJJLZIJ(boolean z) {
        LJJIJLIJ(z, false);
    }

    @Override // X.InterfaceC650530PWu
    public final void setTuningEffect(String effectName) {
        Intrinsics.checkNotNullParameter(effectName, "effectName");
    }

    @Override // X.InterfaceC650530PWu
    public final void LJIIIZ(float f) {
        SoloKtvRecordManager soloKtvRecordManager = this.LIZIZ;
        if (soloKtvRecordManager != null) {
            soloKtvRecordManager.LJIJ((int) f);
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJJJI(boolean z) {
        ALogger.i("SoloKtvTuningCore", "closeTuningEffect");
        SoloKtvRecordManager soloKtvRecordManager = this.LIZIZ;
        if (soloKtvRecordManager != null) {
            soloKtvRecordManager.LIZIZ();
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJJJL(float f) {
        SoloKtvRecordManager soloKtvRecordManager = this.LIZIZ;
        if (soloKtvRecordManager != null) {
            soloKtvRecordManager.LJIIZILJ((int) f);
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJJJLL(boolean z) {
        this.LIZLLL.LIZ.setValue(Boolean.valueOf(z));
    }

    public final void LJIILJJIL(List<TuningEffectItem> list) {
        TuningEffectItem tuningEffectItemLIZJ;
        if (list != null && (!list.isEmpty()) && (tuningEffectItemLIZJ = this.LJIIIIZZ.LIZJ()) != null) {
            LJIJJ(tuningEffectItemLIZJ, false);
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJI(boolean z) {
        SoloKtvRecordManager soloKtvRecordManager = this.LIZIZ;
        if (soloKtvRecordManager != null) {
            if (soloKtvRecordManager.LJ) {
                soloKtvRecordManager.LJFF = Boolean.valueOf(z);
            }
            if (soloKtvRecordManager.LIZJ) {
                soloKtvRecordManager.LJIIIZ(z);
            } else {
                soloKtvRecordManager.LIZLLL.setValue(Boolean.valueOf(z));
            }
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJIIJ(double d) {
        SoloKtvRecordManager soloKtvRecordManager = this.LIZIZ;
        if (soloKtvRecordManager != null) {
            double d2 = soloKtvRecordManager.LJJ + d;
            soloKtvRecordManager.LJJ = d2;
            soloKtvRecordManager.LJJ = RangesKt___RangesKt.coerceAtMost(d2, 4.0d);
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJIJ(double d) {
        SoloKtvRecordManager soloKtvRecordManager = this.LIZIZ;
        if (soloKtvRecordManager != null) {
            double d2 = soloKtvRecordManager.LJJ - d;
            soloKtvRecordManager.LJJ = d2;
            soloKtvRecordManager.LJJ = RangesKt___RangesKt.coerceAtLeast(d2, -4.0d);
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJJJJ(boolean z) {
        if (this.LIZIZ != null) {
            PluginProperty<Boolean> pluginProperty = C0C07.LJIIL;
            Boolean boolValueOf = Boolean.valueOf(z);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, boolValueOf);
        }
    }

    @Override // X.InterfaceC650530PWu
    public final boolean LJIIJJI(boolean z) {
        if (!Intrinsics.areEqual(this.LIZLLL.LIZ.getValue(), Boolean.TRUE)) {
            if (z) {
                ToastUtil.centerToast(R.string.__res_0x7f119f2d);
            }
            return false;
        }
        if (!LJIIJ()) {
            return false;
        }
        return true;
    }

    public final boolean LIZIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isTuningEffectAvailable ;; wiredState == ");
        sb.append(this.LIZLLL.LIZ.getValue());
        ALogger.i("SoloKtvTuningCore", StringBuilderCache.release(sb));
        if (KtvSettingHelper.LJFF().getLiveKtvTuningEnable() && Intrinsics.areEqual(this.LIZLLL.LIZ.getValue(), Boolean.TRUE)) {
            return true;
        }
        if (z) {
            ToastUtil.centerToast(R.string.__res_0x7f119f2d);
        }
        return false;
    }

    @Override // X.InterfaceC650530PWu
    public final void LJIILIIL(LifecycleOwner owner, AObjectS153S0100000_15 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LJI.observe(owner, observer);
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJII(LifecycleOwner owner, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZLLL.LIZIZ.observe(owner, observer);
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJIJLIJ(boolean z, boolean z2) {
        InterfaceC652300PbV interfaceC652300PbV;
        if (z != LJIJJLI() && (interfaceC652300PbV = this.LJFF) != null) {
            interfaceC652300PbV.LIZ(TuningButtonType.ORIGIN_ITEM.getValue(), z);
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJIZ(LifecycleOwner owner, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZLLL.LIZ.observe(owner, observer);
    }

    public SoloKtvTuningCore(WeakReference<Context> context, SoloKtvRecordManager soloKtvRecordManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = soloKtvRecordManager;
        this.LIZJ = ((Boolean) C668970Q5s.LJLL.getValue(null, C668970Q5s.LIZ[87])).booleanValue();
        this.LIZLLL = new C652270PbS();
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(116));
        this.LJI = new MutableLiveData<>();
        this.LJII = new CompositeDisposable();
        this.LJIIIIZZ = new C0PRD();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 251));
    }

    @Override // X.InterfaceC650530PWu
    public final void LJIJJ(final TuningEffectItem targetEffect, final boolean z) {
        MusicPanel value;
        Intrinsics.checkNotNullParameter(targetEffect, "targetEffect");
        if (!LIZIZ(z)) {
            return;
        }
        C652520Pbr c652520Pbr = C652520Pbr.LIZ;
        String name = targetEffect.getName();
        c652520Pbr.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        if (z) {
            C653580PdZ.G.getClass();
            InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
            if (interfaceC1162704ZyAl1 != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
                long jLJIILIIL = value.getMusic().LJIILIIL();
                String strLJIJJ = value.getMusic().LJIJJ();
                String str = "";
                if (strLJIJJ == null) {
                    strLJIJJ = "";
                }
                String strLJIIJ = value.getMusic().LJIIJ();
                if (strLJIIJ == null) {
                    strLJIIJ = "";
                }
                String fromRequestType = value.getFromRequestType();
                String str2 = C652510Pbq.LIZ().l;
                if (str2 != null) {
                    str = str2;
                }
                C652710PcA.LJJIIZI(jLJIILIIL, strLJIJJ, strLJIIJ, fromRequestType, str, "solo_ktv", targetEffect.getTitle());
            }
        }
        this.LJIIIIZZ.LIZIZ(targetEffect, new C0PD6() { // from class: X.0PbQ
            /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
            @Override // X.C0PD6
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.String r8) {
                /*
                    Method dump skipped, instructions count: 306
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C652250PbQ.LIZ(java.lang.String):void");
            }
        });
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJIJIIJIL(float f, boolean z, boolean z2) {
        SoloKtvRecordManager soloKtvRecordManager = this.LIZIZ;
        if (soloKtvRecordManager != null) {
            soloKtvRecordManager.LJIJI((int) f);
        }
    }

    @Override // X.InterfaceC650530PWu
    public final void LJJJJZI(String reason, Function1 callback, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }
}
