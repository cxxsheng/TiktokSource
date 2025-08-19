package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.plugin.PluginContextWrapper;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O7z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C618600O7z {
    public static final List<String> LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('.');
        sb.append(DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class().getSimpleName());
        LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{StringBuilderCache.release(sb), ".ScanQRCodeActivityV2", ".ShareCommandActivity", ".QRCodePermissionActivity", ".MatisseActivity"});
    }

    public static final Context LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (PluginHelper.isPluginEnv() && !PluginHelper.hookSuccessfully(context) && !(context instanceof PluginContextWrapper)) {
            return new PluginContextWrapper(context);
        }
        return context;
    }

    public static final Resources LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Resources resources = LIZJ(context).getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return resources;
    }

    public static final View LIZ(Context context, int i, ViewGroup viewGroup, boolean z) throws Exception {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Context contextLIZJ = LIZJ(context);
        try {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(contextLIZJ), i, viewGroup, z);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ext5.ContextExtensionsKt", "inf", "java/lang/Exception", ProfileManager.VERSION);
            throw new Exception("Django ==> shopping plugin inflate fail: " + contextLIZJ + "， " + e, e);
        }
    }
}
