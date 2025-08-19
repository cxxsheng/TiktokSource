package Y;

import X.C20231413zB;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.miniapp_api.api.MicroAppApi;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppRecordUpdateResponse;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.more.MiniAppLandingPageMoreFragment;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;

/* loaded from: classes36.dex */
public class ACallableS9S0200100_40 implements Callable {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS9S0200100_40 aCallableS9S0200100_40) throws ExecutionException {
        Integer numValueOf;
        MiniAppRecordUpdateResponse miniAppRecordUpdateResponseUpdateMiniAppCollectRecord = MicroAppApi.updateMiniAppCollectRecord(((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getAppId(), 1);
        long j = aCallableS9S0200100_40.j2;
        int i = ((MiniAppLandingPageActivity) aCallableS9S0200100_40.l1).F;
        String str = null;
        if (miniAppRecordUpdateResponseUpdateMiniAppCollectRecord != null) {
            numValueOf = Integer.valueOf(miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_code);
            str = miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_msg;
        } else {
            numValueOf = null;
        }
        C20231413zB.LJJII(j, i, "https://aweme.snssdk.com/aweme/v1/microapp/collect/update/", numValueOf, str, null, 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add to collect, appId = ");
        sb.append(((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getAppId());
        sb.append(", status code ");
        sb.append(miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_code);
        BdpLogger.i("MiniApp_ProfileBaseActivity", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS9S0200100_40 aCallableS9S0200100_40) throws ExecutionException {
        Integer numValueOf;
        MiniAppRecordUpdateResponse miniAppRecordUpdateResponseUpdateMiniAppCollectRecord = MicroAppApi.updateMiniAppCollectRecord(((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getAppId(), 2);
        long j = aCallableS9S0200100_40.j2;
        int i = ((MiniAppLandingPageActivity) aCallableS9S0200100_40.l1).F;
        String str = null;
        if (miniAppRecordUpdateResponseUpdateMiniAppCollectRecord != null) {
            numValueOf = Integer.valueOf(miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_code);
            str = miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_msg;
        } else {
            numValueOf = null;
        }
        C20231413zB.LJJII(j, i, "https://aweme.snssdk.com/aweme/v1/microapp/collect/update/", numValueOf, str, null, 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove from collect, appId = ");
        sb.append(((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getAppId());
        sb.append(", status code ");
        sb.append(miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_code);
        BdpLogger.i("MiniApp_ProfileBaseActivity", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS9S0200100_40 aCallableS9S0200100_40) {
        Integer numValueOf;
        MiniAppRecordUpdateResponse miniAppRecordUpdateResponseUpdateMiniAppRecord = MicroAppApi.updateMiniAppRecord(((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getAppId(), -1, ((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getSchema());
        long j = aCallableS9S0200100_40.j2;
        int i = ((MiniAppLandingPageActivity) aCallableS9S0200100_40.l1).F;
        String str = null;
        if (miniAppRecordUpdateResponseUpdateMiniAppRecord != null) {
            numValueOf = Integer.valueOf(miniAppRecordUpdateResponseUpdateMiniAppRecord.status_code);
            str = miniAppRecordUpdateResponseUpdateMiniAppRecord.status_msg;
        } else {
            numValueOf = null;
        }
        C20231413zB.LJJII(j, i, "https://aweme.snssdk.com/aweme/v1/microapp/record/update/", numValueOf, str, null, 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove from recent, appId = ");
        sb.append(((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getAppId());
        sb.append(", status code ");
        sb.append(miniAppRecordUpdateResponseUpdateMiniAppRecord.status_code);
        BdpLogger.i("MiniApp_ProfileBaseActivity", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS9S0200100_40 aCallableS9S0200100_40) throws ExecutionException {
        Integer numValueOf;
        MiniAppRecordUpdateResponse miniAppRecordUpdateResponseUpdateMiniAppCollectRecord = MicroAppApi.updateMiniAppCollectRecord(((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getAppId(), 2, 2);
        long j = aCallableS9S0200100_40.j2;
        int i = ((h0) aCallableS9S0200100_40.l1).i;
        String str = null;
        if (miniAppRecordUpdateResponseUpdateMiniAppCollectRecord != null) {
            numValueOf = Integer.valueOf(miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_code);
            str = miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_msg;
        } else {
            numValueOf = null;
        }
        C20231413zB.LJJII(j, i, "https://aweme.snssdk.com/aweme/v1/microapp/collect/update/", numValueOf, str, null, 2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove from collect, appId = ");
        sb.append(((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getAppId());
        sb.append(", status code ");
        sb.append(miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_code);
        BdpLogger.d("LandingPageViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS9S0200100_40 aCallableS9S0200100_40) throws ExecutionException {
        Integer numValueOf;
        MiniAppRecordUpdateResponse miniAppRecordUpdateResponseUpdateMiniAppRecord = MicroAppApi.updateMiniAppRecord(((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getAppId(), -1, ((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getSchema(), 2);
        long j = aCallableS9S0200100_40.j2;
        int i = ((h0) aCallableS9S0200100_40.l1).i;
        String str = null;
        if (miniAppRecordUpdateResponseUpdateMiniAppRecord != null) {
            numValueOf = Integer.valueOf(miniAppRecordUpdateResponseUpdateMiniAppRecord.status_code);
            str = miniAppRecordUpdateResponseUpdateMiniAppRecord.status_msg;
        } else {
            numValueOf = null;
        }
        C20231413zB.LJJII(j, i, "https://aweme.snssdk.com/aweme/v1/microapp/record/update/", numValueOf, str, null, 2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove from recent, appId = ");
        sb.append(((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getAppId());
        sb.append(", status code ");
        sb.append(miniAppRecordUpdateResponseUpdateMiniAppRecord.status_code);
        BdpLogger.d("LandingPageViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS9S0200100_40 aCallableS9S0200100_40) throws ExecutionException {
        Integer numValueOf;
        MiniAppRecordUpdateResponse miniAppRecordUpdateResponseUpdateMiniAppCollectRecord = MicroAppApi.updateMiniAppCollectRecord(((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getAppId(), 1, 2);
        long j = aCallableS9S0200100_40.j2;
        int i = ((h0) aCallableS9S0200100_40.l1).i;
        String str = null;
        if (miniAppRecordUpdateResponseUpdateMiniAppCollectRecord != null) {
            numValueOf = Integer.valueOf(miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_code);
            str = miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_msg;
        } else {
            numValueOf = null;
        }
        C20231413zB.LJJII(j, i, "https://aweme.snssdk.com/aweme/v1/microapp/collect/update/", numValueOf, str, null, 2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add to collect, appId = ");
        sb.append(((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getAppId());
        sb.append(", status code ");
        sb.append(miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_code);
        BdpLogger.d("LandingPageViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS9S0200100_40 aCallableS9S0200100_40) throws ExecutionException {
        Integer numValueOf;
        Integer numValueOf2;
        String str = null;
        if (((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getType() == -2) {
            BaseResponse baseResponseUpdateCloudGameCollectRecord = MicroAppApi.updateCloudGameCollectRecord(((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getAppId(), 1, (String) ((MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1).p.getValue(), (String) ((MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1).q.getValue());
            long j = aCallableS9S0200100_40.j2;
            int i = ((MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1).k;
            if (baseResponseUpdateCloudGameCollectRecord != null) {
                numValueOf2 = Integer.valueOf(baseResponseUpdateCloudGameCollectRecord.status_code);
                str = baseResponseUpdateCloudGameCollectRecord.status_msg;
            } else {
                numValueOf2 = null;
            }
            C20231413zB.LJJII(j, i, "https://cgp.snssdk.com/game_query/cloud_game_info/collect/edit", numValueOf2, str, null, 2);
            if (baseResponseUpdateCloudGameCollectRecord != null) {
                MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment = (MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1;
                LandingPageMiniAppInfo landingPageMiniAppInfo = (LandingPageMiniAppInfo) aCallableS9S0200100_40.l0;
                if (baseResponseUpdateCloudGameCollectRecord.status_code == 0) {
                    String str2 = miniAppLandingPageMoreFragment.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("add to collect success, appId = ");
                    sb.append(landingPageMiniAppInfo.getAppId());
                    BdpLogger.i(str2, StringBuilderCache.release(sb));
                }
            }
        } else {
            MiniAppRecordUpdateResponse miniAppRecordUpdateResponseUpdateMiniAppCollectRecord = MicroAppApi.updateMiniAppCollectRecord(((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getAppId(), 1, 2);
            long j2 = aCallableS9S0200100_40.j2;
            int i2 = ((MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1).k;
            if (miniAppRecordUpdateResponseUpdateMiniAppCollectRecord != null) {
                numValueOf = Integer.valueOf(miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_code);
                str = miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_msg;
            } else {
                numValueOf = null;
            }
            C20231413zB.LJJII(j2, i2, "https://aweme.snssdk.com/aweme/v1/microapp/collect/update/", numValueOf, str, null, 2);
            if (miniAppRecordUpdateResponseUpdateMiniAppCollectRecord != null) {
                MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment2 = (MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1;
                LandingPageMiniAppInfo landingPageMiniAppInfo2 = (LandingPageMiniAppInfo) aCallableS9S0200100_40.l0;
                if (miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_code == 0) {
                    String str3 = miniAppLandingPageMoreFragment2.c;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("add to collect success, appId = ");
                    sb2.append(landingPageMiniAppInfo2.getAppId());
                    BdpLogger.i(str3, StringBuilderCache.release(sb2));
                }
            }
        }
        C20231413zB.LJIL(((MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1).k, (LandingPageMiniAppInfo) aCallableS9S0200100_40.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS9S0200100_40 aCallableS9S0200100_40) throws ExecutionException {
        Integer numValueOf;
        Integer numValueOf2;
        String str = null;
        if (((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getType() == -2) {
            BaseResponse baseResponseUpdateCloudGameCollectRecord = MicroAppApi.updateCloudGameCollectRecord(((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getAppId(), 2, (String) ((MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1).p.getValue(), (String) ((MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1).q.getValue());
            long j = aCallableS9S0200100_40.j2;
            int i = ((MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1).k;
            if (baseResponseUpdateCloudGameCollectRecord != null) {
                numValueOf2 = Integer.valueOf(baseResponseUpdateCloudGameCollectRecord.status_code);
                str = baseResponseUpdateCloudGameCollectRecord.status_msg;
            } else {
                numValueOf2 = null;
            }
            C20231413zB.LJJII(j, i, "https://cgp.snssdk.com/game_query/cloud_game_info/collect/edit", numValueOf2, str, null, 2);
            if (baseResponseUpdateCloudGameCollectRecord != null) {
                MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment = (MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1;
                LandingPageMiniAppInfo landingPageMiniAppInfo = (LandingPageMiniAppInfo) aCallableS9S0200100_40.l0;
                if (baseResponseUpdateCloudGameCollectRecord.status_code == 0) {
                    String str2 = miniAppLandingPageMoreFragment.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("remove from collect success, appId = ");
                    sb.append(landingPageMiniAppInfo.getAppId());
                    BdpLogger.i(str2, StringBuilderCache.release(sb));
                }
            }
        } else {
            MiniAppRecordUpdateResponse miniAppRecordUpdateResponseUpdateMiniAppCollectRecord = MicroAppApi.updateMiniAppCollectRecord(((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getAppId(), 2, 2);
            long j2 = aCallableS9S0200100_40.j2;
            int i2 = ((MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1).k;
            if (miniAppRecordUpdateResponseUpdateMiniAppCollectRecord != null) {
                numValueOf = Integer.valueOf(miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_code);
                str = miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_msg;
            } else {
                numValueOf = null;
            }
            C20231413zB.LJJII(j2, i2, "https://aweme.snssdk.com/aweme/v1/microapp/collect/update/", numValueOf, str, null, 2);
            if (miniAppRecordUpdateResponseUpdateMiniAppCollectRecord != null) {
                MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment2 = (MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1;
                LandingPageMiniAppInfo landingPageMiniAppInfo2 = (LandingPageMiniAppInfo) aCallableS9S0200100_40.l0;
                if (miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_code == 0) {
                    String str3 = miniAppLandingPageMoreFragment2.c;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("remove from collect success, appId = ");
                    sb2.append(landingPageMiniAppInfo2.getAppId());
                    BdpLogger.i(str3, StringBuilderCache.release(sb2));
                }
            }
        }
        MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment3 = (MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1;
        C20231413zB.LJIJJLI(miniAppLandingPageMoreFragment3.k, (LandingPageMiniAppInfo) aCallableS9S0200100_40.l0, miniAppLandingPageMoreFragment3.n);
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS9S0200100_40 aCallableS9S0200100_40) throws ExecutionException {
        Integer numValueOf;
        String str;
        Integer numValueOf2;
        String str2;
        if (((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getType() == -2) {
            BaseResponse baseResponseUpdateCloudGameRecord = MicroAppApi.updateCloudGameRecord(((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getAppId(), 1, (String) ((MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1).p.getValue(), (String) ((MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1).q.getValue());
            long j = aCallableS9S0200100_40.j2;
            int i = ((MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1).k;
            if (baseResponseUpdateCloudGameRecord != null) {
                numValueOf2 = Integer.valueOf(baseResponseUpdateCloudGameRecord.status_code);
                str2 = baseResponseUpdateCloudGameRecord.status_msg;
            } else {
                numValueOf2 = null;
                str2 = null;
            }
            C20231413zB.LJJII(j, i, "https://cgp.snssdk.com/game_query/user/game_use_history/edit/", numValueOf2, str2, null, 2);
            if (baseResponseUpdateCloudGameRecord == null) {
                return null;
            }
            MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment = (MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1;
            LandingPageMiniAppInfo landingPageMiniAppInfo = (LandingPageMiniAppInfo) aCallableS9S0200100_40.l0;
            if (baseResponseUpdateCloudGameRecord.status_code == 0) {
                String str3 = miniAppLandingPageMoreFragment.c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove from recent success, appId = ");
                sb.append(landingPageMiniAppInfo.getAppId());
                BdpLogger.i(str3, StringBuilderCache.release(sb));
            }
            return Unit.INSTANCE;
        }
        MiniAppRecordUpdateResponse miniAppRecordUpdateResponseUpdateMiniAppRecord = MicroAppApi.updateMiniAppRecord(((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getAppId(), -1, ((LandingPageMiniAppInfo) aCallableS9S0200100_40.l0).getSchema(), 2);
        long j2 = aCallableS9S0200100_40.j2;
        int i2 = ((MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1).k;
        if (miniAppRecordUpdateResponseUpdateMiniAppRecord != null) {
            numValueOf = Integer.valueOf(miniAppRecordUpdateResponseUpdateMiniAppRecord.status_code);
            str = miniAppRecordUpdateResponseUpdateMiniAppRecord.status_msg;
        } else {
            numValueOf = null;
            str = null;
        }
        C20231413zB.LJJII(j2, i2, "https://aweme.snssdk.com/aweme/v1/microapp/record/update/", numValueOf, str, null, 2);
        if (miniAppRecordUpdateResponseUpdateMiniAppRecord == null) {
            return null;
        }
        MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment2 = (MiniAppLandingPageMoreFragment) aCallableS9S0200100_40.l1;
        LandingPageMiniAppInfo landingPageMiniAppInfo2 = (LandingPageMiniAppInfo) aCallableS9S0200100_40.l0;
        if (miniAppRecordUpdateResponseUpdateMiniAppRecord.status_code == 0) {
            String str4 = miniAppLandingPageMoreFragment2.c;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("remove from recent success, appId = ");
            sb2.append(landingPageMiniAppInfo2.getAppId());
            BdpLogger.i(str4, StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public ACallableS9S0200100_40(Object obj, long j, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j2 = j;
        this.l1 = obj2;
    }
}
