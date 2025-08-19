package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ad.sdk.api.gecko.AdGeckoUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.android.loki_api.component.ComponentSource;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle;
import com.bytedance.ies.android.loki_api.component.config.ILokiUGenEventListener;
import com.bytedance.ies.android.loki_api.component.config.ILokiUGenTrackListener;
import com.bytedance.ies.android.loki_api.component.config.LokiNativeDSLComponentConfig;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor.component.MannorLokiComponent$createResourceLoadDepend$1$getTemplateFromUrl$1;
import com.ss.android.mannor.component.ugen.MannorUgenDelegate;
import com.ss.android.mannor.component.ugen.UgenLoadStage;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18zu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21509918zu implements InterfaceC21506818zP {
    public static final HashMap<String, String> LJIIJJI = new HashMap<>();
    public final C21505818zF LIZ;
    public final ComponentData LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public long LJFF;
    public LokiComponentData LJI;
    public C1574800qyR LJII;
    public final InterfaceC21510018zv LJIIIIZZ;
    public final MannorUgenDelegate LJIIIZ;
    public final C21510418zz LJIIJ;

    @Override // X.InterfaceC21506818zP
    public final void LJJJJZ() {
        this.LJ = true;
    }

    @Override // X.InterfaceC21506818zP
    public final ComponentData LJIIIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC21506818zP
    public final boolean LJIILIIL() {
        return this.LJ;
    }

    @Override // X.InterfaceC21506818zP
    public final long LJIILL() {
        return this.LJFF;
    }

    @Override // X.InterfaceC21506818zP
    public final String getType() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC21506818zP
    public final boolean isShow() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC21506818zP
    public final void LIZJ() {
        InterfaceC21510018zv interfaceC21510018zv = this.LJIIIIZZ;
        if (interfaceC21510018zv != null) {
            interfaceC21510018zv.LIZJ();
        }
    }

    @Override // X.InterfaceC21506818zP
    public final InterfaceC877700YOn LJIIJ() {
        return new InterfaceC877700YOn() { // from class: X.18zy
            @Override // X.InterfaceC877700YOn
            public final View realView() {
                IComponentView iComponentViewLJIIJ;
                InterfaceC21510018zv interfaceC21510018zv = this.LIZ.LJIIIIZZ;
                if (interfaceC21510018zv == null || (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) == null) {
                    return null;
                }
                return iComponentViewLJIIJ.realView();
            }

            @Override // X.InterfaceC877700YOn
            public final void sendEvent(String eventName, Object obj) {
                IComponentView iComponentViewLJIIJ;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                MannorUgenDelegate mannorUgenDelegate = this.LIZ.LJIIIZ;
                if (mannorUgenDelegate != null) {
                    mannorUgenDelegate.LIZJ(obj, eventName);
                }
                InterfaceC21510018zv interfaceC21510018zv = this.LIZ.LJIIIIZZ;
                if (interfaceC21510018zv != null && (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) != null) {
                    iComponentViewLJIIJ.sendEvent(eventName, obj);
                }
            }
        };
    }

    @Override // X.InterfaceC21506818zP
    public final boolean LIZ() {
        InterfaceC21510018zv interfaceC21510018zv = this.LJIIIIZZ;
        if (interfaceC21510018zv == null) {
            return false;
        }
        return interfaceC21510018zv.LIZ();
    }

    @Override // X.InterfaceC21506818zP
    public final boolean LIZIZ() {
        InterfaceC21510018zv interfaceC21510018zv = this.LJIIIIZZ;
        if (interfaceC21510018zv == null) {
            return false;
        }
        return interfaceC21510018zv.LIZIZ();
    }

    @Override // X.InterfaceC21506818zP
    public final boolean LJII() {
        InterfaceC21510018zv interfaceC21510018zv = this.LJIIIIZZ;
        if (interfaceC21510018zv == null) {
            return false;
        }
        return interfaceC21510018zv.LJII();
    }

    @Override // X.InterfaceC21506818zP
    public final boolean LJIIIIZZ() {
        InterfaceC21510018zv interfaceC21510018zv = this.LJIIIIZZ;
        if (interfaceC21510018zv == null) {
            return false;
        }
        return interfaceC21510018zv.LJIIIIZZ();
    }

    @Override // X.InterfaceC21506818zP
    public final void LJIILLIIL() {
        IComponentView iComponentViewLJIIJ;
        InterfaceC21510018zv interfaceC21510018zv = this.LJIIIIZZ;
        if (interfaceC21510018zv != null && (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) != null) {
            iComponentViewLJIIJ.setVisible(true);
        }
    }

    @Override // X.InterfaceC21506818zP
    public final LokiComponentData LJIIZILJ() {
        InterfaceC21510018zv interfaceC21510018zv = this.LJIIIIZZ;
        if (interfaceC21510018zv == null) {
            return null;
        }
        return interfaceC21510018zv.LJIIIZ();
    }

    @Override // X.InterfaceC21506818zP
    public final void destroy() {
        MannorUgenDelegate mannorUgenDelegate = this.LJIIIZ;
        if (mannorUgenDelegate != null) {
            mannorUgenDelegate.LJII = 0L;
            mannorUgenDelegate.LJIIIIZZ = 0L;
            mannorUgenDelegate.LJIIIZ = 0L;
            mannorUgenDelegate.LJIIJ = 0L;
            mannorUgenDelegate.LJIIJJI = 0L;
            mannorUgenDelegate.LJ.LJIIIIZZ = false;
            CoroutineScopeKt.cancel$default(mannorUgenDelegate.LJFF, null, 1, null);
        }
        InterfaceC21510018zv interfaceC21510018zv = this.LJIIIIZZ;
        if (interfaceC21510018zv != null) {
            interfaceC21510018zv.destroy();
        }
    }

    @Override // X.InterfaceC21506818zP
    public final void render() throws JSONException {
        MannorUgenDelegate mannorUgenDelegate = this.LJIIIZ;
        if (mannorUgenDelegate != null) {
            mannorUgenDelegate.LIZLLL();
        }
        InterfaceC21510018zv interfaceC21510018zv = this.LJIIIIZZ;
        if (interfaceC21510018zv != null) {
            interfaceC21510018zv.render();
        }
        if (this.LJIIIIZZ == null) {
            C21503618yt.LIZIZ(this.LIZ, "mannor_component_render_error", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("msg", "lokiComponent is null"))));
        }
    }

    @Override // X.InterfaceC21506818zP
    public final void LJIIL(long j) {
        this.LJFF = j;
    }

    @Override // X.InterfaceC21506818zP
    public final void setShow(boolean z) {
        this.LIZLLL = z;
    }

    @Override // X.InterfaceC21506818zP
    public final void LJ(Function2<? super Boolean, ? super String, Unit> function2) {
        InterfaceC21510018zv interfaceC21510018zv = this.LJIIIIZZ;
        if (interfaceC21510018zv != null) {
            interfaceC21510018zv.LJ(function2);
        }
    }

    @Override // X.InterfaceC21506818zP
    public final boolean LIZLLL(String str) {
        InterfaceC21510018zv interfaceC21510018zv = this.LJIIIIZZ;
        if (interfaceC21510018zv == null) {
            return false;
        }
        if (str == null) {
            str = "";
        }
        return interfaceC21510018zv.LIZLLL(str);
    }

    @Override // X.InterfaceC21506818zP
    public final void LJFF(Function2<? super Boolean, ? super String, Unit> resultCallback) {
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        InterfaceC21510018zv interfaceC21510018zv = this.LJIIIIZZ;
        if (interfaceC21510018zv != null) {
            interfaceC21510018zv.LJFF(resultCallback);
        }
    }

    @Override // X.InterfaceC21506818zP
    public final boolean LJI(Integer num) {
        InterfaceC21510018zv interfaceC21510018zv = this.LJIIIIZZ;
        if (interfaceC21510018zv == null) {
            return false;
        }
        return interfaceC21510018zv.LJI(num);
    }

    @Override // X.InterfaceC21506818zP
    public final void LJIILJJIL(String businessData) {
        Intrinsics.checkNotNullParameter(businessData, "businessData");
        InterfaceC21510018zv interfaceC21510018zv = this.LJIIIIZZ;
        if (interfaceC21510018zv != null) {
            interfaceC21510018zv.updateData(businessData, null);
        }
    }

    @Override // X.InterfaceC21506818zP
    public final void setGlobalProps(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC21510018zv interfaceC21510018zv = this.LJIIIIZZ;
        if (interfaceC21510018zv != null) {
            interfaceC21510018zv.setGlobalProps(data);
        }
    }

    public static String LJIIJJI(JSONObject jSONObject) {
        try {
            Object objOpt = jSONObject.opt("source");
            if (objOpt == ComponentSource.Gecko) {
                return "gecko";
            }
            if (objOpt == ComponentSource.CDN) {
                return "cdn";
            }
            if (objOpt != ComponentSource.Cache) {
                return "unknown";
            }
            return "cache";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.man1.com3.MannorLokiComponent", "getResFrom", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "unknown";
        }
    }

    public final void LJIJ(String str, String str2) throws JSONException {
        String uri;
        Map<String, ComponentData> map;
        ComponentData componentData;
        C21505818zF c21505818zF = this.LIZ;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("render_status", str);
        pairArr[1] = TuplesKt.to("type", str2);
        C21505818zF c21505818zF2 = this.LIZ;
        if (c21505818zF2 == null || (map = c21505818zF2.LJI) == null || (componentData = (ComponentData) ((LinkedHashMap) map).get(str2)) == null || (uri = componentData.getUri()) == null) {
            uri = "";
        }
        pairArr[2] = TuplesKt.to("url", uri);
        C21503618yt.LIZIZ(c21505818zF, "mannor_component_render", new JSONObject(MapsKt__MapsKt.mapOf(pairArr)));
    }

    /* JADX WARN: Type inference failed for: r3v9, types: [X.18z2] */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.18zQ] */
    public C21509918zu(C21505818zF mannorContextHolder, ComponentData componentData, String type) throws JSONException {
        String data;
        InterfaceC21510018zv interfaceC21510018zvCreateComponent;
        Object objCreateFailure;
        Object obj;
        InterfaceC1574810qyS interfaceC1574810qySLIZ;
        Object objCreateFailure2;
        Object obj2;
        Integer numValueOf;
        C1565490qjQ c1565490qjQ;
        boolean zBooleanValue;
        LokiNativeDSLComponentConfig lokiNativeDSLComponentConfig;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        Object objCreateFailure3;
        Object obj3;
        String ugenTemplateUrl;
        AnonymousClass1905 anonymousClass1905;
        JsonObject jsonObject;
        String componentId;
        Intrinsics.checkNotNullParameter(mannorContextHolder, "mannorContextHolder");
        Intrinsics.checkNotNullParameter(componentData, "componentData");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = mannorContextHolder;
        this.LIZIZ = componentData;
        this.LIZJ = type;
        this.LIZLLL = false;
        this.LJ = false;
        this.LJFF = -1L;
        if (componentData.getRenderType() == 4) {
            this.LJIIIZ = new MannorUgenDelegate(mannorContextHolder, componentData, type);
        }
        if (componentData.getRenderType() == 5) {
            this.LJIIJ = new C21510418zz(mannorContextHolder);
        }
        LokiComponentData lokiComponentData = new LokiComponentData();
        ComponentData.LayoutInformation layoutInformation = componentData.getLayoutInformation();
        lokiComponentData.setComponentId((layoutInformation == null || (componentId = layoutInformation.getComponentId()) == null) ? "" : componentId);
        lokiComponentData.setType(type);
        lokiComponentData.setTemplateUrl(componentData.getUri());
        ComponentData.LayoutInformation layoutInformation2 = componentData.getLayoutInformation();
        LokiComponentData lokiComponentData2 = null;
        if (layoutInformation2 != null) {
            String slotName = layoutInformation2.getSlotName();
            if (slotName == null || slotName.length() == 0) {
                layoutInformation2.setSlotName(null);
            }
            String slotName2 = layoutInformation2.getSlotName();
            LokiLayoutParams lokiLayoutParams = new LokiLayoutParams(slotName2 == null ? "default" : slotName2, layoutInformation2.getWidth(), layoutInformation2.getHeight(), layoutInformation2.getVisible(), layoutInformation2.getTopToTopOf(), layoutInformation2.getTopToBottomOf(), layoutInformation2.getBottomToTopOf(), layoutInformation2.getBottomToBottomOf(), layoutInformation2.getLeftToLeftOf(), layoutInformation2.getLeftToRightOf(), layoutInformation2.getRightToRightOf(), layoutInformation2.getRightToLeftOf(), layoutInformation2.getOffsetLeft(), layoutInformation2.getOffsetRight(), layoutInformation2.getOffsetTop(), layoutInformation2.getOffsetBottom(), layoutInformation2.getRenderDelayTime(), layoutInformation2.getRenderMode(), layoutInformation2.getBackground(), null, null);
            lokiLayoutParams.setComponentIndex(componentData.getComponentIndex());
            lokiComponentData.setLayout(lokiLayoutParams);
        }
        C190B c190bLIZ = C21505118z8.LIZ.LIZ();
        if (c190bLIZ != null && (anonymousClass1905 = c190bLIZ.LJII) != null && (jsonObject = anonymousClass1905.LIZIZ) != null && jsonObject.has(lokiComponentData.getType())) {
            data = C557701zg.LIZ(lokiComponentData.getType(), jsonObject, componentData.getData());
        } else {
            data = componentData.getData();
        }
        lokiComponentData.setBusinessData(data);
        lokiComponentData.setComponentIndex(componentData.getComponentIndex());
        int renderType = componentData.getRenderType();
        if (renderType != 2) {
            if (renderType != 4) {
                if (renderType != 5) {
                    lokiComponentData.setComponentType(0);
                } else {
                    lokiComponentData.setComponentAccessKey(AdGeckoUtils.LIZ());
                    lokiComponentData.setComponentType(3);
                }
            } else {
                lokiComponentData.setComponentType(1);
                if (componentData.getDataModel() != null) {
                    Object dataModel = componentData.getDataModel();
                    obj3 = (TemplateData) (dataModel instanceof TemplateData ? dataModel : null);
                } else {
                    try {
                        objCreateFailure3 = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: X.1902
                        }.getType());
                        Result.m1866constructorimpl(objCreateFailure3);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.man1.com3.MannorLokiComponent", "initLokiComponentData", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure3 = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure3);
                    }
                    obj3 = (InterfaceC891803Tt) (Result.m1872isFailureimpl(objCreateFailure3) ? null : objCreateFailure3);
                    componentData.setDataModel(obj3);
                }
                TemplateData templateData = (TemplateData) obj3;
                if (templateData == null) {
                    ugenTemplateUrl = null;
                } else {
                    ugenTemplateUrl = templateData.getUgenTemplateUrl();
                }
                lokiComponentData.setTemplateUrl(ugenTemplateUrl);
            }
        } else {
            lokiComponentData.setComponentType(2);
        }
        this.LJI = lokiComponentData;
        if (this.LIZ.LIZ == null) {
            LJIJ("context_is_null", this.LIZJ);
        }
        Context context = this.LIZ.LIZ;
        if (context != null) {
            ComponentData componentData2 = this.LIZIZ;
            if (componentData2.getDataModel() != null) {
                Object dataModel2 = componentData2.getDataModel();
                obj2 = (TemplateData) (dataModel2 instanceof TemplateData ? dataModel2 : null);
            } else {
                try {
                    objCreateFailure2 = (InterfaceC891803Tt) new Gson().fromJson(componentData2.getData(), new TypeToken<TemplateData>() { // from class: X.1901
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.man1.com3.MannorLokiComponent", "initComponentPage", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                obj2 = (InterfaceC891803Tt) (Result.m1872isFailureimpl(objCreateFailure2) ? null : objCreateFailure2);
                componentData2.setDataModel(obj2);
            }
            TemplateData templateData2 = (TemplateData) obj2;
            if (templateData2 == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(templateData2.getFontScaleType());
            }
            this.LIZ.LIZLLL();
            if (numValueOf != null) {
                numValueOf.intValue();
            }
            ILokiBus iLokiBus = this.LIZ.LJIIL;
            LokiComponentData lokiComponentData3 = this.LJI;
            if (lokiComponentData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lokiComponentData");
            } else {
                lokiComponentData2 = lokiComponentData3;
            }
            if (this.LIZIZ.isGenericComponent() || (c1565490qjQ = this.LIZ.LJIILLIIL) == null) {
                c1565490qjQ = new C1565490qjQ(AdGeckoUtils.LIZ(), 2);
            }
            Map<String, ? extends ViewGroup> map = this.LIZ.LJIIJ;
            C1574470qxu c1574470qxu = new C1574470qxu(map == null ? MapsKt__MapsKt.emptyMap() : map, 2);
            ?? r6 = new InterfaceC1574150qxO() { // from class: X.18zQ
                @Override // X.InterfaceC1574150qxO
                public final View z1(String str) {
                    List listSplit$default;
                    InterfaceC877700YOn interfaceC877700YOnLJIIJ;
                    View viewRealView;
                    View viewZ1;
                    InterfaceC21508618zh interfaceC21508618zh = this.LIZ.LIZ.LJIIJJI;
                    if (interfaceC21508618zh != null && (viewZ1 = interfaceC21508618zh.z1(str)) != null) {
                        return viewZ1;
                    }
                    C21509918zu c21509918zu = this.LIZ;
                    if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                        Iterator it = listSplit$default.iterator();
                        while (it.hasNext()) {
                            arrayList.add(StringsKt__StringsKt.trim((CharSequence) it.next()).toString());
                        }
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            InterfaceC21506818zP interfaceC21506818zP = (InterfaceC21506818zP) ((LinkedHashMap) c21509918zu.LIZ.LJIIIIZZ).get(it2.next());
                            if (interfaceC21506818zP != null && (interfaceC877700YOnLJIIJ = interfaceC21506818zP.LJIIJ()) != null && (viewRealView = interfaceC877700YOnLJIIJ.realView()) != null) {
                                return viewRealView;
                            }
                        }
                        return null;
                    }
                    return null;
                }
            };
            C21510218zx c21510218zx = this.LIZ.LJIILL;
            C1525440pgp c1525440pgp = new C1525440pgp(c21510218zx.LIZ, c21510218zx.LIZIZ, c21510218zx.LIZJ);
            ?? r3 = new ILokiComponentLifeCycle() { // from class: X.18z2
                public final InterfaceC21504618z3 LIZ;

                @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
                public final void LJFF(InterfaceC21510018zv lokiComponent) {
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                }

                @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
                public final void onLoadTemplateFinish(InterfaceC21510018zv lokiComponent) {
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                }

                @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
                public final void onPageStart(InterfaceC21510018zv lokiComponent) {
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                }

                @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
                public final void onStartLoadTemplate(InterfaceC21510018zv lokiComponent) {
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                }

                {
                    this.LIZ = (InterfaceC21504618z3) ((LinkedHashMap) this.LIZIZ.LIZ.LJIIIZ).get(this.LIZIZ.LIZJ);
                }

                @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
                public final void LIZ(InterfaceC21510018zv lokiComponent) {
                    InterfaceC21504618z3 interfaceC21504618z3;
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    InterfaceC21506818zP interfaceC21506818zPLJFF = C21502818yl.LJFF(lokiComponent, this.LIZIZ.LIZ);
                    if (interfaceC21506818zPLJFF != null && (interfaceC21504618z3 = this.LIZ) != null) {
                        interfaceC21504618z3.LJIIJ(interfaceC21506818zPLJFF);
                    }
                }

                @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
                public final void LIZIZ(InterfaceC21510018zv lokiComponent) {
                    InterfaceC21504618z3 interfaceC21504618z3;
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    InterfaceC21506818zP interfaceC21506818zPLJFF = C21502818yl.LJFF(lokiComponent, this.LIZIZ.LIZ);
                    if (interfaceC21506818zPLJFF != null && (interfaceC21504618z3 = this.LIZ) != null) {
                        interfaceC21504618z3.LIZIZ(interfaceC21506818zPLJFF);
                    }
                }

                @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
                public final void LIZJ(InterfaceC21510018zv lokiComponent) {
                    InterfaceC21504618z3 interfaceC21504618z3;
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    InterfaceC21506818zP interfaceC21506818zPLJFF = C21502818yl.LJFF(lokiComponent, this.LIZIZ.LIZ);
                    if (interfaceC21506818zPLJFF != null && (interfaceC21504618z3 = this.LIZ) != null) {
                        interfaceC21504618z3.LJIIIZ(interfaceC21506818zPLJFF, new JSONObject());
                    }
                }

                @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
                public final void LIZLLL(InterfaceC21510018zv lokiComponent) {
                    InterfaceC21504618z3 interfaceC21504618z3;
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    InterfaceC21506818zP interfaceC21506818zPLJFF = C21502818yl.LJFF(lokiComponent, this.LIZIZ.LIZ);
                    if (interfaceC21506818zPLJFF != null && (interfaceC21504618z3 = this.LIZ) != null) {
                        interfaceC21504618z3.LIZ(interfaceC21506818zPLJFF);
                    }
                }

                @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
                public final void LJ(InterfaceC21510018zv lokiComponent) {
                    InterfaceC21504618z3 interfaceC21504618z3;
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    InterfaceC21506818zP interfaceC21506818zPLJFF = C21502818yl.LJFF(lokiComponent, this.LIZIZ.LIZ);
                    if (interfaceC21506818zPLJFF != null && (interfaceC21504618z3 = this.LIZ) != null) {
                        interfaceC21504618z3.LJII(interfaceC21506818zPLJFF);
                    }
                }

                @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
                public final void onRenderSuccess(InterfaceC21510018zv lokiComponent) {
                    InterfaceC21504618z3 interfaceC21504618z3;
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    InterfaceC21506818zP interfaceC21506818zPLJFF = C21502818yl.LJFF(lokiComponent, this.LIZIZ.LIZ);
                    if (interfaceC21506818zPLJFF != null && (interfaceC21504618z3 = this.LIZ) != null) {
                        interfaceC21504618z3.LJI(interfaceC21506818zPLJFF, new JSONObject());
                    }
                }

                @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
                public final void onStartLoad(InterfaceC21510018zv lokiComponent) {
                    Object objCreateFailure4;
                    Object obj4;
                    Integer numValueOf2;
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    InterfaceC21506818zP interfaceC21506818zPLJFF = C21502818yl.LJFF(lokiComponent, this.LIZIZ.LIZ);
                    if (interfaceC21506818zPLJFF == null) {
                        return;
                    }
                    ComponentData componentData3 = this.LIZIZ.LIZIZ;
                    if (componentData3.getDataModel() != null) {
                        Object dataModel3 = componentData3.getDataModel();
                        if (!(dataModel3 instanceof TemplateData)) {
                            dataModel3 = null;
                        }
                        obj4 = (TemplateData) dataModel3;
                    } else {
                        try {
                            objCreateFailure4 = (InterfaceC891803Tt) new Gson().fromJson(componentData3.getData(), new TypeToken<TemplateData>() { // from class: X.18z4
                            }.getType());
                            Result.m1866constructorimpl(objCreateFailure4);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.s.a.man1.com3.MannorLokiComponent$initComponentPage$3", "onStartLoad", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure4 = ResultKt.createFailure(th3);
                            Result.m1866constructorimpl(objCreateFailure4);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure4)) {
                            objCreateFailure4 = null;
                        }
                        obj4 = (InterfaceC891803Tt) objCreateFailure4;
                        componentData3.setDataModel(obj4);
                    }
                    TemplateData templateData3 = (TemplateData) obj4;
                    if (templateData3 != null && (numValueOf2 = Integer.valueOf(templateData3.getFontScaleType())) != null && numValueOf2.intValue() == 1) {
                        float fLIZLLL = this.LIZIZ.LIZ.LIZLLL();
                        IComponentView iComponentViewLJIIJ = lokiComponent.LJIIJ();
                        if (iComponentViewLJIIJ != null) {
                            iComponentViewLJIIJ.updateFontScale(fLIZLLL);
                        }
                    }
                    InterfaceC21504618z3 interfaceC21504618z3 = this.LIZ;
                    if (interfaceC21504618z3 != null) {
                        interfaceC21504618z3.LJ(interfaceC21506818zPLJFF, new JSONObject());
                    }
                }

                @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
                public final void LJI(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
                    InterfaceC21504618z3 interfaceC21504618z3;
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    Intrinsics.checkNotNullParameter(error, "error");
                    InterfaceC21506818zP interfaceC21506818zPLJFF = C21502818yl.LJFF(lokiComponent, this.LIZIZ.LIZ);
                    if (interfaceC21506818zPLJFF != null && (interfaceC21504618z3 = this.LIZ) != null) {
                        interfaceC21504618z3.LIZJ(interfaceC21506818zPLJFF, error.LIZ, error.LIZIZ, error.LIZJ, new JSONObject());
                    }
                }

                @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
                public final void LJII(InterfaceC21510018zv lokiComponent, JSONObject extra) throws JSONException {
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    InterfaceC21506818zP interfaceC21506818zPLJFF = C21502818yl.LJFF(lokiComponent, this.LIZIZ.LIZ);
                    if (interfaceC21506818zPLJFF == null) {
                        return;
                    }
                    this.LIZIZ.getClass();
                    try {
                        JSONObject jSONObjectOptJSONObject = extra.optJSONObject("ad_extra_data");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        jSONObjectOptJSONObject.put("source", C21509918zu.LJIIJJI(extra));
                        extra.put("ad_extra_data", jSONObjectOptJSONObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.man1.com3.MannorLokiComponent", "supplementAdExtraData", "java/lang/Exception", ProfileManager.VERSION);
                        String message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        C21504918z6.LIZIZ("Spider_Mannor_SDK_Crash", message);
                    }
                    InterfaceC21504618z3 interfaceC21504618z3 = this.LIZ;
                    if (interfaceC21504618z3 != null) {
                        interfaceC21504618z3.LJFF(interfaceC21506818zPLJFF, extra);
                    }
                }
            };
            Map<String, Object> map2 = this.LIZ.LJIIZILJ;
            map2.put("mannorComponentId", Long.valueOf(this.LIZIZ.getId()));
            this.LIZ.getClass();
            Boolean bool = this.LIZ.LJIJJ;
            if (bool == null) {
                zBooleanValue = true;
            } else {
                zBooleanValue = bool.booleanValue();
            }
            final MannorUgenDelegate mannorUgenDelegate = this.LJIIIZ;
            if (mannorUgenDelegate == null) {
                if (this.LJIIJ == null) {
                    lokiNativeDSLComponentConfig = new LokiNativeDSLComponentConfig();
                } else {
                    lokiNativeDSLComponentConfig = new AnonymousClass1900().LIZ;
                }
            } else {
                AnonymousClass1900 anonymousClass1900 = new AnonymousClass1900();
                anonymousClass1900.LIZ.LIZ = new ILokiUGenEventListener() { // from class: X.18zs
                    /* JADX WARN: Removed duplicated region for block: B:59:0x0194  */
                    @Override // com.bytedance.ies.android.loki_api.component.config.ILokiUGenEventListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public void onEvent(com.bytedance.ies.android.loki_api.component.config.LokiUGenEvent r18) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 417
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C21509718zs.onEvent(com.bytedance.ies.android.loki_api.component.config.LokiUGenEvent):void");
                    }
                };
                ILokiUGenTrackListener iLokiUGenTrackListener = new ILokiUGenTrackListener() { // from class: X.18zw
                    @Override // com.bytedance.ies.android.loki_api.component.config.ILokiUGenTrackListener
                    public final void onTemplateDrawReady() {
                    }

                    @Override // com.bytedance.ies.android.loki_api.component.config.ILokiUGenTrackListener
                    public final void onTemplateLayoutStart() {
                        mannorUgenDelegate.LJIIJJI = SystemClock.elapsedRealtime();
                    }

                    @Override // com.bytedance.ies.android.loki_api.component.config.ILokiUGenTrackListener
                    public final void onTemplateMeasureStart() {
                        mannorUgenDelegate.LJIIJ = SystemClock.elapsedRealtime();
                    }

                    @Override // com.bytedance.ies.android.loki_api.component.config.ILokiUGenTrackListener
                    public final void onTemplateParseBegin() {
                        MannorUgenDelegate mannorUgenDelegate2 = mannorUgenDelegate;
                        mannorUgenDelegate2.LJII = 0L;
                        mannorUgenDelegate2.LJIIIIZZ = SystemClock.elapsedRealtime();
                    }

                    @Override // com.bytedance.ies.android.loki_api.component.config.ILokiUGenTrackListener
                    public final void onTemplateRenderBegin() {
                        mannorUgenDelegate.LJIIIZ = SystemClock.elapsedRealtime();
                    }

                    @Override // com.bytedance.ies.android.loki_api.component.config.ILokiUGenTrackListener
                    public final void onTemplateLayoutReady() throws JSONException {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        MannorUgenDelegate mannorUgenDelegate2 = mannorUgenDelegate;
                        long j = jElapsedRealtime - mannorUgenDelegate2.LJIIJJI;
                        mannorUgenDelegate2.LJII += j;
                        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                        if (iAppLogDepend != null) {
                            JSONObject jSONObject = new JSONObject();
                            MannorUgenDelegate mannorUgenDelegate3 = mannorUgenDelegate;
                            jSONObject.put("rit", 28001);
                            jSONObject.put("component_id", 1282);
                            jSONObject.put("stage", UgenLoadStage.Layout.name());
                            jSONObject.put("duration", j);
                            jSONObject.put("total_duration", mannorUgenDelegate3.LJII);
                            iAppLogDepend.onEventV3Json("ugen_render_performance", jSONObject);
                        }
                        mannorUgenDelegate.LJII = 0L;
                    }

                    @Override // com.bytedance.ies.android.loki_api.component.config.ILokiUGenTrackListener
                    public final void onTemplateMeasureReady() throws JSONException {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        MannorUgenDelegate mannorUgenDelegate2 = mannorUgenDelegate;
                        long j = jElapsedRealtime - mannorUgenDelegate2.LJIIJ;
                        mannorUgenDelegate2.LJII += j;
                        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                        if (iAppLogDepend != null) {
                            JSONObject jSONObject = new JSONObject();
                            MannorUgenDelegate mannorUgenDelegate3 = mannorUgenDelegate;
                            jSONObject.put("rit", 28001);
                            jSONObject.put("component_id", 1282);
                            jSONObject.put("stage", UgenLoadStage.Measure.name());
                            jSONObject.put("duration", j);
                            jSONObject.put("total_duration", mannorUgenDelegate3.LJII);
                            iAppLogDepend.onEventV3Json("ugen_render_performance", jSONObject);
                        }
                    }

                    @Override // com.bytedance.ies.android.loki_api.component.config.ILokiUGenTrackListener
                    public final void onTemplateParserEnd() throws JSONException {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        MannorUgenDelegate mannorUgenDelegate2 = mannorUgenDelegate;
                        long j = jElapsedRealtime - mannorUgenDelegate2.LJIIIIZZ;
                        mannorUgenDelegate2.LJII += j;
                        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                        if (iAppLogDepend != null) {
                            JSONObject jSONObject = new JSONObject();
                            MannorUgenDelegate mannorUgenDelegate3 = mannorUgenDelegate;
                            jSONObject.put("rit", 28001);
                            jSONObject.put("component_id", 1282);
                            jSONObject.put("stage", UgenLoadStage.TemplateParse.name());
                            jSONObject.put("duration", j);
                            jSONObject.put("total_duration", mannorUgenDelegate3.LJII);
                            iAppLogDepend.onEventV3Json("ugen_render_performance", jSONObject);
                        }
                    }

                    @Override // com.bytedance.ies.android.loki_api.component.config.ILokiUGenTrackListener
                    public final void onTemplateRenderEnd(Integer num, String str) throws JSONException {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        MannorUgenDelegate mannorUgenDelegate2 = mannorUgenDelegate;
                        long j = jElapsedRealtime - mannorUgenDelegate2.LJIIIZ;
                        mannorUgenDelegate2.LJII += j;
                        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                        if (iAppLogDepend != null) {
                            JSONObject jSONObject = new JSONObject();
                            MannorUgenDelegate mannorUgenDelegate3 = mannorUgenDelegate;
                            jSONObject.put("rit", 28001);
                            jSONObject.put("component_id", 1282);
                            jSONObject.put("stage", UgenLoadStage.TemplateRender.name());
                            jSONObject.put("errorCode", num);
                            jSONObject.put("duration", j);
                            jSONObject.put("total_duration", mannorUgenDelegate3.LJII);
                            iAppLogDepend.onEventV3Json("ugen_render_performance", jSONObject);
                        }
                    }
                };
                lokiNativeDSLComponentConfig = anonymousClass1900.LIZ;
                lokiNativeDSLComponentConfig.LIZIZ = iLokiUGenTrackListener;
            }
            Boolean bool2 = this.LIZ.LJIJJLI;
            if (bool2 == null) {
                zBooleanValue2 = false;
            } else {
                zBooleanValue2 = bool2.booleanValue();
            }
            C1574690qyG c1574690qyG = new C1574690qyG();
            this.LIZ.getClass();
            c1574690qyG.LIZ.LIZJ = "";
            this.LIZ.getClass();
            C1574670qyE c1574670qyE = c1574690qyG.LIZ;
            c1574670qyE.LIZLLL = "";
            C1574080qxH c1574080qxH = new C1574080qxH(zBooleanValue, zBooleanValue2, c1574670qyE, lokiNativeDSLComponentConfig, 8);
            Boolean bool3 = this.LIZ.LJJIIJ;
            if (bool3 == null) {
                zBooleanValue3 = false;
            } else {
                zBooleanValue3 = bool3.booleanValue();
            }
            c1574080qxH.LIZ = zBooleanValue3;
            C1574800qyR c1574800qyR = new C1574800qyR(context, iLokiBus, lokiComponentData2, c1565490qjQ, c1574470qxu, r6, c1525440pgp, r3, map2, c1574080qxH, this.LIZ.LJIILL.LIZLLL);
            final int renderType2 = this.LIZIZ.getRenderType();
            c1574800qyR.LIZ = new IHostResourceLoadDepend() { // from class: X.0wbL
                @Override // com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend
                public final String LIZ(String str) {
                    return null;
                }

                @Override // com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend
                public final void LIZIZ(String str, C1575060qyr callback) {
                    C190B c190bLIZ2;
                    C0G91 c0g91;
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    if (str == null || (c190bLIZ2 = C21505118z8.LIZ.LIZ()) == null || (c0g91 = c190bLIZ2.LJFF) == null) {
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C373590Ee2(CoroutineExceptionHandler.Key))), null, null, new MannorLokiComponent$createResourceLoadDepend$1$getTemplateFromUrl$1(str, renderType2, this, callback, c0g91, null), 3, null);
                }
            };
            C21505818zF c21505818zF = this.LIZ;
            final InterfaceC21506018zH interfaceC21506018zH = c21505818zF.LJJIFFI;
            if (interfaceC21506018zH != null) {
                c1574800qyR.LIZIZ = new InterfaceC1559530qZo() { // from class: X.18zr
                    @Override // X.InterfaceC1559530qZo
                    public final boolean LIZ(InterfaceC21510018zv lokiComponent) {
                        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                        interfaceC21506018zH.LIZ(lokiComponent);
                        return false;
                    }

                    @Override // X.InterfaceC1559530qZo
                    public final boolean LIZIZ(Function2<? super Boolean, ? super String, Unit> onShow) {
                        Intrinsics.checkNotNullParameter(onShow, "onShow");
                        return interfaceC21506018zH.LIZIZ(onShow);
                    }
                };
            }
            c1574800qyR.LIZJ = c21505818zF.LJJIII;
            this.LJII = c1574800qyR;
        }
        InterfaceC21504618z3 interfaceC21504618z3LJ = this.LIZ.LJ(this.LIZJ);
        if (interfaceC21504618z3LJ != null) {
            interfaceC21504618z3LJ.LJIIIIZZ(this);
        }
        C1574800qyR c1574800qyR2 = this.LJII;
        if (c1574800qyR2 != null && (interfaceC1574810qySLIZ = C1565470qjO.LIZJ.LIZ()) != null) {
            interfaceC21510018zvCreateComponent = interfaceC1574810qySLIZ.createComponent(c1574800qyR2);
        } else {
            interfaceC21510018zvCreateComponent = null;
        }
        this.LJIIIIZZ = interfaceC21510018zvCreateComponent;
        if (interfaceC21510018zvCreateComponent == null) {
            LJIJ("loki_reflect_fail", this.LIZJ);
        }
        MannorUgenDelegate mannorUgenDelegate2 = this.LJIIIZ;
        if (mannorUgenDelegate2 != null) {
            mannorUgenDelegate2.LIZLLL = interfaceC21510018zvCreateComponent;
            ComponentData componentData3 = mannorUgenDelegate2.LIZIZ;
            if (componentData3.getDataModel() != null) {
                Object dataModel3 = componentData3.getDataModel();
                obj = (TemplateData) (dataModel3 instanceof TemplateData ? dataModel3 : null);
            } else {
                try {
                    objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData3.getData(), new TypeToken<TemplateData>() { // from class: X.1904
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.man1.com3.ugen.MannorUgenDelegate", "in", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th3);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                obj = (InterfaceC891803Tt) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
                componentData3.setDataModel(obj);
            }
            TemplateData templateData3 = (TemplateData) obj;
            mannorUgenDelegate2.LJI = templateData3;
            if (templateData3 != null && templateData3.getTemplateType() == 0) {
                C21509818zt c21509818zt = mannorUgenDelegate2.LJ;
                MannorContextProviderFactory contextData = mannorUgenDelegate2.LIZ.LJIILL.LIZIZ;
                TemplateData templateData4 = mannorUgenDelegate2.LJI;
                c21509818zt.getClass();
                Intrinsics.checkNotNullParameter(contextData, "contextData");
                c21509818zt.LJFF = contextData;
                if (templateData4 != null) {
                    c21509818zt.LJI = templateData4;
                }
                c21509818zt.LIZJ.LIZ(contextData);
                c21509818zt.LIZLLL.LIZ(contextData);
                c21509818zt.LJ.LIZ(contextData);
            }
        }
        C21510418zz c21510418zz = this.LJIIJ;
        if (c21510418zz != null) {
            c21510418zz.LIZ = this.LJIIIIZZ;
        }
    }
}
