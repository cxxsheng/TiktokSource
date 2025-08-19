package X;

import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.manager.DitoUpdateData;
import com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.exception.DitoException;
import com.bytedance.locallife.dito.exception.DitoNetworkException;
import com.bytedance.locallife.dito.log.error.DitoImmediatelyExceptionType;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0zkf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1912220zkf {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        new C1910330zhc((DitoNode) null, "", (C1910330zhc) (0 == true ? 1 : 0), 12);
    }

    public static final boolean LJIIIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static final DitoPageInfo LIZ(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        DitoPageInfo ditoPageInfo = ditoViewModel.f;
        if (ditoPageInfo == null) {
            DitoPage ditoPage = ditoViewModel.y;
            if (ditoPage != null) {
                return ditoPage.getPageInfo();
            }
            return null;
        }
        return ditoPageInfo;
    }

    public static final String LIZLLL(DitoViewModel ditoViewModel) {
        String bizCode;
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        DitoPageInfo ditoPageInfo = ditoViewModel.f;
        if (ditoPageInfo == null || (bizCode = ditoPageInfo.getBizCode()) == null) {
            Object obj = ditoViewModel.A.get("dito_biz_code");
            if (obj != null) {
                return obj.toString();
            }
            return null;
        }
        return bizCode;
    }

    public static final List<BaseDitoModel<?>> LJ(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) ditoViewModel.q).get("body");
        if (copyOnWriteArrayList == null) {
            return new ArrayList();
        }
        return copyOnWriteArrayList;
    }

    public static final int LJI(DitoViewModel ditoViewModel) {
        DitoNode ditoNode;
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        C1910330zhc c1910330zhc = (C1910330zhc) ((LinkedHashMap) ditoViewModel.p).get("body");
        if (c1910330zhc != null && (ditoNode = c1910330zhc.LIZ) != null) {
            return ditoNode.pageColumns();
        }
        return 1;
    }

    public static final boolean LJIIIIZZ(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        Dito dito = Dito.LIZ;
        InterfaceC1909700zgb interfaceC1909700zgb = (InterfaceC1909700zgb) Dito.LIZ().LIZ(InterfaceC1909700zgb.class);
        if (interfaceC1909700zgb != null && interfaceC1909700zgb.LIZIZ(ditoViewModel)) {
            return true;
        }
        return false;
    }

    public static final Map<String, String> LJIIZILJ(ConcurrentHashMap<String, Object> concurrentHashMap) {
        Intrinsics.checkNotNullParameter(concurrentHashMap, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : concurrentHashMap.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!(value instanceof Map) && !(value instanceof List)) {
                linkedHashMap.put(key, value.toString());
            } else {
                Dito dito = Dito.LIZ;
                String json = GsonProtectorUtils.toJson(Dito.LIZIZ(), value);
                Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(value)");
                linkedHashMap.put(key, json);
            }
        }
        return linkedHashMap;
    }

    public static Map LJIJ(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (!(value instanceof Map) && !(value instanceof List)) {
                if (value != null) {
                    String string = value.toString();
                    if (string == null) {
                        string = "";
                    }
                    linkedHashMap.put(key, string);
                }
            } else {
                Dito dito = Dito.LIZ;
                String json = GsonProtectorUtils.toJson(Dito.LIZIZ(), value);
                Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(value)");
                linkedHashMap.put(key, json);
            }
        }
        return linkedHashMap;
    }

    public static final <T> T LIZJ(String str, Function2<? super String, ? super String, ? extends T> block) {
        T t2;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            t2 = (T) LIZIZ(uri, block);
            Result.m1866constructorimpl(t2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.dit.ut.dit7", "extcha2bun", "java/lang/Throwable", ProfileManager.VERSION);
            t2 = (T) ResultKt.createFailure(th);
            Result.m1866constructorimpl(t2);
        }
        if (Result.m1872isFailureimpl(t2)) {
            return null;
        }
        return t2;
    }

    public static final <T> T LIZIZ(Uri uri, Function2<? super String, ? super String, ? extends T> block) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        String queryParameter = uri.getQueryParameter("channel");
        String queryParameter2 = uri.getQueryParameter("bundle");
        if (queryParameter != null && queryParameter.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (queryParameter2 != null && queryParameter2.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                String queryParameter3 = uri.getQueryParameter("surl");
                if (LJIIIZ(queryParameter3)) {
                    try {
                        Uri uri2 = Uri.parse(queryParameter3);
                        List<String> pathSegments = uri2.getPathSegments();
                        Intrinsics.checkNotNullExpressionValue(pathSegments, "sUri.pathSegments");
                        Iterator<String> it = pathSegments.iterator();
                        int i = 0;
                        while (true) {
                            if (it.hasNext()) {
                                String path = it.next();
                                Intrinsics.checkNotNullExpressionValue(path, "path");
                                if (StringsKt__StringsJVMKt.startsWith$default(path, "template", false, 2, null)) {
                                    break;
                                }
                                i++;
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        if (i >= 2) {
                            queryParameter = uri2.getPathSegments().get(i - 2);
                            queryParameter2 = uri2.getPathSegments().get(i - 1);
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.dit.ut.dit7", "extcha2bun", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        }
        return block.invoke(queryParameter, queryParameter2);
    }

    public static final void LJIILIIL(DitoViewModel ditoViewModel, String str) {
        C1910330zhc c1910330zhc;
        Object next;
        CopyOnWriteArrayList copyOnWriteArrayList;
        List<C1910330zhc> list;
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        if (str == null || (c1910330zhc = (C1910330zhc) ((LinkedHashMap) ditoViewModel.p).get(str)) == null || !c1910330zhc.LJIIZILJ()) {
            return;
        }
        String strLJIIIIZZ = C1910330zhc.LJIIIIZZ(c1910330zhc);
        CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) ((LinkedHashMap) ditoViewModel.q).get(strLJIIIIZZ);
        if (copyOnWriteArrayList2 == null) {
            return;
        }
        Iterator it = copyOnWriteArrayList2.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((BaseDitoModel) next).LIZIZ, c1910330zhc)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        BaseDitoModel baseDitoModel = (BaseDitoModel) next;
        if (strLJIIIIZZ != null && baseDitoModel != null && (copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) ditoViewModel.q).get(strLJIIIIZZ)) != null) {
            int iIndexOf = copyOnWriteArrayList.indexOf(baseDitoModel);
            baseDitoModel.LJII();
            copyOnWriteArrayList.remove(baseDitoModel);
            C1910330zhc c1910330zhc2 = baseDitoModel.LIZIZ;
            C1910330zhc c1910330zhc3 = c1910330zhc2.LIZJ;
            if (c1910330zhc3 != null && (list = c1910330zhc3.LIZLLL) != null) {
                list.remove(c1910330zhc2);
            }
            ditoViewModel.LJJIFFI(strLJIIIIZZ, copyOnWriteArrayList, CollectionsKt__CollectionsJVMKt.listOf(new DitoUpdateData(strLJIIIIZZ, "remove", iIndexOf, 1)));
        }
    }

    public static final void LJIJI(DitoDataCenter ditoDataCenter, C1915940zqf liveData, Bundle bundle) {
        Intrinsics.checkNotNullParameter(ditoDataCenter, "<this>");
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        if (liveData.hasObservers()) {
            liveData.setValue(new C1906380zbF(bundle));
        }
    }

    public static final Object LJFF(BaseDitoModel<?> baseDitoModel, String key, Function0<? extends Object> putValueWhenAbsentBlock) {
        Intrinsics.checkNotNullParameter(baseDitoModel, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(putValueWhenAbsentBlock, "putValueWhenAbsentBlock");
        Object objLJ = baseDitoModel.LJ(key);
        if (objLJ != null) {
            return objLJ;
        }
        Object objInvoke = putValueWhenAbsentBlock.invoke();
        if (objInvoke != null) {
            baseDitoModel.LJIIIZ(objInvoke, key);
            return objInvoke;
        }
        return null;
    }

    public static final void LJIILJJIL(DitoViewModel ditoViewModel, long j, final Function0<Unit> code) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        Intrinsics.checkNotNullParameter(code, "code");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()) && j <= 0) {
            code.invoke();
        } else {
            ditoViewModel.c.postDelayed(new Runnable() { // from class: X.0JaL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    code.invoke();
                }
            }, j);
        }
    }

    public static final void LJIILLIIL(DitoViewModel ditoViewModel, DitoImmediatelyExceptionType errorType, Function0 logicBlock) throws Throwable {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(logicBlock, "logicBlock");
        try {
            logicBlock.invoke();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.dit.ut.dit7", "ruwermo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean boolValueOf = Boolean.valueOf(Result.m1872isFailureimpl(objCreateFailure));
        if (boolValueOf.booleanValue()) {
            boolValueOf.booleanValue();
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            LJIIJ(ditoViewModel, errorType, Log.getStackTraceString(thM1869exceptionOrNullimpl), new LinkedHashMap(), thM1869exceptionOrNullimpl, null);
            if (thM1869exceptionOrNullimpl != null) {
                throw thM1869exceptionOrNullimpl;
            }
        }
    }

    public static final void LJII(DitoViewModel ditoViewModel, String nodeTag, DitoNode ditoNode, String groupTag) {
        DitoNode ditoNode2;
        DitoNode ditoNodeCopy;
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(ditoNode, "ditoNode");
        Intrinsics.checkNotNullParameter(groupTag, "groupTag");
        C1910330zhc c1910330zhc = (C1910330zhc) ((LinkedHashMap) ditoViewModel.p).get(groupTag);
        if (c1910330zhc != null && (ditoNode2 = c1910330zhc.LIZ) != null && (ditoNodeCopy = ditoNode2.copy(ditoNode2.type, ditoNode2.subType, ditoNode2.multiColumn, "loadMore", ditoNode2.isFloat, ditoNode2.data, ditoNode2.pageColumns, ditoNode2.style, ditoNode2.config, ditoNode2.template, ditoNode2.events, ditoNode2.receivePageScroll, ditoNode2.customTag, ditoNode2.trackParams, ditoNode2.btmParams, ditoNode2.dataRef, ditoNode2.trackParamsRef, ditoNode2.rawData)) != null) {
            DitoViewModel.LJIJJ(ditoViewModel, null, null, null, new DitoPage(null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(groupTag, CollectionsKt__CollectionsJVMKt.listOf(nodeTag))), MapsKt__MapsKt.mapOf(TuplesKt.to(groupTag, ditoNodeCopy), TuplesKt.to(nodeTag, ditoNode))), 23);
        }
    }

    public static final void LJIIJ(DitoViewModel ditoViewModel, InterfaceC1913580zmr type, String str, Map<String, String> params, Throwable th, String str2) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        Dito dito = Dito.LIZ;
        InterfaceC1912240zkh interfaceC1912240zkh = (InterfaceC1912240zkh) Dito.LIZ().LIZ(InterfaceC1912240zkh.class);
        if (interfaceC1912240zkh != null) {
            LJIIL(ditoViewModel, type, str, params, interfaceC1912240zkh.LIZ(ditoViewModel, type, params, th), str2);
        } else {
            Dito.LIZ().getClass();
            LJIIL(ditoViewModel, type, str, params, th, str2);
        }
    }

    public static final void LJIIL(DitoViewModel ditoViewModel, InterfaceC1913580zmr interfaceC1913580zmr, String str, Map<String, String> map, Throwable th, String str2) throws Throwable {
        String id;
        Throwable targetException;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("dito_scene", ditoViewModel.d);
        String str3 = ditoViewModel.e;
        if (str3.length() == 0) {
            str3 = ditoViewModel.d;
        }
        linkedHashMap.put("dito_page_key", str3);
        DitoPageInfo ditoPageInfo = ditoViewModel.f;
        if (ditoPageInfo != null) {
            id = ditoPageInfo.getId();
        } else {
            id = null;
        }
        String str4 = "";
        if (id == null) {
            id = "";
        }
        linkedHashMap.put("dito_page_entity_id", id);
        String strLIZLLL = LIZLLL(ditoViewModel);
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        linkedHashMap.put("dito_biz_code", strLIZLLL);
        linkedHashMap.put("is_chunk", String.valueOf(ditoViewModel.LJIIL().LJIILIIL));
        String str5 = ditoViewModel.F.get("x-tt-logid");
        if (str5 == null) {
            str5 = "";
        }
        linkedHashMap.put("log_id", str5);
        if (str2 != null) {
            linkedHashMap.put("dito_node_tag", str2);
        }
        ConcurrentHashMap<String, String> concurrentHashMap = ditoViewModel.C;
        String json = GsonProtectorUtils.toJson(ditoViewModel.f7976m, ditoViewModel.F);
        Intrinsics.checkNotNullExpressionValue(json, "this.ditoGson.toJson(ditoApiResponseHeaders)");
        concurrentHashMap.put("response_header", json);
        map.putAll(ditoViewModel.C);
        String json2 = GsonProtectorUtils.toJson(ditoViewModel.f7976m, map);
        Intrinsics.checkNotNullExpressionValue(json2, "ditoGson.toJson(params)");
        linkedHashMap.put("dito_ext_msg", json2);
        Dito dito = Dito.LIZ;
        C1908380zeT c1908380zeT = Dito.LIZJ.LIZ;
        if (c1908380zeT != null) {
            Gson gson = (Gson) Dito.LIZ().LIZ(Gson.class);
            if (gson == null) {
                gson = new Gson();
            }
            String json3 = GsonProtectorUtils.toJson(gson, c1908380zeT);
            if (json3 != null) {
                str4 = json3;
            }
        }
        linkedHashMap.put("dito_request_params", str4);
        linkedHashMap.putAll(ditoViewModel.C);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String value = entry.getValue();
            if (value != null) {
                linkedHashMap.put(entry.getKey(), value);
            }
        }
        if (th instanceof DitoException) {
            interfaceC1913580zmr = ((DitoException) th).getType();
        }
        if (th instanceof DitoNetworkException) {
            linkedHashMap.put("network_status_code", String.valueOf(((DitoNetworkException) th).getCode()));
            linkedHashMap.put("network_status_message", String.valueOf(th.getMessage()));
        }
        if (!(th instanceof InvocationTargetException) || (targetException = ((InvocationTargetException) th).getTargetException()) == null) {
            targetException = th;
        }
        if (str == null || str.length() == 0) {
            if (th != null) {
                str = th.getMessage();
            } else {
                str = null;
            }
        }
        C1913500zmj c1913500zmj = new C1913500zmj(interfaceC1913580zmr, str, linkedHashMap, targetException);
        ditoViewModel.g.LJJIFFI().setValue(c1913500zmj);
        if (th != null) {
            Dito dito2 = Dito.LIZ;
            InterfaceC1912240zkh interfaceC1912240zkh = (InterfaceC1912240zkh) Dito.LIZ().LIZ(InterfaceC1912240zkh.class);
            if (interfaceC1912240zkh != null && interfaceC1912240zkh.LIZIZ(ditoViewModel, th, c1913500zmj)) {
                throw th;
            }
        }
    }
}
