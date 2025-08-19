package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lxi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C564150Lxi extends C564160Lxj {
    public static final Map<String, Map<String, Object>> a;

    static {
        C564150Lxi c564150Lxi = new C564150Lxi();
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(c564150Lxi);
        a = new LinkedHashMap();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreCreated(Activity activity, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityPreCreated(activity, bundle);
        if (bundle != null && (string = bundle.getString("ezparam-page-kay")) != null) {
            activity.getIntent().putExtra("ezparam-page-kay", string);
        }
    }

    @Override // X.C564160Lxj, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onActivitySaveInstanceState(activity, outState);
        String stringExtra = activity.getIntent().getStringExtra("ezparam-page-kay");
        if (stringExtra != null) {
            outState.putString("ezparam-page-kay", stringExtra);
        }
    }
}
