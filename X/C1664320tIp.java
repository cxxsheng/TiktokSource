package X;

import android.graphics.Bitmap;
import android.view.View;
import com.bytedance.ies.ugc.aweme.photos.service.IPhotoColorService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotoColorServiceImpl;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tIp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664320tIp implements IPhotoColorService {
    public static final C1664320tIp LIZIZ = new C1664320tIp();
    public final /* synthetic */ IPhotoColorService LIZ;

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotoColorService
    public final boolean LIZ(C1664940tJp c1664940tJp, String str, C1664870tJi params, InterfaceC1664930tJo containerGetter) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(containerGetter, "containerGetter");
        return this.LIZ.LIZ(c1664940tJp, str, params, containerGetter);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotoColorService
    public final C1659230tAc LIZIZ(Aweme aweme, String str) {
        return this.LIZ.LIZIZ(aweme, str);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotoColorService
    public final C1659230tAc LIZJ(Aweme aweme, Integer num) {
        return this.LIZ.LIZJ(aweme, num);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotoColorService
    public final void LIZLLL(View view, C1659230tAc c1659230tAc) {
        this.LIZ.LIZLLL(view, c1659230tAc);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotoColorService
    public final int LJ(float f, int i, int i2) {
        return this.LIZ.LJ(f, i, i2);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotoColorService
    public final void LJFF(Aweme aweme, Integer num) {
        this.LIZ.LJFF(aweme, num);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotoColorService
    public final boolean LJI(Bitmap bitmap, String str, C1664870tJi params, InterfaceC1664930tJo containerGetter) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(containerGetter, "containerGetter");
        return this.LIZ.LJI(bitmap, str, params, containerGetter);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotoColorService
    public final boolean LJII(C1664870tJi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZ.LJII(params);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.service.IPhotoColorService
    public final boolean LJIIIIZZ(CommonHorizonParams commonHorizonParams) {
        return this.LIZ.LJIIIIZZ(commonHorizonParams);
    }

    public C1664320tIp() {
        IPhotoColorService iPhotoColorServiceLJIIIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPhotoColorService.class, false);
        if (serviceFromMap != null) {
            iPhotoColorServiceLJIIIZ = (IPhotoColorService) serviceFromMap;
        } else {
            iPhotoColorServiceLJIIIZ = PhotoColorServiceImpl.LJIIIZ();
        }
        this.LIZ = iPhotoColorServiceLJIIIZ;
    }
}
