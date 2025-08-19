package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E3E, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E3E {
    public static C1E3G LIZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C1E3G(PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0f42, parent, false));
    }
}
