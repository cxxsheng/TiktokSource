package com.bytedance.android.ec.core.bullet.builders;

import com.bytedance.android.ec.core.bullet.widgets.ECBulletBaseDialog;

/* loaded from: classes38.dex */
public interface IECBulletDialogBuilder {
    ECBulletBaseDialog build();

    IECBulletDialogBuilder setBgColor(String str);

    IECBulletDialogBuilder setBid(String str);

    IECBulletDialogBuilder setClickOutSide(boolean z);

    IECBulletDialogBuilder setDinMount(boolean z);

    IECBulletDialogBuilder setGravity(String str);

    IECBulletDialogBuilder setHeight(int i);

    IECBulletDialogBuilder setInitData(String str);

    IECBulletDialogBuilder setWidth(int i);
}
