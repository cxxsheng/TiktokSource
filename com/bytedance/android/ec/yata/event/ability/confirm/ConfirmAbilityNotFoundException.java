package com.bytedance.android.ec.yata.event.ability.confirm;

/* loaded from: classes54.dex */
public final class ConfirmAbilityNotFoundException extends RuntimeException {
    public final String msg;

    public final String getMsg() {
        return this.msg;
    }

    public ConfirmAbilityNotFoundException(String str) {
        super(str);
        this.msg = str;
    }
}
