package X;

import android.content.Context;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribePanelService;
import com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeGetResponse;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.service.CommonSubscribeServiceImpl;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FVR, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FVR implements ICommonSubscribeService {
    public static final C0FVR LIZIZ = new C0FVR();
    public final /* synthetic */ ICommonSubscribeService LIZ;

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final void LIZ(C389920FAl listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZ(listener);
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final boolean LIZIZ(boolean z) {
        return this.LIZ.LIZIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final Disposable LIZJ(C390130FBg request, C390140FBh c390140FBh) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.LIZ.LIZJ(request, c390140FBh);
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final List<IInterceptor> LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final void LJ(C389920FAl listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJ(listener);
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final ICommonSubscribePanelService LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final void LJI(String str, InterfaceC390170FBk<SubscribeGetResponse> interfaceC390170FBk) {
        this.LIZ.LJI(str, interfaceC390170FBk);
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final boolean LJII(boolean z) {
        return this.LIZ.LJII(z);
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final void LJIIJJI(Context context, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ.LJIIJJI(context, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribeService
    public final List<Class<? extends XBridgeMethod>> registerXBridge() {
        return this.LIZ.registerXBridge();
    }

    public C0FVR() {
        ICommonSubscribeService iCommonSubscribeServiceLJIIIIZZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommonSubscribeService.class, false);
        if (serviceFromMap != null) {
            iCommonSubscribeServiceLJIIIIZZ = (ICommonSubscribeService) serviceFromMap;
        } else {
            iCommonSubscribeServiceLJIIIIZZ = CommonSubscribeServiceImpl.LJIIIIZZ();
        }
        this.LIZ = iCommonSubscribeServiceLJIIIIZZ;
    }
}
