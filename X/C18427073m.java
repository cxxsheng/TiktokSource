package X;

import Y.AObjectS296S0100000_3;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.073m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18427073m implements InterfaceC18428073n, C07VH {
    public final InterfaceC18428073n a;

    @Override // X.InterfaceC18428073n
    public final IImageModel LIZ() {
        return this.a.LIZ();
    }

    @Override // X.InterfaceC18428073n
    public final void LIZIZ(Fragment fragment, AObjectS296S0100000_3 callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a.LIZIZ(fragment, callback);
    }

    @Override // X.InterfaceC18428073n
    public final String LIZJ() {
        return this.a.LIZJ();
    }

    @Override // X.InterfaceC18428073n
    public final Observable LIZLLL(Context context, String str, String str2, String str3, String str4, String str5, int i) {
        return this.a.LIZLLL(context, str, str2, str3, str4, str5, i);
    }

    @Override // X.InterfaceC18428073n
    public final Single LJFF(HashMap map, String str, Long l, String str2) {
        return this.a.LJFF(map, str, l, str2);
    }

    @Override // X.InterfaceC18428073n
    public final String LJII() {
        return this.a.LJII();
    }

    @Override // X.InterfaceC18428073n
    public final Observable LJIIIIZZ(String userId, Activity activity, LiveFollowScene followScene) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(followScene, "followScene");
        return this.a.LJIIIIZZ(userId, activity, followScene);
    }

    @Override // X.InterfaceC18428073n
    public final Observable LJIIIZ(String userId, Activity activity, LiveFollowScene followScene) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(followScene, "followScene");
        return this.a.LJIIIZ(userId, activity, followScene);
    }

    @Override // X.InterfaceC18428073n
    public final int LJIIJ() {
        return this.a.LJIIJ();
    }

    @Override // X.InterfaceC18428073n
    public final String LJIIJJI() {
        return this.a.LJIIJJI();
    }

    @Override // X.InterfaceC18428073n
    public final boolean LJIILIIL() {
        return this.a.LJIILIIL();
    }

    @Override // X.InterfaceC18428073n
    public final InterfaceC1647906Qo<C1485580oeX> LJIILJJIL(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return this.a.LJIILJJIL(lifecycleOwner);
    }

    @Override // X.InterfaceC18428073n
    public final Observable<IFollowPair> followStateChanged() {
        return this.a.followStateChanged();
    }

    @Override // X.InterfaceC18428073n
    public final IBaseUser getCurrentUser() {
        return this.a.getCurrentUser();
    }

    @Override // X.InterfaceC18428073n
    public final String getCurrentUserId() {
        return this.a.getCurrentUserId();
    }

    @Override // X.InterfaceC18428073n
    public final String getSecUserId(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return this.a.getSecUserId(userId);
    }

    @Override // X.InterfaceC18428073n
    public final boolean isLogin() {
        return this.a.isLogin();
    }

    @Override // X.InterfaceC18428073n
    public final boolean isTalkRoomAdmin() {
        return this.a.isTalkRoomAdmin();
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC18428073n
    public final void updateCurrentUserAttr(IUserAttr userAttr) {
        Intrinsics.checkNotNullParameter(userAttr, "userAttr");
        this.a.updateCurrentUserAttr(userAttr);
    }

    public C18427073m(InterfaceC18428073n userService) {
        Intrinsics.checkNotNullParameter(userService, "userService");
        this.a = userService;
    }
}
