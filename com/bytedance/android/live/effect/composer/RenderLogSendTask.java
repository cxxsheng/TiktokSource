package com.bytedance.android.live.effect.composer;

import X.C1423680n2h;
import X.C1431610nFU;
import X.C1436050nMe;
import Y.AConsumerS117S0100000_30;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.live.effect.base.RenderTriggerType;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RenderLogSendTask {
    public final CompositeDisposable LIZ;
    public final C1431610nFU LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public Disposable LJI;
    public boolean LJII;
    public final Long LJIIIIZZ;

    public final boolean LIZ() {
        return !this.LJII;
    }

    public final void LIZLLL() {
        if (!this.LJII) {
            Disposable disposable = this.LJI;
            if (disposable != null) {
                disposable.dispose();
            }
            LJ(10003);
        }
    }

    public final void LIZIZ() {
        if (!this.LJII) {
            this.LIZIZ.LJIIIIZZ = System.currentTimeMillis();
            Long value = LiveEffectSettings.LIVE_EFFECT_REPORT_FIRST_FRAME_RENDER_LOG_TIME_OUT_DURATION.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Disposable disposableSubscribe = Observable.timer(value.longValue(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 802), 359));
            this.LJI = disposableSubscribe;
            if (disposableSubscribe != null) {
                this.LIZ.add(disposableSubscribe);
            }
        }
    }

    public final void LIZJ(long j) {
        if (!this.LJII) {
            Disposable disposable = this.LJI;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LIZIZ.LJIIJ = j;
            LJ(BuildConfig.VERSION_CODE);
        }
    }

    public final void LJ(int i) {
        Long lValueOf;
        String str;
        Disposable disposable = this.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJII = true;
        C1436050nMe.LJIILL(i, this.LIZIZ.LIZLLL, this.LIZJ, this.LIZLLL, "", "", "", LiveAudienceAvatarConfig.DEFAULT, this.LJ);
        Pair[] pairArr = new Pair[12];
        pairArr[0] = TuplesKt.to("status_code", String.valueOf(i));
        Sticker sticker = this.LIZIZ.LIZIZ;
        Integer numValueOf = null;
        if (sticker != null) {
            lValueOf = Long.valueOf(sticker.getId());
        } else {
            lValueOf = null;
        }
        pairArr[1] = TuplesKt.to("sticker_id", String.valueOf(lValueOf));
        pairArr[2] = TuplesKt.to("panel", this.LIZIZ.LIZJ);
        RenderTriggerType renderTriggerType = this.LIZIZ.LIZLLL;
        if (renderTriggerType != null) {
            numValueOf = Integer.valueOf(renderTriggerType.getCode());
        }
        pairArr[3] = TuplesKt.to("trigger_type", String.valueOf(numValueOf));
        if (this.LIZIZ.LJ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[4] = TuplesKt.to("hit_download_cache", str);
        C1431610nFU c1431610nFU = this.LIZIZ;
        long j = c1431610nFU.LJI - c1431610nFU.LJFF;
        long j2 = c1431610nFU.LJIIIIZZ;
        pairArr[5] = TuplesKt.to("total_duration", String.valueOf(j + (j2 - c1431610nFU.LJII) + (c1431610nFU.LJIIIZ - j2)));
        C1431610nFU c1431610nFU2 = this.LIZIZ;
        pairArr[6] = TuplesKt.to("download_duration", String.valueOf(c1431610nFU2.LJI - c1431610nFU2.LJFF));
        C1431610nFU c1431610nFU3 = this.LIZIZ;
        pairArr[7] = TuplesKt.to("first_frame_duration", String.valueOf(c1431610nFU3.LJIIIZ - c1431610nFU3.LJIIIIZZ));
        C1431610nFU c1431610nFU4 = this.LIZIZ;
        pairArr[8] = TuplesKt.to("live_handle_duration", String.valueOf(c1431610nFU4.LJIIIIZZ - c1431610nFU4.LJII));
        C1431610nFU c1431610nFU5 = this.LIZIZ;
        pairArr[9] = TuplesKt.to("tryout_duration", String.valueOf(c1431610nFU5.LJII - c1431610nFU5.LJI));
        C1431610nFU c1431610nFU6 = this.LIZIZ;
        pairArr[10] = TuplesKt.to("override_time_gap", String.valueOf(c1431610nFU6.LJIIJ - c1431610nFU6.LJIIIIZZ));
        pairArr[11] = TuplesKt.to("timeout_duration", this.LJIIIIZZ.toString());
        C1423680n2h.LIZIZ("ttlive_apply_sticker_all", this.LJFF, MapsKt__MapsKt.hashMapOf(pairArr));
    }

    public RenderLogSendTask(CompositeDisposable compositeDisposable, C1431610nFU traceInfo, String reason, String trace, String extraLog, String eventPage) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        Intrinsics.checkNotNullParameter(traceInfo, "traceInfo");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(extraLog, "extraLog");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        this.LIZ = compositeDisposable;
        this.LIZIZ = traceInfo;
        this.LIZJ = reason;
        this.LIZLLL = trace;
        this.LJ = extraLog;
        this.LJFF = eventPage;
        this.LJIIIIZZ = LiveEffectSettings.LIVE_EFFECT_REPORT_FIRST_FRAME_RENDER_LOG_TIME_OUT_DURATION.getValue();
    }
}
