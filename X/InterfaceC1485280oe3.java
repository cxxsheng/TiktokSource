package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.FollowWithVerifyParams;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.LiveInteractFunction;
import com.bytedance.android.livesdk.user.UnFollowParams;
import com.bytedance.android.livesdk.user.UnFollowWithVerifyParams;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.HashMap;

/* renamed from: X.0oe3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1485280oe3 extends IMiddlewareUserCenter {
    Single<C1430760nE7<IBaseUser, UserExtra>> LLILZ(String str);

    Single<C1430760nE7<IBaseUser, UserExtra>> LLILZIL(String str, String str2);

    void LLILZLL(UserAttr userAttr);

    Observable<C1485210odw> LLIZ(FollowParams followParams);

    void LLIZLLLIL(C1485210odw c1485210odw);

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    Flowable<C1485580oeX> currentUserStateChange();

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    Observable<C1485210odw> follow(FollowParams followParams);

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    Observable<C1485210odw> followStateChanged();

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    Observable<C1485210odw> followWithRobotVerify(FollowWithVerifyParams followWithVerifyParams);

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    IUser getCurrentUser();

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    String getSecUserId(String str);

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    boolean interceptOperation(LiveInteractFunction liveInteractFunction);

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    boolean isAdmin();

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    boolean isLogin();

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    boolean isTalkRoomAdmin();

    C930600aDP m6();

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    void markAsOutOfDate(boolean z);

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    Observable<IUser> observeCurrentUser();

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithParamsMap(HashMap<String, String> map);

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    Observable<C1485210odw> unFollow(UnFollowParams unFollowParams);

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    Observable<C1485210odw> unFollowWithRobotVerify(UnFollowWithVerifyParams unFollowWithVerifyParams);

    @Override // com.bytedance.android.livesdk.user.IMiddlewareUserCenter
    Single<IUser> updateCurrentUser();
}
