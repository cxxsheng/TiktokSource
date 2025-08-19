package com.bytedance.android.ec.adapter.api.smallwindow.ability;

import com.bytedance.android.ec.adapter.api.smallwindow.model.LiveAdapterBizWindowAbilityEnv;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public abstract class AbsLiveBizWindowLogAbility implements ILiveBizWindowAbility {
    public Function0<LiveAdapterBizWindowAbilityEnv> LIZ;

    public abstract Map<String, String> getBizExtra(boolean z);

    @Override // com.bytedance.android.ec.adapter.api.smallwindow.ability.ILiveBizWindowAbility
    public int getPriority() {
        return 10;
    }

    @Override // com.bytedance.android.ec.adapter.api.smallwindow.ability.ILiveBizWindowAbility
    public Function0<LiveAdapterBizWindowAbilityEnv> getAbilityEnv() {
        return this.LIZ;
    }

    public void setAbilityEnv(Function0<LiveAdapterBizWindowAbilityEnv> function0) {
        this.LIZ = function0;
    }
}
