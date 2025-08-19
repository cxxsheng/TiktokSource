package X;

import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.Face2FaceFlavorServiceImpl;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IFace2FaceFlavorService;

/* renamed from: X.03Zl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C906603Zl implements IFace2FaceFlavorService {
    public static final C906603Zl LIZIZ = new C906603Zl();
    public final /* synthetic */ IFace2FaceFlavorService LIZ;

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFace2FaceFlavorService
    public final void adaptLoadingAnimation(Context context, LottieAnimationView lottieAnimationView) {
        this.LIZ.adaptLoadingAnimation(context, lottieAnimationView);
    }

    public C906603Zl() {
        IFace2FaceFlavorService iFace2FaceFlavorServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFace2FaceFlavorService.class, false);
        if (serviceFromMap != null) {
            iFace2FaceFlavorServiceLIZ = (IFace2FaceFlavorService) serviceFromMap;
        } else {
            iFace2FaceFlavorServiceLIZ = Face2FaceFlavorServiceImpl.LIZ();
        }
        this.LIZ = iFace2FaceFlavorServiceLIZ;
    }
}
