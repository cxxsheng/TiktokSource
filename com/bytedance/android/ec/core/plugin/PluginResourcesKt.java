package com.bytedance.android.ec.core.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.plugin.PluginContextWrapper;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PluginResourcesKt {
    public static final String ecGetString(int i) {
        String strString;
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext == null || (strString = string(applicationContext, i)) == null) {
            return "";
        }
        return strString;
    }

    public static final Resources pluginResources(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Resources resources = pluginContext(context, true).getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return resources;
    }

    public static final int color(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(pluginContext(context, true), i);
    }

    public static final Drawable drawable(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return ContextCompat.getDrawable(pluginContext(context, true), i);
    }

    public static final Context pluginContext(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (PluginHelper.isPluginEnv() && ((!z || !PluginHelper.hookSuccessfully(context)) && !(context instanceof PluginContextWrapper))) {
            return new PluginContextWrapper(context);
        }
        return context;
    }

    public static final CharSequence text(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        CharSequence text = pluginContext(context, true).getText(i);
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public static final String string(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (i == 0) {
            return "";
        }
        String string = pluginContext(context, true).getString(i);
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static final String string(Context context, int i, Object... formatArgs) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        String string = pluginContext(context, true).getString(i, Arrays.copyOf(formatArgs, formatArgs.length));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final View inflate(Context context, int i, ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Context contextPluginContext = pluginContext(context, true);
        try {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(contextPluginContext), i, viewGroup, z);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.plu.plu11", "inf", "java/lang/Exception", ProfileManager.VERSION);
            throw new Exception("Django ==> shopping plugin inflate fail: " + contextPluginContext + "， " + e, e);
        }
    }

    public static final View cloneInflate(Context context, int i, ViewGroup viewGroup, boolean z) throws Exception {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Context contextPluginContext = pluginContext(context, true);
        try {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(contextPluginContext).cloneInContext(contextPluginContext), i, viewGroup, z);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.plu.plu11", "clo1inf", "java/lang/Exception", ProfileManager.VERSION);
            throw new Exception("Django ==> shopping plugin clone inflate fail: " + contextPluginContext + "， " + e, e);
        }
    }
}
