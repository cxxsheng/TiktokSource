package X;

import android.view.ViewStub;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingScene;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingServiceImpl;
import com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo;
import com.ss.android.ugc.aweme.closefriends.service.IColorRingService;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853500yDx implements IColorRingService {
    public static final C1853500yDx LIZIZ = new C1853500yDx();
    public final /* synthetic */ IColorRingService LIZ;

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final int LIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return this.LIZ.LIZ(uid);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final InterfaceC1759500vmL LIZIZ(ViewStub viewStub, boolean z, int i, boolean z2) {
        return this.LIZ.LIZIZ(viewStub, z, i, z2);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final void LIZJ(InterfaceC1788980wXt l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.LIZ.LIZJ(l);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final void LIZLLL(String uid, String aid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ.LIZLLL(uid, aid);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final void LJ(List<C967300bAb> list, C967290bAa selfPostStruct) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(selfPostStruct, "selfPostStruct");
        this.LIZ.LJ(list, selfPostStruct);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final boolean LJFF(String str) {
        return this.LIZ.LJFF(str);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final PublishCallback LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final void LJII(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ.LJII(aid);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final boolean LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final void LJIIIZ(String uid, String aid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ.LJIIIZ(uid, aid);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final int LJIIJ(ColorRingScene scene, SkylightColorRingInfo info) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(info, "info");
        return this.LIZ.LJIIJ(scene, info);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final void LJIIJJI() {
        this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final InterfaceC1853100yDJ LJIIL(LifecycleOwner lifecycleOwner, ColorRingScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZ.LJIIL(lifecycleOwner, scene);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final C1760210vnU LJIILIIL(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return this.LIZ.LJIILIIL(uid);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final void LJIILJJIL(InterfaceC1788980wXt l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.LIZ.LJIILJJIL(l);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final C1760210vnU LJIILL(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return this.LIZ.LJIILL(uid);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final List<C1788930wXo> LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final String LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IColorRingService
    public final InterfaceC1406230maY getMobService() {
        return this.LIZ.getMobService();
    }

    public C1853500yDx() {
        IColorRingService iColorRingServiceLJIJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IColorRingService.class, false);
        if (serviceFromMap != null) {
            iColorRingServiceLJIJ = (IColorRingService) serviceFromMap;
        } else {
            iColorRingServiceLJIJ = ColorRingServiceImpl.LJIJ();
        }
        this.LIZ = iColorRingServiceLJIJ;
    }
}
