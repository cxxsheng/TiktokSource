package X;

import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.api.LivePaidApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19gE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21642719gE implements C14DZ {
    public final Observable LIZIZ(long j) {
        LivePaidApi.LIZ.getClass();
        IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(Live.getLiveDomain());
        Object objCreate = iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit(StringBuilderCache.release(sb)).create(LivePaidApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return ((LivePaidApi) objCreate).paidLivePingRequest(j, 1, 5L, 0L);
    }

    public final boolean LIZ(PaidLiveData paidLiveData) {
        C21642819gF c21642819gF;
        long duration;
        if (paidLiveData == null) {
            return false;
        }
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L != null && (c21642819gF = (C21642819gF) interfaceC925600a5L.getLiveSettingValue("live_paid_live_temp_watch", new C21642819gF(10, true, 300L, 0.98f, "https://p9.douyinpic.com/aweme-client-static-resource/ttlive_paid_temp_watch_portrait.webp~tplv-obj.image", "https://p9.douyinpic.com/aweme-client-static-resource/ttlive_paid_temp_watch_landscape.webp~tplv-obj.image", "https://p9.douyinpic.com/aweme-client-static-resource/ttlive_paid_live_replay_generating_new.webp~tplv-obj.image", true, false, true, true, "https://p9.douyinpic.com/aweme-client-static-resource/ttlive_replay_generating_new.webp~tplv-obj.image", false, 20L))) != null) {
            long jLIZIZ = c21642819gF.LIZIZ();
            if (paidLiveData.viewRight == 0) {
                IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) paidLiveData.castToOrNull(IMainPaidLiveData.class);
                if (iMainPaidLiveData != null) {
                    duration = iMainPaidLiveData.getDuration();
                } else {
                    duration = 0;
                }
                if (duration >= jLIZIZ) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
