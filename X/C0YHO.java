package X;

import android.content.Context;
import android.content.res.Configuration;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.helper.ComponentCallbacksHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YHO, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YHO extends ComponentCallbacksHelper {
    public static final C0YHO d;
    public static int e;

    static {
        C0YHO c0yho = new C0YHO();
        d = c0yho;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        e = UIUtils.getScreenWidth(appContextManager.getApplicationContext());
        UIUtils.getScreenHeight(appContextManager.getApplicationContext());
        Context context = appContextManager.getApplicationContext();
        Intrinsics.checkNotNullParameter(context, "context");
        if (!c0yho.c) {
            context.registerComponentCallbacks(c0yho);
            c0yho.c = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.helper.ComponentCallbacksHelper, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        e = (int) C938603ev.LIZ(newConfig.screenWidthDp);
        C938603ev.LIZ(newConfig.screenHeightDp);
        super.onConfigurationChanged(newConfig);
    }
}
