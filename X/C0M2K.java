package X;

import android.app.Activity;
import android.content.Intent;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.detail.arch.EzSingletonManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M2K, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M2K {
    public static final void LIZIZ(Activity activity, String paramKey) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        String stringExtra = activity.getIntent().getStringExtra("EZ_SINGLETON_PAGE_KEY");
        if (stringExtra == null) {
            return;
        }
        EzSingletonManager.INSTANCE.getClass();
        Map<String, Object> map = EzSingletonManager.b.get(stringExtra);
        if (map != null) {
            map.remove(paramKey);
        }
    }

    public static final void LIZ(Intent intent, String paramKey, Object singleton) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        Intrinsics.checkNotNullParameter(singleton, "singleton");
        String strValueOf = String.valueOf(intent.hashCode());
        EzSingletonManager.INSTANCE.getClass();
        EzSingletonManager.LIZ(singleton, strValueOf, paramKey);
        intent.putExtra("EZ_SINGLETON_PAGE_KEY", strValueOf);
    }

    public static final SmartRoute LIZJ(SmartRoute smartRoute, String paramKey, Object singleton) {
        Intrinsics.checkNotNullParameter(smartRoute, "<this>");
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        Intrinsics.checkNotNullParameter(singleton, "singleton");
        String strValueOf = String.valueOf(smartRoute.hashCode());
        EzSingletonManager.INSTANCE.getClass();
        EzSingletonManager.LIZ(singleton, strValueOf, paramKey);
        smartRoute.withParam("EZ_SINGLETON_PAGE_KEY", strValueOf);
        return smartRoute;
    }
}
