package com.bytedance.android.ec.live.api.commerce.smallwindow.ability;

import com.bytedance.android.ec.live.api.commerce.smallwindow.model.EcomLiveBizWindowAbilityEnv;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public abstract class AbsLiveBizWindowLogAbility implements ILiveBizWindowAbility {
    public Function0<EcomLiveBizWindowAbilityEnv> LIZ;

    public abstract Map<String, String> getBizExtra(boolean z);

    @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.ILiveBizWindowAbility
    public int getPriority() {
        return 10;
    }

    @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.ILiveBizWindowAbility
    public Function0<EcomLiveBizWindowAbilityEnv> getAbilityEnv() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.ILiveBizWindowAbility
    public void setAbilityEnv(Function0<EcomLiveBizWindowAbilityEnv> function0) {
        this.LIZ = function0;
    }
}
