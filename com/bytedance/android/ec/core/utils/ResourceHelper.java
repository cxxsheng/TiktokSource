package com.bytedance.android.ec.core.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ResourceHelper {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final int getColor(Context context, int i) {
        return Companion.getColor(context, i);
    }

    @JvmStatic
    public static final Drawable getDrawable(Context context, int i) {
        return Companion.getDrawable(context, i);
    }

    @JvmStatic
    public static final String getString(Context context, int i, Object... objArr) {
        return Companion.getString(context, i, objArr);
    }

    public static final class Companion {
        @JvmStatic
        public final int getColor(Context context, int i) {
            Intrinsics.checkNotNullParameter(context, "context");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(PluginResourcesKt.pluginContext(context, true), i);
        }

        @JvmStatic
        public final Drawable getDrawable(Context context, int i) {
            Intrinsics.checkNotNullParameter(context, "context");
            return ContextCompat.getDrawable(PluginResourcesKt.pluginContext(context, true), i);
        }

        @JvmStatic
        public final String getString(Context context, int i, Object... formattedArgs) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(formattedArgs, "formattedArgs");
            String string = PluginResourcesKt.pluginContext(context, true).getString(i, Arrays.copyOf(formattedArgs, formattedArgs.length));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }
}
