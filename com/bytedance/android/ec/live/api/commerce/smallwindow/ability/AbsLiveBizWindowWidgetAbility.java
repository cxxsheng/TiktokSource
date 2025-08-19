package com.bytedance.android.ec.live.api.commerce.smallwindow.ability;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.live.api.commerce.smallwindow.model.EcomLiveBizWindowAbilityEnv;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public abstract class AbsLiveBizWindowWidgetAbility implements ILiveBizWindowAbility {
    public Function0<EcomLiveBizWindowAbilityEnv> LIZ;

    public abstract View getBizInteractView(Context context, int i, int i2);

    @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.ILiveBizWindowAbility
    public int getPriority() {
        return 10;
    }

    public abstract void onAttach();

    public abstract void onBizInteractViewClick();

    public abstract void onDetach();

    @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.ILiveBizWindowAbility
    public Function0<EcomLiveBizWindowAbilityEnv> getAbilityEnv() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.ec.live.api.commerce.smallwindow.ability.ILiveBizWindowAbility
    public void setAbilityEnv(Function0<EcomLiveBizWindowAbilityEnv> function0) {
        this.LIZ = function0;
    }
}
