package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import com.ss.android.ugc.aweme.usercenter.model.ColorRingModel;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarModel;
import com.ss.android.ugc.aweme.usercenter.model.RequestSource;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService;
import com.ss.android.ugc.aweme.usercenter.service.UserCenterRequestServiceImpl;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* renamed from: X.0Er7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381700Er7 implements IUserCenterRequestService {
    public static final C381700Er7 LIZIZ = new C381700Er7();
    public final /* synthetic */ IUserCenterRequestService LIZ;

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final Flow<C378450Els<Object>> LIZ(ApiTable apiTable, C378150ElO config) {
        Intrinsics.checkNotNullParameter(apiTable, "apiTable");
        Intrinsics.checkNotNullParameter(config, "config");
        return this.LIZ.LIZ(apiTable, config);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final InterfaceC378990Emk LIZIZ(ApiTable primaryTable) {
        Intrinsics.checkNotNullParameter(primaryTable, "primaryTable");
        return this.LIZ.LIZIZ(primaryTable);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final InterfaceC378990Emk<UserCenterResponse<List<C379630Enm>>> LIZJ(ApiTable primaryTable, C379460EnV p) {
        Intrinsics.checkNotNullParameter(primaryTable, "primaryTable");
        Intrinsics.checkNotNullParameter(p, "p");
        return this.LIZ.LIZJ(primaryTable, p);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final UserCenterResponse<C379630Enm> LIZLLL(ApiTable primaryTable, String str) {
        Intrinsics.checkNotNullParameter(primaryTable, "primaryTable");
        return this.LIZ.LIZLLL(primaryTable, str);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final InterfaceC378990Emk<UserCenterResponse<List<ColorRingModel>>> LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final Observable<Boolean> LJFF(C379600Enj config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return this.LIZ.LJFF(config);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final Map<String, FamiliarModel> LJI(String[] uids) {
        Intrinsics.checkNotNullParameter(uids, "uids");
        return this.LIZ.LJI(uids);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    @Deprecated(message = "use getFamiliar")
    public final UserCenterResponse<Map<String, FamiliarModel>> LJII(C379490EnY p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return this.LIZ.LJII(p);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final InterfaceC378990Emk<UserCenterResponse<C379630Enm>> LJIIIIZZ(ApiTable primaryTable, C379460EnV p) {
        Intrinsics.checkNotNullParameter(primaryTable, "primaryTable");
        Intrinsics.checkNotNullParameter(p, "p");
        return this.LIZ.LJIIIIZZ(primaryTable, p);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    @Deprecated(message = "use IFriendsListDataLayer instead")
    public final InterfaceC381890ErQ LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final boolean LJIIJ(String str) {
        return this.LIZ.LJIIJ(str);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final boolean LJIIJJI(ApiTable apiTable) {
        Intrinsics.checkNotNullParameter(apiTable, "apiTable");
        return this.LIZ.LJIIJJI(apiTable);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final List<String> LJIIL(ApiTable primaryTable, List<String> primaryKeys) {
        Intrinsics.checkNotNullParameter(primaryTable, "primaryTable");
        Intrinsics.checkNotNullParameter(primaryKeys, "primaryKeys");
        return this.LIZ.LJIIL(primaryTable, primaryKeys);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final UserCenterResponse<Integer> LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    @Deprecated(message = "use observeDataChange")
    public final Observable<C379590Eni> LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final Observable<Boolean> LJIILL(ApiTable apiTable, RequestSource source, long j) {
        Intrinsics.checkNotNullParameter(apiTable, "apiTable");
        Intrinsics.checkNotNullParameter(source, "source");
        return this.LIZ.LJIILL(apiTable, source, j);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final UserCenterResponse<List<C379630Enm>> LJIILLIIL(ApiTable primaryTable, C379460EnV p) {
        Intrinsics.checkNotNullParameter(primaryTable, "primaryTable");
        Intrinsics.checkNotNullParameter(p, "p");
        return this.LIZ.LJIILLIIL(primaryTable, p);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final Observable<Boolean> LJIIZILJ(ApiTable apiTable, long j) {
        Intrinsics.checkNotNullParameter(apiTable, "apiTable");
        return this.LIZ.LJIIZILJ(apiTable, j);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final boolean LJIJ(ApiTable apiTable) {
        Intrinsics.checkNotNullParameter(apiTable, "apiTable");
        return this.LIZ.LJIJ(apiTable);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final void LJIJI(List params, Function1 onSuccess) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.LIZ.LJIJI(params, onSuccess);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final ApiTable LJIJJ(String table) {
        Intrinsics.checkNotNullParameter(table, "table");
        return this.LIZ.LJIJJ(table);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final UserCenterResponse<Integer> LJIJJLI(ApiTable primaryTable) {
        Intrinsics.checkNotNullParameter(primaryTable, "primaryTable");
        return this.LIZ.LJIJJLI(primaryTable);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final Observable<Unit> LJIL(ApiTable table) {
        Intrinsics.checkNotNullParameter(table, "table");
        return this.LIZ.LJIL(table);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final UserCenterResponse<Map<String, CloseFriendModel>> LJJ() {
        return this.LIZ.LJJ();
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final C379610Enk LJJI(ApiTable apiTable) {
        Intrinsics.checkNotNullParameter(apiTable, "apiTable");
        return this.LIZ.LJJI(apiTable);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final boolean LJJIFFI(ApiTable apiTable) {
        Intrinsics.checkNotNullParameter(apiTable, "apiTable");
        return this.LIZ.LJJIFFI(apiTable);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final Observable<C379200En5> LJJII(ApiTable apiTable) {
        Intrinsics.checkNotNullParameter(apiTable, "apiTable");
        return this.LIZ.LJJII(apiTable);
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUserCenterRequestService
    public final InterfaceC380860Epl<UserCenterResponse<List<C379630Enm>>> LJJIII(ApiTable primaryTable, List<String> ids) {
        Intrinsics.checkNotNullParameter(primaryTable, "primaryTable");
        Intrinsics.checkNotNullParameter(ids, "ids");
        return this.LIZ.LJJIII(primaryTable, ids);
    }

    public C381700Er7() {
        IUserCenterRequestService iUserCenterRequestServiceLJJIIJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUserCenterRequestService.class, false);
        if (serviceFromMap != null) {
            iUserCenterRequestServiceLJJIIJ = (IUserCenterRequestService) serviceFromMap;
        } else {
            iUserCenterRequestServiceLJJIIJ = UserCenterRequestServiceImpl.LJJIIJ();
        }
        this.LIZ = iUserCenterRequestServiceLJJIIJ;
    }
}
