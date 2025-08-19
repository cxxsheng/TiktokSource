package X;

import Y.AActionS591S0100000_30;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.broadcast.api.model.component.LiveTopicComponent;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.browser.GsonMap;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.live.browser.jsbridge.base.LiveGetAnchorTopicParamsResultModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonObject;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0naa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444690naa extends C1627510sLS {
    public static final C1442990nXq p;
    public static final /* synthetic */ KProperty<Object>[] q;
    public final CompositeDisposable b;
    public final C1443010nXs c;
    public final C951570alE d;
    public final C951570alE e;
    public final C1606520rnb<IImageModel> f;
    public final C1606520rnb g;
    public final C1606520rnb<C1444740naf> h;
    public final C1606520rnb i;
    public String j;
    public final PluginProperty<Integer> k;
    public final PluginProperty<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f3334m;
    public InterfaceC1445080nbD n;
    public PreviewWidgetContext o;

    public final InterfaceC1162204Zt<Boolean> al1() {
        return (InterfaceC1162204Zt) this.e.LIZ(this, q[1]);
    }

    public final InterfaceC1162704Zy<LiveTopicComponent> bl1() {
        return (InterfaceC1162704Zy) this.d.LIZ(this, q[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1444690naa.class, "topicFromServer", "getTopicFromServer()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1444690naa.class, "previewTopicCanShow", "getPreviewTopicCanShow()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        p = new C1442990nXq();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0nXs] */
    public C1444690naa() {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.b = compositeDisposable;
        this.c = new AbstractC1419370mvk() { // from class: X.0nXs
            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                final C1444690naa c1444690naa = this.LIZ;
                final C1444690naa c1444690naa2 = this.LIZ;
                return MapsKt__MapsKt.mapOf(TuplesKt.to("live.anchorTopicSelected", new BaseStatefulMethod.Provider() { // from class: X.0nXt
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        final C1444690naa c1444690naa3 = c1444690naa;
                        return new AbstractC1409580mfx<C1444750nag, Object>(c1444690naa3) { // from class: X.0nac
                            public final C1444690naa a;

                            {
                                this.a = c1444690naa3;
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                boolean z;
                                Long lValueOf;
                                C1444750nag params = (C1444750nag) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                C1444690naa c1444690naa4 = this.a;
                                if (c1444690naa4 != null) {
                                    c1444690naa4.j = params.LIZ();
                                    Integer numLJI = params.LJI();
                                    if (numLJI != null && numLJI.intValue() == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    LinkedHashMap linkedHashMap = null;
                                    if (z) {
                                        c1444690naa4.h.LIZJ(new C1444740naf(true, null, null, params.LIZ()));
                                    } else {
                                        C1444740naf c1444740naf = new C1444740naf(true, params.LIZIZ(), params.LIZJ(), params.LIZ());
                                        c1444740naf.LJ = String.valueOf(params.LIZLLL());
                                        if (params.LJ() != null) {
                                            lValueOf = Long.valueOf(r0.intValue());
                                        } else {
                                            lValueOf = null;
                                        }
                                        c1444740naf.LJFF = lValueOf;
                                        c1444740naf.LJI = true;
                                        JsonObject jsonObjectLJFF = params.LJFF();
                                        if (jsonObjectLJFF != null) {
                                            Lazy lazy = UtilsKt.LIZ;
                                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(new GsonMap(jsonObjectLJFF));
                                            linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap2.size()));
                                            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                                                linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
                                            }
                                        }
                                        c1444740naf.LJIIIIZZ = linkedHashMap;
                                        c1444690naa4.h.LIZJ(c1444740naf);
                                    }
                                }
                                finishWithSuccess();
                            }
                        };
                    }
                }), TuplesKt.to("live.getAnchorTopicParams", new BaseStatefulMethod.Provider() { // from class: X.0nXu
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        final C1444690naa c1444690naa3 = c1444690naa2;
                        return new AbstractC1415140mov<JsonObject, LiveGetAnchorTopicParamsResultModel>(c1444690naa3) { // from class: X.0nad
                            public final C1444690naa a;

                            {
                                Intrinsics.checkNotNullParameter(c1444690naa3, "viewModel");
                                this.a = c1444690naa3;
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object params, CallContext context) {
                                LiveMode value;
                                InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                String strZk1 = this.a.Zk1();
                                PreviewWidgetContext previewWidgetContext = this.a.o;
                                if (previewWidgetContext != null && (interfaceC1162204ZtGl1 = previewWidgetContext.gl1()) != null) {
                                    value = interfaceC1162204ZtGl1.getValue();
                                } else {
                                    value = null;
                                }
                                String strLIZJ = C1444670naY.LIZJ(value);
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("live_type", strLIZJ);
                                linkedHashMap.put("live_sub_type", strZk1);
                                LiveGetAnchorTopicParamsResultModel liveGetAnchorTopicParamsResultModel = new LiveGetAnchorTopicParamsResultModel();
                                liveGetAnchorTopicParamsResultModel.LIZ(LiveGetAnchorTopicParamsResultModel.Code.Success);
                                C1444770nai c1444770nai = new C1444770nai();
                                JsonObject jsonObject = new JsonObject();
                                for (Map.Entry entry : linkedHashMap.entrySet()) {
                                    jsonObject.addProperty((String) entry.getKey(), (String) entry.getValue());
                                }
                                c1444770nai.LIZ(jsonObject);
                                liveGetAnchorTopicParamsResultModel.LIZIZ(c1444770nai);
                                finishWithResult(liveGetAnchorTopicParamsResultModel);
                            }
                        };
                    }
                }));
            }
        };
        this.d = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.e = C1606420rnR.LIZ(this, Boolean.TRUE, AFLambdaS390S0000000_32.get$arr$(332));
        C1606520rnb<IImageModel> c1606520rnb = new C1606520rnb<>(0);
        this.f = c1606520rnb;
        this.g = c1606520rnb;
        C1606520rnb<C1444740naf> c1606520rnb2 = new C1606520rnb<>(0);
        this.h = c1606520rnb2;
        this.i = c1606520rnb2;
        this.k = new PluginProperty<>("live_preview_topic_ignore_recommend_times", 0);
        this.l = new PluginProperty<>("live_preview_topic_has_shown_guide_bubble", Boolean.FALSE);
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS591S0100000_30(this, 3)), compositeDisposable);
    }

    public final String Zk1() {
        AbstractC1444760nah abstractC1444760nahLIZJ;
        C280670AsY c280670AsYLIZIZ;
        C1444370na4 c1444370na4;
        C280670AsY c280670AsYLIZIZ2;
        C1443760nZ5 c1443760nZ5;
        InterfaceC1445080nbD interfaceC1445080nbD = this.n;
        AbstractC1444290nZw abstractC1444290nZwLIZLLL = null;
        if (interfaceC1445080nbD != null && (c280670AsYLIZIZ2 = interfaceC1445080nbD.LIZIZ()) != null && (c1443760nZ5 = (C1443760nZ5) c280670AsYLIZIZ2.getAbility(C1443760nZ5.class)) != null) {
            abstractC1444760nahLIZJ = c1443760nZ5.getValue();
        } else {
            abstractC1444760nahLIZJ = null;
        }
        InterfaceC1445080nbD interfaceC1445080nbD2 = this.n;
        if (interfaceC1445080nbD2 != null && (c280670AsYLIZIZ = interfaceC1445080nbD2.LIZIZ()) != null && (c1444370na4 = (C1444370na4) c280670AsYLIZIZ.getAbility(C1444370na4.class)) != null) {
            abstractC1444290nZwLIZLLL = c1444370na4.getValue();
        }
        if (Intrinsics.areEqual(abstractC1444290nZwLIZLLL, C1444340na1.LIZJ)) {
            if (Intrinsics.areEqual(abstractC1444760nahLIZJ, C1444820nan.LIZIZ)) {
                return "radio";
            }
            if (Intrinsics.areEqual(abstractC1444760nahLIZJ, C1444780naj.LIZIZ)) {
                return "voice";
            }
            if (Intrinsics.areEqual(abstractC1444760nahLIZJ, C1444790nak.LIZIZ)) {
                return UGCMonitor.TYPE_VIDEO;
            }
            if (Intrinsics.areEqual(abstractC1444760nahLIZJ, C1444810nam.LIZIZ)) {
                return "ktv";
            }
            if (Intrinsics.areEqual(abstractC1444760nahLIZJ, C1444800nal.LIZIZ)) {
                return "chorus";
            }
            return "";
        }
        return "";
    }
}
