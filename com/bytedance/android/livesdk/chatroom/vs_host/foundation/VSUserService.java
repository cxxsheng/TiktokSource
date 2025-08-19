package com.bytedance.android.livesdk.chatroom.vs_host.foundation;

import X.C07VH;
import X.C1485580oeX;
import X.C1486070ofK;
import X.C1634230sWI;
import X.C1906107Rw;
import X.InterfaceC1485280oe3;
import X.InterfaceC1647906Qo;
import X.InterfaceC18428073n;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import Y.AObjectS296S0100000_3;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.core.setting.CoreSettingUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.FollowWithVerifyParams;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.user.LiveInteractFunction;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.user.UnFollowWithVerifyParams;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.event.FollowStateChangeEvent;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.Predicate;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSUserService implements InterfaceC18428073n, C07VH {
    @Override // X.InterfaceC18428073n
    public final int LJIIJ() {
        return 2;
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC18428073n
    public final String LJII() {
        return CoreSettingUtil.getLoginImageForFollow();
    }

    @Override // X.InterfaceC18428073n
    public final String LJIIJJI() {
        String loginPromptForFollow = CoreSettingUtil.getLoginPromptForFollow();
        Intrinsics.checkNotNullExpressionValue(loginPromptForFollow, "getLoginPromptForFollow(...)");
        return loginPromptForFollow;
    }

    @Override // X.InterfaceC18428073n
    public final IBaseUser getCurrentUser() {
        return ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getCurrentUser();
    }

    @Override // X.InterfaceC18428073n
    public final boolean isLogin() {
        return ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin();
    }

    @Override // X.InterfaceC18428073n
    public final boolean isTalkRoomAdmin() {
        return ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isTalkRoomAdmin();
    }

    @Override // X.InterfaceC18428073n
    public final IImageModel LIZ() {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
            return currentUser.getAvatarThumb();
        }
        return null;
    }

    @Override // X.InterfaceC18428073n
    public final String LIZJ() {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
            return currentUser.getNickName();
        }
        return null;
    }

    @Override // X.InterfaceC18428073n
    public final boolean LJIILIIL() {
        return ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().interceptOperation(LiveInteractFunction.COMMENT);
    }

    @Override // X.InterfaceC18428073n
    public final String getCurrentUserId() {
        String currentUserIdStr = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        return currentUserIdStr;
    }

    @Override // X.InterfaceC18428073n
    public final Observable<IFollowPair> followStateChanged() {
        Observable map = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().followStateChanged().map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(440), 27));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC18428073n
    public final String getSecUserId(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getSecUserId(userId);
    }

    @Override // X.InterfaceC18428073n
    public final void updateCurrentUserAttr(IUserAttr userAttr) {
        Intrinsics.checkNotNullParameter(userAttr, "userAttr");
        ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).LLILZLL((UserAttr) ModelUtilsKt.LIZ(UserAttr.class, userAttr));
    }

    @Override // X.InterfaceC18428073n
    public final InterfaceC1647906Qo<C1485580oeX> LJIILJJIL(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return (InterfaceC1647906Qo) ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).LJII.LJJI().LJIILJJIL(new Predicate() { // from class: X.0avE
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                C1485580oeX userEvent = (C1485580oeX) obj;
                Intrinsics.checkNotNullParameter(userEvent, "userEvent");
                if (userEvent.LIZ == IBaseUser.Status.Login) {
                    return true;
                }
                return false;
            }
        }).LIZ(C1634230sWI.LJFF(lifecycleOwner));
    }

    @Override // X.InterfaceC18428073n
    public final void LIZIZ(Fragment fragment, AObjectS296S0100000_3 callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(FollowStateChangeEvent.class).compose(RxUtil.LIZJ(fragment)).as(C1634230sWI.LIZLLL(fragment))).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(callback, (Function1<? super C1906107Rw, Unit>) 688), 448));
    }

    @Override // X.InterfaceC18428073n
    public final Observable LJIIIIZZ(String userId, Activity activity, LiveFollowScene followScene) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(followScene, "followScene");
        UnFollowWithVerifyParams.BuilderForKt builderForKt = new UnFollowWithVerifyParams.BuilderForKt();
        builderForKt.setUserId(userId);
        UnFollowWithVerifyParams.BuilderForKt builderForKt2 = builderForKt;
        builderForKt2.setFromLabel("");
        builderForKt2.setActivity(activity);
        UnFollowWithVerifyParams.BuilderForKt builderForKt3 = builderForKt2;
        builderForKt3.setPage("live_detail");
        builderForKt3.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(followScene));
        UnFollowWithVerifyParams.BuilderForKt builderForKt4 = builderForKt3;
        builderForKt4.setScene("unfollow");
        Observable<R> map = ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).LJIIJ(builderForKt4.build()).map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(444), 27));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC18428073n
    public final Observable LJIIIZ(String userId, Activity activity, LiveFollowScene followScene) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(followScene, "followScene");
        FollowWithVerifyParams.BuilderForKt builderForKt = new FollowWithVerifyParams.BuilderForKt();
        builderForKt.setUserId(userId);
        FollowWithVerifyParams.BuilderForKt builderForKt2 = builderForKt;
        builderForKt2.setRequestId("");
        builderForKt2.setEnterLiveSource("live_detail");
        builderForKt2.setFromLabel("");
        builderForKt2.setRoomLabels("");
        FollowWithVerifyParams.BuilderForKt builderForKt3 = builderForKt2;
        builderForKt3.setActivity(activity);
        FollowWithVerifyParams.BuilderForKt builderForKt4 = builderForKt3;
        builderForKt4.setPage("live_detail");
        FollowWithVerifyParams.BuilderForKt builderForKt5 = builderForKt4;
        builderForKt5.setScene("follow");
        builderForKt5.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(followScene));
        Observable<R> map = ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).followWithRobotVerify(builderForKt5.build()).map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(441), 27));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC18428073n
    public final Single LJFF(HashMap map, String str, Long l, String str2) {
        Single<R> map2 = ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).queryUserWithParamsMap(map).map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(443), 27));
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        return map2;
    }

    @Override // X.InterfaceC18428073n
    public final Observable LIZLLL(Context context, String str, String str2, String str3, String str4, String str5, int i) {
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
        MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
        builder.setMsg(str);
        builder.setSource(str2);
        builder.setEnterFrom(str3);
        builder.setImageUrl(str4);
        builder.setFromType(i);
        builder.setActionType(str5);
        Observable<R> map = ((UserCenter) interfaceC1485280oe3LJIIIIZZ).login(context, builder.build()).map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(442), 27));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
