package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.p009new;

import X.C1623000sEB;
import X.C1623010sEC;
import X.C1623080sEJ;
import X.C1623220sEX;
import X.C1623260sEb;
import X.C1888507Lc;
import X.InterfaceC1623120sEN;
import X.InterfaceC1702406ep;
import com.bytedance.android.live.base.model.message.IToolBarExclusionComponent;
import com.bytedance.android.live.base.model.message.IToolbarControllerMessage;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdk.config.LIVE_AUDIENCE_MINI_APP_COMMERCE_BOTH_EXISTED;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentSkin;
import com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class NewToolbarOriginalDataManager {
    public final DataCenter LIZ;
    public final C1623220sEX LIZIZ;
    public final InterfaceC1623120sEN LIZJ;
    public final Lazy LIZLLL;
    public final Boolean LJ;
    public ArrayList<C1888507Lc> LJFF;
    public ArrayList<C1888507Lc> LJI;
    public Map<Integer, ? extends IToolbarComponentSkin> LJII;
    public final List<String> LJIIIIZZ;
    public final PropertyOwner<C1623010sEC> LJIIIZ;
    public final PropertyOwner LJIIJ;

    public final boolean LJIIIIZZ() {
        if (!((Boolean) this.LIZLLL.getValue()).booleanValue()) {
            if (!((Boolean) this.LIZLLL.getValue()).booleanValue() && LIVE_AUDIENCE_MINI_APP_COMMERCE_BOTH_EXISTED.INSTANCE.getValue().booleanValue()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void LJFF(C1888507Lc c1888507Lc) {
        ArrayList<C1888507Lc> arrayList = this.LJFF;
        if (arrayList != null) {
            int size = arrayList.size();
            arrayList.remove(c1888507Lc);
            LJI(size, arrayList.size());
        }
    }

    public final boolean LIZLLL(IToolbarControllerMessage iToolbarControllerMessage) {
        List<IToolBarExclusionComponent> highList;
        if (LJIIIIZZ() && iToolbarControllerMessage.getOpType() == 0 && (highList = iToolbarControllerMessage.getHighList()) != null) {
            for (IToolBarExclusionComponent iToolBarExclusionComponent : highList) {
                if (this.LIZJ.oe((int) iToolBarExclusionComponent.getId())) {
                    String strLLIZ = C1623080sEJ.LIZIZ.LLIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("filter ");
                    sb.append(iToolbarControllerMessage.getComponentType());
                    sb.append(" up msg, because ");
                    sb.append(iToolBarExclusionComponent.getId());
                    sb.append(" is showing.");
                    ALogger.i(strLLIZ, StringBuilderCache.release(sb));
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final void LJII(IToolbarControllerMessage iToolbarControllerMessage) {
        List<IToolBarExclusionComponent> lowList;
        Object obj;
        Object next;
        if (LJIIIIZZ() && iToolbarControllerMessage.getOpType() == 0 && (lowList = iToolbarControllerMessage.getLowList()) != null) {
            for (IToolBarExclusionComponent iToolBarExclusionComponent : lowList) {
                String strLLIZ = C1623080sEJ.LIZIZ.LLIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove ");
                sb.append(iToolBarExclusionComponent.getId());
                sb.append(" by ");
                sb.append(iToolbarControllerMessage.getComponentType());
                sb.append(" up msg lowList.");
                ALogger.i(strLLIZ, StringBuilderCache.release(sb));
                int id = (int) iToolBarExclusionComponent.getId();
                Iterable iterableEmptyList = this.LJFF;
                if (iterableEmptyList == null) {
                    iterableEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Iterator it = iterableEmptyList.iterator();
                while (true) {
                    obj = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C1888507Lc) next).LIZ == id) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1888507Lc c1888507Lc = (C1888507Lc) next;
                if (c1888507Lc == null) {
                    Iterable iterableEmptyList2 = this.LJI;
                    if (iterableEmptyList2 == null) {
                        iterableEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Iterator it2 = iterableEmptyList2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (((C1888507Lc) next2).LIZ == id) {
                            obj = next2;
                            break;
                        }
                    }
                    c1888507Lc = (C1888507Lc) obj;
                    if (c1888507Lc != null) {
                    }
                }
                Boolean bool = (Boolean) this.LIZLLL.getValue();
                Intrinsics.checkNotNullExpressionValue(bool, "<get-isAnchor>(...)");
                LJ(c1888507Lc, (int) iToolBarExclusionComponent.getOpType(bool.booleanValue()));
            }
        }
    }

    public final void LJI(int i, int i2) {
        if (!this.LJ.booleanValue() && i != i2) {
            this.LIZ.lambda$put$1("landscape_toolbar_button_change", new ArrayList(this.LJFF));
        }
    }

    public static ArrayList LIZIZ(InterfaceC1702406ep interfaceC1702406ep, List list) {
        Object value;
        List list2;
        if (interfaceC1702406ep == null || interfaceC1702406ep.getValue() == 0) {
            ArrayList arrayList = new ArrayList();
            if (interfaceC1702406ep != null) {
                interfaceC1702406ep.LIZJ(new ALambdaS528S0200000_3(list, (List<ToolbarComponentData>) arrayList, (ArrayList<C1888507Lc>) 23));
            }
        }
        String strLLIZ = C1623080sEJ.LIZIZ.LLIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initToolbarData, result: ");
        if (interfaceC1702406ep != null) {
            value = interfaceC1702406ep.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        ALogger.i(strLLIZ, StringBuilderCache.release(sb));
        if (interfaceC1702406ep != null) {
            list2 = (List) interfaceC1702406ep.getValue();
        } else {
            list2 = null;
        }
        if (!(list2 instanceof ArrayList)) {
            return null;
        }
        return (ArrayList) list2;
    }

    public static void LIZJ(String str, Iterable iterable) {
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                C1888507Lc c1888507Lc = (C1888507Lc) it.next();
                String strLLIZ = C1623080sEJ.LIZIZ.LLIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Enter room data:");
                sb.append(str);
                sb.append(' ');
                sb.append(c1888507Lc);
                sb.append(" showType = ");
                sb.append(c1888507Lc.LJI);
                sb.append(" - extra: ");
                sb.append(c1888507Lc.LIZLLL);
                ALogger.i(strLLIZ, StringBuilderCache.release(sb));
            }
        }
    }

    public final void LIZ(C1888507Lc toolbarButton, int i) {
        int i2 = 1;
        if (i != 0) {
            if (i != 1) {
                String strLLIZ = C1623080sEJ.LIZIZ.LLIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add button op_type not support: ");
                sb.append(i);
                ALogger.i(strLLIZ, StringBuilderCache.release(sb));
                return;
            }
            LJFF(toolbarButton);
            ArrayList<C1888507Lc> arrayList = this.LJI;
            if (arrayList != null) {
                arrayList.remove(toolbarButton);
            }
            ArrayList<C1888507Lc> arrayList2 = this.LJI;
            if (arrayList2 != null) {
                arrayList2.add(toolbarButton);
            }
            i2 = 2;
        } else {
            ArrayList<C1888507Lc> arrayList3 = this.LJI;
            if (arrayList3 != null) {
                arrayList3.remove(toolbarButton);
            }
            Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
            ArrayList<C1888507Lc> arrayList4 = this.LJFF;
            if (arrayList4 != null) {
                int size = arrayList4.size();
                arrayList4.remove(toolbarButton);
                arrayList4.add(toolbarButton);
                LJI(size, arrayList4.size());
            }
        }
        this.LJIIIZ.LIZJ(new C1623000sEB(toolbarButton, i2, null));
    }

    public final void LJ(C1888507Lc model, int i) {
        int i2;
        String strLLIZ = C1623080sEJ.LIZIZ.LLIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onButtonRemove - ");
        sb.append(model);
        ALogger.i(strLLIZ, StringBuilderCache.release(sb));
        C1623220sEX c1623220sEX = this.LIZIZ;
        c1623220sEX.getClass();
        Intrinsics.checkNotNullParameter(model, "model");
        Map.Entry<C1623260sEb, Runnable> entryLJI = c1623220sEX.LJI(model.LIZ);
        if (entryLJI != null) {
            c1623220sEX.LIZLLL.remove(entryLJI.getKey());
        }
        if (1 == i) {
            LJFF(model);
            ArrayList<C1888507Lc> arrayList = this.LJI;
            if (arrayList != null) {
                arrayList.remove(model);
            }
            ArrayList<C1888507Lc> arrayList2 = this.LJI;
            if (arrayList2 != null) {
                arrayList2.add(model);
            }
            i2 = 2;
        } else {
            LJFF(model);
            i2 = 3;
        }
        this.LJIIIZ.LIZJ(new C1623000sEB(model, model, i2, null));
    }

    public NewToolbarOriginalDataManager(DataCenter dataCenter, C1623220sEX checkManager, InterfaceC1623120sEN bottomToolbarViewModel) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(checkManager, "checkManager");
        Intrinsics.checkNotNullParameter(bottomToolbarViewModel, "bottomToolbarViewModel");
        this.LIZ = dataCenter;
        this.LIZIZ = checkManager;
        this.LIZJ = bottomToolbarViewModel;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 95));
        this.LJ = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
        this.LJIIIIZZ = LiveInfraSettingKeys.LIVE_TOOLBAR_MESSAGE_UPDATE_WHITELIST.getValue();
        PropertyOwner<C1623010sEC> propertyOwner = new PropertyOwner<>(new C1623010sEC(0, null));
        this.LJIIIZ = propertyOwner;
        this.LJIIJ = propertyOwner;
    }
}
