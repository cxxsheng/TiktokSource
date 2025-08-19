package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.friends.AddFriendsPageParams;
import com.ss.android.ugc.aweme.friends.model.CancelFollowParams;
import com.ss.android.ugc.aweme.friends.model.RecommendReasonRevealParams;
import com.ss.android.ugc.aweme.friends.service.FriendsServiceImpl;
import com.ss.android.ugc.aweme.friends.service.IFriendsService;
import com.ss.android.ugc.aweme.friends.service.MateObdCardInsertState;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.ugc.aweme.RecommendReasonData;
import com.ss.ugc.aweme.RecommendTemplateStruct;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10n2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19391710n2 implements IFriendsService {
    public static final C19391710n2 LIZIZ = new C19391710n2();
    public final /* synthetic */ IFriendsService LIZ;

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final void LIZ(String uid, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ.LIZ(uid, str, str2, str3, str4);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final int LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final void LIZJ(CancelFollowParams cancelFollowParams) {
        Intrinsics.checkNotNullParameter(cancelFollowParams, "cancelFollowParams");
        this.LIZ.LIZJ(cancelFollowParams);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final Fragment LIZLLL(Bundle args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return this.LIZ.LIZLLL(args);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final PublishCallback LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final View LJFF(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return this.LIZ.LJFF(parent);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC19333410dd LJI(FragmentActivity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJI(activity, z);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final void LJII() {
        this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC19321910bm LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final Intent LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJIIIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC398340Fcr LJIIJ(ViewModelProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return this.LIZ.LJIIJ(provider);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final void LJIIJJI(Function0<Unit> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.LIZ.LJIIJJI(call);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC19391610n1 LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC19302810Wx LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final Intent LJIILJJIL(Context context, AddFriendsPageParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZ.LJIILJJIL(context, params);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final View LJIILL(Context context, AttributeSet attributeSet, int i, int i2, C0XMA mobParams, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        return this.LIZ.LJIILL(context, attributeSet, i, i2, mobParams, z);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final C10YY LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final MateObdCardInsertState LJIIZILJ(int i, Function2 insetToPosition, boolean z) {
        Intrinsics.checkNotNullParameter(insetToPosition, "insetToPosition");
        return this.LIZ.LJIIZILJ(i, insetToPosition, z);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final Observable LJIJ(int i, int i2, Integer num, boolean z) {
        return this.LIZ.LJIJ(i, i2, num, z);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final LinearLayout LJIJI(FragmentActivity activity, LinearLayout defaultView, InterfaceC19333410dd addFriendView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(defaultView, "defaultView");
        Intrinsics.checkNotNullParameter(addFriendView, "addFriendView");
        return this.LIZ.LJIJI(activity, defaultView, addFriendView);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC19319810bR LJIJJ() {
        return this.LIZ.LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final String LJIJJLI(RecommendTemplateStruct recommendTemplateStruct, String str, RecommendReasonData recommendReasonData, RecommendReasonRevealParams recommendReasonRevealParams) {
        return this.LIZ.LJIJJLI(recommendTemplateStruct, str, recommendReasonData, recommendReasonRevealParams);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC19392010n5 LJIL() {
        return this.LIZ.LJIL();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final int LJJ() {
        return this.LIZ.LJJ();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC19393110nG LJJI(User user, LifecycleOwner owner, Context context, View moreView, boolean z) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moreView, "moreView");
        return this.LIZ.LJJI(user, owner, context, moreView, z);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final Fragment LJJIFFI(Bundle args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return this.LIZ.LJJIFFI(args);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final void LJJII(int i, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LJJII(i, activity);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final Observable<C10W0> LJJIII(String uid, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return this.LIZ.LJJIII(uid, z);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final String LJJIIJ(User user) {
        return this.LIZ.LJJIIJ(user);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC194728110h LJJIIJZLJL() {
        return this.LIZ.LJJIIJZLJL();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final boolean LJJIIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return this.LIZ.LJJIIZ(fragment);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final InterfaceC381930ErU LJJIIZI() {
        return this.LIZ.LJJIIZI();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final void LJJIJ(Context context, C10YA params, User user) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ.LJJIJ(context, params, user);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final Fragment LJJIJIIJI() {
        return this.LIZ.LJJIJIIJI();
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final void LJJIJIIJIL(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ.LJJIJIIJIL(fragment);
    }

    @Override // com.ss.android.ugc.aweme.friends.service.IFriendsService
    public final List<Object> getRouteInterceptors() {
        return this.LIZ.getRouteInterceptors();
    }

    public C19391710n2() {
        IFriendsService iFriendsServiceLJJIJIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFriendsService.class, false);
        if (serviceFromMap != null) {
            iFriendsServiceLJJIJIL = (IFriendsService) serviceFromMap;
        } else {
            iFriendsServiceLJJIJIL = FriendsServiceImpl.LJJIJIL();
        }
        this.LIZ = iFriendsServiceLJJIJIL;
    }
}
