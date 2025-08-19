package com.bytedance.android.livesdk.chatroom.ui;

import X.C1949507da;
import X.C1949607db;
import X.C1949707dc;
import Y.AConsumerS91S0100000_3;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ProbeItemView {
    public final ConstraintLayout LIZ;
    public final ImageView LIZIZ;
    public final TextView LIZJ;
    public ProbeResult LIZLLL;
    public final Function0<String> LJ;
    public final Function1<? super String, String> LJFF;
    public final Function1<? super ProbeResult, Unit> LJI;
    public final LiveMode LJII;
    public final Function1<? super String, Unit> LJIIIIZZ;
    public Disposable LJIIIZ;

    public final void LIZ() {
        this.LIZ.setVisibility(0);
        LIZJ();
        LIZIZ();
        this.LJIIIZ = RxBus.LIZJ().LIZIZ(ProbeResult.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 457), 243));
    }

    public final void LIZIZ() {
        if (this.LJII == LiveMode.VIDEO && C1949707dc.LIZ.getValue().getEnable()) {
            if (this.LIZLLL.getState() == ProbeState.SUCCESS && this.LIZLLL.getProbeRecommendResolution().length() > 0) {
                this.LJIIIIZZ.invoke(this.LIZLLL.getProbeRecommendResolution());
                this.LJI.invoke(this.LIZLLL);
                return;
            } else {
                if (this.LIZLLL.getState() != ProbeState.ERROR) {
                    return;
                }
                this.LJI.invoke(this.LIZLLL);
                return;
            }
        }
        if (this.LIZLLL.getState() == ProbeState.SUCCESS && this.LIZLLL.getProbeRecommendResolution().length() > 0) {
            this.LJIIIIZZ.invoke(this.LIZLLL.getProbeRecommendResolution());
        } else {
            if (this.LIZLLL.getState() == ProbeState.STOP) {
                return;
            }
            this.LJIIIIZZ.invoke(this.LJ.invoke());
        }
    }

    public final void LIZJ() {
        String strRelease;
        int i = C1949607db.LIZ[this.LIZLLL.getState().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (this.LJII == LiveMode.VIDEO && C1949707dc.LIZ.getValue().getEnable()) {
                    this.LIZIZ.clearAnimation();
                    this.LIZIZ.setVisibility(8);
                    this.LIZJ.setText("暂无推荐结果");
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("推荐使用");
                sb.append(this.LJFF.invoke(this.LJ.invoke()));
                String strRelease2 = StringBuilderCache.release(sb);
                this.LIZIZ.clearAnimation();
                this.LIZIZ.setVisibility(8);
                this.LIZJ.setText(strRelease2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("update ui other ");
                sb2.append(this.LIZLLL.getState());
                sb2.append(" name: ");
                sb2.append(this.LJFF.invoke(this.LJ.invoke()));
                C1949507da.LIZ(StringBuilderCache.release(sb2));
                return;
            }
            if (this.LJII == LiveMode.VIDEO && C1949707dc.LIZ.getValue().getEnable()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("根据您的网速，推荐使用");
                sb3.append(this.LJFF.invoke(this.LIZLLL.deviceResolution()));
                strRelease = StringBuilderCache.release(sb3);
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("根据网速，推荐使用");
                sb4.append(this.LJFF.invoke(this.LIZLLL.getProbeRecommendResolution()));
                strRelease = StringBuilderCache.release(sb4);
            }
            this.LIZIZ.clearAnimation();
            this.LIZIZ.setVisibility(8);
            this.LIZJ.setText(strRelease);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("update ui success ");
            sb5.append(this.LIZLLL.getState());
            sb5.append(" name: ");
            sb5.append(this.LIZLLL.getProbeRecommendResolution());
            C1949507da.LIZ(StringBuilderCache.release(sb5));
            return;
        }
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setDuration(400L);
        this.LIZIZ.setVisibility(0);
        this.LIZIZ.startAnimation(rotateAnimation);
        this.LIZJ.setText("网络测速中，请稍等");
    }

    public ProbeItemView(ConstraintLayout probeLayout, ImageView stateImageView, TextView stateTextView, ProbeResult curProbeResult, Function0<String> defaultProbeKey, Function1<? super String, String> findNameFunc, Function1<? super ProbeResult, Unit> reportLog, LiveMode type, Function1<? super String, Unit> updateFunc) {
        Intrinsics.checkNotNullParameter(probeLayout, "probeLayout");
        Intrinsics.checkNotNullParameter(stateImageView, "stateImageView");
        Intrinsics.checkNotNullParameter(stateTextView, "stateTextView");
        Intrinsics.checkNotNullParameter(curProbeResult, "curProbeResult");
        Intrinsics.checkNotNullParameter(defaultProbeKey, "defaultProbeKey");
        Intrinsics.checkNotNullParameter(findNameFunc, "findNameFunc");
        Intrinsics.checkNotNullParameter(reportLog, "reportLog");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(updateFunc, "updateFunc");
        this.LIZ = probeLayout;
        this.LIZIZ = stateImageView;
        this.LIZJ = stateTextView;
        this.LIZLLL = curProbeResult;
        this.LJ = defaultProbeKey;
        this.LJFF = findNameFunc;
        this.LJI = reportLog;
        this.LJII = type;
        this.LJIIIIZZ = updateFunc;
    }
}
