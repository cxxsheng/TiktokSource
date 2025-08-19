package com.bytedance.android.ec.adapter.api.smallwindow.ability;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.adapter.api.smallwindow.model.LiveAdapterBizWindowAbilityEnv;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public abstract class AbsLiveBizWindowWidgetAbility implements ILiveBizWindowAbility {
    public Function0<LiveAdapterBizWindowAbilityEnv> LIZ;

    public abstract View getBizInteractView(Context context, int i, int i2);

    @Override // com.bytedance.android.ec.adapter.api.smallwindow.ability.ILiveBizWindowAbility
    public int getPriority() {
        return 10;
    }

    public abstract void onAttach();

    public abstract void onBizInteractViewClick();

    public abstract void onDetach();

    @Override // com.bytedance.android.ec.adapter.api.smallwindow.ability.ILiveBizWindowAbility
    public Function0<LiveAdapterBizWindowAbilityEnv> getAbilityEnv() {
        return this.LIZ;
    }

    public void setAbilityEnv(Function0<LiveAdapterBizWindowAbilityEnv> function0) {
        this.LIZ = function0;
    }
}
