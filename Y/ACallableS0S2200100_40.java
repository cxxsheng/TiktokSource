package Y;

import X.C20231413zB;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.miniapp_api.api.MicroAppApi;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;

/* loaded from: classes36.dex */
public class ACallableS0S2200100_40 implements Callable {
    public final int $t;
    public long j4;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S2200100_40 aCallableS0S2200100_40) throws ExecutionException {
        Integer numValueOf;
        BaseResponse baseResponseUpdateCloudGameCollectRecord = MicroAppApi.updateCloudGameCollectRecord(((LandingPageMiniAppInfo) aCallableS0S2200100_40.l2).getAppId(), 2, aCallableS0S2200100_40.s0, aCallableS0S2200100_40.s1);
        long j = aCallableS0S2200100_40.j4;
        int i = ((h0) aCallableS0S2200100_40.l3).i;
        String str = null;
        if (baseResponseUpdateCloudGameCollectRecord != null) {
            numValueOf = Integer.valueOf(baseResponseUpdateCloudGameCollectRecord.status_code);
            str = baseResponseUpdateCloudGameCollectRecord.status_msg;
        } else {
            numValueOf = null;
        }
        C20231413zB.LJJII(j, i, "https://cgp.snssdk.com/game_query/cloud_game_info/collect/edit", numValueOf, str, null, 2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove from collect, appId = ");
        sb.append(((LandingPageMiniAppInfo) aCallableS0S2200100_40.l2).getAppId());
        sb.append(", status code ");
        sb.append(baseResponseUpdateCloudGameCollectRecord.status_code);
        BdpLogger.d("LandingPageViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS0S2200100_40 aCallableS0S2200100_40) throws ExecutionException {
        Integer numValueOf;
        BaseResponse baseResponseUpdateCloudGameRecord = MicroAppApi.updateCloudGameRecord(((LandingPageMiniAppInfo) aCallableS0S2200100_40.l2).getAppId(), 1, aCallableS0S2200100_40.s0, aCallableS0S2200100_40.s1);
        long j = aCallableS0S2200100_40.j4;
        int i = ((h0) aCallableS0S2200100_40.l3).i;
        String str = null;
        if (baseResponseUpdateCloudGameRecord != null) {
            numValueOf = Integer.valueOf(baseResponseUpdateCloudGameRecord.status_code);
            str = baseResponseUpdateCloudGameRecord.status_msg;
        } else {
            numValueOf = null;
        }
        C20231413zB.LJJII(j, i, "https://cgp.snssdk.com/game_query/user/game_use_history/edit/", numValueOf, str, null, 2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove from recent, appId = ");
        sb.append(((LandingPageMiniAppInfo) aCallableS0S2200100_40.l2).getAppId());
        sb.append(", status code ");
        sb.append(baseResponseUpdateCloudGameRecord.status_code);
        BdpLogger.d("LandingPageViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS0S2200100_40 aCallableS0S2200100_40) throws ExecutionException {
        Integer numValueOf;
        BaseResponse baseResponseUpdateCloudGameCollectRecord = MicroAppApi.updateCloudGameCollectRecord(((LandingPageMiniAppInfo) aCallableS0S2200100_40.l2).getAppId(), 1, aCallableS0S2200100_40.s0, aCallableS0S2200100_40.s1);
        long j = aCallableS0S2200100_40.j4;
        int i = ((h0) aCallableS0S2200100_40.l3).i;
        String str = null;
        if (baseResponseUpdateCloudGameCollectRecord != null) {
            numValueOf = Integer.valueOf(baseResponseUpdateCloudGameCollectRecord.status_code);
            str = baseResponseUpdateCloudGameCollectRecord.status_msg;
        } else {
            numValueOf = null;
        }
        C20231413zB.LJJII(j, i, "https://cgp.snssdk.com/game_query/cloud_game_info/collect/edit", numValueOf, str, null, 2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add from collect, appId = ");
        sb.append(((LandingPageMiniAppInfo) aCallableS0S2200100_40.l2).getAppId());
        sb.append(", status code ");
        sb.append(baseResponseUpdateCloudGameCollectRecord.status_code);
        BdpLogger.d("LandingPageViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public ACallableS0S2200100_40(LandingPageMiniAppInfo landingPageMiniAppInfo, String str, String str2, long j, h0 h0Var, int i) {
        this.$t = i;
        this.l2 = landingPageMiniAppInfo;
        this.s0 = str;
        this.s1 = str2;
        this.j4 = j;
        this.l3 = h0Var;
    }
}
