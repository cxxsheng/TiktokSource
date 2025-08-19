package X;

import android.content.Context;
import android.content.res.Resources;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;

/* renamed from: X.0NXI, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NXI {
    public static final int LIZ(int i, Context context) {
        Context contextPluginContext;
        Resources resources;
        if (context == null || (contextPluginContext = PluginResourcesKt.pluginContext(context, true)) == null || (resources = contextPluginContext.getResources()) == null) {
            return 0;
        }
        return resources.getDimensionPixelOffset(i);
    }
}
