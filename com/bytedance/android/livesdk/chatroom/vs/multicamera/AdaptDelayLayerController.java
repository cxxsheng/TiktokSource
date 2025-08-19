package com.bytedance.android.livesdk.chatroom.vs.multicamera;

import X.AnonymousClass0701;
import X.C06F4;
import X.C06FB;
import X.C07JV;
import X.C1520605qb;
import X.C1536705tC;
import X.C15821061g;
import X.C1704906fE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1561705xE;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.vs.multicamera.AdaptDelayLayerController;
import com.bytedance.android.livesdk.vscore_api.multicamera.IMultiCameraView;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.DescriptorContainer;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AdaptDelayLayerController extends VSMultiCameraLayerController {
    public final CompositeDisposable LJIILIIL;

    @Override // com.bytedance.android.livesdk.chatroom.vs.multicamera.VSMultiCameraLayerController, X.InterfaceC1519405qP
    public final void LIZ(IMultiCameraView.Source source, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs.multicamera.VSMultiCameraLayerController, X.InterfaceC1519405qP
    public final void LIZJ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs.multicamera.VSMultiCameraLayerController, X.InterfaceC1519405qP
    public final void onDestroy() {
        LIZLLL();
        this.LJIILIIL.clear();
    }

    public final boolean LJIIL(TreeMap<Double, DescriptorContainer> treeMap, ElementType elementType) {
        if (!LJIILJJIL(treeMap, elementType) && !LJIILL(treeMap, elementType)) {
            return false;
        }
        return true;
    }

    public final void LJIIJJI(C1536705tC c1536705tC, Runnable runnable) {
        if (!c1536705tC.LIZ) {
            return;
        }
        if (c1536705tC.LIZIZ.c.booleanValue()) {
            LJI(runnable);
        } else {
            this.LJIILIIL.add(c1536705tC.LIZIZ.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, runnable, 87), 439)));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0013, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILJJIL(java.util.TreeMap<java.lang.Double, com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.DescriptorContainer> r8, com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType r9) {
        /*
            r7 = this;
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext r0 = r7.LIZ
            r6 = 0
            if (r0 != 0) goto L6
            return r6
        L6:
            java.util.Set r1 = r8.entrySet()
            java.lang.String r0 = "<get-entries>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r5 = r1.iterator()
        L13:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L55
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.DescriptorContainer r0 = (com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.DescriptorContainer) r0
            com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList r0 = r0.getFontDescriptorList()
            r4 = 0
            if (r0 == 0) goto L13
            java.util.Iterator r3 = r0.iterator()
        L30:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L13
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor r1 = (com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor) r1
            boolean r0 = r1 instanceof com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            if (r0 == 0) goto L53
            if (r1 == 0) goto L53
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext r0 = r7.LIZ
            com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType r0 = r1.LJIILLIIL(r0)
        L49:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            if (r0 == 0) goto L30
            if (r2 == 0) goto L13
            r0 = 1
            return r0
        L53:
            r0 = r4
            goto L49
        L55:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.vs.multicamera.AdaptDelayLayerController.LJIILJJIL(java.util.TreeMap, com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0013, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILL(java.util.TreeMap<java.lang.Double, com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.DescriptorContainer> r8, com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType r9) {
        /*
            r7 = this;
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext r0 = r7.LIZ
            r6 = 0
            if (r0 != 0) goto L6
            return r6
        L6:
            java.util.Set r1 = r8.entrySet()
            java.lang.String r0 = "<get-entries>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r5 = r1.iterator()
        L13:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L55
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.DescriptorContainer r0 = (com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.DescriptorContainer) r0
            com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList r0 = r0.getOtherDescriptorList()
            r4 = 0
            if (r0 == 0) goto L13
            java.util.Iterator r3 = r0.iterator()
        L30:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L13
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor r1 = (com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor) r1
            boolean r0 = r1 instanceof com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            if (r0 == 0) goto L53
            if (r1 == 0) goto L53
            com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext r0 = r7.LIZ
            com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType r0 = r1.LJIILLIIL(r0)
        L49:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            if (r0 == 0) goto L30
            if (r2 == 0) goto L13
            r0 = 1
            return r0
        L53:
            r0 = r4
            goto L49
        L55:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.vs.multicamera.AdaptDelayLayerController.LJIILL(java.util.TreeMap, com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType):boolean");
    }

    public final void LJIILLIIL(boolean z, TreeMap<Double, DescriptorContainer> treeMap) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIJJ;
        ElementType digg;
        ElementType gift;
        ElementType landscapePublicScreenService = null;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(null, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtLJIJJ = c07jvLJIJI.LJIJJ()) != null && !interfaceC1162204ZtLJIJJ.getValue().booleanValue()) {
            MiddlewareBaseLayerContext.MiddlewareElements middlewareElements = this.LIZLLL;
            if (middlewareElements != null) {
                digg = middlewareElements.getDigg();
            } else {
                digg = null;
            }
            boolean zLJIILL = LJIILL(treeMap, digg);
            MiddlewareBaseLayerContext.MiddlewareElements middlewareElements2 = this.LIZLLL;
            if (middlewareElements2 != null) {
                gift = middlewareElements2.getGift();
            } else {
                gift = null;
            }
            boolean zLJIILJJIL = LJIILJJIL(treeMap, gift);
            MiddlewareBaseLayerContext.MiddlewareElements middlewareElements3 = this.LIZLLL;
            if (middlewareElements3 != null) {
                landscapePublicScreenService = middlewareElements3.getLandscapePublicScreenService();
            }
            boolean zLJIILJJIL2 = LJIILJJIL(treeMap, landscapePublicScreenService);
            if (z) {
                MiddlewareBaseLayerContext.MiddlewareElements middlewareElements4 = this.LIZLLL;
                if (middlewareElements4 != null) {
                    if (zLJIILL) {
                        this.LIZIZ.nj(C15821061g.LJ, middlewareElements4.getDigg());
                    }
                    if (zLJIILJJIL) {
                        this.LIZIZ.nj(C15821061g.LIZJ, middlewareElements4.getGift());
                    }
                    if (zLJIILJJIL2) {
                        this.LIZIZ.nj(C15821061g.LIZJ, middlewareElements4.getLandscapePublicScreenService());
                        return;
                    }
                    return;
                }
                return;
            }
            if (zLJIILL) {
                this.LIZIZ.lj(C15821061g.LJ, this.LJ.LIZIZ());
            }
            if (zLJIILJJIL) {
                this.LIZIZ.lj(C15821061g.LIZJ, this.LJ.LJIIIZ());
            }
            if (!zLJIILJJIL2) {
                return;
            }
            this.LIZIZ.lj(C15821061g.LIZJ, this.LJ.LJIILJJIL());
            return;
        }
        ALogger.i("VSMultiCameraLayerController", "Widget will not reload/unload when change camera among groups for cameraMessageShared is not false.");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptDelayLayerController(MiddlewareBaseLayerContext middlewareBaseLayerContext, InterfaceC1561705xE mComponentManager, C06F4 c06f4) {
        super(middlewareBaseLayerContext, mComponentManager, c06f4);
        Intrinsics.checkNotNullParameter(mComponentManager, "mComponentManager");
        this.LJIILIIL = new CompositeDisposable();
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0298  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(boolean r12, boolean r13, boolean r14, java.util.TreeMap r15) {
        /*
            Method dump skipped, instructions count: 770
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.vs.multicamera.AdaptDelayLayerController.LJIILIIL(boolean, boolean, boolean, java.util.TreeMap):void");
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs.multicamera.VSMultiCameraLayerController, X.InterfaceC1519405qP
    public final void LIZIZ(final boolean z, final boolean z2, final boolean z3, final IMultiCameraView.Source source, InterfaceC1561705xE interfaceC1561705xE) {
        DataCenter dataCenter;
        Intrinsics.checkNotNullParameter(source, "source");
        LIZLLL();
        if (interfaceC1561705xE != null) {
            DataCenter dataCenter2 = null;
            if (z2) {
                LJIIIIZZ(true);
                C1704906fE.LJIIIIZZ().LIZ();
                MultiTabManagerImpl multiTabManagerImpl = MultiTabManagerImpl.LIZ;
                MiddlewareBaseLayerContext middlewareBaseLayerContext = this.LIZ;
                if (middlewareBaseLayerContext != null) {
                    dataCenter = middlewareBaseLayerContext.getDataCenter();
                } else {
                    dataCenter = null;
                }
                C06FB c06fbLJIIJ = multiTabManagerImpl.LJIIJ(dataCenter);
                if (c06fbLJIIJ != null) {
                    c06fbLJIIJ.Dd();
                }
                interfaceC1561705xE.sf(this.LJIIL, null);
                return;
            }
            if (z && !z3) {
                LJIIIIZZ(true);
                C1704906fE.LJIIIIZZ().LIZ();
                MultiTabManagerImpl multiTabManagerImpl2 = MultiTabManagerImpl.LIZ;
                MiddlewareBaseLayerContext middlewareBaseLayerContext2 = this.LIZ;
                if (middlewareBaseLayerContext2 != null) {
                    dataCenter2 = middlewareBaseLayerContext2.getDataCenter();
                }
                C06FB c06fbLJIIJ2 = multiTabManagerImpl2.LJIIJ(dataCenter2);
                if (c06fbLJIIJ2 != null) {
                    c06fbLJIIJ2.Dd();
                }
            }
            List<? extends ElementType> list = this.LJIIL;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            linkedHashMap.put(C15821061g.LJ, arrayList);
            linkedHashMap.put(C15821061g.LIZJ, arrayList2);
            interfaceC1561705xE.sf(list, linkedHashMap);
            return;
        }
        C06F4 c06f4 = this.LIZJ;
        if (c06f4 == null) {
            return;
        }
        C1520605qb c1520605qbLJ = c06f4.LJ();
        LJIIJJI(c1520605qbLJ.LIZ, new Runnable(z, z2, z3, source) { // from class: X.06F2
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean b;
            public final /* synthetic */ boolean c;
            public final /* synthetic */ boolean d;

            @Override // java.lang.Runnable
            public final void run() {
                AdaptDelayLayerController adaptDelayLayerController = this.a;
                adaptDelayLayerController.LJIILIIL(this.b, this.c, this.d, adaptDelayLayerController.LIZJ.LIZLLL());
            }
        });
        LJIIJJI(c1520605qbLJ.LIZIZ, new Runnable(z, z2, z3, source) { // from class: X.06F3
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean b;
            public final /* synthetic */ boolean c;
            public final /* synthetic */ boolean d;

            @Override // java.lang.Runnable
            public final void run() {
                AdaptDelayLayerController adaptDelayLayerController = this.a;
                adaptDelayLayerController.LJIILIIL(this.b, this.c, this.d, adaptDelayLayerController.LIZJ.LIZ());
            }
        });
        LJIIJJI(c1520605qbLJ.LIZJ, new Runnable(z, z2, z3, source) { // from class: X.06F5
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean b;
            public final /* synthetic */ boolean c;
            public final /* synthetic */ boolean d;

            @Override // java.lang.Runnable
            public final void run() {
                AdaptDelayLayerController adaptDelayLayerController = this.a;
                adaptDelayLayerController.LJIILIIL(this.b, this.c, this.d, adaptDelayLayerController.LIZJ.LIZIZ());
            }
        });
        LJIIJJI(c1520605qbLJ.LIZLLL, new Runnable(z, z2, z3, source) { // from class: X.06F6
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean b;
            public final /* synthetic */ boolean c;
            public final /* synthetic */ boolean d;

            @Override // java.lang.Runnable
            public final void run() {
                AdaptDelayLayerController adaptDelayLayerController = this.a;
                adaptDelayLayerController.LJIILIIL(this.b, this.c, this.d, adaptDelayLayerController.LIZJ.LIZJ());
            }
        });
    }
}
