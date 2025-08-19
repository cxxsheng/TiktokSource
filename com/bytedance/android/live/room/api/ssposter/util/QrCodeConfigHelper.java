package com.bytedance.android.live.room.api.ssposter.util;

import X.C1484750odC;
import X.C1637570sbg;
import X.C1820006xn;
import X.C941030aUE;
import X.C945080aal;
import Y.AConsumerS94S0100000_6;
import android.graphics.Bitmap;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.api.ssposter.api.LivePosterApi;
import com.bytedance.android.live.room.api.ssposter.api.PosterResponse;
import com.bytedance.android.livesdk.utils.SPHelper;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public final class QrCodeConfigHelper {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final C1484750odC LIZ() {
        String string = SPHelper.getSp().getString("live.pref.SHARE_PANEL_CONFIG", "");
        if (string != null && !StringsKt__StringsKt.isBlank(string)) {
            return (C1484750odC) JsonUtil.parse(string, C1484750odC.class);
        }
        ALogger.i("QrCodeConfig", "cache map is null");
        return null;
    }

    public static boolean LIZIZ(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final Disposable LIZJ(HashMap<String, String> requestParas, Function1<? super PosterResponse, Unit> function1, Function1<? super Throwable, Unit> onFail) {
        Intrinsics.checkNotNullParameter(requestParas, "requestParas");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        Observable<C941030aUE<PosterResponse>> observableTimeout = ((LivePosterApi) LiveClient.get().getService(LivePosterApi.class)).queryLivePoster(requestParas).timeout(C1820006xn.LIZ.getValue().intValue(), TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableTimeout.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(function1, (Function1<? super RoomCreateInfo, Unit>) 529), 291), new AConsumerS94S0100000_6((Function1) new ALambdaS886S0100000_2(onFail, (Function1<? super Bitmap, Unit>) 54), 291));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
