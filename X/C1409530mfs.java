package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mfs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1409530mfs extends AbstractC1409520mfr<C1751706mm, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (ServiceManager.getService(ILiveDouPlusService.class) != null) {
            ((ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class)).notifyAdxCoinTaskCompleted();
        }
    }
}
