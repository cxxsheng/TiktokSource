package com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.other;

import X.AbstractC1446010nci;
import X.AbstractC783390UhS;
import X.C1444870nas;
import X.C1446730nds;
import X.C1606010rmm;
import X.C1637570sbg;
import X.C300560BjX;
import X.C302980BnR;
import X.C945080aal;
import Y.AConsumerS117S0100000_30;
import android.text.TextUtils;
import com.bytedance.android.live.broadcast.model.Challenge;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewChallengeTask extends AbstractC1446010nci {
    public final C1444870nas LIZIZ;
    public final Function0<LiveMode> LIZJ;

    @Override // X.InterfaceC1447060neP
    public final AbstractC783390UhS getName() {
        return new C1446730nds("PreviewChallengeTask");
    }

    @Override // X.AbstractC1446010nci
    public final Disposable LIZ() {
        String str;
        Integer value;
        Challenge challenge;
        C1444870nas c1444870nas = this.LIZIZ;
        if (c1444870nas != null && (challenge = c1444870nas.LJ) != null) {
            str = challenge.challengeName;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str) || (value = new SSettingKey<Integer>() { // from class: X.04Ue
        }.getValue()) == null || value.intValue() != 1 || this.LIZJ.invoke() == LiveMode.SCREEN_RECORD) {
            return null;
        }
        PreviewDataContext.c.getClass();
        if (C302980BnR.LIZ(StartLiveViewModel.class) == null || C1606010rmm.LIZIZ.LJ() == null) {
            return null;
        }
        C300560BjX c300560BjX = new C300560BjX();
        c300560BjX.LIZ = "";
        c300560BjX.LIZJ = false;
        c300560BjX.LIZLLL = "live_take";
        c300560BjX.LIZIZ = null;
        Observable<String> recommendHashTag = C1606010rmm.LIZIZ.LJ().getRecommendHashTag(c300560BjX.LIZ());
        if (recommendHashTag == null) {
            return null;
        }
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable<R> observableCompose = recommendHashTag.compose(new C945080aal());
        if (observableCompose == 0) {
            return null;
        }
        return observableCompose.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 243), 133), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(62), 133));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PreviewChallengeTask(C1444870nas c1444870nas, Function0<? extends LiveMode> liveModeGetter) {
        Intrinsics.checkNotNullParameter(liveModeGetter, "liveModeGetter");
        this.LIZIZ = c1444870nas;
        this.LIZJ = liveModeGetter;
    }
}
