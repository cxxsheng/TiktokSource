package cn.ever.cloud.utils;

import android.content.Context;

/* loaded from: classes6.dex */
public final class CtxUtil {
    public static final CtxUtil INSTANCE = new CtxUtil();
    public static Context sAppContext;

    public final Context appContext() {
        return sAppContext;
    }

    public final void setAppContext(Context context) {
        sAppContext = context;
    }
}
