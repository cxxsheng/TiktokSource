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

/* renamed from: X.073n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC18428073n {
    IImageModel LIZ();

    void LIZIZ(Fragment fragment, AObjectS296S0100000_3 aObjectS296S0100000_3);

    String LIZJ();

    Observable LIZLLL(Context context, String str, String str2, String str3, String str4, String str5, int i);

    Single LJFF(HashMap map, String str, Long l, String str2);

    String LJII();

    Observable LJIIIIZZ(String str, Activity activity, LiveFollowScene liveFollowScene);

    Observable LJIIIZ(String str, Activity activity, LiveFollowScene liveFollowScene);

    int LJIIJ();

    String LJIIJJI();

    boolean LJIILIIL();

    InterfaceC1647906Qo<C1485580oeX> LJIILJJIL(LifecycleOwner lifecycleOwner);

    Observable<IFollowPair> followStateChanged();

    IBaseUser getCurrentUser();

    String getCurrentUserId();

    String getSecUserId(String str);

    boolean isLogin();

    boolean isTalkRoomAdmin();

    void updateCurrentUserAttr(IUserAttr iUserAttr);
}
