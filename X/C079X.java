package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.api.IUserServiceV2;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.079X, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C079X {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final C07A5 LIZ(DataCenter dataCenter) {
        C07A5 userContext;
        boolean z;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IUserServiceV2 iUserServiceV2 = (IUserServiceV2) ServiceManager.getService(IUserServiceV2.class);
        if (iUserServiceV2 != null) {
            userContext = iUserServiceV2.getUserContext(dataCenter);
        } else {
            userContext = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get IUserContext, dataCenter, isNull = ");
        if (userContext == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALogger.i("UserCtx", StringBuilderCache.release(sb));
        return userContext;
    }
}
