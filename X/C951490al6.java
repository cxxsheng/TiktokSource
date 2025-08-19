package X;

import X.C04YG;
import X.InterfaceC1162204Zt;
import Y.AConsumerS109S0100000_22;
import Y.AFunctionS455S0100000_22;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.data.GroupPhotoJumpDetail;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.share.ILiveMiddlewareShareService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function3;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0al6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951490al6 {
    public static Disposable LIZ(FragmentManager fragmentManager, GroupPhotoJumpDetail groupPhotoDetail, final DataCenter dataCenter) {
        IImageModel avatarThumb;
        Observable observableOnErrorReturn;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        Intrinsics.checkNotNullParameter(groupPhotoDetail, "groupPhotoDetail");
        Observable observableOnErrorReturn2 = LiveImageUtils.LJIIJ(groupPhotoDetail.groupPhoto).subscribeOn(Schedulers.io()).map(new AFunctionS455S0100000_22(AFLambdaS369S0000000_15.get$arr$(92), 1)).onErrorReturn(new AFunctionS455S0100000_22(AFLambdaS380S0000000_22.get$arr$(59), 1));
        Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn2, "onErrorReturn(...)");
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
            avatarThumb = currentUser.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        Observable observableOnErrorReturn3 = LiveImageUtils.LJIIJ(avatarThumb).subscribeOn(Schedulers.io()).map(new AFunctionS455S0100000_22(AFLambdaS369S0000000_15.get$arr$(91), 1)).onErrorReturn(new AFunctionS455S0100000_22(AFLambdaS380S0000000_22.get$arr$(58), 1));
        Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn3, "onErrorReturn(...)");
        if (new SSettingKey<Boolean>() { // from class: X.0Oqv
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            ALogger.i("GroupPhotoDialogLauncher", "flavor is hotsoon, don't load qr code");
            observableOnErrorReturn = Observable.just(C1443580nYn.LIZ);
            Intrinsics.checkNotNull(observableOnErrorReturn);
        } else {
            observableOnErrorReturn = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.live.room.share.summersinging.GroupPhotoDialogLauncher$showGroupPhotoDialog$qrCode$1
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<ImageModel> emitter) {
                    InterfaceC1162204Zt<Room> room;
                    Room value;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    ILiveMiddlewareShareService iLiveMiddlewareShareService = (ILiveMiddlewareShareService) ServiceManager.LJIIJ(ILiveShareService.class);
                    long id = 0;
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
                    if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                        id = value.getId();
                    }
                    iLiveMiddlewareShareService.getQrCodeInfo(5, String.valueOf(id), new ALambdaS887S0100000_3(emitter, (ObservableEmitter<ImageModel>) 137));
                }
            }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(Schedulers.io()).flatMap(new AFunctionS455S0100000_22(AFLambdaS355S0000000_3.get$arr$(60), 1)).map(new AFunctionS455S0100000_22(AFLambdaS369S0000000_15.get$arr$(93), 1)).onErrorReturn(new AFunctionS455S0100000_22(AFLambdaS380S0000000_22.get$arr$(60), 1));
            Intrinsics.checkNotNull(observableOnErrorReturn);
        }
        Disposable disposableSubscribe = Observable.zip(observableOnErrorReturn2, observableOnErrorReturn3, observableOnErrorReturn, new Function3() { // from class: X.1Det
            @Override // io.reactivex.functions.Function3
            public final Object apply(Object obj, Object obj2, Object obj3) {
                AbstractC1443570nYm t1 = (AbstractC1443570nYm) obj;
                AbstractC1443570nYm t2 = (AbstractC1443570nYm) obj2;
                AbstractC1443570nYm t3 = (AbstractC1443570nYm) obj3;
                Intrinsics.checkNotNullParameter(t1, "t1");
                Intrinsics.checkNotNullParameter(t2, "t2");
                Intrinsics.checkNotNullParameter(t3, "t3");
                return new C951510al8((Bitmap) C1579790r6U.LIZIZ(t1), (Bitmap) C1579790r6U.LIZIZ(t2), (Bitmap) C1579790r6U.LIZIZ(t3));
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).onErrorReturnItem(new C951510al8(null, null, null)).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS245S0300000_22(fragmentManager, groupPhotoDetail, dataCenter, 11), 41));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
