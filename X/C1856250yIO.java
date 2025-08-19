package X;

import Y.AConsumerS123S0100000_36;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.ChatSettingManager;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yIO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856250yIO {
    public static void LIZ() {
        if (ChatSettingManager.LJIIIIZZ && C1754050vdY.LJ().LJIIIIZZ().LJI()) {
            ChatPermission chatPermissionLJIIIIZZ = C1754050vdY.LJ().LJIIIIZZ();
            Intrinsics.checkNotNullExpressionValue(chatPermissionLJIIIIZZ, "getChatPermission(...)");
            chatPermissionLJIIIIZZ.LJIIJ(false);
            chatPermissionLJIIIIZZ.LJIIJJI(false);
            chatPermissionLJIIIIZZ.LJIIIIZZ(true);
            chatPermissionLJIIIIZZ.LJII(false);
            Observable<BaseResponse> observableLIZIZ = PlatformAbility.LIZIZ.getSettings().LIZIZ(chatPermissionLJIIIIZZ);
            if (observableLIZIZ != null) {
                observableLIZIZ.observeOn(AndroidSchedulers.mainThread()).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS918S0100000_34(chatPermissionLJIIIIZZ, 849), 57), new AConsumerS123S0100000_36((Function1) AFLambdaS383S0000000_25.get$arr$(414), 57));
            }
        }
    }
}
