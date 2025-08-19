package X;

import android.app.Activity;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oco, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484510oco extends C1449260nhx<ILiveVideoFloatWindowService> implements InterfaceC955630arm {
    public C1484510oco() {
        super(ServiceManager.LJIIJ(ILiveVideoFloatWindowService.class));
    }

    @Override // X.InterfaceC955630arm
    public final void LJIIIIZZ(Activity activity, C955670arq extra) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(extra, "extra");
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) this.LIZ;
        InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
        innerFloatExtra.setRequestPage(extra.LIZ);
        iLiveVideoFloatWindowService.startShowFloatInNextLifecycle(activity, innerFloatExtra);
    }
}
