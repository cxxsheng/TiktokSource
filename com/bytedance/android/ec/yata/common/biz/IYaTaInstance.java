package com.bytedance.android.ec.yata.common.biz;

import X.AbstractC362200E1v;
import X.C0E3F;
import X.C0E6D;
import X.C0E6E;
import X.C0E6I;
import X.C0E6P;
import X.C0E6Y;
import X.C0E72;
import X.C0E77;
import X.C0E7G;
import X.C1GLU;
import X.C2075707xw;
import X.C362240E1z;
import X.C363220E5t;
import X.C363640E7j;
import X.C363660E7l;
import X.C363700E7p;
import X.InterfaceC20318814Vr;
import X.InterfaceC357650DtQ;
import X.InterfaceC362520E3b;
import X.InterfaceC363200E5r;
import X.InterfaceC363500E6v;
import android.content.Context;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor;
import com.bytedance.android.ec.yata.common.perf.YataRefreshPerfMonitor;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ec.yata.event.common.AbsYataEventCenter;
import com.bytedance.android.ec.yata.store.core.RenderTreeStruct;
import com.bytedance.android.ec.yata.store.core.StructType;
import com.bytedance.android.ec.yata.store.core.YataState;
import com.bytedance.android.ec.yata.store.core.YataStore;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.ec.yata.store.frontier.YataFrontierMessageDispatcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS183S1100000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

@Deprecated(message = "废弃，仅SDK内部可用，业务统一使用YaTaInstance", replaceWith = @ReplaceWith(expression = "YaTaInstance", imports = {}))
/* loaded from: classes53.dex */
public abstract class IYaTaInstance implements InterfaceC362520E3b {
    public static final /* synthetic */ KProperty[] LJIILLIIL;
    public final String LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public Context LJ;
    public final Lazy LJFF;
    public boolean LJI;
    public InterfaceC363500E6v LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public boolean LJIIL;
    public final String LJIILIIL;
    public final C363700E7p LJIILJJIL;
    public final C363220E5t LJIILL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(IYaTaInstance.class), "ability", "getAbility()Lcom/bytedance/android/ec/yata/common/biz/ability/IYataAbilityProvider;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(IYaTaInstance.class), "bizMonitor", "getBizMonitor$yata_store_release()Lcom/bytedance/android/ec/yata/common/error/YataBizMonitor;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(IYaTaInstance.class), "mainHandler", "getMainHandler()Landroid/os/Handler;");
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(IYaTaInstance.class), "yataErrorHandler", "getYataErrorHandler()Lcom/bytedance/android/ec/yata/common/error/YataErrorManager;");
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(IYaTaInstance.class), "mEventCenter", "getMEventCenter()Lcom/bytedance/android/ec/yata/event/common/AbsYataEventCenter;");
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(IYaTaInstance.class), "mergeRulers", "getMergeRulers()Lcom/bytedance/android/ec/yata/store/core/ProtocolMergeRulers;");
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(IYaTaInstance.class), "mYataStore", "getMYataStore()Lcom/bytedance/android/ec/yata/store/core/YataStore;");
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(IYaTaInstance.class), "storeContext", "getStoreContext()Lcom/bytedance/android/ec/yata/store/core/YataStoreContext;");
        Reflection.property1(propertyReference1Impl8);
        LJIILLIIL = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    public final InterfaceC363200E5r LJ() {
        Lazy lazy = this.LIZIZ;
        KProperty[] kPropertyArr = LJIILLIIL;
        return (InterfaceC363200E5r) lazy.getValue();
    }

    public final C0E6I LJFF() {
        Lazy lazy = this.LIZJ;
        KProperty[] kPropertyArr = LJIILLIIL;
        return (C0E6I) lazy.getValue();
    }

    public final AbsYataEventCenter LJIIJJI() {
        Lazy lazy = this.LJIIIIZZ;
        KProperty[] kPropertyArr = LJIILLIIL;
        return (AbsYataEventCenter) lazy.getValue();
    }

    public final YataStore<YataState> LJIIL() {
        Lazy lazy = this.LJIIJ;
        KProperty[] kPropertyArr = LJIILLIIL;
        return (YataStore) lazy.getValue();
    }

    public final Handler LJIILIIL() {
        Lazy lazy = this.LIZLLL;
        KProperty[] kPropertyArr = LJIILLIIL;
        return (Handler) lazy.getValue();
    }

    public abstract void LJJIII(YataStoreData yataStoreData, List list, IYaTaInstance$submitStoreData$1 iYaTaInstance$submitStoreData$1);

    @Override // X.InterfaceC362520E3b
    public final boolean LIZ() {
        return this.LJI;
    }

    public final String getBizCode() {
        return this.LJIILIIL;
    }

    public final YataErrorManager LIZLLL() {
        Lazy lazy = this.LJFF;
        KProperty[] kPropertyArr = LJIILLIIL;
        return (YataErrorManager) lazy.getValue();
    }

    public final YataState LJIJJ() {
        return LJIIL().LJFF().invoke();
    }

    public final Context LJI() {
        if (this.LJ == null) {
            this.LJ = LJ().getContext();
        }
        Context context = this.LJ;
        if (context == null) {
            return LJ().getContext();
        }
        return context;
    }

    public final Map<String, Object> LJIIIZ() {
        YataProtocol yataProtocolLIZIZ = LJIJJ().LIZIZ();
        if (yataProtocolLIZIZ != null) {
            return yataProtocolLIZIZ.getGlobal();
        }
        return null;
    }

    public final Map<String, Object> LJIIJ() {
        Map<String, Object> map;
        AbsYataEventCenter absYataEventCenterLJIIJJI = LJIIJJI();
        synchronized (absYataEventCenterLJIIJJI.LIZLLL) {
            map = MapsKt__MapsKt.toMap(absYataEventCenterLJIIJJI.LJ);
        }
        return map;
    }

    public final String LJIILL() {
        Object obj;
        YataProtocol yataProtocolLIZIZ = LJIJJ().LIZIZ();
        Object obj2 = null;
        if (yataProtocolLIZIZ == null) {
            return null;
        }
        Map<?, ?> mapLJIIL = yataProtocolLIZIZ.LJIIL();
        if (mapLJIIL != null) {
            obj = mapLJIIL.get("query_params");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            obj2 = obj;
        }
        return (String) obj2;
    }

    public void destroy() {
        YataFrontierMessageDispatcher yataFrontierMessageDispatcher;
        YaTaLog yaTaLog = YaTaLog.INSTANCE;
        AFLambdaS303S0000000_7 aFLambdaS303S0000000_7 = AFLambdaS303S0000000_7.get$arr$(178);
        yaTaLog.getClass();
        YaTaLog.LJI("IYataInstance", aFLambdaS303S0000000_7);
        C0E6I c0e6iLJFF = LJFF();
        c0e6iLJFF.LIZ("uplink", MapsKt__MapsKt.mapOf(TuplesKt.to("start_count", Integer.valueOf(c0e6iLJFF.LIZ.LIZ)), TuplesKt.to("success_count", Integer.valueOf(c0e6iLJFF.LIZ.LIZJ)), TuplesKt.to("failed_count", Integer.valueOf(c0e6iLJFF.LIZ.LIZIZ))));
        for (Map.Entry<String, C0E72> entry : c0e6iLJFF.LIZIZ.entrySet()) {
            c0e6iLJFF.LIZ("request", MapsKt__MapsKt.mapOf(TuplesKt.to("request_api", entry.getKey()), TuplesKt.to("start_count", Integer.valueOf(entry.getValue().LIZ)), TuplesKt.to("success_count", Integer.valueOf(entry.getValue().LIZJ)), TuplesKt.to("failed_count", Integer.valueOf(entry.getValue().LIZIZ))));
        }
        QmiHandler.removeCallbacksAndMessages2(LJIILIIL(), null);
        InterfaceC363500E6v interfaceC363500E6v = this.LJII;
        if (interfaceC363500E6v != null) {
            interfaceC363500E6v.onDestroy();
        }
        if (this.LJIILL.LJ && (yataFrontierMessageDispatcher = YataFrontierMessageDispatcher.LIZLLL) != null) {
            yataFrontierMessageDispatcher.LIZIZ(this);
        }
        LJIIJJI().LIZIZ();
        this.LJI = true;
    }

    public final void LJJIFFI(C1GLU c1glu) {
        LJIIJJI().LJIIJJI(c1glu);
    }

    public final void LJJII(InterfaceC357650DtQ interfaceC357650DtQ) {
        LJIIJJI().LIZ = interfaceC357650DtQ;
    }

    public final void LIZIZ(AbstractC362200E1v abstractC362200E1v) {
        Lazy lazy = this.LJIIJJI;
        KProperty[] kPropertyArr = LJIILLIIL;
        ((C362240E1z) lazy.getValue()).LIZIZ.LIZ(abstractC362200E1v);
    }

    public final YataProtocol LJII(int i) {
        YataProtocol yataProtocolLIZIZ = LJIJJ().LIZIZ();
        if (yataProtocolLIZIZ != null) {
            return yataProtocolLIZIZ.LIZJ(i);
        }
        return null;
    }

    public final Object LJIIIIZZ(String str) {
        Map<String, Object> global;
        YataProtocol yataProtocolLIZIZ = LJIJJ().LIZIZ();
        if (yataProtocolLIZIZ != null && (global = yataProtocolLIZIZ.getGlobal()) != null) {
            return global.get(str);
        }
        return null;
    }

    public final NodeData LJIILJJIL(String str) {
        Map<String, NodeData> data;
        YataProtocol yataProtocolLIZIZ = LJIJJ().LIZIZ();
        if (yataProtocolLIZIZ != null && (data = yataProtocolLIZIZ.getData()) != null) {
            return data.get(str);
        }
        return null;
    }

    public final C0E6Y LJIIZILJ(String str) {
        Lazy lazy = LJIJJ().LIZ;
        KProperty[] kPropertyArr = YataState.LJ;
        return (C0E6Y) ((Map) lazy.getValue()).get(str);
    }

    @Deprecated(message = "废弃", replaceWith = @ReplaceWith(expression = "setAsyncFieldNameList(keys: List<String>)", imports = {}))
    public final void LJJI(String... strArr) {
        Lazy lazy = this.LJIIIZ;
        KProperty[] kPropertyArr = LJIILLIIL;
        ((C2075707xw) lazy.getValue()).LIZ = ArraysKt___ArraysKt.toList(strArr);
    }

    public final List<C0E6Y> LJIILLIIL(String str) {
        List<C0E6P> list = LJIJJ().LIZLLL;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C0E6P) obj).LIZ == StructType.MAIN) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, ((C0E6P) it.next()).LIZIZ);
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                List<C0E77> list2 = ((RenderTreeStruct) it2.next()).LIZ().LIZJ.get(str);
                if (list2 != null) {
                    arrayList3.add(list2);
                }
            }
            return (List) CollectionsKt___CollectionsKt.getOrNull(arrayList3, 0);
        }
        return null;
    }

    public final List<C0E6Y> LJIJ(String str) {
        List<C0E6P> list = LJIJJ().LIZLLL;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((C0E6P) it.next()).LIZIZ);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                List<C0E6Y> list2 = ((RenderTreeStruct) it2.next()).LIZ().LIZIZ.get(str);
                if (list2 != null) {
                    arrayList2.add(list2);
                }
            }
            return CollectionsKt__IterablesKt.flatten(arrayList2);
        }
        return null;
    }

    public final List<C0E6Y> LJIJI(Function1<? super C0E6Y, Boolean> function1) {
        YataState yataStateLJIJJ = LJIJJ();
        yataStateLJIJJ.getClass();
        ArrayList arrayList = new ArrayList();
        Lazy lazy = yataStateLJIJJ.LIZ;
        KProperty[] kPropertyArr = YataState.LJ;
        for (Map.Entry entry : ((Map) lazy.getValue()).entrySet()) {
            if (function1.invoke(entry.getValue()).booleanValue()) {
                arrayList.add(entry.getValue());
            }
        }
        return arrayList;
    }

    public final void LIZJ(final YataStoreData yataStoreData) {
        String scene$yata_store_release;
        if (Intrinsics.areEqual(yataStoreData.LIZJ, C0E6D.LIZIZ) || Intrinsics.areEqual(yataStoreData.LIZJ, C0E6E.LIZIZ)) {
            this.LJIILL.LIZJ = System.currentTimeMillis();
        }
        if (yataStoreData.LIZIZ == null && yataStoreData.LIZ.LJIJJ().LIZIZ() == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("yata protocol is Empty().");
            sb.append(yataStoreData.LIZJ.getMode());
            String strRelease = StringBuilderCache.release(sb);
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            ALambdaS183S1100000_7 aLambdaS183S1100000_7 = new ALambdaS183S1100000_7(yataStoreData, strRelease, 2);
            yaTaLog.getClass();
            YaTaLog.LIZJ("IYataInstance", aLambdaS183S1100000_7);
            YataErrorManager yataErrorManagerLIZLLL = yataStoreData.LIZ.LIZLLL();
            C363660E7l c363660E7lLJIIIZ = C363640E7j.LJIIIZ();
            c363660E7lLJIIIZ.LIZ("store_dispatch");
            c363660E7lLJIIIZ.LJIIIIZZ("error_msg", strRelease);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("刷新数据 但是数据为null scene:");
            AbsPerfMonitor absPerfMonitor = yataStoreData.LJI;
            if (absPerfMonitor != null) {
                scene$yata_store_release = absPerfMonitor.getScene$yata_store_release();
            } else {
                scene$yata_store_release = null;
            }
            sb2.append(scene$yata_store_release);
            String strRelease2 = StringBuilderCache.release(sb2);
            c363660E7lLJIIIZ.LJIIIZ = true;
            c363660E7lLJIIIZ.LJIIJ = strRelease2;
            yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJIIIZ);
            yataStoreData.LIZ();
            return;
        }
        LJIIL().LIZ.LIZ(new C0E7G(yataStoreData) { // from class: X.0E7H
            public final YataStoreData LIZ;

            @Override // X.C0E7G
            public final void getType() {
            }

            @Override // X.C0E7G
            public final YataStoreData getData() {
                return this.LIZ;
            }

            {
                this.LIZ = yataStoreData;
            }
        });
    }

    public final void LJJ(String str, InterfaceC20318814Vr interfaceC20318814Vr) {
        LJIIJJI().LJIIIIZZ(str, interfaceC20318814Vr);
    }

    public final void LJIJJLI(C0E3F c0e3f, Strategy strategy, YataRefreshPerfMonitor yataRefreshPerfMonitor, String str) {
        LJIL(c0e3f, strategy, yataRefreshPerfMonitor, str, AFLambdaS303S0000000_7.get$arr$(179));
    }

    public IYaTaInstance(String str, C363700E7p c363700E7p, C363220E5t c363220E5t, InterfaceC363200E5r interfaceC363200E5r) {
        this.LJIILIIL = str;
        this.LJIILJJIL = c363700E7p;
        this.LJIILL = c363220E5t;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        this.LIZ = string;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS532S0200000_7(this, interfaceC363200E5r, 11));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 55));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy((IYaTaInstance$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.ec.yata.common.biz.IYaTaInstance$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "IYaTaInstance$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 62));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 56));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(8));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 57));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 59));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023 A[PHI: r0
      0x0023: PHI (r0v12 java.util.Map<java.lang.String, java.lang.Object>) = (r0v8 java.util.Map<java.lang.String, java.lang.Object>), (r0v19 java.util.Map<java.lang.String, java.lang.Object>) binds: [B:22:0x005a, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(X.C0E3F r17, com.bytedance.android.ec.yata.common.protocol.Strategy r18, com.bytedance.android.ec.yata.common.perf.YataRefreshPerfMonitor r19, java.lang.String r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21) {
        /*
            r16 = this;
            r2 = r20
            r5 = r16
            r7 = r18
            if (r2 == 0) goto L11
            com.bytedance.android.ec.yata.common.error.YataErrorManager r1 = r5.LIZLLL()
            java.lang.String r0 = "log_id"
            r1.LIZ(r0, r2)
        L11:
            r6 = r17
            boolean r0 = r6 instanceof com.bytedance.android.ec.yata.common.protocol.YataProtocol
            r2 = 0
            if (r0 != 0) goto L5f
            r0 = r2
        L19:
            com.bytedance.android.ec.yata.common.protocol.YataProtocol r0 = (com.bytedance.android.ec.yata.common.protocol.YataProtocol) r0
            if (r0 == 0) goto L4d
            java.util.Map r0 = r0.LJII()
            if (r0 == 0) goto L4d
        L23:
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r4 = r0.iterator()
        L2b:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L61
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            com.bytedance.android.ec.yata.common.error.YataErrorManager r3 = r5.LIZLLL()
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r3.LIZ(r1, r0)
            goto L2b
        L4d:
            boolean r0 = r6 instanceof com.bytedance.android.ec.yata.common.protocol.data.DownLinkData
            if (r0 != 0) goto L5d
            r0 = r2
        L52:
            com.bytedance.android.ec.yata.common.protocol.data.DownLinkData r0 = (com.bytedance.android.ec.yata.common.protocol.data.DownLinkData) r0
            if (r0 == 0) goto L61
            java.util.Map r0 = r0.LIZLLL()
            if (r0 == 0) goto L61
            goto L23
        L5d:
            r0 = r6
            goto L52
        L5f:
            r0 = r6
            goto L19
        L61:
            com.bytedance.android.ec.yata.store.core.YataStoreData r4 = new com.bytedance.android.ec.yata.store.core.YataStoreData
            if (r7 != 0) goto L67
            com.bytedance.android.ec.yata.common.protocol.Strategy$Adjust r7 = com.bytedance.android.ec.yata.common.protocol.Strategy.Adjust.INSTANCE
        L67:
            com.bytedance.android.ec.yata.store.core.YataStoreData$StoreType r8 = com.bytedance.android.ec.yata.store.core.YataStoreData.StoreType.MERGE
            r9 = 0
            X.0E6A r12 = new X.0E6A
            r11 = r19
            if (r11 == 0) goto L8f
            java.lang.String r1 = r11.getScene$yata_store_release()
            if (r1 == 0) goto L8f
        L76:
            java.lang.String r0 = "refresh"
            r12.<init>(r2, r2, r1, r0)
            kotlin.jvm.internal.ALambdaS838S0100000_7 r14 = new kotlin.jvm.internal.ALambdaS838S0100000_7
            r0 = 58
            r1 = r21
            r14.<init>(r1, r0)
            r15 = 48
            r10 = r9
            r13 = r9
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r5.LIZJ(r4)
            return
        L8f:
            java.lang.String r1 = "biz_unknown"
            goto L76
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.yata.common.biz.IYaTaInstance.LJIL(X.0E3F, com.bytedance.android.ec.yata.common.protocol.Strategy, com.bytedance.android.ec.yata.common.perf.YataRefreshPerfMonitor, java.lang.String, kotlin.jvm.functions.Function0):void");
    }
}
