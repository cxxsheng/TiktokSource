package com.bytedance.android.ec.base;

import android.app.Application;

/* loaded from: classes53.dex */
public final class ECBaseContext {
    public static final ECBaseContext INSTANCE = new ECBaseContext();
    public static Application LIZ;

    public final Application getApplication() {
        return LIZ;
    }
}
