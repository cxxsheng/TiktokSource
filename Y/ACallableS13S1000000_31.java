package Y;

import X.C1525850phU;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.worker.AnnieXJSWorkerManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.miniapp.anchor.AnchorApi;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse;
import com.ss.android.ugc.aweme.profile.api.CollegeApiManager;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.socialnotice.fans.FollowRequestApiManager;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class ACallableS13S1000000_31 implements Callable {
    public final int $t;
    public String s0;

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
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS13S1000000_31 aCallableS13S1000000_31) {
        return GsonProtectorUtils.fromJson(new Gson(), aCallableS13S1000000_31.s0, PoiAwemeFeedResponse.class);
    }

    public static final Object call$3(ACallableS13S1000000_31 aCallableS13S1000000_31) {
        return GsonProtectorUtils.fromJson(new Gson(), aCallableS13S1000000_31.s0, PoiAwemeFeedResponse.class);
    }

    public static final Object call$4(ACallableS13S1000000_31 aCallableS13S1000000_31) {
        try {
            return CollegeApiManager.LIZ.searchCollege(aCallableS13S1000000_31.s0).get();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.api.CollegeApiManager$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return e;
        }
    }

    public static final Object call$0(ACallableS13S1000000_31 aCallableS13S1000000_31) {
        AnnieXJSWorkerManager annieXJSWorkerManager = AnnieXJSWorkerManager.LIZ;
        Uri uri = Uri.parse(aCallableS13S1000000_31.s0);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
        String strLIZLLL = AnnieXJSWorkerManager.LIZLLL(String.valueOf(C1525850phU.LIZIZ(uri)));
        HashMap map = new HashMap();
        map.put("current_page_url", strLIZLLL);
        Event event = new Event("page_destroy", System.currentTimeMillis(), null);
        event.setMapParams(map);
        EventCenter.enqueueEvent(event);
        AnnieXJSWorkerManager.LJIIIIZZ("page_destroy", map);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS13S1000000_31 aCallableS13S1000000_31) {
        SchemaInfo.Builder builder = new SchemaInfo.Builder(aCallableS13S1000000_31.s0);
        builder.scene(MicroConstants.Scene.AD);
        builder.bdpLogLocation("ad_40002");
        builder.bdpLogLaunchFrom("ad");
        MiniAppServiceProxy.inst().getService().preloadMiniApp(builder.build().toSchema());
        return null;
    }

    public static final Object call$5(ACallableS13S1000000_31 aCallableS13S1000000_31) {
        try {
            return FollowRequestApiManager.LIZ.rejectRequest(aCallableS13S1000000_31.s0).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.fan2.FollowRequestApiManager$2", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw RetrofitService.createIRetrofitServicebyMonsterPlugin(false).propagateCompatibleException(e);
        }
    }

    public static final Object call$6(ACallableS13S1000000_31 aCallableS13S1000000_31) {
        try {
            return ((AnchorApi.RealApi) AnchorApi.LIZ.create(AnchorApi.RealApi.class)).fetchRecommendAnchorList(aCallableS13S1000000_31.s0).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.an.AnchorApi", "fetchRecommendAnchorList", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw AnchorApi.LIZIZ.propagateCompatibleException(e);
        }
    }

    public ACallableS13S1000000_31(String str, int i) {
        this.$t = i;
        switch (i) {
            case 0:
            case 2:
            case 3:
            case 4:
            case 5:
                this.s0 = str;
                break;
            case 1:
            default:
                this.s0 = str;
                break;
        }
    }
}
