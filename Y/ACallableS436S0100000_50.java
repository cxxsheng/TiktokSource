package Y;

import X.C1522770pcW;
import X.C1G9T;
import X.C1GEU;
import X.C2310841FQp;
import X.C2333821GGz;
import X.C605002Hl;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.liveinit.LiveInitExecutor;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.ug.legacy.bargain.BargainCountdownTaskManager;
import com.bytedance.android.ug.legacy.bargain.BargainServiceImpl;
import com.bytedance.ies.ugc.aweme.cube.experiments.CubeSettings;
import com.bytedance.ies.ugc.aweme.cube.mob.PoiLynxKitReportInfo;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class ACallableS436S0100000_50 implements Callable {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object call$5(ACallableS436S0100000_50 aCallableS436S0100000_50) {
        return ((Function0) aCallableS436S0100000_50.l0).invoke();
    }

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

    public static final Object call$1(ACallableS436S0100000_50 aCallableS436S0100000_50) {
        LiveInitExecutor.INSTANCE.initUnit((AbsLiveInitUnit) aCallableS436S0100000_50.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS436S0100000_50 aCallableS436S0100000_50) {
        ((C2333821GGz) aCallableS436S0100000_50.l0).LIZ.clear();
        return null;
    }

    public static final Object call$7(ACallableS436S0100000_50 aCallableS436S0100000_50) {
        ((C2310841FQp) aCallableS436S0100000_50.l0).LIZLLL();
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS436S0100000_50 aCallableS436S0100000_50) {
        BargainServiceImpl bargainServiceImpl = (BargainServiceImpl) aCallableS436S0100000_50.l0;
        BargainCountdownTaskManager bargainCountdownTaskManager = BargainCountdownTaskManager.LIZ;
        List<C1522770pcW> listLJ = BargainCountdownTaskManager.LJ();
        if (listLJ == null) {
            listLJ = new ArrayList<>();
        }
        bargainServiceImpl.LIZ(listLJ);
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS436S0100000_50 aCallableS436S0100000_50) {
        BargainServiceImpl bargainServiceImpl = (BargainServiceImpl) aCallableS436S0100000_50.l0;
        BargainCountdownTaskManager bargainCountdownTaskManager = BargainCountdownTaskManager.LIZ;
        List<C1522770pcW> listLJ = BargainCountdownTaskManager.LJ();
        if (listLJ == null) {
            listLJ = new ArrayList<>();
        }
        bargainServiceImpl.LIZ(listLJ);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS436S0100000_50 aCallableS436S0100000_50) throws JSONException {
        CustomInfo.Builder builder = new CustomInfo.Builder(((PoiLynxKitReportInfo) aCallableS436S0100000_50.l0).getEventName());
        builder.setBid((String) CubeSettings.LIZJ.getValue());
        builder.setMetric(((PoiLynxKitReportInfo) aCallableS436S0100000_50.l0).getMetrics());
        builder.setUrl(C605002Hl.LIZ(((PoiLynxKitReportInfo) aCallableS436S0100000_50.l0).getUrl()));
        builder.setCategory(C1GEU.LIZ(((PoiLynxKitReportInfo) aCallableS436S0100000_50.l0).getUrl(), ((PoiLynxKitReportInfo) aCallableS436S0100000_50.l0).getEnterFrom(), ((PoiLynxKitReportInfo) aCallableS436S0100000_50.l0).getCategory()));
        HybridMultiMonitor.getInstance().customReport(builder.build());
        C1GEU.LIZJ((PoiLynxKitReportInfo) aCallableS436S0100000_50.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS436S0100000_50 aCallableS436S0100000_50) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, ((C1G9T) aCallableS436S0100000_50.l0).LIZ);
        jSONObject.put("card_name", ((C1G9T) aCallableS436S0100000_50.l0).LIZIZ);
        jSONObject.put("module_name", ((C1G9T) aCallableS436S0100000_50.l0).LIZJ);
        jSONObject.put("binding_cost", ((C1G9T) aCallableS436S0100000_50.l0).LIZLLL);
        jSONObject.put("measure_cost", ((C1G9T) aCallableS436S0100000_50.l0).LJ);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_card_module_render", jSONObject, "com.ss.android.ugc.aweme.base.render.ModuleRenderRecord", "com.ss.android.ugc.aweme.base.render.ModuleRenderRecord$post$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$6(Y.ACallableS436S0100000_50 r7) {
        /*
            com.ss.android.ugc.campaign.log.CampaignLogger r4 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.String r0 = "AbstractActivityVideoEntrance onActivitySettingChange(): invoke onViewHolderSelectedInternal()"
            java.lang.String r3 = "activity_video"
            r4.i(r3, r0)
            java.lang.Object r5 = r7.l0
            com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance r5 = (com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance) r5
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = r5.f
            java.lang.String r0 = "AbstractActivityVideoEntrance onViewHolderSelectedInternal(): start"
            r4.d(r3, r0)
            r5.f = r7
            X.1FOU r0 = r5.a
            boolean r0 = r0.LIZ
            if (r0 == 0) goto L90
            java.lang.String r0 = "AbstractActivityVideoEntrance onViewHolderSelectedInternal: 是互动视频"
            r4.i(r3, r0)
            r6 = 1
            com.ss.android.ugc.aweme.specact.interactVideo.AbstractActivityVideoEntrance.LJIIIIZZ(r6)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "AbstractActivityVideoEntrance onViewHolderSelectedInternal: interact_video_play,group_id="
            r1.append(r0)
            java.lang.String r0 = r5.LJII()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.i(r3, r0)
            X.1FOU r0 = r5.a
            java.lang.String r0 = r0.LIZ()
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L87
            X.1FOU r0 = r5.a
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L87
            X.1FOU r2 = r5.a
            boolean r0 = r2.LIZJ
            if (r0 == 0) goto L6c
            java.lang.String r1 = r2.LJFF
            if (r7 == 0) goto L85
            com.ss.android.ugc.aweme.feed.model.AwemeActivity r0 = r7.getAwemeActivity()
            if (r0 == 0) goto L85
            java.lang.String r0 = r0.getActivityId()
        L66:
            boolean r0 = r2.LIZJ(r1, r0)
            if (r0 == 0) goto L82
        L6c:
            com.ss.android.ugc.aweme.campaign_api.api.ICampaignPendantAndDialogService r0 = com.ss.android.ugc.aweme.campaign_impl.CampaignPendantAndDialogManager.LIZIZ()
            if (r0 == 0) goto L82
            boolean r0 = r0.LIZ()
            if (r0 != r6) goto L82
            java.lang.String r0 = "AbstractActivityVideoEntrance onViewHolderSelectedInternal onViewHolderSelected: 展示小挂件"
            r4.i(r3, r0)
            java.lang.String r0 = "follow_video"
            r5.LIZJ(r0)
        L82:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L85:
            r0 = 0
            goto L66
        L87:
            java.lang.String r0 = "AbstractActivityVideoEntrance onViewHolderSelectedInternal: 没有跳转链接或不在活动时间内，重制View状态"
            r4.i(r3, r0)
            r5.LIZLLL()
            goto L82
        L90:
            java.lang.String r0 = "AbstractActivityVideoEntrance onViewHolderSelectedInternal(): mSubData is not interact video"
            r4.i(r3, r0)
            goto L82
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS436S0100000_50.call$6(Y.ACallableS436S0100000_50):java.lang.Object");
    }

    public ACallableS436S0100000_50(Function0 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public ACallableS436S0100000_50(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
