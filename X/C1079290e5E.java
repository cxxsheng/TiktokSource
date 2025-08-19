package X;

import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.ugc.aweme.photos.model.ISlidesSharePlayerManager;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStartContext;
import com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler;
import com.bytedance.ies.ugc.aweme.photos.service.IPhotosDetailService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosDetailServiceImpl;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0e5E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079290e5E implements IPhotosDetailService {
    public static final C1079290e5E LIZIZ = new C1079290e5E();
    public final /* synthetic */ IPhotosDetailService LIZ;

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosDetailService
    public final void LIZ(SlidesStartContext startContext, IEnterResultHandler iEnterResultHandler) {
        Intrinsics.checkNotNullParameter(startContext, "startContext");
        this.LIZ.LIZ(startContext, iEnterResultHandler);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosDetailService
    public final boolean LIZIZ(Aweme aweme) {
        return this.LIZ.LIZIZ(aweme);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosDetailService
    public final ISlidesSharePlayerManager LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosDetailService
    public final InterfaceC1074520dxX LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosDetailService
    public final <IVM> Lazy<IVM> LJ(KClass<IVM> vmClass, Function0<? extends ChainLifecycleOwner> ownerProducer) {
        Intrinsics.checkNotNullParameter(vmClass, "vmClass");
        Intrinsics.checkNotNullParameter(ownerProducer, "ownerProducer");
        return this.LIZ.LJ(vmClass, ownerProducer);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotosDetailService
    public final List<IInterceptor> getRouteInterceptors() {
        return this.LIZ.getRouteInterceptors();
    }

    public C1079290e5E() {
        IPhotosDetailService iPhotosDetailServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPhotosDetailService.class, false);
        if (serviceFromMap != null) {
            iPhotosDetailServiceLJFF = (IPhotosDetailService) serviceFromMap;
        } else {
            iPhotosDetailServiceLJFF = PhotosDetailServiceImpl.LJFF();
        }
        this.LIZ = iPhotosDetailServiceLJFF;
    }
}
