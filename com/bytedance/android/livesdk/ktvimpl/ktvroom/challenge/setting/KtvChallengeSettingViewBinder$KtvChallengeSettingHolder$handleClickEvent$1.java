package com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.setting;

import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.setting.KtvChallengeSettingViewBinder;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm.KtvChallengeSettingViewModel;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes51.dex */
public final /* synthetic */ class KtvChallengeSettingViewBinder$KtvChallengeSettingHolder$handleClickEvent$1 extends FunctionReferenceImpl implements Function2<Integer, Long, Unit> {
    public KtvChallengeSettingViewBinder$KtvChallengeSettingHolder$handleClickEvent$1(Object obj) {
        super(2, obj, KtvChallengeSettingViewBinder.KtvChallengeSettingHolder.class, "updateCustomTargetSetting", "updateCustomTargetSetting(IJ)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Long l) {
        invoke(num.intValue(), l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, long j) {
        KtvChallengeSettingViewModel ktvChallengeSettingViewModel = ((KtvChallengeSettingViewBinder.KtvChallengeSettingHolder) this.receiver).b.b;
        if (ktvChallengeSettingViewModel != null) {
            ktvChallengeSettingViewModel.c = TuplesKt.to(Integer.valueOf(i), Long.valueOf(j));
            ktvChallengeSettingViewModel.al1(3, 2);
        }
    }
}
