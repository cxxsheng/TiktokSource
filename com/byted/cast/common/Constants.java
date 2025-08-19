package com.byted.cast.common;

import android.content.Context;
import com.byted.cast.common.ContextManager;

/* loaded from: classes43.dex */
public class Constants {
    public static final int[] BDLINK_DEFAULT_PORT_ARRAY = {3530, 4530, 15550};
    public static boolean isDebugMode;
    public static Context sAppContext;
    public static ContextManager.CastContext sinkCastContext;

    public static void attachAppContext(Context context) {
        if (context == null) {
            return;
        }
        sAppContext = context.getApplicationContext();
    }
}
