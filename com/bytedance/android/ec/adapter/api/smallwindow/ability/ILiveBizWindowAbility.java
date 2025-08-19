package com.bytedance.android.ec.adapter.api.smallwindow.ability;

import com.bytedance.android.ec.adapter.api.smallwindow.model.LiveAdapterBizWindowAbilityEnv;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public interface ILiveBizWindowAbility {
    boolean enable();

    Function0<LiveAdapterBizWindowAbilityEnv> getAbilityEnv();

    String getBizTag();

    int getPriority();
}
