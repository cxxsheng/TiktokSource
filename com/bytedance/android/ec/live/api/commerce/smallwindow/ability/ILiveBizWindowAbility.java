package com.bytedance.android.ec.live.api.commerce.smallwindow.ability;

import com.bytedance.android.ec.live.api.commerce.smallwindow.model.EcomLiveBizWindowAbilityEnv;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public interface ILiveBizWindowAbility {
    boolean enable();

    Function0<EcomLiveBizWindowAbilityEnv> getAbilityEnv();

    String getBizTag();

    int getPriority();

    void setAbilityEnv(Function0<EcomLiveBizWindowAbilityEnv> function0);
}
