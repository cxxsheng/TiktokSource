package com.bytedance.android.live.liveinteract.widget.widget;

import X.C0C57;
import X.C1631590sS2;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C309360Bxj;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC312190C5m;
import X.InterfaceC312250C5s;
import X.InterfaceC918970Zue;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.setting.CoreSettingUtil;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.UserType;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerFollowStrongGuideContent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkUserFollowGuideDialog extends CommonBottomDialog {
    public final InterfaceC312190C5m dismissCallback;
    public String identityText;
    public final LifecycleOwner lifecycleOwner;
    public final InterfaceC312250C5s linkUserFollowGuideCallback;
    public final ILinkerFollowStrongGuideContent linkerFollowStringGuideContent;
    public CompositeDisposable mCompositeDisposable;
    public final int mTimeDown;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39f9;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        ((C0C57) this.dismissCallback).n = false;
        this.mCompositeDisposable.dispose();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
        }
    }

    private final void autoDismiss() {
        this.mCompositeDisposable.add(C1631590sS2.LIZLLL(1L, TimeUnit.SECONDS).take(this.mTimeDown).map(new AFunctionS440S0100000_6((Function1) new ALambdaS890S0100000_6(this, 441), 21)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 442), 214)));
    }

    private final void logFollow() {
        String idString;
        String str;
        HashMap map = new HashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), null, map);
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), map);
        TalkRoomLogUtils.LLIIIILZ(this.linkerFollowStringGuideContent.getFromUserType(), map);
        IBaseUser user = this.linkerFollowStringGuideContent.getUser();
        if (user == null || (idString = user.getIdString()) == null) {
            idString = "";
        }
        map.put("to_user_id", idString);
        map.put("request_page", "link_user_popup");
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI = C309360Bxj.LJIIJ().LJI();
        if (interfaceC1162204ZtLJI != null && interfaceC1162204ZtLJI.getValue().booleanValue()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("if_clear_mode", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_follow", map, IRoom.class);
    }

    private final void bind() {
        IImageModel avatarThumb;
        String nickName;
        if (this.linkerFollowStringGuideContent.getFromUserType() == UserType.ANCHOR.getValue()) {
            String string = getContext().getString(R.string.__res_0x7f119aa2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.identityText = string;
        } else if (this.linkerFollowStringGuideContent.getFromUserType() == UserType.AUDIENCE.getValue()) {
            String string2 = getContext().getString(R.string.__res_0x7f119ac3);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.identityText = string2;
        }
        ImageView imageView = (ImageView) findViewById(R.id.iv_avatar);
        IBaseUser user = this.linkerFollowStringGuideContent.getUser();
        String str = null;
        if (user != null) {
            avatarThumb = user.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        ImageUtil.LJIIL(imageView, avatarThumb);
        TextView textView = (TextView) findViewById(R.id._3ip_res_0x7f0abfb6);
        IBaseUser user2 = this.linkerFollowStringGuideContent.getUser();
        if (user2 != null) {
            nickName = user2.getNickName();
        } else {
            nickName = null;
        }
        textView.setText(nickName);
        TextView textView2 = (TextView) findViewById(R.id._2f__res_0x7f0ab906);
        String str2 = this.identityText;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("identityText");
        } else {
            str = str2;
        }
        textView2.setText(str);
    }

    public final void onClickFollow() {
        String idString;
        String secUid;
        IBaseUser user;
        IBaseUser user2;
        if (!((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isLogin()) {
            IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
            Context context = getContext();
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(CoreSettingUtil.getLoginPromptForFollow());
            builder.setImageUrl(CoreSettingUtil.getLoginImageForFollow());
            builder.setEnterFrom("live_detail");
            builder.setActionType("follow");
            builder.setSource("live");
            builder.setFromType(1);
            iMiddlewareUserCenterUser.login(context, builder.build()).subscribe(new LiveEmptyObserver());
            return;
        }
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null) {
            long roomId = currentRoom.getRoomId();
            IMiddlewareUserCenter iMiddlewareUserCenterUser2 = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
            FollowParams.BuilderForKt builderForKt = new FollowParams.BuilderForKt();
            ILinkerFollowStrongGuideContent iLinkerFollowStrongGuideContent = this.linkerFollowStringGuideContent;
            if (iLinkerFollowStrongGuideContent != null && (user2 = iLinkerFollowStrongGuideContent.getUser()) != null) {
                idString = user2.getIdString();
            } else {
                idString = null;
            }
            builderForKt.setUserId(idString);
            ILinkerFollowStrongGuideContent iLinkerFollowStrongGuideContent2 = this.linkerFollowStringGuideContent;
            if (iLinkerFollowStrongGuideContent2 == null || (user = iLinkerFollowStrongGuideContent2.getUser()) == null || (secUid = user.getSecUid()) == null) {
                secUid = "";
            }
            builderForKt.setSecUserId(secUid);
            FollowParams.BuilderForKt builderForKt2 = builderForKt;
            builderForKt2.setRoomId(roomId);
            builderForKt2.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.FOLLOW_BACK));
            Observable<? extends IFollowPair> observableFollow = iMiddlewareUserCenterUser2.follow(builderForKt2.build());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            ((InterfaceC918970Zue) observableFollow.compose(new C945080aal()).as(C1634230sWI.LJFF(this.lifecycleOwner))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 443), 214), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 444), 214));
        }
        logFollow();
        dismiss();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ch8), new ACListenerS40S0100000_2(this, 433));
        bind();
        autoDismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkUserFollowGuideDialog(Context context, LifecycleOwner lifecycleOwner, ILinkerFollowStrongGuideContent linkerFollowStringGuideContent, InterfaceC312250C5s linkUserFollowGuideCallback, InterfaceC312190C5m dismissCallback) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(linkerFollowStringGuideContent, "linkerFollowStringGuideContent");
        Intrinsics.checkNotNullParameter(linkUserFollowGuideCallback, "linkUserFollowGuideCallback");
        Intrinsics.checkNotNullParameter(dismissCallback, "dismissCallback");
        this.lifecycleOwner = lifecycleOwner;
        this.linkerFollowStringGuideContent = linkerFollowStringGuideContent;
        this.linkUserFollowGuideCallback = linkUserFollowGuideCallback;
        this.dismissCallback = dismissCallback;
        this.mTimeDown = 10;
        this.mCompositeDisposable = new CompositeDisposable();
    }
}
