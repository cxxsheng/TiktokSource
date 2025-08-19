package com.bytedance.android.ecom.arch.slice;

import X.C324510Ch4;
import X.C324520Ch5;
import X.C324540Ch7;
import X.C324550Ch8;
import X.C324830Cha;
import android.app.Activity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ecom.arch.SliceContainer;
import com.bytedance.android.ecom.arch.expr.ISlcExprEnv;
import com.bytedance.android.ecom.arch.expr.ISlcExprFunc;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionExtension$registerActions$1;
import com.bytedance.android.ecom.arch.slice.action.ActionExtension$registerActions$2;
import com.bytedance.android.ecom.arch.slice.action.ActionExtensionKt;
import com.bytedance.android.ecom.arch.slice.action.ActionTypes;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcRecyclerAdapter;
import com.bytedance.android.ecom.arch.slice.adapter.SlcAdapterHelper;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.ISlcTemplateCreateListener;
import com.bytedance.android.ecom.arch.slice.render.ISlcTemplateProvider;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplateLoadResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class SlcContext extends SlcRenderContext {
    public Function0<? extends List<? extends ISlice>> LIZ;
    public ISlcTemplateLoader LIZIZ;
    public boolean LIZJ;
    public final RecyclerView LIZLLL;
    public final ActionContext LJ;
    public final SlcAdapterHelper LJFF;
    public final ISlcTemplateStore LJI;
    public Map<String, ? extends Object> LJII;

    public SlcContext() {
        throw null;
    }

    public final ActionContext getActionContext() {
        return this.LJ;
    }

    public final SlcAdapterHelper getAdapterHelper() {
        return this.LJFF;
    }

    public final Map<String, Object> getGlobalData() {
        return this.LJII;
    }

    public final ISlcTemplateStore getTemplateStore() {
        return this.LJI;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext
    public void destroy() {
        super.destroy();
        setEnableGeckoPreload(false);
    }

    public final ISlcRecyclerAdapter LIZ() {
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView = this.LIZLLL;
        Object obj = null;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        } else {
            adapter = null;
        }
        if (adapter instanceof ISlcRecyclerAdapter) {
            obj = adapter;
        }
        return (ISlcRecyclerAdapter) obj;
    }

    public final List<ISlice> getFlattenSlices() {
        List<? extends ISlice> listInvoke;
        List<ISlice> listEmptyList;
        Function0<? extends List<? extends ISlice>> function0 = this.LIZ;
        if (function0 != null && (listInvoke = function0.invoke()) != null && !listInvoke.isEmpty()) {
            ISlcRecyclerAdapter iSlcRecyclerAdapterLIZ = LIZ();
            if (iSlcRecyclerAdapterLIZ == null || (listEmptyList = iSlcRecyclerAdapterLIZ.getFlattenList()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList(listInvoke.size() + listEmptyList.size());
            arrayList.addAll(listInvoke);
            arrayList.addAll(listEmptyList);
            return arrayList;
        }
        ISlcRecyclerAdapter iSlcRecyclerAdapterLIZ2 = LIZ();
        if (iSlcRecyclerAdapterLIZ2 == null) {
            return null;
        }
        return iSlcRecyclerAdapterLIZ2.getFlattenList();
    }

    public final void setGlobalData(Map<String, ? extends Object> map) {
        this.LJII = map;
    }

    public final void setSlicePreloaded(ISlcTemplateLoader iSlcTemplateLoader) {
        this.LIZIZ = iSlcTemplateLoader;
    }

    public final void setEnableGeckoPreload(boolean z) {
        if (this.LIZJ == z) {
            return;
        }
        this.LIZJ = z;
        if (z) {
            ISlcTemplateLoader iSlcTemplateLoader = this.LIZIZ;
            if (iSlcTemplateLoader != null) {
                iSlcTemplateLoader.release();
            }
            ISlcTemplateLoader pageLoader = SlcGeckoTemplateMgr.INSTANCE.getPageLoader(this, getBiz());
            this.LIZIZ = pageLoader;
            if (pageLoader != null) {
                pageLoader.preCreateTemplateView(this);
                return;
            }
            return;
        }
        ISlcTemplateLoader iSlcTemplateLoader2 = this.LIZIZ;
        if (iSlcTemplateLoader2 == null) {
            return;
        }
        iSlcTemplateLoader2.release();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SlcContext(Activity activity, RecyclerView recyclerView, ActionContext actionContext, SlcAdapterHelper slcAdapterHelper, String str, SlcExprContext slcExprContext, ISlcTemplateStore iSlcTemplateStore, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        actionContext = (i & 4) != 0 ? null : actionContext;
        slcAdapterHelper = (i & 8) != 0 ? new SlcAdapterHelper(0) : slcAdapterHelper;
        str = (i & 16) != 0 ? "" : str;
        slcExprContext = (i & 32) != 0 ? new SlcExprContext(new SlcExprCacheManager(1000)) : slcExprContext;
        iSlcTemplateStore = (i & 64) != 0 ? new DefaultSlcTemplateStore() : iSlcTemplateStore;
        map = (i & 128) != 0 ? null : map;
        super(activity, str, slcExprContext);
        this.LIZLLL = recyclerView;
        this.LJ = actionContext;
        this.LJFF = slcAdapterHelper;
        this.LJI = iSlcTemplateStore;
        this.LJII = map;
        C324830Cha.LIZIZ.getClass();
        if (!C324830Cha.LIZ) {
            C324830Cha.LIZ = true;
            SliceContainer sliceContainer = SliceContainer.INSTANCE;
            ActionExtension$registerActions$1 actionExtension$registerActions$1 = (ActionExtension$registerActions$1) new Function0<C324510Ch4>() { // from class: com.bytedance.android.ecom.arch.slice.action.ActionExtension$registerActions$1
                /* JADX WARN: Type inference failed for: r0v0, types: [X.0Ch4] */
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ C324510Ch4 invoke() {
                    return new CommonActionHandler<C324520Ch5>() { // from class: X.0Ch4
                        @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
                        public final CheckParamResult<C324520Ch5> checkParam(SlcCommonAction slcCommonAction, Map<String, ? extends Object> map2, ActionUIContext actionUIContext) {
                            if (map2 != null) {
                                Object obj = map2.get("slice_id");
                                Object obj2 = null;
                                if (!(obj instanceof String)) {
                                    obj = null;
                                }
                                String str2 = (String) obj;
                                Object obj3 = map2.get("filter");
                                if (!(obj3 instanceof String)) {
                                    obj3 = null;
                                }
                                String str3 = (String) obj3;
                                if ((str2 == null || StringsKt__StringsKt.isBlank(str2)) && (str3 == null || StringsKt__StringsKt.isBlank(str3))) {
                                    return CheckParamResult.Companion.errorResult("slice_id 和 filter都为空");
                                }
                                Object obj4 = slcCommonAction.getData().get("incoming_data");
                                if (obj4 instanceof Map) {
                                    obj2 = obj4;
                                }
                                Map map3 = (Map) obj2;
                                if (map3 != null && !map3.isEmpty()) {
                                    return CheckParamResult.Companion.normalResult(new C324520Ch5(str2, str3, map3));
                                }
                                return CheckParamResult.Companion.errorResult("incoming_data为空");
                            }
                            return CheckParamResult.Companion.errorResult("params is null");
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
                        public final void onHandle(ActionContext actionContext2, SlcCommonAction slcCommonAction, C324520Ch5 c324520Ch5, ActionUIContext actionUIContext) {
                            Map<String, Object> map2;
                            List<ISlice> flattenSlices;
                            Object next;
                            Map<String, ? extends Object> mapLIZJ;
                            C324520Ch5 c324520Ch52 = c324520Ch5;
                            if (c324520Ch52 != null && (map2 = c324520Ch52.LIZJ) != null && actionUIContext != null && (flattenSlices = ActionExtensionKt.getFlattenSlices(actionUIContext)) != null) {
                                String str2 = c324520Ch52.LIZIZ;
                                String str3 = c324520Ch52.LIZ;
                                if (str3 != null && (!StringsKt__StringsKt.isBlank(str3))) {
                                    Iterator<T> it = flattenSlices.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            ISlice iSlice = (ISlice) next;
                                            boolean zAreEqual = Intrinsics.areEqual(iSlice.getSliceId(), str3);
                                            if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
                                                if (zAreEqual && Intrinsics.areEqual(Boolean.TRUE, ActionExtensionKt.LIZIZ(actionUIContext, str2, iSlice))) {
                                                    break;
                                                }
                                            } else if (zAreEqual) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    ISlice iSlice2 = (ISlice) next;
                                    if (iSlice2 != null && (mapLIZJ = ActionExtensionKt.LIZJ(actionUIContext, map2, iSlice2, 0, 24)) != null) {
                                        iSlice2.updateData(mapLIZJ, 0, true);
                                        return;
                                    }
                                    return;
                                }
                                if (str2 == null || !(!StringsKt__StringsKt.isBlank(str2))) {
                                    return;
                                }
                                ArrayList arrayList = new ArrayList();
                                for (Object obj : flattenSlices) {
                                    if (Intrinsics.areEqual(Boolean.TRUE, ActionExtensionKt.LIZIZ(actionUIContext, str2, (ISlice) obj))) {
                                        arrayList.add(obj);
                                    }
                                }
                                Iterator it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    ISlice iSlice3 = (ISlice) it2.next();
                                    Map<String, ? extends Object> mapLIZJ2 = ActionExtensionKt.LIZJ(actionUIContext, map2, iSlice3, 0, 24);
                                    if (mapLIZJ2 != null) {
                                        iSlice3.updateData(mapLIZJ2, 0, true);
                                    }
                                }
                            }
                        }
                    };
                }
            };
            sliceContainer.getClass();
            ActionTypes actionTypes = ActionTypes.INSTANCE;
            actionTypes.registerCustomAction("SliceUpdate", actionExtension$registerActions$1);
            actionTypes.registerCustomAction("SliceDelete", (ActionExtension$registerActions$2) new Function0<C324540Ch7>() { // from class: com.bytedance.android.ecom.arch.slice.action.ActionExtension$registerActions$2
                /* JADX WARN: Type inference failed for: r0v0, types: [X.0Ch7] */
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ C324540Ch7 invoke() {
                    return new CommonActionHandler<C324550Ch8>() { // from class: X.0Ch7
                        @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
                        public final CheckParamResult<C324550Ch8> checkParam(SlcCommonAction slcCommonAction, Map<String, ? extends Object> map2, ActionUIContext actionUIContext) {
                            if (map2 != null) {
                                Object obj = map2.get("slice_id");
                                Object obj2 = null;
                                if (!(obj instanceof String)) {
                                    obj = null;
                                }
                                String str2 = (String) obj;
                                Object obj3 = map2.get("filter");
                                if (obj3 instanceof String) {
                                    obj2 = obj3;
                                }
                                String str3 = (String) obj2;
                                if ((str2 == null || str2.length() == 0) && (str3 == null || str3.length() == 0)) {
                                    return CheckParamResult.Companion.errorResult("slice_id 和 filter都为空");
                                }
                                return CheckParamResult.Companion.normalResult(new C324550Ch8(str2, str3));
                            }
                            return CheckParamResult.Companion.errorResult("params is null");
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
                        public final void onHandle(ActionContext actionContext2, SlcCommonAction slcCommonAction, C324550Ch8 c324550Ch8, ActionUIContext actionUIContext) {
                            SlcContext slcContext;
                            boolean z;
                            C324550Ch8 c324550Ch82 = c324550Ch8;
                            if (c324550Ch82 != null && actionUIContext != null && (slcContext = ActionExtensionKt.getSlcContext(actionUIContext)) != null) {
                                String str2 = c324550Ch82.LIZ;
                                if (str2 != null && str2.length() != 0) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                ALambdaS480S0200000_7 aLambdaS480S0200000_7 = new ALambdaS480S0200000_7(c324550Ch82, actionUIContext, 14);
                                ISlcRecyclerAdapter iSlcRecyclerAdapterLIZ = slcContext.LIZ();
                                if (iSlcRecyclerAdapterLIZ != null) {
                                    iSlcRecyclerAdapterLIZ.removeSlice(z, aLambdaS480S0200000_7);
                                }
                            }
                        }
                    };
                }
            });
        }
        if (actionContext != null) {
            if (recyclerView != null) {
                ActionContext.Companion.setActionContext(recyclerView, actionContext);
            }
            actionContext.setActionTemplateRunner((SlcContext$initActionContext$1$2) new Function3<ActionUIContext, Map<String, ? extends Object>, Integer, Map<String, ? extends Object>>() { // from class: com.bytedance.android.ecom.arch.slice.SlcContext$initActionContext$1$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(ActionUIContext actionUIContext, Map<String, ? extends Object> map2, Integer num) {
                    return ActionExtensionKt.LIZJ(actionUIContext, map2, null, num.intValue(), 16);
                }
            });
        }
        getExprContext().registerFunction("store", new ISlcExprFunc() { // from class: X.0ChY
            @Override // com.bytedance.android.ecom.arch.expr.ISlcExprFunc
            public final Object execute(ISlcExprEnv iSlcExprEnv, List<? extends Object> list) {
                List<ISlice> flattenSlices = this.LIZ.getFlattenSlices();
                if (flattenSlices != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(flattenSlices, 10));
                    Iterator<T> it = flattenSlices.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ISlice) it.next()).getData());
                    }
                    return arrayList;
                }
                return null;
            }
        });
        getExprContext().registerFunction("slice", new ISlcExprFunc() { // from class: X.0Chb
            @Override // com.bytedance.android.ecom.arch.expr.ISlcExprFunc
            public final Object execute(ISlcExprEnv iSlcExprEnv, List<? extends Object> list) {
                Object orNull;
                List<ISlice> flattenSlices;
                if (list != null) {
                    orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                } else {
                    orNull = null;
                }
                if (!(orNull instanceof String) || orNull == null || (flattenSlices = this.LIZ.getFlattenSlices()) == null) {
                    return null;
                }
                for (ISlice iSlice : flattenSlices) {
                    if (Intrinsics.areEqual(iSlice.getSliceId(), orNull)) {
                        return iSlice.getData();
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        });
        getExprContext().registerFunction("slices", new ISlcExprFunc() { // from class: X.0ChW
            @Override // com.bytedance.android.ecom.arch.expr.ISlcExprFunc
            public final Object execute(ISlcExprEnv iSlcExprEnv, List<? extends Object> list) {
                Object orNull;
                List<ISlice> flattenSlices;
                ArrayList arrayList = null;
                if (list != null) {
                    orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                } else {
                    orNull = null;
                }
                if (!(orNull instanceof List)) {
                    orNull = null;
                }
                List list2 = (List) orNull;
                if (list2 != null && (flattenSlices = this.LIZ.getFlattenSlices()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : flattenSlices) {
                        if (CollectionsKt___CollectionsKt.contains(list2, ((ISlice) obj).getSliceId())) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ISlice) it.next()).getData());
                    }
                }
                return arrayList;
            }
        });
        getExprContext().registerFunction("filterSlices", new ISlcExprFunc() { // from class: X.0ChX
            @Override // com.bytedance.android.ecom.arch.expr.ISlcExprFunc
            public final Object execute(ISlcExprEnv iSlcExprEnv, List<? extends Object> list) {
                Object orNull;
                Object orNull2;
                ArrayList arrayList = null;
                if (list != null) {
                    orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                } else {
                    orNull = null;
                }
                if (!(orNull instanceof Map)) {
                    orNull = null;
                }
                if (list != null) {
                    orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
                } else {
                    orNull2 = null;
                }
                if (!(orNull2 instanceof String)) {
                    orNull2 = null;
                }
                String str2 = (String) orNull2;
                List<ISlice> flattenSlices = this.LIZ.getFlattenSlices();
                if (flattenSlices != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : flattenSlices) {
                        Map<String, Object> data = ((ISlice) obj).getData();
                        if (str2 != null && Intrinsics.areEqual(this.LIZ.getExprContext().evaluate(str2, MapsKt__MapsKt.hashMapOf(TuplesKt.to("data", orNull), TuplesKt.to("target", data)), null), Boolean.TRUE)) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ISlice) it.next()).getData());
                    }
                }
                return arrayList;
            }
        });
        getExprContext().registerFunction("mapField", new ISlcExprFunc() { // from class: X.0ChV
            @Override // com.bytedance.android.ecom.arch.expr.ISlcExprFunc
            public final Object execute(ISlcExprEnv iSlcExprEnv, List<? extends Object> list) {
                Object orNull;
                Object orNull2;
                Object obj;
                if (list != null) {
                    orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                } else {
                    orNull = null;
                }
                if (!(orNull instanceof List)) {
                    orNull = null;
                }
                List list2 = (List) orNull;
                if (list != null) {
                    orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
                } else {
                    orNull2 = null;
                }
                if (!(orNull2 instanceof String)) {
                    orNull2 = null;
                }
                String str2 = (String) orNull2;
                if (list2 == null || !(!list2.isEmpty()) || str2 == null || str2.length() <= 0) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    if (!(obj2 instanceof Map)) {
                        obj2 = null;
                    }
                    Map map2 = (Map) obj2;
                    if (map2 != null && (obj = map2.get(str2)) != null) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        });
        getExprContext().registerFunction("andJoin", new ISlcExprFunc() { // from class: X.0ChZ
            @Override // com.bytedance.android.ecom.arch.expr.ISlcExprFunc
            public final Object execute(ISlcExprEnv iSlcExprEnv, List<? extends Object> list) {
                Object orNull;
                boolean z;
                if (list != null) {
                    orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                } else {
                    orNull = null;
                }
                if (!(orNull instanceof List)) {
                    orNull = null;
                }
                List list2 = (List) orNull;
                if (list2 == null) {
                    return null;
                }
                if (list2.isEmpty()) {
                    return Boolean.FALSE;
                }
                if (list2.size() == 1) {
                    return list2.get(0);
                }
                Iterator it = list2.iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    while (it.hasNext()) {
                        boolean zBooleanValue = ((Boolean) it.next()).booleanValue();
                        if (((Boolean) next).booleanValue() && zBooleanValue) {
                            z = true;
                        } else {
                            z = false;
                        }
                        next = Boolean.valueOf(z);
                    }
                    return next;
                }
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
        });
        setTemplateProvider(new ISlcTemplateProvider() { // from class: com.bytedance.android.ecom.arch.slice.SlcContext.1
            @Override // com.bytedance.android.ecom.arch.slice.render.ISlcTemplateProvider
            public final void release() {
                ISlcTemplateLoader iSlcTemplateLoader = SlcContext.this.LIZIZ;
                if (iSlcTemplateLoader != null) {
                    iSlcTemplateLoader.release();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.ecom.arch.slice.render.ISlcTemplateProvider
            public final void loadTemplate(SlcCreateViewInfo slcCreateViewInfo, Map<String, ? extends Object> map2, ISlcTemplateCreateListener iSlcTemplateCreateListener) {
                SlcContext slcContext = SlcContext.this;
                ALambdaS974S0100000_37 aLambdaS974S0100000_37 = new ALambdaS974S0100000_37(iSlcTemplateCreateListener, 0);
                slcContext.getClass();
                if (slcCreateViewInfo instanceof SlcMuiltCreateViewInfo) {
                    SlcMuiltCreateViewInfo slcMuiltCreateViewInfo = (SlcMuiltCreateViewInfo) slcCreateViewInfo;
                    String str2 = slcMuiltCreateViewInfo.LIZ;
                    String str3 = null;
                    Object[] objArr = 0;
                    Object[] objArr2 = 0;
                    Object[] objArr3 = 0;
                    Object[] objArr4 = 0;
                    Object[] objArr5 = 0;
                    Object[] objArr6 = 0;
                    Object[] objArr7 = 0;
                    Object[] objArr8 = 0;
                    Object[] objArr9 = 0;
                    Object[] objArr10 = 0;
                    if (str2 != null) {
                        int iHashCode = str2.hashCode();
                        if (iHashCode != 112680) {
                            if (iHashCode != 112787) {
                                if (iHashCode == 98230121 && str2.equals("gecko")) {
                                    ISlcTemplateLoader iSlcTemplateLoader = slcContext.LIZIZ;
                                    if (iSlcTemplateLoader != null) {
                                        iSlcTemplateLoader.LIZ(slcCreateViewInfo, map2, aLambdaS974S0100000_37);
                                        return;
                                    }
                                    return;
                                }
                            } else if (str2.equals("ref")) {
                                String str4 = slcMuiltCreateViewInfo.LIZJ;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                SlcElement template = slcContext.LJI.getTemplate(str4);
                                if (template == null) {
                                    template = null;
                                }
                                aLambdaS974S0100000_37.invoke(new SlcTemplateLoadResult(template, 0L, 0, str3, "ref", (String) (objArr10 == true ? 1 : 0), (String) (objArr9 == true ? 1 : 0), 220), null);
                                return;
                            }
                        } else if (str2.equals("raw")) {
                            aLambdaS974S0100000_37.invoke(new SlcTemplateLoadResult(slcMuiltCreateViewInfo.LIZIZ, 0L, 0, (String) (objArr8 == true ? 1 : 0), "raw", (String) (objArr7 == true ? 1 : 0), (String) (objArr6 == true ? 1 : 0), 220), null);
                            return;
                        }
                    }
                    aLambdaS974S0100000_37.invoke(new SlcTemplateLoadResult((SlcElement) (objArr5 == true ? 1 : 0), 0L, 0, (String) (objArr4 == true ? 1 : 0), (String) (objArr3 == true ? 1 : 0), (String) (objArr2 == true ? 1 : 0), (String) (objArr == true ? 1 : 0), 252), null);
                    return;
                }
                ISlcTemplateLoader iSlcTemplateLoader2 = slcContext.LIZIZ;
                if (iSlcTemplateLoader2 == null) {
                    return;
                }
                iSlcTemplateLoader2.LIZ(slcCreateViewInfo, map2, aLambdaS974S0100000_37);
            }
        });
    }
}
