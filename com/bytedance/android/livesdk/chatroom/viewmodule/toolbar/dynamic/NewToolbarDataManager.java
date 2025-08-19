package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic;

import X.C1622900sE1;
import X.C1623280sEd;
import X.C1623420sEr;
import X.C1673506aA;
import X.C1888507Lc;
import X.InterfaceC1702406ep;
import com.bytedance.android.live.base.model.message.IToolBarExclusionComponent;
import com.bytedance.android.live.config.setting.ToolbarDynamicConfig;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdk.config.LIVE_AUDIENCE_MINI_APP_COMMERCE_BOTH_EXISTED;
import com.bytedance.android.livesdk.message.model.ToolBarControlMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentSkin;
import com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class NewToolbarDataManager {
    public final DataCenter LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;
    public ArrayList<C1888507Lc> LIZLLL;
    public ArrayList<C1888507Lc> LJ;
    public Map<Integer, ? extends IToolbarComponentSkin> LJFF;
    public final List<String> LJI;
    public final PropertyOwner<C1623420sEr> LJII;
    public final PropertyOwner LJIIIIZZ;

    public final boolean LJIIJ() {
        if (!this.LIZIZ.booleanValue()) {
            if (!this.LIZIZ.booleanValue() && LIVE_AUDIENCE_MINI_APP_COMMERCE_BOTH_EXISTED.INSTANCE.getValue().booleanValue()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void LIZJ(C1888507Lc c1888507Lc) {
        ArrayList<C1888507Lc> arrayList = this.LJ;
        if (arrayList != null) {
            arrayList.remove(c1888507Lc);
        }
        ArrayList<C1888507Lc> arrayList2 = this.LJ;
        if (arrayList2 != null) {
            arrayList2.add(c1888507Lc);
        }
    }

    public final void LIZ(C1888507Lc toolbarButton) {
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        ArrayList<C1888507Lc> arrayList = this.LIZLLL;
        if (arrayList != null) {
            int size = arrayList.size();
            arrayList.remove(toolbarButton);
            arrayList.add(toolbarButton);
            LJIIIIZZ(size, arrayList.size());
        }
    }

    public final void LJII(C1888507Lc c1888507Lc) {
        ArrayList<C1888507Lc> arrayList = this.LIZLLL;
        if (arrayList != null) {
            int size = arrayList.size();
            arrayList.remove(c1888507Lc);
            LJIIIIZZ(size, arrayList.size());
        }
    }

    public NewToolbarDataManager(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        this.LIZJ = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
        this.LJI = LiveInfraSettingKeys.LIVE_TOOLBAR_MESSAGE_UPDATE_WHITELIST.getValue();
        PropertyOwner<C1623420sEr> propertyOwner = new PropertyOwner<>(new C1623420sEr(0, null));
        this.LJII = propertyOwner;
        this.LJIIIIZZ = propertyOwner;
    }

    public final boolean LJFF(ToolBarControlMessage toolBarControlMessage) {
        List<IToolBarExclusionComponent> list;
        if (LJIIJ() && toolBarControlMessage.opType == 0 && (list = toolBarControlMessage.highList) != null) {
            for (IToolBarExclusionComponent iToolBarExclusionComponent : list) {
                int id = (int) iToolBarExclusionComponent.getId();
                C1888507Lc c1888507Lc = new C1888507Lc();
                c1888507Lc.LIZ = id;
                Boolean isAnchor = this.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(isAnchor, "isAnchor");
                if (C1673506aA.LJFF().LJIJJLI(C1622900sE1.LIZIZ(c1888507Lc, isAnchor.booleanValue(), false))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("filter ");
                    sb.append(toolBarControlMessage.componentType);
                    sb.append(" up msg, because ");
                    sb.append(iToolBarExclusionComponent.getId());
                    sb.append(" is showing.");
                    ALogger.i("NewToolbarLog", StringBuilderCache.release(sb));
                    return true;
                }
            }
        }
        return false;
    }

    public final void LJIIIZ(ToolBarControlMessage toolBarControlMessage) {
        List<IToolBarExclusionComponent> list;
        Object obj;
        Object next;
        if (LJIIJ() && toolBarControlMessage.opType == 0 && (list = toolBarControlMessage.lowList) != null) {
            for (IToolBarExclusionComponent iToolBarExclusionComponent : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove ");
                sb.append(iToolBarExclusionComponent.getId());
                sb.append(" by ");
                sb.append(toolBarControlMessage.componentType);
                sb.append(" up msg lowList.");
                ALogger.i("NewToolbarLog", StringBuilderCache.release(sb));
                Intrinsics.checkNotNull(iToolBarExclusionComponent);
                int id = (int) iToolBarExclusionComponent.getId();
                Iterable iterableEmptyList = this.LIZLLL;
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
                    Iterable iterableEmptyList2 = this.LJ;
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
                Boolean isAnchor = this.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(isAnchor, "isAnchor");
                LJI(c1888507Lc, (int) iToolBarExclusionComponent.getOpType(isAnchor.booleanValue()));
            }
        }
    }

    public final void LJIIIIZZ(int i, int i2) {
        if (!this.LIZJ.booleanValue() && i != i2) {
            this.LIZ.lambda$put$1("landscape_toolbar_button_change", new ArrayList(this.LIZLLL));
        }
    }

    public static ArrayList LIZLLL(InterfaceC1702406ep interfaceC1702406ep, List list) {
        List list2;
        if (interfaceC1702406ep != null && interfaceC1702406ep.getValue() != 0) {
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
        ArrayList arrayList = new ArrayList();
        if (interfaceC1702406ep != null) {
            interfaceC1702406ep.LIZJ(new ALambdaS528S0200000_3(list, (List<ToolbarComponentData>) arrayList, (ArrayList<C1888507Lc>) 22));
        }
        return arrayList;
    }

    public static void LJ(String str, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1888507Lc c1888507Lc = (C1888507Lc) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Enter room data:");
            sb.append(str);
            sb.append(' ');
            sb.append(c1888507Lc);
            sb.append(" - extra: ");
            sb.append(c1888507Lc.LIZLLL);
            ALogger.i("NewToolbarLog", StringBuilderCache.release(sb));
        }
    }

    public final void LIZIZ(C1888507Lc c1888507Lc, int i) {
        int i2 = 2;
        if (ToolbarDynamicConfig.isV1Open()) {
            if (i != 0) {
                if (i != 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("add button op_type not support: ");
                    sb.append(i);
                    ALogger.i("NewToolbarLog", StringBuilderCache.release(sb));
                    return;
                }
                LJII(c1888507Lc);
                LIZJ(c1888507Lc);
            } else {
                ArrayList<C1888507Lc> arrayList = this.LJ;
                if (arrayList != null) {
                    arrayList.remove(c1888507Lc);
                }
                LIZ(c1888507Lc);
                i2 = 1;
            }
            this.LJII.LIZJ(new C1623280sEd(c1888507Lc, i2, null));
            return;
        }
        if (1 == i) {
            LJII(c1888507Lc);
            LIZJ(c1888507Lc);
        } else {
            ArrayList<C1888507Lc> arrayList2 = this.LJ;
            if (arrayList2 != null) {
                arrayList2.remove(c1888507Lc);
            }
            LIZ(c1888507Lc);
            i2 = 1;
        }
        this.LJII.LIZJ(new C1623280sEd(c1888507Lc, i2, null));
    }

    public final void LJI(C1888507Lc model, int i) {
        int i2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onButtonRemove - ");
        sb.append(model);
        ALogger.i("NewToolbarLog", StringBuilderCache.release(sb));
        Lazy lazy = ToolbarComponentCheckManager.LIZ;
        DataCenter dataCenter = this.LIZ;
        Intrinsics.checkNotNullParameter(model, "model");
        ToolbarComponentCheckManager.LJII(dataCenter, new ALambdaS863S0100000_32(model, 89), new ALambdaS916S0100000_32(model, 203));
        if (1 == i) {
            LJII(model);
            LIZJ(model);
            i2 = 2;
        } else {
            LJII(model);
            i2 = 3;
        }
        this.LJII.LIZJ(new C1623280sEd(model, model, i2, null));
    }
}
