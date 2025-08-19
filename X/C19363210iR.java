package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.service.RecommendUsersServiceImpl;
import com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10iR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19363210iR implements IRecommendUsersService {
    public static final C19363210iR LIZIZ = new C19363210iR();
    public final /* synthetic */ IRecommendUsersService LIZ;

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final InterfaceC941250aUa LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LIZIZ(User user, RelationItemViewMobParams mobParams, int i) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ.LIZIZ(user, mobParams, i);
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LIZJ(C19345410fZ param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.LIZJ(param);
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LIZLLL(User user, RelationItemViewMobParams mobParams, int i) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ.LIZLLL(user, mobParams, i);
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LJ(User user, RelationItemViewMobParams mobParams, int i, int i2) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ.LJ(user, mobParams, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final boolean LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LJI(int i, User user, RelationItemViewMobParams mobParams) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ.LJI(i, user, mobParams);
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LJII(User user, RelationItemViewMobParams mobParams, int i) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ.LJII(user, mobParams, i);
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final BaseAdapter<User> LJIIIIZZ(LifecycleOwner lifecycleOwner, RelationItemViewMobParams mMobParams) {
        Intrinsics.checkNotNullParameter(mMobParams, "mMobParams");
        return this.LIZ.LJIIIIZZ(lifecycleOwner, mMobParams);
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LJIIIZ(User user, RelationItemViewMobParams mobParams, int i) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ.LJIIIZ(user, mobParams, i);
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final long LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LJIIJJI(User user, RelationItemViewMobParams mobParams, int i) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ.LJIIJJI(user, mobParams, i);
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final InterfaceC1021040cZH LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LJIILIIL(C19345710fc param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.LJIILIIL(param);
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.service.IRecommendUsersService
    public final void LJIILJJIL(Context context, User user, RelationItemViewMobParams mobParams, int i) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ.LJIILJJIL(context, user, mobParams, i);
    }

    public C19363210iR() {
        IRecommendUsersService recommendUsersServiceImpl;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRecommendUsersService.class, false);
        if (serviceFromMap != null) {
            recommendUsersServiceImpl = (IRecommendUsersService) serviceFromMap;
        } else {
            recommendUsersServiceImpl = new RecommendUsersServiceImpl();
        }
        this.LIZ = recommendUsersServiceImpl;
    }
}
