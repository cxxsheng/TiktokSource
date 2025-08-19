package com.bytedance.android.ec.core.legacy;

import android.content.Intent;

/* loaded from: classes53.dex */
public interface IComponent {
    boolean isActive();

    boolean isViewValid();

    void startActivityForResult(Intent intent, int i);
}
