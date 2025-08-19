package Y;

import X.C09H3;
import X.C0G5K;
import X.C1294110jfi;
import X.C19343610fH;
import X.C423130Gbk;
import android.content.Context;
import android.os.Build;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.api.FlashMobCollectListApi;
import com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendList;
import com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendListApi;
import com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService;
import io.reactivex.Observable;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ACallableS0S0001100_9 implements Callable {
    public final int $t;
    public int i0;
    public long j1;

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

    public static final Object call$0(ACallableS0S0001100_9 aCallableS0S0001100_9) {
        return ((FlashMobCollectListApi) C09H3.LIZ(FlashMobCollectListApi.class)).getCollectList(aCallableS0S0001100_9.j1, aCallableS0S0001100_9.i0).get();
    }

    public static final Object call$1(ACallableS0S0001100_9 aCallableS0S0001100_9) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("background_duration", aCallableS0S0001100_9.j1);
        eventMapBuilderNewBuilder.appendParam("background_type", aCallableS0S0001100_9.i0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_background", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.component.FeedOptComponentMob", "com.ss.android.ugc.aweme.feed.component.FeedOptComponentMob$mobBackgroundTime$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS0S0001100_9 aCallableS0S0001100_9) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("background_duration", aCallableS0S0001100_9.j1);
        eventMapBuilderNewBuilder.appendParam("background_type", aCallableS0S0001100_9.i0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("warm_boot_highest_score_switch_back", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.component.FeedOptComponentMob", "com.ss.android.ugc.aweme.feed.component.FeedOptComponentMob$mobHighestScoreSwitchEvent$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS0S0001100_9 aCallableS0S0001100_9) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("background_duration", aCallableS0S0001100_9.j1);
        eventMapBuilderNewBuilder.appendParam("background_type", aCallableS0S0001100_9.i0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("warm_boot_switch_back", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.component.FeedOptComponentMob", "com.ss.android.ugc.aweme.feed.component.FeedOptComponentMob$mobSwitchEvent$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS0S0001100_9 aCallableS0S0001100_9) {
        RemovedFriendListApi.LIZ.getClass();
        ListenableFuture<RemovedFriendList> removedFriendList = C0G5K.LIZIZ.getRemovedFriendList(aCallableS0S0001100_9.i0, Long.valueOf(aCallableS0S0001100_9.j1), Integer.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ()), Integer.valueOf(C1294110jfi.LIZIZ()));
        if (removedFriendList != null) {
            return removedFriendList.get();
        }
        return null;
    }

    public static final Object call$5(ACallableS0S0001100_9 aCallableS0S0001100_9) {
        Observable<C423130Gbk> observableRequestMergedCollectionTemplateList;
        Future<C423130Gbk> future;
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("unified_template_anchor_and_favorite_data", Boolean.TRUE));
        IToolsTemplateService iToolsTemplateService = (IToolsTemplateService) ServiceManagerExt.getOrNull(IToolsTemplateService.class);
        if (iToolsTemplateService != null && (observableRequestMergedCollectionTemplateList = iToolsTemplateService.requestMergedCollectionTemplateList(aCallableS0S0001100_9.i0, aCallableS0S0001100_9.j1, 10, mapMutableMapOf)) != null && (future = observableRequestMergedCollectionTemplateList.toFuture()) != null) {
            return future.get();
        }
        return null;
    }

    public static final Object call$6(ACallableS0S0001100_9 aCallableS0S0001100_9) throws JSONException {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        int screenWidth = ScreenUtils.getScreenWidth(applicationContext);
        int screenHeight = ScreenUtils.getScreenHeight(applicationContext);
        int iMin = Math.min(screenWidth, screenHeight);
        int iMax = Math.max(screenWidth, screenHeight);
        double dSqrt = Math.sqrt(Math.pow(iMin / applicationContext.getResources().getDisplayMetrics().xdpi, 2.0d) + Math.pow(iMax / applicationContext.getResources().getDisplayMetrics().ydpi, 2.0d));
        JSONObject jSONObject = new JSONObject();
        int i = aCallableS0S0001100_9.i0;
        long j = aCallableS0S0001100_9.j1;
        jSONObject.put("device_model", Build.MODEL);
        jSONObject.put("device_brand", Build.BRAND);
        jSONObject.put("screen_width_px", iMin);
        jSONObject.put("screen_height_px", iMax);
        float f = iMin;
        jSONObject.put("screen_width_dp", DuxUnitExtensionKt.LIZLLL(applicationContext, f));
        float f2 = iMax;
        jSONObject.put("screen_height_dp", DuxUnitExtensionKt.LIZLLL(applicationContext, f2));
        jSONObject.put("screen_aspect_ratio", Float.valueOf(f / f2));
        jSONObject.put("screen_inch", dSqrt);
        jSONObject.put("density", Float.valueOf(applicationContext.getResources().getDisplayMetrics().density));
        jSONObject.put("get_value_type", i);
        jSONObject.put("reflect_time", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("fold_mob_device_info", jSONObject, "com.ss.android.ugc.aweme.pad_impl.fold.mob.FoldCommonMobHelper", "com.ss.android.ugc.aweme.pad_impl.fold.mob.FoldCommonMobHelper$mobFoldDeviceInfo$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACallableS0S0001100_9(long r3, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            int r5 = 2 - r5
            if (r5 == 0) goto L11
            r1 = r2
            r0 = 10
            r1.i0 = r0
            r1.j1 = r3
        Ld:
            r1.<init>()
            return
        L11:
            r1 = r2
            r1.j1 = r3
            r0 = 1
            r1.i0 = r0
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS0S0001100_9.<init>(long, int):void");
    }

    public ACallableS0S0001100_9(int i, long j, int i2) {
        this.$t = i2;
        this.i0 = i;
        this.j1 = j;
    }
}
