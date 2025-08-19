package X;

import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import kotlin.jvm.JvmStatic;

/* renamed from: X.06qf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1775806qf {
    @JvmStatic
    public static final IMiddlewareUserCenter LIZ() {
        return ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
    }
}
