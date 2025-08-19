package com.bytedance.android.ec.core.imagex;

import X.C1886380z4z;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class ImageCallerContextRegistry {
    public static final ImageCallerContextRegistry INSTANCE = new ImageCallerContextRegistry();
    public static final C1886380z4z LIZ = new C1886380z4z("ec_default", "unknown");
    public static final Map<String, C1886380z4z> LIZIZ = new ConcurrentHashMap();

    @JvmStatic
    public static final C1886380z4z LIZ(Context context) {
        Activity activityFindActivity;
        if (context != null && (activityFindActivity = ECUIExtensionsKt.findActivity(context)) != null) {
            String name = activityFindActivity.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return new C1886380z4z("ec_default", "unknown", name);
        }
        return LIZ;
    }

    @JvmStatic
    public static final C1886380z4z LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        INSTANCE.getClass();
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(context);
        if (activityFindActivity != null) {
            context = activityFindActivity;
        }
        String id = String.valueOf(context.hashCode());
        Intrinsics.checkNotNullParameter(id, "id");
        return (C1886380z4z) ((ConcurrentHashMap) LIZIZ).remove(id);
    }

    @JvmStatic
    public static final void LIZIZ(Context context, C1886380z4z callerContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callerContext, "callerContext");
        INSTANCE.getClass();
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(context);
        if (activityFindActivity != null) {
            context = activityFindActivity;
        }
        String id = String.valueOf(context.hashCode());
        Intrinsics.checkNotNullParameter(id, "id");
        if (!StringsKt__StringsKt.isBlank(id)) {
            ((ConcurrentHashMap) LIZIZ).put(id, callerContext);
        }
    }
}
