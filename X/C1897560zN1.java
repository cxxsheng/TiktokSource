package X;

import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zN1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897560zN1 {
    public static final ViewOnTouchListenerC1897550zN0 LIZ = ViewOnTouchListenerC1897550zN0.a;

    public static void LIZ(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            Intrinsics.checkNotNullParameter(view, "view");
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, LIZ);
        }
    }
}
