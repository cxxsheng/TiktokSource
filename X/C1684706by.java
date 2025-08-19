package X;

import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import kotlin.jvm.JvmStatic;

/* renamed from: X.06by, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1684706by {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final IMiddlewareUserCenter LIZ() {
        return ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
    }
}
