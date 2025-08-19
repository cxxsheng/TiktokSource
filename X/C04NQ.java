package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.ies.utility.SharedPrefHelper;

/* renamed from: X.04NQ, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04NQ {
    public static volatile C04NQ LIZ;

    public C04NQ() {
        SharedPrefHelper.LIZJ(((IHostContext) ServiceManager.getService(IHostContext.class)).context(), "live_fans_comment_guide");
    }
}
