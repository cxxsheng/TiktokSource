package com.bytedance.android.ec.yata;

import O.O;
import X.AbstractC352270Dkk;
import X.C0E5Z;
import X.C0E62;
import X.C0E63;
import X.C0E6P;
import X.C0E6Y;
import X.C0E75;
import X.C0E7C;
import X.C0E7D;
import X.C1A9A;
import X.C362280E2d;
import X.C362290E2e;
import X.C363060E5d;
import X.C363220E5t;
import X.C363360E6h;
import X.C363580E7d;
import X.C363640E7j;
import X.C363660E7l;
import X.C363700E7p;
import X.InterfaceC1830020xc5;
import X.InterfaceC363410E6m;
import X.InterfaceC363490E6u;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance$initStoreStateSubscribe$1;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance$submitStoreData$1;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ec.yata.store.core.RenderTreeStruct;
import com.bytedance.android.ec.yata.store.core.StructType;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.ec.yata.store.frontier.YataFrontierMessageDispatcher;
import com.bytedance.android.ec.yata.view.render.delegate.YataSliceRenderInfo;
import com.bytedance.android.ec.yata.view.render.screenmanager.ViewManagerDispatcher;
import com.bytedance.android.ec.yata.view.render.screenmanager.main.MainScreenManager;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.PopupScreenManager;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class YaTaInstance extends IYaTaInstance {
    public static final /* synthetic */ KProperty[] LJJI;
    public boolean LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public PopupScreenManager LJIJJ;
    public final C363360E6h LJIJJLI;
    public C362290E2e LJIL;
    public final YataSliceRenderInfo LJJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(YaTaInstance.class), "mRenderDelegateManager", "getMRenderDelegateManager()Lcom/bytedance/android/ec/yata/view/render/delegate/IRenderDelegateManager;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(YaTaInstance.class), "mViewManagerDispatcher", "getMViewManagerDispatcher$yata_view_release()Lcom/bytedance/android/ec/yata/view/render/screenmanager/ViewManagerDispatcher;");
        Reflection.property1(propertyReference1Impl2);
        LJJI = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final InterfaceC1830020xc5 LJJIIJZLJL() {
        Lazy lazy = this.LJIJ;
        KProperty[] kPropertyArr = LJJI;
        return (InterfaceC1830020xc5) lazy.getValue();
    }

    public final ViewManagerDispatcher LJJIIZ() {
        Lazy lazy = this.LJIJI;
        KProperty[] kPropertyArr = LJJI;
        return (ViewManagerDispatcher) lazy.getValue();
    }

    @Override // com.bytedance.android.ec.yata.common.biz.IYaTaInstance
    public final void destroy() {
        super.destroy();
        LJJIIZ().LIZ();
    }

    @Deprecated(message = "SDK内部API")
    public final int LJJIJ() {
        if (this.LJIL == null) {
            this.LJIL = C362280E2d.LIZ(LJI());
        }
        C362290E2e c362290E2eLIZ = this.LJIL;
        if (c362290E2eLIZ == null) {
            c362290E2eLIZ = C362280E2d.LIZ(LJI());
        }
        return c362290E2eLIZ.LIZIZ;
    }

    public final List<IPopupConfig> LJJIIJ() {
        PopupScreenManager popupScreenManager = this.LJIJJ;
        if (popupScreenManager != null) {
            List<C1A9A> list = popupScreenManager.LIZIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                arrayList.add(((C1A9A) it.next()).getConfig());
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final boolean LJJIJIIJI() {
        String strLIZJ;
        Object next;
        InterfaceC363490E6u interfaceC363490E6u;
        InterfaceC363410E6m nodeInfo;
        Map<String, List<C363060E5d>> mapLJII;
        List<C363060E5d> list;
        C1A9A c1a9a;
        IPopupConfig config;
        PopupScreenManager popupScreenManager = this.LJIJJ;
        String key = null;
        if (popupScreenManager != null && (c1a9a = (C1A9A) CollectionsKt___CollectionsKt.lastOrNull((List) popupScreenManager.LIZIZ)) != null && (config = c1a9a.getConfig()) != null) {
            strLIZJ = config.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (strLIZJ == null || StringsKt__StringsKt.isBlank(strLIZJ)) {
            return false;
        }
        List<RenderTreeStruct> list2 = LJIJJ().LIZJ;
        if (list2 != null) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((RenderTreeStruct) next).LIZIZ.getKey(), strLIZJ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            RenderTreeStruct renderTreeStruct = (RenderTreeStruct) next;
            if (renderTreeStruct != null && (interfaceC363490E6u = renderTreeStruct.LIZIZ) != null && (nodeInfo = interfaceC363490E6u.getNodeInfo()) != null) {
                NodeData nodeData = nodeInfo.getNodeData();
                if (nodeData == null || (mapLJII = nodeData.LJII()) == null || (list = mapLJII.get("keyBackTrigger")) == null || list.isEmpty()) {
                    return false;
                }
                C0E63 c0e63 = C0E62.LIZIZ;
                if (nodeInfo != null) {
                    key = nodeInfo.getKey();
                }
                LJIIJJI().LJII(C0E63.LIZIZ(c0e63, this, null, key, "keyBackTrigger", null, null, null, false, 480));
                return true;
            }
        }
        YataErrorManager yataErrorManagerLIZLLL = LIZLLL();
        C363660E7l c363660E7lLJFF = C363640E7j.LJFF();
        c363660E7lLJFF.LIZ("handleTopPopupTrigger_find_node_null");
        c363660E7lLJFF.LJII(strLIZJ);
        String strC = O.C("triggerTopPopupEvent  ", strLIZJ, "对应的节点数据找不到");
        c363660E7lLJFF.LJIIIZ = true;
        c363660E7lLJFF.LJIIJ = strC;
        yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJFF);
        return false;
    }

    public final <T> T LJJIIZI(KClass<T> kClass) {
        return (T) LJJIIJZLJL().LIZIZ(kClass);
    }

    public final View LJJIJIIJIL(String str) {
        C0E5Z c0e5zLJIILJJIL;
        Object tag;
        C0E6Y c0e6yLJIIZILJ = LJIIZILJ(str);
        if (c0e6yLJIIZILJ != null && (c0e5zLJIILJJIL = c0e6yLJIIZILJ.LJIILJJIL()) != null) {
            String strLJII = c0e5zLJIILJJIL.LJII();
            C363360E6h c363360E6h = this.LJIJJLI;
            Lazy lazy = c363360E6h.LIZ;
            KProperty[] kPropertyArr = C363360E6h.LJ;
            ViewGroup viewGroup = (ViewGroup) ((Map) lazy.getValue()).get(strLJII);
            if (viewGroup != null || (viewGroup = (ViewGroup) ((Map) c363360E6h.LIZIZ.getValue()).get(strLJII)) != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt != null) {
                        tag = childAt.getTag(R.id._5e2_res_0x7f0acbc4);
                    } else {
                        tag = null;
                    }
                    if (!(tag instanceof String)) {
                        tag = null;
                    }
                    if (Intrinsics.areEqual(tag, str)) {
                        return childAt;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0E6o] */
    @Override // com.bytedance.android.ec.yata.common.biz.IYaTaInstance
    public final void LJJIII(YataStoreData yataStoreData, List list, final IYaTaInstance$submitStoreData$1 iYaTaInstance$submitStoreData$1) {
        Object next;
        C0E75 c0e75;
        ViewManagerDispatcher viewManagerDispatcherLJJIIZ = LJJIIZ();
        ?? r4 = new C0E7C() { // from class: X.0E6o
            @Override // X.C0E7C
            public final void LIZ(C0E7E c0e7e) {
                iYaTaInstance$submitStoreData$1.LIZ(c0e7e);
            }

            @Override // X.C0E7C
            public final void LIZJ(C0E7E c0e7e) {
                iYaTaInstance$submitStoreData$1.LIZJ(c0e7e);
            }

            @Override // X.C0E7C
            public final void LIZIZ(C0E7E c0e7e) {
                this.LIZ.LJJIIJZLJL().LIZ();
                this.LIZ.LJIIZILJ = true;
                iYaTaInstance$submitStoreData$1.LIZIZ(c0e7e);
            }
        };
        viewManagerDispatcherLJJIIZ.getClass();
        Object obj = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C0E6P) next).LIZ == StructType.POPUP) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0E6P c0e6p = (C0E6P) next;
            if (c0e6p != null && (c0e75 = viewManagerDispatcherLJJIIZ.LIZ) != null) {
                c0e75.LIZ(yataStoreData, c0e6p.LIZIZ);
            }
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((C0E6P) next2).LIZ == StructType.MAIN) {
                    obj = next2;
                    break;
                }
            }
            C0E6P c0e6p2 = (C0E6P) obj;
            if (c0e6p2 != null) {
                MainScreenManager mainScreenManager = viewManagerDispatcherLJJIIZ.LIZIZ;
                List<RenderTreeStruct> list2 = c0e6p2.LIZIZ;
                mainScreenManager.getClass();
                if (list2.size() > 1) {
                    YaTaLog.INSTANCE.getClass();
                    YaTaLog.LIZIZ("MainScreenManager", "主视图只能有唯一树根");
                }
                if (list2.isEmpty()) {
                    C0E7D c0e7d = new C0E7D();
                    r4.LIZJ(c0e7d);
                    r4.LIZ(c0e7d);
                    r4.LIZIZ(c0e7d);
                    return;
                }
                mainScreenManager.LIZ().LIZJ(yataStoreData, list2.get(0), r4);
            }
        }
    }

    public YaTaInstance(String str, C363700E7p c363700E7p, C363220E5t c363220E5t, YataSliceRenderInfo yataSliceRenderInfo, AbstractC352270Dkk abstractC352270Dkk) {
        YataFrontierMessageDispatcher yataFrontierMessageDispatcher;
        super(str, c363700E7p, c363220E5t, abstractC352270Dkk);
        this.LJJ = yataSliceRenderInfo;
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 53));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 54));
        this.LJIJJLI = new C363360E6h();
        C363580E7d.LIZ = str;
        LJIIL().LIZLLL(new IYaTaInstance$initStoreStateSubscribe$1(this));
        if (c363220E5t.LJ && (yataFrontierMessageDispatcher = YataFrontierMessageDispatcher.LIZLLL) != null) {
            yataFrontierMessageDispatcher.LJII(this);
        }
    }
}
