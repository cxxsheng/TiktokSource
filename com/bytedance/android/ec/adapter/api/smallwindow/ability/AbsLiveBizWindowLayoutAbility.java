package com.bytedance.android.ec.adapter.api.smallwindow.ability;

import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.android.ec.adapter.api.smallwindow.model.LiveAdapterBizWindowAbilityEnv;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public abstract class AbsLiveBizWindowLayoutAbility implements ILiveBizWindowAbility {
    public Function0<LiveAdapterBizWindowAbilityEnv> LIZ;

    public abstract RelativeLayout.LayoutParams getBizWindowLayoutParams(int i, int i2, RelativeLayout.LayoutParams layoutParams);

    public abstract FrameLayout.LayoutParams getCloseBtnLayoutParams(FrameLayout.LayoutParams layoutParams);

    public abstract FrameLayout.LayoutParams getMuteBtnLayoutParams(FrameLayout.LayoutParams layoutParams);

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
