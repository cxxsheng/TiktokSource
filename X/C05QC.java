package X;

import android.content.Context;
import android.content.res.Resources;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.ss.android.ugc.aweme.R;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05QC, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05QC {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(long j, Context context) throws Resources.NotFoundException {
        String strValueOf;
        String strValueOf2;
        Intrinsics.checkNotNullParameter(context, "context");
        long j2 = j / 1000;
        long j3 = 60;
        long j4 = j2 % j3;
        long j5 = (j2 / j3) % j3;
        if (j4 < 10) {
            strValueOf = PluginResourcesKt.pluginResources(context).getString(R.string.__res_0x7f11827a, Long.valueOf(j4));
        } else {
            strValueOf = String.valueOf(j4);
        }
        Intrinsics.checkNotNull(strValueOf);
        if (j5 < 10) {
            strValueOf2 = PluginResourcesKt.pluginResources(context).getString(R.string.__res_0x7f11827a, Long.valueOf(j5));
        } else {
            strValueOf2 = String.valueOf(j5);
        }
        Intrinsics.checkNotNull(strValueOf2);
        String string = PluginResourcesKt.pluginResources(context).getString(R.string.__res_0x7f118279);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{strValueOf2, strValueOf}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
