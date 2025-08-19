package X;

import Y.AConsumerS92S0100000_4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.api.ILiveAppointApi;
import com.ss.android.ugc.aweme.live.model.appoint.LiveCancelAppointmentResp;
import com.ss.android.ugc.aweme.live.model.appoint.LiveMakeAppointmentResp;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aTW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940590aTW {
    public static final /* synthetic */ int LIZIZ = 0;
    public final ILiveAppointApi LIZ;

    public C940590aTW() {
        IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(Live.getLiveDomain());
        Object objCreate = iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit(StringBuilderCache.release(sb)).create(ILiveAppointApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.LIZ = (ILiveAppointApi) objCreate;
    }

    public final void LIZ(long j, Consumer<LiveCancelAppointmentResp> consumer, Consumer<Throwable> consumer2) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.LIZ.cancelLiveAppointment(j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(consumer, new AConsumerS92S0100000_4(consumer2, 19));
    }

    public final void LIZIZ(long j, Consumer<LiveMakeAppointmentResp> consumer, Consumer<Throwable> consumer2) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.LIZ.makeLiveAppointment(j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(consumer, new AConsumerS92S0100000_4(consumer2, 20));
    }
}
