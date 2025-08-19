package X;

import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import kotlin.jvm.JvmStatic;

/* renamed from: X.05ax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1423605ax {
    @JvmStatic
    public static final IMiddlewareUserCenter LIZIZ() {
        return ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
    }

    @JvmStatic
    public static final String LIZ() {
        return ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
    }
}
