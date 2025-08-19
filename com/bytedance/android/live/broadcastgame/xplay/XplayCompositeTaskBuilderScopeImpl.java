package com.bytedance.android.live.broadcastgame.xplay;

import X.AbstractC1484310ocU;
import X.InterfaceC1467590oBW;
import X.InterfaceC1467600oBX;
import X.InterfaceC1468240oCZ;
import X.InterfaceC1468260oCb;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class XplayCompositeTaskBuilderScopeImpl implements InterfaceC1468240oCZ {
    public final Function2<XplayCompositeTaskBuilderScopeImpl, List<? extends InterfaceC1467600oBX>, InterfaceC1467600oBX> LIZ;
    public final List<InterfaceC1467600oBX> LIZIZ;
    public final List<Function2<InterfaceC1467590oBW, AbstractC1484310ocU, Unit>> LIZJ;

    @Override // X.InterfaceC1468250oCa
    public final void LIZIZ(Function2<? super InterfaceC1467590oBW, ? super AbstractC1484310ocU, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) this.LIZJ).add(callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public XplayCompositeTaskBuilderScopeImpl(Function2<? super XplayCompositeTaskBuilderScopeImpl, ? super List<? extends InterfaceC1467600oBX>, ? extends InterfaceC1467600oBX> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
    }

    @Override // X.InterfaceC1468240oCZ
    public final void LIZ(String name, Function1<? super InterfaceC1468260oCb, Unit> block) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        List<InterfaceC1467600oBX> list = this.LIZIZ;
        XplayTaskBuilderScopeImpl xplayTaskBuilderScopeImpl = new XplayTaskBuilderScopeImpl(name);
        block.invoke(xplayTaskBuilderScopeImpl);
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(new XplaySimpleTask(xplayTaskBuilderScopeImpl.LIZ, xplayTaskBuilderScopeImpl.LIZIZ, new ALambdaS967S0100000_30(xplayTaskBuilderScopeImpl, 73)));
    }

    @Override // X.InterfaceC1468240oCZ
    public final void LIZLLL(final String name, Function1<? super InterfaceC1468240oCZ, Unit> block) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        List<InterfaceC1467600oBX> list = this.LIZIZ;
        XplayCompositeTaskBuilderScopeImpl xplayCompositeTaskBuilderScopeImpl = new XplayCompositeTaskBuilderScopeImpl(new Function2<XplayCompositeTaskBuilderScopeImpl, List<? extends InterfaceC1467600oBX>, InterfaceC1467600oBX>() { // from class: com.bytedance.android.live.broadcastgame.xplay.XplayCompositeTaskBuilderScopeImpl$parallel$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ InterfaceC1467600oBX invoke(XplayCompositeTaskBuilderScopeImpl xplayCompositeTaskBuilderScopeImpl2, List<? extends InterfaceC1467600oBX> list2) {
                XplayCompositeTaskBuilderScopeImpl XplayCompositeTaskBuilderScopeImpl = xplayCompositeTaskBuilderScopeImpl2;
                List<? extends InterfaceC1467600oBX> it = list2;
                Intrinsics.checkNotNullParameter(XplayCompositeTaskBuilderScopeImpl, "$this$XplayCompositeTaskBuilderScopeImpl");
                Intrinsics.checkNotNullParameter(it, "it");
                String str = name;
                XplayCompositeTaskBuilderScopeImpl.getClass();
                return new XplayCompositeTask(new ALambdaS967S0100000_30(XplayCompositeTaskBuilderScopeImpl, 69), str, it) { // from class: X.0oMG
                    public final String LIZJ;

                    @Override // X.InterfaceC1467600oBX
                    public final String getName() {
                        return this.LIZJ;
                    }

                    @Override // com.bytedance.android.live.broadcastgame.xplay.XplayCompositeTask
                    public final Completable LIZIZ(Collection<? extends InterfaceC1467590oBW> components) {
                        Intrinsics.checkNotNullParameter(components, "components");
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(components, 10));
                        Iterator<? extends InterfaceC1467590oBW> it2 = components.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(it2.next().LIZ());
                        }
                        Completable completableMerge = Completable.merge(arrayList);
                        Intrinsics.checkNotNullExpressionValue(completableMerge, "merge(...)");
                        return completableMerge;
                    }

                    {
                        Intrinsics.checkNotNullParameter(it, "tasks");
                        Intrinsics.checkNotNullParameter(str, "name");
                        this.LIZJ = str;
                    }
                };
            }
        });
        block.invoke(xplayCompositeTaskBuilderScopeImpl);
        ((ArrayList) list).add(xplayCompositeTaskBuilderScopeImpl.LIZ.invoke(xplayCompositeTaskBuilderScopeImpl, xplayCompositeTaskBuilderScopeImpl.LIZIZ));
    }
}
