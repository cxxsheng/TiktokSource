package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;

/* renamed from: X.120g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197275120g {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(int i) {
        Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
        if (appContext != null && appContext.getResources() != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(appContext.getResources(), i);
        }
        return 0;
    }

    public static Drawable LIZIZ(int i) {
        Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
        if (appContext == null || appContext.getResources() == null) {
            return null;
        }
        return appContext.getResources().getDrawable(i);
    }
}
