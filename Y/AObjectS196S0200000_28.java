package Y;

import X.C1178590gfO;
import X.C1347300l3V;
import X.C1349000l6F;
import X.C19348610g5;
import X.C701690RXo;
import Y.AObjectS196S0200000_28;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.SchemaCallback;
import com.ss.android.ugc.aweme.services.external.jsbridge.IToolExternalOpenMethod;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.User;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class AObjectS196S0200000_28 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS196S0200000_28 aObjectS196S0200000_28, Object obj) {
        final C1178590gfO c1178590gfO = (C1178590gfO) aObjectS196S0200000_28.l0;
        final RecordConfig recordConfig = (RecordConfig) aObjectS196S0200000_28.l1;
        c1178590gfO.getClass();
        AVExternalServiceImpl.LIZ().asyncService(c1178590gfO.LIZ, "SearchMusic", new SimpleServiceLoadCallback() { // from class: X.0l0j
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService asyncAVService, long j) {
                asyncAVService.uiService().recordService().startRecord(c1178590gfO.LIZ, recordConfig);
            }
        });
        return null;
    }

    public static final Object invoke$6(AObjectS196S0200000_28 aObjectS196S0200000_28, Object obj) {
        PublishVideoJumpActivity publishVideoJumpActivity = (PublishVideoJumpActivity) aObjectS196S0200000_28.l0;
        List list = (List) aObjectS196S0200000_28.l1;
        IExternalService iExternalService = (IExternalService) obj;
        publishVideoJumpActivity.getClass();
        iExternalService.getEffectFetchService().fetchMvById(publishVideoJumpActivity, publishVideoJumpActivity.f13114O, new C1349000l6F(publishVideoJumpActivity, list, iExternalService));
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(final AObjectS196S0200000_28 aObjectS196S0200000_28, Object obj) {
        ((IExternalService) obj).asyncService((Activity) aObjectS196S0200000_28.l0, "OpenRecordMethod", new SimpleServiceLoadCallback() { // from class: X.0l3Y
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService asyncAVService, long j) {
                IRecordService iRecordServiceRecordService = asyncAVService.uiService().recordService();
                AObjectS196S0200000_28 aObjectS196S0200000_282 = this.LIZ;
                iRecordServiceRecordService.startRecord((Activity) aObjectS196S0200000_282.l0, ((RecordConfig.Builder) aObjectS196S0200000_282.l1).build());
            }
        });
        return null;
    }

    public static final Object invoke$0(AObjectS196S0200000_28 aObjectS196S0200000_28, Object obj) {
        DetailActivity detailActivity = (DetailActivity) aObjectS196S0200000_28.l0;
        Bundle bundle = (Bundle) aObjectS196S0200000_28.l1;
        CallScope callScope = (CallScope) obj;
        detailActivity.getClass();
        callScope.on(4, new ARunnableS152S0200000_13(detailActivity, bundle, 1));
        return callScope.onDefault(new ARunnableS156S0000000_28(1));
    }

    public static final Object invoke$2(AObjectS196S0200000_28 aObjectS196S0200000_28, Object obj) {
        C19348610g5 c19348610g5 = (C19348610g5) aObjectS196S0200000_28.l0;
        JSONObject jSONObject = (JSONObject) aObjectS196S0200000_28.l1;
        CallScope callScope = (CallScope) obj;
        c19348610g5.getClass();
        callScope.on(2, new ARunnableS161S0200000_28(jSONObject, c19348610g5, 4));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$3(AObjectS196S0200000_28 aObjectS196S0200000_28, Object obj) {
        C19348610g5 c19348610g5 = (C19348610g5) aObjectS196S0200000_28.l0;
        JSONObject jSONObject = (JSONObject) aObjectS196S0200000_28.l1;
        CallScope callScope = (CallScope) obj;
        c19348610g5.getClass();
        callScope.on(2, new ARunnableS161S0200000_28(jSONObject, c19348610g5, 3));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$5(AObjectS196S0200000_28 aObjectS196S0200000_28, Object obj) {
        final PublishVideoJumpActivity publishVideoJumpActivity = (PublishVideoJumpActivity) aObjectS196S0200000_28.l0;
        Uri uri = (Uri) aObjectS196S0200000_28.l1;
        publishVideoJumpActivity.getClass();
        ((IExternalService) obj).composerSchemaService().schemaParser(publishVideoJumpActivity, uri.getQueryParameter("config"), uri.getQueryParameter("feature"), uri.getBooleanQueryParameter("auto_test", false), uri.getQueryParameter("auto_test_id"), uri.toString(), new SchemaCallback() { // from class: X.0l6K
            @Override // com.ss.android.ugc.aweme.services.composer.SchemaCallback
            public final void finish() {
                publishVideoJumpActivity.finish();
            }
        });
        return null;
    }

    public static final Object invoke$7(AObjectS196S0200000_28 aObjectS196S0200000_28, Object obj) {
        C1347300l3V c1347300l3V = (C1347300l3V) aObjectS196S0200000_28.l0;
        IToolExternalOpenMethod.IMsg iMsg = (IToolExternalOpenMethod.IMsg) aObjectS196S0200000_28.l1;
        c1347300l3V.getClass();
        if (obj != null) {
            C701690RXo.LJ().LIZLLL = null;
            CreativeMonitorExperiment.LJII("shoot", new AObjectS14S2000000_16(c1347300l3V.a, c1347300l3V.b, 1));
            C701690RXo.LJ().LJFF = null;
            c1347300l3V.open(iMsg.getParams());
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS196S0200000_28 aObjectS196S0200000_28, Object obj) {
        User user;
        PublishVideoJumpActivity publishVideoJumpActivity = (PublishVideoJumpActivity) aObjectS196S0200000_28.l0;
        List<? extends AVChallenge> list = (List) aObjectS196S0200000_28.l1;
        IExternalService iExternalService = (IExternalService) obj;
        publishVideoJumpActivity.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check can publish uniqueKey:");
        sb.append(publishVideoJumpActivity.I);
        CrashlyticsWrapper.log("PublishVideoJumpActivity", StringBuilderCache.release(sb));
        if (!iExternalService.publishService().checkIsAlreadyPublished(publishVideoJumpActivity)) {
            CrashlyticsWrapper.log("PublishVideoJumpActivity", "in publish state return");
            TimonTransmit.android_app_Activity_runOnUiThread(publishVideoJumpActivity, new ARunnableS364S0100000_28(publishVideoJumpActivity, 33));
            return Unit.INSTANCE;
        }
        if (!TextUtils.isEmpty(publishVideoJumpActivity.C) && !TextUtils.isEmpty(publishVideoJumpActivity.D)) {
            user = new User();
            user.setUserId(publishVideoJumpActivity.C);
            user.setNickname(publishVideoJumpActivity.D);
        } else {
            user = null;
        }
        iExternalService.socialExpressService().jumpToImageEditingPage(publishVideoJumpActivity, publishVideoJumpActivity.H0, publishVideoJumpActivity.F, publishVideoJumpActivity.G, publishVideoJumpActivity.N, publishVideoJumpActivity.o, publishVideoJumpActivity.B, user, list, publishVideoJumpActivity.S, publishVideoJumpActivity.T, publishVideoJumpActivity.y, publishVideoJumpActivity.z, publishVideoJumpActivity.x, publishVideoJumpActivity.f13116Y, publishVideoJumpActivity.Z, publishVideoJumpActivity.Q);
        return Unit.INSTANCE;
    }

    public AObjectS196S0200000_28(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
