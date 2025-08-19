package com.bytedance.android.ec.live.api.commerce.smallwindow.ability;

import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.android.ec.live.api.commerce.smallwindow.model.EcomLiveBizWindowAbilityEnv;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public abstract class AbsLiveBizWindowLayoutAbility implements ILiveBizWindowAbility {
    public Function0<EcomLiveBizWindowAbilityEnv> LIZ;

    public abstract RelativeLayout.LayoutParams getBizWindowLayoutParams(int i, int i2, RelativeLayout.LayoutParams layoutParams);

    public abstract FrameLayout.LayoutParams getCloseBtnLayoutParams(FrameLayout.LayoutParams layoutParams);

    public abstract FrameLayout.LayoutParams getMuteBtnLayoutParams(FrameLayout.LayoutParams layoutParams);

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
