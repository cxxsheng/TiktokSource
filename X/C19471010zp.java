package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.router.interceptor.IInterceptor;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bean.FollowBellPushResp;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.following.service.FollowRelationServiceImpl;
import com.ss.android.ugc.aweme.framework.services.IFansManagerService;
import com.ss.android.ugc.aweme.framework.services.IFollowingListUnreadService;
import com.ss.android.ugc.aweme.profile.IFollowRelationService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.view.adapter.NotificationAdapterV2;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10zp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19471010zp implements IFollowRelationService {
    public static final C19471010zp LIZIZ = new C19471010zp();
    public final /* synthetic */ IFollowRelationService LIZ;

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final InterfaceC549780LaX LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final InterfaceC19319110bK LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LIZLLL(BottomSheetDialogFragment fragment, FragmentActivity context, String enterFrom, Function0 function0) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ.LIZLLL(fragment, context, enterFrom, function0);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJ(Context context, int i, List userList) {
        Intrinsics.checkNotNullParameter(userList, "userList");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LJ(context, i, userList);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final BaseComponent<ViewModel> LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final Object LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJII() {
        this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJIIIIZZ(C851270XKw config, Observer<C0XL1> listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJIIIIZZ(config, listener);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJIIIZ(C08CQ config, NotificationAdapterV2.AnonymousClass2 listener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJIIIZ(config, listener);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final List<Class<? extends IDLXBridgeMethod>> LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJIIJJI(FragmentManager fragmentManager, User user, String enterFrom, String enterMethod, int i) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ.LJIIJJI(fragmentManager, user, enterFrom, enterMethod, i);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final C10XQ LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final Observable LJIILIIL(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.LJIILIIL(eventName);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final InterfaceC1254860ieP LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final IInterceptor LJIILL() {
        return this.LIZ.LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJIILLIIL(Integer num, String str, String str2) {
        this.LIZ.LJIILLIIL(num, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJIIZILJ(FragmentManager fragmentManager, User user, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ.LJIIZILJ(fragmentManager, user, function0, function02);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJIJ() {
        this.LIZ.LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final IFollowingListUnreadService LJIJI() {
        return this.LIZ.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final boolean LJIJJ() {
        return this.LIZ.LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final InterfaceC414660G7p LJIJJLI() {
        return this.LIZ.LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final Disposable LJIL(String uid, String secUserId, int i, FragmentActivity context, String enterFrom, Function0 onSuccess) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        return this.LIZ.LJIL(uid, secUserId, i, context, enterFrom, onSuccess);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJJ(C0XL1 model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.LJJ(model);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJJI(int i, Context context, User user, String relationType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(relationType, "relationType");
        this.LIZ.LJJI(i, context, user, relationType);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final IFansManagerService LJJIFFI() {
        return this.LIZ.LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJJII() {
        this.LIZ.LJJII();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final Observable LJJIII() {
        return this.LIZ.LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJJIIJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ.LJJIIJ(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJJIIJZLJL(int i, int i2, int i3, boolean z) {
        this.LIZ.LJJIIJZLJL(i, i2, i3, z);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJJIIZ(FragmentActivity context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LJJIIZ(context, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final void LJJIIZI() {
        this.LIZ.LJJIIZI();
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final AbstractC1023460cdB<User, FollowerItemList> createFollowerFetchModel(String str, String str2) {
        return this.LIZ.createFollowerFetchModel(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.profile.IFollowRelationService
    public final Observable<FollowBellPushResp> getBellPushStatus(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return this.LIZ.getBellPushStatus(uid);
    }

    public C19471010zp() {
        IFollowRelationService iFollowRelationServiceLJJIJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFollowRelationService.class, false);
        if (serviceFromMap != null) {
            iFollowRelationServiceLJJIJ = (IFollowRelationService) serviceFromMap;
        } else {
            iFollowRelationServiceLJJIJ = FollowRelationServiceImpl.LJJIJ();
        }
        this.LIZ = iFollowRelationServiceLJJIJ;
    }
}
