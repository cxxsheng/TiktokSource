package X;

import Y.AConsumerS91S0100000_3;
import android.app.Activity;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.FollowWithVerifyParams;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import io.reactivex.Observable;

/* renamed from: X.06c6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1685506c6 {
    public static Observable LIZ(Activity activity, String str, Long l, Runnable runnable) {
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.getService(IUserService.class)).user();
        FollowWithVerifyParams.Builder builder = new FollowWithVerifyParams.Builder();
        builder.setUserId(str);
        FollowWithVerifyParams.Builder builder2 = builder;
        builder2.setRequestId("");
        builder2.setEnterLiveSource("live_detail");
        builder2.setFromLabel("");
        builder2.setRoomLabels("");
        builder2.setRoomId(l.longValue());
        FollowWithVerifyParams.Builder builder3 = builder2;
        builder3.setActivity(activity);
        FollowWithVerifyParams.Builder builder4 = builder3;
        builder4.setPage("live_detail");
        FollowWithVerifyParams.Builder builder5 = builder4;
        builder5.setScene("follow");
        builder5.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.VS_USER_INFO));
        return interfaceC1485280oe3User.followWithRobotVerify(builder5.build()).doOnSubscribe(new AConsumerS91S0100000_3(runnable, 459));
    }
}
