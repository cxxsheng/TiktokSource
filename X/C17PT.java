package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.android.livesdk.revenue.user.RevLiveFollowScene;
import com.bytedance.android.livesdk.revenue.user.RevVcdAuthorizationSource;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.Map;

/* renamed from: X.17PT, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17PT extends InterfaceC926170a6G {
    Observable<Integer> DU(String str);

    C1487810oi8 L91();

    Single<C1430760nE7<IBaseUser, UserExtra>> LLILZ(String str);

    Observable<IFollowPair> Na0(String str, long j, Activity activity, Map<String, String> map);

    Single<IBaseUser> Qd1(String str);

    boolean Sb1(FragmentActivity fragmentActivity, RevVcdAuthorizationSource revVcdAuthorizationSource);

    Single<Boolean> U90(FragmentActivity fragmentActivity, RevVcdAuthorizationSource revVcdAuthorizationSource);

    Observable UB(C1487790oi6 c1487790oi6);

    C20963016tt UT();

    void V10();

    Observable<C1640920sh5> cb1();

    Flowable<C1485580oeX> currentUserStateChange();

    Map<String, String> d20(RevLiveFollowScene revLiveFollowScene);

    Observable<IFollowPair> followStateChanged();

    Observable<IFollowPair> followStateChanged(String str);

    IBaseUser getCurrentUser();

    String getCurrentUserId();

    void gr0(String str, Map map);

    boolean interceptOperation(String str);

    boolean isLogin();

    void l10(IBaseUser iBaseUser);

    void markAsOutOfDate(boolean z);

    Observable<IBaseUser> observeCurrentUser();

    Observable<IBaseUser> rh1(Context context, InterfaceC1487800oi7 interfaceC1487800oi7);

    Single<C1430760nE7<IBaseUser, UserExtra>> sl0(Map<String, String> map);

    void yC0(DataCenter dataCenter);
}
