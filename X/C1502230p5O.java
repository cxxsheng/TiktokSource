package X;

import Y.AConsumerS118S0100000_31;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.shortvideo.util.HotSpotTagApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p5O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1502230p5O {
    public final HotSpotTagApi LIZ = (HotSpotTagApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(HotSpotTagApi.class);

    public final void LIZ(String zipUrl, InterfaceC1502240p5P view) {
        Intrinsics.checkNotNullParameter(zipUrl, "zipUrl");
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.getAllSpots(zipUrl, "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS118S0100000_31(view, 30), new AConsumerS118S0100000_31(view, 31));
    }
}
