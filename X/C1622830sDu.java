package X;

import android.content.Context;
import com.bytedance.android.live.base.model.message.IToolBarExclusionComponent;
import com.bytedance.android.live.base.model.message.IToolbarControllerMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.arch.task.TbTaskFlower;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_AUDIENCE_MINI_APP_COMMERCE_BOTH_EXISTED;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarService;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0sDu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1622830sDu extends AbstractC1623490sEy {
    public final Context LIZ;
    public final MiddlewareRoomContext LIZIZ;
    public final DataCenter LIZJ;
    public final List<String> LIZLLL = LiveInfraSettingKeys.LIVE_TOOLBAR_MESSAGE_UPDATE_WHITELIST.getValue();

    public final boolean LJI() {
        Boolean bool;
        DataCenter dataCenter = this.LIZJ;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean LJIILLIIL() {
        if (!LJI()) {
            if (!LJI() && LIVE_AUDIENCE_MINI_APP_COMMERCE_BOTH_EXISTED.INSTANCE.getValue().booleanValue()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final List<C1888507Lc> LJ() {
        InterfaceC1702406ep<List<C1888507Lc>> interfaceC1702406epLIZJ;
        List<C1888507Lc> value;
        InterfaceC1622890sE0 interfaceC1622890sE0LIZ = C1622960sE7.LIZ(this.LIZJ, 2);
        if (interfaceC1622890sE0LIZ != null && (interfaceC1702406epLIZJ = interfaceC1622890sE0LIZ.LIZJ()) != null && (value = interfaceC1702406epLIZJ.getValue()) != null && TypeIntrinsics.isMutableList(value)) {
            return value;
        }
        return new ArrayList();
    }

    public final List<C1888507Lc> LJFF() {
        InterfaceC1702406ep<List<C1888507Lc>> interfaceC1702406epLIZ;
        List<C1888507Lc> value;
        InterfaceC1622890sE0 interfaceC1622890sE0LIZ = C1622960sE7.LIZ(this.LIZJ, 2);
        if (interfaceC1622890sE0LIZ != null && (interfaceC1702406epLIZ = interfaceC1622890sE0LIZ.LIZ()) != null && (value = interfaceC1702406epLIZ.getValue()) != null && TypeIntrinsics.isMutableList(value)) {
            return value;
        }
        return new ArrayList();
    }

    public final void LJIILIIL(C1888507Lc c1888507Lc) {
        List<C1888507Lc> listLJFF = LJFF();
        int size = listLJFF.size();
        listLJFF.remove(c1888507Lc);
        LJIILJJIL(size, listLJFF.size());
    }

    public final void LIZJ(C1888507Lc c1888507Lc) {
        AbstractC1622330sD6 abstractC1622330sD6CreateTbComp;
        c1888507Lc.LJIIJJI.LIZ = Boolean.TRUE;
        IToolbarService iToolbarService = (IToolbarService) ServiceManager.getService(IToolbarService.class);
        if (iToolbarService != null && (abstractC1622330sD6CreateTbComp = iToolbarService.createTbComp(this.LIZ, this.LIZIZ, this.LIZJ, new C1622190sCs(c1888507Lc))) != null) {
            abstractC1622330sD6CreateTbComp.LJIILIIL();
        }
    }

    public final void LIZLLL(C1888507Lc c1888507Lc) {
        AbstractC1622330sD6 abstractC1622330sD6CreateTbComp;
        c1888507Lc.LJIIJJI.LIZ = Boolean.FALSE;
        IToolbarService iToolbarService = (IToolbarService) ServiceManager.getService(IToolbarService.class);
        if (iToolbarService != null && (abstractC1622330sD6CreateTbComp = iToolbarService.createTbComp(this.LIZ, this.LIZIZ, this.LIZJ, new C1622190sCs(c1888507Lc))) != null) {
            abstractC1622330sD6CreateTbComp.LJIILIIL();
        }
    }

    public final void LJIIJJI(C1888507Lc c1888507Lc) {
        InterfaceC1622720sDj<AbstractC1622330sD6> interfaceC1622720sDjLX0;
        Iterable iterableLIZIZ;
        C1817706xQ c1817706xQ = InterfaceC1622060sCf.LLJIJIL;
        MiddlewareRoomContext middlewareRoomContext = this.LIZIZ;
        DataCenter dataCenter = this.LIZJ;
        c1817706xQ.getClass();
        InterfaceC1622060sCf interfaceC1622060sCfLIZ = C1817706xQ.LIZ(middlewareRoomContext, dataCenter);
        if (interfaceC1622060sCfLIZ != null && (interfaceC1622720sDjLX0 = interfaceC1622060sCfLIZ.LX0(C1621960sCV.LIZJ)) != null && (iterableLIZIZ = interfaceC1622720sDjLX0.LIZIZ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterableLIZIZ) {
                ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = ((AbstractC1622330sD6) obj).LIZLLL();
                if (toolbarMatchInterfaceLIZLLL != null && toolbarMatchInterfaceLIZLLL.getComponentId() == c1888507Lc.LIZ) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((AbstractC1622330sD6) it.next()).LIZIZ();
            }
        }
    }

    public final void LJIIL(C1888507Lc c1888507Lc) {
        InterfaceC1622720sDj<AbstractC1622330sD6> interfaceC1622720sDjLX0;
        Iterable iterableLIZIZ;
        C1817706xQ c1817706xQ = InterfaceC1622060sCf.LLJIJIL;
        MiddlewareRoomContext middlewareRoomContext = this.LIZIZ;
        DataCenter dataCenter = this.LIZJ;
        c1817706xQ.getClass();
        InterfaceC1622060sCf interfaceC1622060sCfLIZ = C1817706xQ.LIZ(middlewareRoomContext, dataCenter);
        if (interfaceC1622060sCfLIZ != null && (interfaceC1622720sDjLX0 = interfaceC1622060sCfLIZ.LX0(C1621980sCX.LIZJ)) != null && (iterableLIZIZ = interfaceC1622720sDjLX0.LIZIZ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterableLIZIZ) {
                ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = ((AbstractC1622330sD6) obj).LIZLLL();
                if (toolbarMatchInterfaceLIZLLL != null && toolbarMatchInterfaceLIZLLL.getComponentId() == c1888507Lc.LIZ) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((AbstractC1622330sD6) it.next()).LIZIZ();
            }
        }
    }

    public final void LJIILL(IToolbarControllerMessage iToolbarControllerMessage) {
        List<IToolBarExclusionComponent> lowList;
        Object obj;
        Object next;
        if (LJIILLIIL() && iToolbarControllerMessage.getOpType() == 0 && (lowList = iToolbarControllerMessage.getLowList()) != null) {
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
                Iterator<T> it = LJFF().iterator();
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
                    Iterator<T> it2 = LJ().iterator();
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
                LJIIIIZZ(c1888507Lc, (int) iToolBarExclusionComponent.getOpType(LJI()));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b5  */
    @Override // X.AbstractC1623410sEq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC1622840sDv LIZ(X.AbstractC1622840sDv r27) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1622830sDu.LIZ(X.0sDv):X.0sDv");
    }

    public final boolean LJII(IToolbarControllerMessage iToolbarControllerMessage) {
        List<IToolBarExclusionComponent> highList;
        InterfaceC1622720sDj<AbstractC1622330sD6> interfaceC1622720sDjLX0;
        Collection collectionLLILLL;
        if (LJIILLIIL() && iToolbarControllerMessage.getOpType() == 0 && (highList = iToolbarControllerMessage.getHighList()) != null) {
            for (IToolBarExclusionComponent iToolBarExclusionComponent : highList) {
                int id = (int) iToolBarExclusionComponent.getId();
                C1817706xQ c1817706xQ = InterfaceC1622060sCf.LLJIJIL;
                MiddlewareRoomContext middlewareRoomContext = this.LIZIZ;
                DataCenter dataCenter = this.LIZJ;
                c1817706xQ.getClass();
                InterfaceC1622060sCf interfaceC1622060sCfLIZ = C1817706xQ.LIZ(middlewareRoomContext, dataCenter);
                String strJoinToString$default = null;
                if (interfaceC1622060sCfLIZ != null && (interfaceC1622720sDjLX0 = interfaceC1622060sCfLIZ.LX0(C1621960sCV.LIZJ)) != null && (collectionLLILLL = interfaceC1622720sDjLX0.LLILLL()) != null && !collectionLLILLL.isEmpty()) {
                    Iterator it = collectionLLILLL.iterator();
                    while (it.hasNext()) {
                        ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = ((AbstractC1622330sD6) it.next()).LIZLLL();
                        if (toolbarMatchInterfaceLIZLLL != null && toolbarMatchInterfaceLIZLLL.getComponentId() == id) {
                            InterfaceC1621890sCO.LIZ.getClass();
                            InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
                            if (interfaceC1621890sCOLIZ != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("ignore ");
                                sb.append(iToolbarControllerMessage.getComponentType());
                                sb.append('-');
                                sb.append(iToolbarControllerMessage.getText());
                                sb.append(" up msg, because ");
                                sb.append(iToolBarExclusionComponent.getId());
                                sb.append(" is showing.");
                                String strRelease = StringBuilderCache.release(sb);
                                Pair[] pairArr = new Pair[2];
                                pairArr[0] = TuplesKt.to("comp_id", Integer.valueOf(iToolbarControllerMessage.getComponentType()));
                                List<IToolBarExclusionComponent> highList2 = iToolbarControllerMessage.getHighList();
                                if (highList2 != null) {
                                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(highList2, null, null, null, 0, null, AFLambdaS355S0000000_3.get$arr$(73), 31, null);
                                }
                                pairArr[1] = TuplesKt.to("high_list", strJoinToString$default);
                                Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                                SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                                simpleAlogArgsBuilder.LIZJ(strRelease);
                                if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                                    for (Map.Entry entry : mapMapOf.entrySet()) {
                                        simpleAlogArgsBuilder.LIZ(String.valueOf(entry.getValue()), (String) entry.getKey());
                                    }
                                }
                                interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
                                C1622230sCw c1622230sCw = new C1622230sCw(strRelease);
                                if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                                    for (Map.Entry entry2 : mapMapOf.entrySet()) {
                                        c1622230sCw.LIZ(String.valueOf(entry2.getValue()), (String) entry2.getKey());
                                    }
                                }
                                interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(c1622230sCw));
                            }
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void LJIIIZ(C1623000sEB c1623000sEB) {
        InterfaceC1622720sDj<AbstractC1622330sD6> interfaceC1622720sDjLX0;
        Iterable iterablePlus;
        TbTaskFlower tbTaskFlowerIa1;
        InterfaceC1622720sDj<AbstractC1622330sD6> interfaceC1622720sDjLX02;
        InterfaceC1621890sCO.LIZ.getClass();
        InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onToolbarEvent:");
        C1888507Lc c1888507Lc = c1623000sEB.LIZJ;
        String string = null;
        if (c1888507Lc != null) {
            string = c1888507Lc.toString();
        }
        sb.append(string);
        sb.append('-');
        sb.append(c1623000sEB.LIZLLL);
        sb.append('-');
        sb.append(c1623000sEB.LIZ);
        sb.append('-');
        sb.append(c1623000sEB.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        if (interfaceC1621890sCOLIZ != null) {
            SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder.LIZJ(strRelease);
            interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
            interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(new C1622230sCw(strRelease)));
        }
        switch (c1623000sEB.LIZ) {
            case 1:
                LIZLLL(c1623000sEB.LIZLLL);
                LJIIL(c1623000sEB.LIZLLL);
                break;
            case 2:
                LJIIJJI(c1623000sEB.LIZLLL);
                LIZJ(c1623000sEB.LIZLLL);
                break;
            case 3:
                LJIIJJI(c1623000sEB.LIZLLL);
                break;
            case 4:
                LJIIJJI(c1623000sEB.LIZLLL);
                LJIIL(c1623000sEB.LIZLLL);
                break;
            case 5:
                C1888507Lc toolbarButton = c1623000sEB.LIZLLL;
                Integer num = c1623000sEB.LIZIZ;
                Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
                if (num != null && num.intValue() == 1) {
                    C1817706xQ c1817706xQ = InterfaceC1622060sCf.LLJIJIL;
                    MiddlewareRoomContext middlewareRoomContext = this.LIZIZ;
                    DataCenter dataCenter = this.LIZJ;
                    c1817706xQ.getClass();
                    InterfaceC1622060sCf interfaceC1622060sCfLIZ = C1817706xQ.LIZ(middlewareRoomContext, dataCenter);
                    if (interfaceC1622060sCfLIZ != null && (interfaceC1622720sDjLX02 = interfaceC1622060sCfLIZ.LX0(C1621980sCX.LIZJ)) != null) {
                        iterablePlus = interfaceC1622720sDjLX02.LLILLL();
                    }
                } else {
                    C1817706xQ c1817706xQ2 = InterfaceC1622060sCf.LLJIJIL;
                    MiddlewareRoomContext middlewareRoomContext2 = this.LIZIZ;
                    DataCenter dataCenter2 = this.LIZJ;
                    c1817706xQ2.getClass();
                    InterfaceC1622060sCf interfaceC1622060sCfLIZ2 = C1817706xQ.LIZ(middlewareRoomContext2, dataCenter2);
                    if (interfaceC1622060sCfLIZ2 != null && (interfaceC1622720sDjLX0 = interfaceC1622060sCfLIZ2.LX0(C1621960sCV.LIZJ)) != null) {
                        iterablePlus = CollectionsKt___CollectionsKt.plus((Collection) interfaceC1622720sDjLX0.LLILLL(), interfaceC1622720sDjLX0.LJIIIIZZ());
                    }
                }
                if (iterablePlus != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : iterablePlus) {
                        ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = ((AbstractC1622330sD6) obj).LIZLLL();
                        if (toolbarMatchInterfaceLIZLLL != null && toolbarMatchInterfaceLIZLLL.getComponentId() == toolbarButton.LIZ) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        AbstractC1622330sD6 abstractC1622330sD6 = (AbstractC1622330sD6) it.next();
                        InterfaceC1622060sCf interfaceC1622060sCfLJFF = abstractC1622330sD6.LJFF();
                        if (interfaceC1622060sCfLJFF != null && (tbTaskFlowerIa1 = interfaceC1622060sCfLJFF.Ia1()) != null) {
                            C1622880sDz c1622880sDz = new C1622880sDz(C1622560sDT.LIZIZ, abstractC1622330sD6);
                            c1622880sDz.LIZJ = toolbarButton;
                            tbTaskFlowerIa1.LIZIZ(c1622880sDz);
                        }
                    }
                    break;
                }
                break;
            case 6:
                C1888507Lc c1888507Lc2 = c1623000sEB.LIZJ;
                if (c1888507Lc2 != null) {
                    LJIIJJI(c1888507Lc2);
                    LIZJ(c1623000sEB.LIZJ);
                    LJIIL(c1623000sEB.LIZLLL);
                    LIZLLL(c1623000sEB.LIZLLL);
                    break;
                }
                break;
            case 7:
                LJIIJ(c1623000sEB.LIZLLL);
                break;
        }
    }

    public final void LJIIJ(final C1888507Lc model) {
        final AbstractC1622330sD6 abstractC1622330sD6CreateTbComp;
        InterfaceC1622720sDj<AbstractC1622330sD6> interfaceC1622720sDjLX0;
        Iterable iterableLJI;
        AbstractC1941107cE abstractC1941107cELIZJ;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC1621890sCO.LIZ.getClass();
        InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
        if (interfaceC1621890sCOLIZ != null) {
            Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("comp", model.LIZIZ()));
            SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder.LIZJ("refreshExistComponent");
            if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                for (Map.Entry entry : mapMapOf.entrySet()) {
                    simpleAlogArgsBuilder.LIZ(String.valueOf(entry.getValue()), (String) entry.getKey());
                }
            }
            interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
            C1622230sCw c1622230sCw = new C1622230sCw("refreshExistComponent");
            if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                for (Map.Entry entry2 : mapMapOf.entrySet()) {
                    c1622230sCw.LIZ(String.valueOf(entry2.getValue()), (String) entry2.getKey());
                }
            }
            interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(c1622230sCw));
        }
        IToolbarService iToolbarService = (IToolbarService) ServiceManager.getService(IToolbarService.class);
        if (iToolbarService != null && (abstractC1622330sD6CreateTbComp = iToolbarService.createTbComp(this.LIZ, this.LIZIZ, this.LIZJ, new C1622190sCs(model))) != null) {
            boolean zLIZ = C079C.LIZ(abstractC1622330sD6CreateTbComp.LIZ.getDataCenter(), false);
            AbstractC1941107cE abstractC1941107cELIZJ2 = abstractC1622330sD6CreateTbComp.LIZJ();
            if (abstractC1941107cELIZJ2 != null && abstractC1941107cELIZJ2.LJIIJJI(zLIZ, false) != null && (abstractC1941107cELIZJ = abstractC1622330sD6CreateTbComp.LIZJ()) != null && abstractC1941107cELIZJ.LIZJ(model, false, zLIZ)) {
                abstractC1622330sD6CreateTbComp.LJIIJJI(new C1622370sDA() { // from class: X.0sDB
                    @Override // X.C1622370sDA
                    public final void LIZ(InterfaceC1622060sCf interfaceC1622060sCf, AbstractC1622330sD6 tbComp) {
                        InterfaceC1622720sDj<AbstractC1622330sD6> interfaceC1622720sDjLX02;
                        Iterable iterableLJI2;
                        Intrinsics.checkNotNullParameter(tbComp, "tbComp");
                        if (interfaceC1622060sCf != null && (interfaceC1622720sDjLX02 = interfaceC1622060sCf.LX0(((C1622070sCg) abstractC1622330sD6CreateTbComp).LJIILL())) != null && (iterableLJI2 = interfaceC1622720sDjLX02.LJI(model.LIZ)) != null) {
                            Iterator it = iterableLJI2.iterator();
                            while (it.hasNext()) {
                                ((AbstractC1622330sD6) it.next()).LIZIZ();
                            }
                        }
                    }
                });
                abstractC1622330sD6CreateTbComp.LJIILIIL();
                return;
            }
            C1817706xQ c1817706xQ = InterfaceC1622060sCf.LLJIJIL;
            MiddlewareRoomContext middlewareRoomContext = this.LIZIZ;
            DataCenter dataCenter = this.LIZJ;
            c1817706xQ.getClass();
            InterfaceC1622060sCf interfaceC1622060sCfLIZ = C1817706xQ.LIZ(middlewareRoomContext, dataCenter);
            if (interfaceC1622060sCfLIZ == null || (interfaceC1622720sDjLX0 = interfaceC1622060sCfLIZ.LX0(((C1622070sCg) abstractC1622330sD6CreateTbComp).LJIILL())) == null || (iterableLJI = interfaceC1622720sDjLX0.LJI(model.LIZ)) == null) {
                return;
            }
            Iterator it = iterableLJI.iterator();
            while (it.hasNext()) {
                ((AbstractC1622330sD6) it.next()).LIZIZ();
            }
        }
    }

    public final void LJIIIIZZ(C1888507Lc c1888507Lc, int i) {
        int i2;
        String strLLIZ = C1623080sEJ.LIZIZ.LLIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onButtonRemove - ");
        sb.append(c1888507Lc);
        ALogger.i(strLLIZ, StringBuilderCache.release(sb));
        if (1 == i) {
            LJIILIIL(c1888507Lc);
            LJ().remove(c1888507Lc);
            LJ().add(c1888507Lc);
            i2 = 2;
        } else {
            LJIILIIL(c1888507Lc);
            i2 = 3;
        }
        LJIIIZ(new C1623000sEB(c1888507Lc, c1888507Lc, i2, null));
    }

    public final void LJIILJJIL(int i, int i2) {
        Boolean bool;
        DataCenter dataCenter;
        DataCenter dataCenter2 = this.LIZJ;
        if (dataCenter2 != null && (bool = (Boolean) dataCenter2.get("data_is_portrait", (String) Boolean.TRUE)) != null && !bool.booleanValue() && i != i2 && (dataCenter = this.LIZJ) != null) {
            dataCenter.lambda$put$1("landscape_toolbar_button_change", new ArrayList(LJFF()));
        }
    }

    public final void LIZIZ(C1888507Lc toolbarButton, int i) {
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
            LJIILIIL(toolbarButton);
            LJ().remove(toolbarButton);
            LJ().add(toolbarButton);
            i2 = 2;
        } else {
            LJ().remove(toolbarButton);
            Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
            List<C1888507Lc> listLJFF = LJFF();
            int size = listLJFF.size();
            listLJFF.remove(toolbarButton);
            listLJFF.add(toolbarButton);
            LJIILJJIL(size, listLJFF.size());
        }
        LJIIIZ(new C1623000sEB(toolbarButton, i2, null));
    }

    public C1622830sDu(Context context, RoomContext roomContext, DataCenter dataCenter) {
        this.LIZ = context;
        this.LIZIZ = roomContext;
        this.LIZJ = dataCenter;
    }
}
