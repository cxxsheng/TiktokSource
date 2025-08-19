package X;

import android.net.Uri;
import android.view.View;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.discover.absettings.FoldFEBugFix;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.search.dynamic.ab.DynamicCardCheckSwitch;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardEngine;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.android.cachalot.api.Trigger;
import com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;

/* renamed from: X.0Yul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C893560Yul extends AbsSearchViewHolder implements InterfaceC889970Yoy, InterfaceC887500Ykz, InterfaceC2295661Emf {
    public final DynamicCardContext h;
    public final DynamicCardEngine i;
    public DynamicCardData j;
    public C893960YvP k;
    public C786290Um8 l;

    /* renamed from: m, reason: collision with root package name */
    public int f2645m;
    public int n;
    public boolean o;

    @Override // X.InterfaceC2295661Emf
    public final void LLLLLJLJLL(boolean z) {
    }

    public void s2() {
    }

    @Override // X.InterfaceC889970Yoy
    public final DynamicCardContext LJIIJJI() {
        return this.h;
    }

    @Override // X.InterfaceC889970Yoy
    public final DynamicCardEngine LJLILLLLZI() {
        return this.i;
    }

    @Override // X.InterfaceC2295661Emf
    public final void LLL() {
        this.h.j.LJJII = null;
    }

    @Override // X.InterfaceC2295661Emf
    public final void LLLLLIL() {
        this.i.LJIIZILJ();
    }

    @Override // X.InterfaceC887500Ykz
    public void onViewRecycled() throws JSONException {
        this.i.onViewRecycled();
        this.o = true;
    }

    @Override // X.InterfaceC2295661Emf
    public final void LLI() {
        this.i.LJIIZILJ();
        C894160Yvj c894160Yvj = this.i.i;
        C893950YvO c893950YvO = c894160Yvj.f;
        if (c893950YvO != null && c893950YvO.LIZLLL.LIZ && c894160Yvj.k) {
            C1186340grt.LIZIZ("RenderChoreographer.startLynxRuntime");
            c894160Yvj.k = false;
            c893950YvO.LIZ.startLynxRuntime();
        }
        this.i.i.LJIJ();
    }

    public final void v2() {
        SearchDynamicPatch dynamicPatch;
        int rank;
        int adapterPosition;
        InterfaceC893600Yup interfaceC893600Yup;
        DynamicCardContext dynamicCardContext = this.h;
        dynamicCardContext.l.LIZJ();
        dynamicCardContext.l.LIZIZ();
        DynamicCardData dynamicCardData = this.j;
        AbstractC1023460cdB<?, ?> abstractC1023460cdB = null;
        if (dynamicCardData == null || dynamicCardData.getDynamicPatch() == null) {
            SearchTool.LIZJ("dynamic patch is null");
        }
        DynamicCardData dynamicCardData2 = this.j;
        if (dynamicCardData2 != null && (dynamicPatch = dynamicCardData2.getDynamicPatch()) != null) {
            C0YD0 c0yd0LIZ = this.h.l.LIZ();
            if ((c0yd0LIZ instanceof C0YD0) && c0yd0LIZ != null) {
                c0yd0LIZ.LIZ = dynamicPatch;
                c0yd0LIZ.LIZLLL = LJJJIL();
                C893960YvP c893960YvP = this.k;
                if (c893960YvP != null) {
                    abstractC1023460cdB = (AbstractC1023460cdB) C889670YoU.LIZIZ(c893960YvP, "search_list_model");
                }
                c0yd0LIZ.LJIIJ = abstractC1023460cdB;
                DynamicCardData dynamicCardData3 = this.j;
                if (dynamicCardData3 != null) {
                    rank = dynamicCardData3.getRank();
                } else {
                    rank = -1;
                }
                c0yd0LIZ.LJIIL = rank;
                c0yd0LIZ.LJIILL = this.h.d;
                c0yd0LIZ.LJIIZILJ = new WeakReference<>(this.itemView);
                C893960YvP c893960YvP2 = this.k;
                if (c893960YvP2 != null && (interfaceC893600Yup = c893960YvP2.LJI) != null) {
                    adapterPosition = interfaceC893600Yup.getAdapterPosition();
                } else {
                    adapterPosition = getAdapterPosition();
                }
                c0yd0LIZ.LJIJ = Integer.valueOf(adapterPosition);
            }
        }
    }

    @Override // X.InterfaceC2295661Emf
    public final void z0(Trigger trigger) {
        this.h.j.LJJII = trigger;
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C893560Yul(DynamicCardContext cardContext) {
        super(cardContext.o.LIZIZ());
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.h = cardContext;
        DynamicCardEngine dynamicCardEngine = new DynamicCardEngine(cardContext, this);
        this.i = dynamicCardEngine;
        this.f2645m = -1;
        this.n = cardContext.c.g.LIZIZ(cardContext);
        this.o = true;
        if (!dynamicCardEngine.a.c.j && ((Boolean) DynamicCardCheckSwitch.LIZIZ.getValue()).booleanValue()) {
            this.l = new C786290Um8();
        }
    }

    public final void w2(C893960YvP c893960YvP) {
        TemplateData templateData;
        String sessionId;
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "DynamicCardViewHolder:resolveInjectData");
        }
        try {
            DynamicCardContext dynamicCardContext = this.h;
            Map<String, Object> mapLIZJ = dynamicCardContext.k.LIZJ(dynamicCardContext, c893960YvP);
            AnnieXLynxModel annieXLynxModel = c893960YvP.LIZ;
            if (annieXLynxModel != null && (sessionId = annieXLynxModel.getSessionId()) != null) {
                mapLIZJ.put("reactId", sessionId);
            }
            Object linkedHashMap = c893960YvP.LJ;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
            }
            Intrinsics.checkNotNull(linkedHashMap, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
            Map<String, ? extends Object> mapAsMutableMap = TypeIntrinsics.asMutableMap(linkedHashMap);
            c893960YvP.LJ = mapAsMutableMap;
            mapAsMutableMap.put("tmp_extra_lynx_inject_data", mapLIZJ);
            AnnieXLynxModel annieXLynxModel2 = c893960YvP.LIZ;
            if (annieXLynxModel2 != null && (templateData = annieXLynxModel2.getTemplateData()) != null) {
                for (Map.Entry<String, Object> entry : mapLIZJ.entrySet()) {
                    templateData.put(entry.getKey(), entry.getValue());
                }
            }
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "DynamicCardViewHolder:resolveInjectData");
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    public final void t2(C893960YvP dynamicData, int i) {
        boolean z;
        View view;
        boolean z2;
        boolean isSSR;
        Integer intOrNull;
        C786290Um8 c786290Um8;
        String schema;
        SearchDynamicPatch dynamicPatch;
        Integer hydrateType;
        SearchDynamicPatch dynamicPatch2;
        String schema2;
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "DynamicCardViewHolder:onBind");
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dynamicCardEngine.bind: ");
            sb.append(i);
            CachalotALog.LJ("GenericDynamicCard", StringBuilderCache.release(sb));
            String strValueOf = String.valueOf(C893590Yuo.LIZ.getAndIncrement());
            SearchDynamicPatch searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(dynamicData);
            int iIntValue = 1;
            if (searchDynamicPatchLIZIZ == null || !searchDynamicPatchLIZIZ.isPatchUpdate()) {
                z = false;
            } else {
                z = true;
            }
            String schema3 = null;
            if (z) {
                this.l = null;
            }
            if (this.l != null) {
                this.i.l = strValueOf;
                DynamicCardEngine dynamicCardEngine = this.i;
                C786290Um8 c786290Um82 = this.l;
                dynamicCardEngine.k = c786290Um82;
                if (c786290Um82 != null) {
                    c786290Um82.LIZ(strValueOf).LIZLLL();
                }
                C786290Um8 c786290Um83 = this.l;
                if (c786290Um83 != null) {
                    InterfaceC893970YvQ<C893610Yuq> interfaceC893970YvQLIZ = c786290Um83.LIZ(strValueOf);
                    DynamicCardContext dynamicCardContext = this.h;
                    String str = dynamicCardContext.d;
                    C893570Yum c893570YumLIZ = C893570Yum.LIZ(dynamicCardContext.j);
                    SearchDynamicPatch searchDynamicPatchLIZIZ2 = C889660YoT.LIZIZ(dynamicData);
                    if (searchDynamicPatchLIZIZ2 != null) {
                        schema3 = searchDynamicPatchLIZIZ2.getSchema();
                    }
                    String name = ThreadMethodProxy.currentThread().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    interfaceC893970YvQLIZ.LIZ(new C893610Yuq(i, str, c893570YumLIZ, schema3, name));
                }
            }
            AbstractC894190Yvm abstractC894190YvmLIZIZ = this.h.g.LIZIZ();
            if (abstractC894190YvmLIZIZ != null) {
                abstractC894190YvmLIZIZ.LJJIJIL();
            }
            DynamicCardContext dynamicCardContext2 = this.h;
            int iLIZIZ = dynamicCardContext2.c.g.LIZIZ(dynamicCardContext2);
            if (u2(dynamicData, i, iLIZIZ)) {
                DynamicCardEngine dynamicCardEngine2 = this.i;
                dynamicCardEngine2.getClass();
                dynamicCardEngine2.g.LJFF(dynamicData);
                dynamicCardEngine2.a.c.LIZLLL(dynamicCardEngine2);
                C894160Yvj c894160Yvj = this.i.i;
                C893950YvO c893950YvO = c894160Yvj.f;
                if (c893950YvO != null && c893950YvO.LIZLLL.LIZ && c894160Yvj.k) {
                    C1186340grt.LIZIZ("RenderChoreographer.startLynxRuntime");
                    c894160Yvj.k = false;
                    c893950YvO.LIZ.startLynxRuntime();
                }
                AnnieXLynxView annieXLynxView = this.i.e;
                if ((annieXLynxView instanceof AnnieXLynxView) && annieXLynxView != null) {
                    annieXLynxView.onShow();
                }
                AbstractC894190Yvm abstractC894190YvmLIZIZ2 = this.h.g.LIZIZ();
                if (abstractC894190YvmLIZIZ2 != null) {
                    abstractC894190YvmLIZIZ2.LJIILLIIL();
                }
                AbstractC894190Yvm abstractC894190YvmLIZIZ3 = this.h.g.LIZIZ();
                if (abstractC894190YvmLIZIZ3 != null) {
                    abstractC894190YvmLIZIZ3.LJJIJIIJIL();
                }
                this.h.j.LJIJ = true;
                this.o = false;
                C786290Um8 c786290Um84 = this.l;
                if (c786290Um84 != null) {
                    InterfaceC893970YvQ<C893610Yuq> interfaceC893970YvQLIZ2 = c786290Um84.LIZ(strValueOf);
                    DynamicCardContext dynamicCardContext3 = this.h;
                    String str2 = dynamicCardContext3.d;
                    C893570Yum c893570YumLIZ2 = C893570Yum.LIZ(dynamicCardContext3.j);
                    SearchDynamicPatch searchDynamicPatchLIZIZ3 = C889660YoT.LIZIZ(dynamicData);
                    if (searchDynamicPatchLIZIZ3 != null) {
                        schema2 = searchDynamicPatchLIZIZ3.getSchema();
                    } else {
                        schema2 = null;
                    }
                    String name2 = ThreadMethodProxy.currentThread().getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    interfaceC893970YvQLIZ2.LIZ(new C893610Yuq(i, str2, c893570YumLIZ2, schema2, name2));
                    C786290Um8 c786290Um85 = this.l;
                    if (c786290Um85 != null) {
                        c786290Um85.LIZ(strValueOf).LJIIIIZZ();
                    }
                }
            } else {
                DynamicCardData dynamicCardData = (DynamicCardData) C889670YoU.LIZ(dynamicData);
                this.j = dynamicCardData;
                this.k = dynamicData;
                this.f2645m = i;
                Intrinsics.checkNotNull(dynamicCardData);
                dynamicCardData.setRank(i);
                this.n = iLIZIZ;
                this.o = false;
                if (DynamicTool.LIZIZ()) {
                    TraceEvent.beginSection(0L, "DynamicCardViewHolder:onPrepareBind");
                }
                try {
                    v2();
                    if (DynamicTool.LIZIZ()) {
                        TraceEvent.endSection(0L, "DynamicCardViewHolder:onPrepareBind");
                    }
                    C893570Yum c893570Yum = this.h.j;
                    FeedCardHost feedCardHost = this.a;
                    if (feedCardHost == null || (view = feedCardHost.getView()) == null) {
                        view = this.itemView;
                    }
                    boolean zContainsKey = ((ConcurrentHashMap) C895330Yxc.LIZ).containsKey(Integer.valueOf(view.hashCode()));
                    c893570Yum.LJFF = zContainsKey;
                    if (!c893570Yum.LIZLLL && !c893570Yum.LJ && !zContainsKey && !c893570Yum.LJI) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    c893570Yum.LIZLLL = z2;
                    c893570Yum.LJII = false;
                    DynamicCardData dynamicCardData2 = this.j;
                    if (dynamicCardData2 != null && (dynamicPatch2 = dynamicCardData2.getDynamicPatch()) != null) {
                        isSSR = dynamicPatch2.getIsSSR();
                    } else {
                        isSSR = false;
                    }
                    c893570Yum.LJIIJJI = isSSR;
                    DynamicCardData dynamicCardData3 = this.j;
                    if (dynamicCardData3 != null && (dynamicPatch = dynamicCardData3.getDynamicPatch()) != null && (hydrateType = dynamicPatch.getHydrateType()) != null) {
                        iIntValue = hydrateType.intValue();
                    }
                    c893570Yum.LJIIL = iIntValue;
                    c893570Yum.LIZ = c893570Yum.LIZLLL;
                    c893570Yum.LJIJ = false;
                    C786290Um8 c786290Um86 = this.l;
                    if (c786290Um86 != null) {
                        InterfaceC893970YvQ<C893610Yuq> interfaceC893970YvQLIZ3 = c786290Um86.LIZ(strValueOf);
                        DynamicCardContext dynamicCardContext4 = this.h;
                        String str3 = dynamicCardContext4.d;
                        C893570Yum c893570YumLIZ3 = C893570Yum.LIZ(dynamicCardContext4.j);
                        SearchDynamicPatch searchDynamicPatchLIZIZ4 = C889660YoT.LIZIZ(dynamicData);
                        if (searchDynamicPatchLIZIZ4 != null) {
                            schema = searchDynamicPatchLIZIZ4.getSchema();
                        } else {
                            schema = null;
                        }
                        String name3 = ThreadMethodProxy.currentThread().getName();
                        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                        interfaceC893970YvQLIZ3.LIZ(new C893610Yuq(i, str3, c893570YumLIZ3, schema, name3));
                    }
                    AnnieXLynxModel annieXLynxModelLIZJ = this.h.f.LIZJ(dynamicData);
                    dynamicData.LIZ = annieXLynxModelLIZJ;
                    this.h.j.LJIIJJI = annieXLynxModelLIZJ.isSSR();
                    C893570Yum c893570Yum2 = this.h.j;
                    Uri originalUri = annieXLynxModelLIZJ.getOriginalUri();
                    Intrinsics.checkNotNullParameter(originalUri, "<this>");
                    String queryParameter = originalUri.getQueryParameter("search_dynamic_reload_method");
                    if (queryParameter == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) == null || !C3242017l.LIZ.contains(intOrNull)) {
                        intOrNull = null;
                    }
                    c893570Yum2.LJIIJ = intOrNull;
                    String queryParameter2 = annieXLynxModelLIZJ.getOriginalUri().getQueryParameter("search_dynamic_enable_pending_js");
                    if (queryParameter2 != null) {
                        C893570Yum c893570Yum3 = this.h.j;
                        if (c893570Yum3.LIZLLL) {
                            c893570Yum3.LIZ = Intrinsics.areEqual(queryParameter2, ProfileManager.VERSION);
                        }
                    }
                    this.h.LIZJ().registerHolder(C892520Yt5.class, new C892520Yt5(this.f2645m, this.i.LJIILLIIL(), this.h.d));
                    if (!this.i.a.j.LJJ) {
                        w2(dynamicData);
                    }
                    boolean zLJI = this.i.LJI(dynamicData, strValueOf);
                    s2();
                    AbstractC894190Yvm abstractC894190YvmLIZIZ4 = this.h.g.LIZIZ();
                    if (abstractC894190YvmLIZIZ4 != null) {
                        abstractC894190YvmLIZIZ4.LJJIJIIJIL();
                    }
                    if (zLJI && (c786290Um8 = this.l) != null) {
                        c786290Um8.LIZ(strValueOf).LJIIIIZZ();
                    }
                    SearchDynamicPatch searchDynamicPatchLIZIZ5 = C889660YoT.LIZIZ(dynamicData);
                    if (searchDynamicPatchLIZIZ5 != null) {
                        searchDynamicPatchLIZIZ5.setPatchUpdate(false);
                    }
                } catch (Throwable th) {
                    if (DynamicTool.LIZIZ()) {
                        TraceEvent.endSection(0L, "DynamicCardViewHolder:onPrepareBind");
                    }
                    throw th;
                }
            }
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "DynamicCardViewHolder:onBind");
            }
        }
    }

    public final boolean u2(C893960YvP c893960YvP, int i, int i2) {
        boolean z;
        boolean z2;
        Object obj;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        DynamicCardData dynamicCardData;
        if (Intrinsics.areEqual(this.j, C889670YoU.LIZ(c893960YvP)) && this.j != null) {
            z = true;
        } else {
            z = false;
        }
        int i3 = this.f2645m;
        if (i == i3 && i3 != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        DynamicCardData dynamicCardData2 = this.j;
        Object obj2 = null;
        if (dynamicCardData2 != null) {
            obj = dynamicCardData2.cardLynxModel;
        } else {
            obj = null;
        }
        SearchDynamicPatch searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP);
        if (searchDynamicPatchLIZIZ != null) {
            obj2 = searchDynamicPatchLIZIZ.cardLynxModel;
        }
        if (Intrinsics.areEqual(obj, obj2) && (dynamicCardData = this.j) != null && dynamicCardData.cardLynxModel != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        DynamicCardEngine dynamicCardEngine = this.i;
        if (dynamicCardEngine.i.h && dynamicCardEngine.e != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        SearchDynamicPatch searchDynamicPatchLIZIZ2 = C889660YoT.LIZIZ(c893960YvP);
        if (searchDynamicPatchLIZIZ2 != null && !searchDynamicPatchLIZIZ2.isPatchUpdate()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (i2 != this.n) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (FoldFEBugFix.LIZ()) {
            if (z && z3 && z2 && z4 && z5) {
                if (!this.o || !z6) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (z && z3 && z2 && z4 && z5) {
            return true;
        }
        return false;
    }
}
