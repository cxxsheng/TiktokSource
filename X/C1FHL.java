package X;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.dynamic.bridge.TakePhotoBridge;
import com.ss.android.ugc.dynamic.cklynx.befview.BEFViewController;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import com.ss.android.ugc.dynamic.commerce.core.EffectMessageController;
import com.ss.android.ugc.dynamic.ecommerce.bridge.ApplyEffectBridge;
import com.ss.android.ugc.dynamic.network.api.ActivityInfoApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1FHL, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FHL implements ByteXGenericLifecycleObserver {
    public final C1FHK a;
    public final InterfaceC20857516cs b;
    public final List<IBulletLifeCycle> c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public static JSONObject LIZ(C1FHK c1fhk) throws JSONException {
        String activityString;
        ActivityInfoApi.CommonConfig commonConfig;
        String drawAwardInfo;
        ActivityInfoApi.ActivityInfo activityInfo = c1fhk.getActivityInfo();
        String str = "{}";
        if (activityInfo == null || (activityString = activityInfo.getActivityString()) == null) {
            activityString = "{}";
        }
        JSONObject jSONObjectOptJSONObject = new JSONObject(activityString).optJSONObject("common_config");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject("{}");
        }
        ActivityInfoApi.ActivityInfo activityInfo2 = c1fhk.getActivityInfo();
        if (activityInfo2 != null && (commonConfig = activityInfo2.getCommonConfig()) != null && (drawAwardInfo = commonConfig.getDrawAwardInfo()) != null) {
            str = drawAwardInfo;
        }
        jSONObjectOptJSONObject.put("draw_award_info", new JSONObject(str));
        return jSONObjectOptJSONObject;
    }

    public static JSONObject LIZIZ(C1FHK c1fhk) throws JSONException {
        Boolean boolValueOf;
        ActivityInfoApi.CommonConfig commonConfig;
        Intent intent = c1fhk.getActivity().getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        EditReportModel editReportModelLIZIZ = C702680RaZ.LIZIZ(intent);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", editReportModelLIZIZ.getEnterFrom());
        String shootWay = editReportModelLIZIZ.getShootWay();
        if (shootWay == null) {
            shootWay = editReportModelLIZIZ.getEnterFrom();
        }
        jSONObject.put("shoot_way", shootWay);
        jSONObject.put("activity_id", c1fhk.LIZIZ().d);
        ActivityInfoApi.ActivityInfo activityInfo = c1fhk.getActivityInfo();
        if (activityInfo != null && (commonConfig = activityInfo.getCommonConfig()) != null) {
            boolValueOf = Boolean.valueOf(commonConfig.isPreview());
        } else {
            boolValueOf = null;
        }
        jSONObject.put("is_preview", boolValueOf);
        jSONObject.put("effect_id", c1fhk.LIZIZ().a);
        jSONObject.put("is_debug", false);
        jSONObject.put("schema_mode_id", c1fhk.LIZIZ().e);
        jSONObject.put("poi_id", c1fhk.LIZIZ().p);
        jSONObject.put("poi_name", c1fhk.LIZIZ().q);
        jSONObject.put("activity_schema", c1fhk.LIZIZ().l);
        return jSONObject;
    }

    public C1FHL(C1FHK context, C20857416cr lynxViewFactory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxViewFactory, "lynxViewFactory");
        this.a = context;
        this.b = lynxViewFactory;
        this.c = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0qrk] */
    public final C0CXT LIZJ(ViewGroup container, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(container, "container");
        if (!C1FHN.LIZ) {
            C1FHN.LIZ = true;
            Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C0KWG.class, C1495230ou6.class, C1388670m8E.class, C1388660m8D.class, C1495170ou0.class, C757500Tgn.class, C1495220ou5.class, C1495190ou2.class, C1495180ou1.class, TakePhotoBridge.class, C540870L3a.class, C1388800m8R.class, ApplyEffectBridge.class, C1388750m8M.class}).iterator();
            while (it.hasNext()) {
                XBridge.INSTANCE.registerMethod((Class) it.next(), XBridgePlatformType.ALL, "DEFAULT");
            }
            Iterator it2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C1388680m8F.class, C1388810m8S.class, C1495290ouC.class, C1495240ou7.class, C1495310ouE.class, C1390170mAe.class, C1495200ou3.class, C1495210ou4.class, C1495160otz.class, C1493090oqe.class, C1492570opo.class, C1492560opn.class, C1123160fDz.class, C1124100fFV.class, C1492050ooy.class, C1124180fFd.class, C1389330m9I.class, C532690Ko4.class, C1495300ouD.class, C1124230fFi.class, C1124240fFj.class, C1G32.class, C1389110m8w.class, C1389810mA4.class, C528320Kh1.class, C1388460m7t.class, C1388900m8b.class, C1504460p8z.class, C1504500p93.class}).iterator();
            while (it2.hasNext()) {
                XBridge.INSTANCE.registerIDLMethod((Class) it2.next(), XBridgePlatformType.ALL, "DEFAULT");
            }
        }
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        C1FHK c1fhk = this.a;
        if (c1fhk instanceof C1FHM) {
            C1FHM c1fhm = (C1FHM) c1fhk;
            contextProviderFactory.registerProvider(FragmentActivity.class, new ALambdaS881S0100000_50(c1fhm, 357));
            contextProviderFactory.registerProvider(InterfaceC692890Qzs.class, new ALambdaS881S0100000_50(c1fhm, 358));
            contextProviderFactory.registerProvider(InterfaceC687550QrG.class, new ALambdaS881S0100000_50(c1fhm, 359));
            contextProviderFactory.registerProvider(InterfaceC697230RGk.class, new ALambdaS881S0100000_50(c1fhm, 360));
            contextProviderFactory.registerProvider(C706280RgN.class, new ALambdaS881S0100000_50(c1fhm, 361));
            contextProviderFactory.registerProvider(C0GU1.class, new ALambdaS881S0100000_50(c1fhm, 362));
            contextProviderFactory.registerProvider(C1389930mAG.class, new ALambdaS881S0100000_50(c1fhm, 363));
            contextProviderFactory.registerProvider(DynamicRecordContext.class, new ALambdaS881S0100000_50(c1fhm, 364));
            contextProviderFactory.registerProvider(EffectMessageController.class, new ALambdaS881S0100000_50(c1fhm, 365));
            contextProviderFactory.registerProvider(C707560RiR.class, new ALambdaS881S0100000_50(c1fhm, 354));
            contextProviderFactory.registerProvider(BEFViewController.class, new ALambdaS881S0100000_50(c1fhm, 355));
            contextProviderFactory.registerProvider(C706090Rg4.class, new ALambdaS881S0100000_50(c1fhm, 356));
            contextProviderFactory.registerProvider(InterfaceC373400Edj.class, new ALambdaS575S0200000_50(c1fhm, this, 72));
            contextProviderFactory.registerProvider(LynxInitDataWrapper.class, new ALambdaS575S0200000_50(c1fhm, this, 73));
        } else if (c1fhk instanceof C1FHH) {
            C1FHH c1fhh = (C1FHH) c1fhk;
            contextProviderFactory.registerProvider(FragmentActivity.class, new ALambdaS881S0100000_50(c1fhh, 366));
            contextProviderFactory.registerProvider(C706280RgN.class, new ALambdaS881S0100000_50(c1fhh, 367));
            contextProviderFactory.registerProvider(View.class, new ALambdaS881S0100000_50(c1fhh, 368));
            contextProviderFactory.registerProvider(C1FHE.class, new ALambdaS881S0100000_50(c1fhh, 369));
            contextProviderFactory.registerProvider(DynamicRecordContext.class, new ALambdaS881S0100000_50(c1fhh, 370));
            contextProviderFactory.registerProvider(InterfaceC373400Edj.class, new ALambdaS575S0200000_50(c1fhh, this, 74));
            contextProviderFactory.registerProvider(LynxInitDataWrapper.class, new ALambdaS575S0200000_50(c1fhh, this, 75));
        }
        C0XU7 c0xu7LIZ = this.b.LIZ(activity, contextProviderFactory);
        container.addView(c0xu7LIZ.getView());
        c0xu7LIZ.LJJ(new IBulletLifeCycle.Base() { // from class: X.0qrk
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Iterator<IBulletLifeCycle> it3 = this.a.c.iterator();
                while (it3.hasNext()) {
                    it3.next().onLoadUriSuccess(uri, iKitViewService);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                Iterator<IBulletLifeCycle> it3 = this.a.c.iterator();
                while (it3.hasNext()) {
                    it3.next().onLoadFail(uri, e);
                }
            }
        }, this.a.getUri());
        return c0xu7LIZ;
    }
}
