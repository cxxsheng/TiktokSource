package com.bytedance.android.live.broadcast.refactoring;

import X.C1637570sbg;
import X.C907650ZcO;
import X.C945080aal;
import X.InterfaceC1485280oe3;
import X.InterfaceC639450Ovs;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS226S0300000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveStreamHelper {
    public static Disposable LIZ;

    public static void LIZ(Context context, InterfaceC639450Ovs interfaceC639450Ovs) {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        ImageModel avatarMedium;
        Intrinsics.checkNotNullParameter(context, "context");
        if (interfaceC639450Ovs == null) {
            return;
        }
        C907650ZcO value = LiveInfraSettingKeys.LIVE_BROADCAST_PAUSE_NEW_STYLE.getValue();
        if (value.LIZ() && !TextUtils.isEmpty(value.LIZIZ()) && !TextUtils.isEmpty(value.LIZLLL())) {
            avatarMedium = new ImageModel(null, CollectionsKt__CollectionsKt.mutableListOf(value.LIZLLL()));
        } else {
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && interfaceC1485280oe3User.getCurrentUser() != null) {
                avatarMedium = iUserService.user().getCurrentUser().getAvatarMedium();
                if (avatarMedium == null) {
                    String avatarUrl = iUserService.user().getCurrentUser().getAvatarUrl();
                    if (!TextUtils.isEmpty(avatarUrl)) {
                        ArrayList arrayList = new ArrayList();
                        Intrinsics.checkNotNull(avatarUrl);
                        arrayList.add(avatarUrl);
                        avatarMedium = new ImageModel(null, arrayList);
                    } else {
                        return;
                    }
                } else if (avatarMedium == null) {
                    return;
                }
            } else {
                return;
            }
        }
        Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(avatarMedium);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        LIZ = observableLJIIJ.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS226S0300000_3(value, interfaceC639450Ovs, context, 1), 8), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(12), 8));
    }
}
