package X;

import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.arch.intercept.InterceptType;
import com.bytedance.android.livesdk.arch.plugin.biz.BehaviorPlugin;
import com.bytedance.android.livesdk.arch.plugin.biz.PreloadContentPlugin;
import com.bytedance.android.livesdk.arch.plugin.biz.Unfold2MorePanelPlugin;
import com.bytedance.android.livesdk.arch.strategy.TbDoubleCheckManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.p009new.ComponentConfigManager;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarService;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sCg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1622070sCg extends AbstractC1622330sD6 {
    public ToolbarMatchInterface LJI;
    public final CompositeDisposable LJII;
    public AbstractC1941107cE LJIIIIZZ;

    @Override // X.AbstractC1622330sD6
    public final void LJIIIZ() {
    }

    @Override // X.AbstractC1622330sD6
    public final ToolbarMatchInterface LIZLLL() {
        return this.LJI;
    }

    @Override // X.AbstractC1622330sD6
    public final void LJIIIIZZ() {
        this.LJ = false;
        this.LJII.clear();
    }

    public final AbstractC1621970sCW LJIILL() {
        ToolbarMatchInterface toolbarMatchInterface = this.LJI;
        if (toolbarMatchInterface != null && toolbarMatchInterface.LJ()) {
            return C1621980sCX.LIZJ;
        }
        return C1621960sCV.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0lMJ] */
    public final C1358960lMJ LJIILLIIL() {
        ToolbarButton toolbarButtonLJIIJJI;
        int layoutId;
        AbstractC1941107cE abstractC1941107cELIZJ = LIZJ();
        if (abstractC1941107cELIZJ != null) {
            boolean z = false;
            boolean zLIZ = C079C.LIZ(this.LIZ.getDataCenter(), false);
            ToolbarMatchInterface toolbarMatchInterface = this.LJI;
            if (toolbarMatchInterface != null && toolbarMatchInterface.LJ()) {
                z = true;
            }
            toolbarButtonLJIIJJI = abstractC1941107cELIZJ.LJIIJJI(zLIZ, z);
        } else {
            toolbarButtonLJIIJJI = null;
        }
        C1622110sCk c1622110sCk = InterfaceC1622090sCi.LIZ;
        if (toolbarButtonLJIIJJI != null) {
            layoutId = toolbarButtonLJIIJJI.getLayoutId();
        } else {
            layoutId = R.layout.__res_0x7f0d42ef;
        }
        c1622110sCk.getClass();
        return new InterfaceC1358940lMH(layoutId) { // from class: X.0lMJ
            public final int LIZIZ;

            {
                this.LIZIZ = layoutId;
            }

            @Override // X.InterfaceC1622090sCi
            public final Integer LIZ(Unit params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return Integer.valueOf(this.LIZIZ);
            }
        };
    }

    @Override // X.AbstractC1622330sD6
    public final AbstractC1941107cE LIZJ() {
        String strLIZIZ;
        InterfaceC1622060sCf tbContext;
        ComponentConfigManager componentConfigManagerGn;
        AbstractC1941107cE abstractC1941107cED3 = this.LJIIIIZZ;
        if (abstractC1941107cED3 == null) {
            IToolbarService iToolbarService = (IToolbarService) ServiceManager.getService(IToolbarService.class);
            if (iToolbarService != null && (tbContext = iToolbarService.getTbContext(this.LIZ.LIZ(), this.LIZ.getDataCenter())) != null && (componentConfigManagerGn = tbContext.gn()) != null && (abstractC1941107cED3 = componentConfigManagerGn.D3(this.LJI.getComponentId())) != null) {
                this.LJIIIIZZ = abstractC1941107cED3;
            } else {
                InterfaceC1621890sCO.LIZ.getClass();
                InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
                if (interfaceC1621890sCOLIZ != null) {
                    ToolbarMatchInterface toolbarMatchInterface = this.LJI;
                    if (toolbarMatchInterface != null) {
                        strLIZIZ = toolbarMatchInterface.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("comp", String.valueOf(strLIZIZ)));
                    SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                    simpleAlogArgsBuilder.LIZJ("findConfig null,compConfig is not register");
                    if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                        for (Map.Entry entry : mapMapOf.entrySet()) {
                            simpleAlogArgsBuilder.LIZ(String.valueOf(entry.getValue()), (String) entry.getKey());
                        }
                    }
                    interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
                    C1622230sCw c1622230sCw = new C1622230sCw("findConfig null,compConfig is not register");
                    if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                        for (Map.Entry entry2 : mapMapOf.entrySet()) {
                            c1622230sCw.LIZ(String.valueOf(entry2.getValue()), (String) entry2.getKey());
                        }
                    }
                    interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(c1622230sCw));
                }
                return null;
            }
        }
        return abstractC1941107cED3;
    }

    @Override // X.AbstractC1622330sD6
    public final void LJII() {
        TbDoubleCheckManager tbDoubleCheckManager;
        InterfaceC1622060sCf tbContext;
        InterfaceC1618680s7D interfaceC1618680s7DOc;
        IToolbarService iToolbarService = (IToolbarService) ServiceManager.getService(IToolbarService.class);
        InterfaceC1623330sEi interfaceC1623330sEiZ6 = null;
        if (iToolbarService != null && (tbContext = iToolbarService.getTbContext(this.LIZ.LIZ(), this.LIZ.getDataCenter())) != null && (interfaceC1618680s7DOc = tbContext.oc()) != null) {
            interfaceC1623330sEiZ6 = interfaceC1618680s7DOc.z6();
        }
        if ((interfaceC1623330sEiZ6 instanceof TbDoubleCheckManager) && (tbDoubleCheckManager = (TbDoubleCheckManager) interfaceC1623330sEiZ6) != null) {
            List<InterfaceC1622790sDq> listLJ = tbDoubleCheckManager.LJ(this);
            if ((!((ArrayList) listLJ).isEmpty()) && listLJ != null) {
                Iterator<InterfaceC1622790sDq> it = listLJ.iterator();
                while (it.hasNext()) {
                    RxUtilKt.LIZIZ(LJIIJ(it.next()), this.LJII);
                }
            }
        }
        RxUtilKt.LIZIZ(LJIIJ(new InterfaceC1622790sDq() { // from class: X.0sCh
            public final InterceptType LIZ = InterceptType.ConfigCheck;

            @Override // X.InterfaceC1622790sDq
            public final Observable<AbstractC1622940sE5> LIZ() {
                return null;
            }

            @Override // X.InterfaceC1622790sDq
            public final void onIntercept() {
            }

            @Override // X.InterfaceC1622790sDq
            public final InterceptType getIdentity() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1622790sDq
            public final boolean LIZIZ(AbstractC1622330sD6 tbComp) {
                C1888507Lc c1888507Lc;
                Intrinsics.checkNotNullParameter(tbComp, "tbComp");
                ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = tbComp.LIZLLL();
                if (toolbarMatchInterfaceLIZLLL instanceof C1888507Lc) {
                    c1888507Lc = (C1888507Lc) toolbarMatchInterfaceLIZLLL;
                } else {
                    c1888507Lc = null;
                }
                boolean z = false;
                if (c1888507Lc != null) {
                    boolean zLIZ = C079C.LIZ(tbComp.LIZ.getDataCenter(), false);
                    boolean zLJ = c1888507Lc.LJ();
                    AbstractC1941107cE abstractC1941107cELIZJ = tbComp.LIZJ();
                    if (abstractC1941107cELIZJ != null && abstractC1941107cELIZJ.LJIIJJI(zLIZ, zLJ) != null) {
                        AbstractC1941107cE abstractC1941107cELIZJ2 = tbComp.LIZJ();
                        if (abstractC1941107cELIZJ2 != null && abstractC1941107cELIZJ2.LIZJ(c1888507Lc, zLJ, zLIZ)) {
                            z = true;
                        } else {
                            InterfaceC1621890sCO.LIZ.getClass();
                            InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
                            if (interfaceC1621890sCOLIZ != null) {
                                SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                                simpleAlogArgsBuilder.LIZJ("checkConfigCanLoad --> canloadBehavior is false");
                                interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
                                interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(new C1622230sCw("checkConfigCanLoad --> canloadBehavior is false")));
                            }
                        }
                    } else {
                        InterfaceC1621890sCO.LIZ.getClass();
                        InterfaceC1621890sCO interfaceC1621890sCOLIZ2 = C1621880sCN.LIZ();
                        if (interfaceC1621890sCOLIZ2 != null) {
                            SimpleAlogArgsBuilder simpleAlogArgsBuilder2 = new SimpleAlogArgsBuilder();
                            simpleAlogArgsBuilder2.LIZJ("checkConfigCanLoad --> get toolbar button is null");
                            interfaceC1621890sCOLIZ2.LIZ(simpleAlogArgsBuilder2.LIZIZ());
                            interfaceC1621890sCOLIZ2.LIZJ(new C1622240sCx(new C1622230sCw("checkConfigCanLoad --> get toolbar button is null")));
                        }
                    }
                }
                return !z;
            }
        }), this.LJII);
        AbstractC1621970sCW abstractC1621970sCWLJIILL = LJIILL();
        RxUtilKt.LIZIZ(LJIIL(new BehaviorPlugin.Unfold(), new ALambdaS863S0100000_32(abstractC1621970sCWLJIILL, 57)), this.LJII);
        RxUtilKt.LIZIZ(LJIIL(new BehaviorPlugin.Fold(), new ALambdaS863S0100000_32(abstractC1621970sCWLJIILL, 58)), this.LJII);
        RxUtilKt.LIZIZ(LJIIL(new Unfold2MorePanelPlugin(), new ALambdaS557S0200000_32(abstractC1621970sCWLJIILL, this, 7)), this.LJII);
        RxUtilKt.LIZIZ(LJIIL(new PreloadContentPlugin(), new ALambdaS863S0100000_32(this, 59)), this.LJII);
    }

    @Override // X.AbstractC1622330sD6
    public final void LJIILJJIL(ToolbarMatchInterface toolbarMatchInterface) {
        Intrinsics.checkNotNullParameter(toolbarMatchInterface, "toolbarMatchInterface");
        this.LJI = toolbarMatchInterface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1622070sCg(C1622100sCj env, C1888507Lc compModel) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(compModel, "compModel");
        this.LJI = compModel;
        this.LJII = new CompositeDisposable();
    }
}
