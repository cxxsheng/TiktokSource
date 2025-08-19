package X;

import Y.AObjectS133S0000000_42;
import Y.AObjectS204S0200000_43;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.live.revlink.link.dynamiclayout.model.AnchorHeightFixMode;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.live.dynamicresource.client.DynamicLayoutClient;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16w3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20976416w3 implements InterfaceC20885716hQ {
    public final C20973216vX a;
    public final C20893616ih b;
    public final C20974816vn c;
    public final C17F4 d;
    public boolean e;
    public boolean f;
    public boolean g;
    public Disposable h;

    @Override // X.InterfaceC20885716hQ
    public final InterfaceC20900516jo getContext() {
        return this.c;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.c;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.c;
    }

    public final void LIZJ() {
        Object objLIZJ;
        if (this.e) {
            if (this.f || this.g) {
                C212677184q routerKey = C212677184q.LJ;
                Disposable disposable = this.h;
                if (disposable != null) {
                    disposable.dispose();
                }
                C17F4 c17f4 = this.d;
                c17f4.getClass();
                Intrinsics.checkNotNullParameter(routerKey, "routerKey");
                DynamicLayoutClient<C21040717Fi, C17F6, AbstractC284170AyC> dynamicLayoutClient = c17f4.LIZ;
                dynamicLayoutClient.getClass();
                Iterator it = ((ArrayList) dynamicLayoutClient.LIZ.LJIIIIZZ).iterator();
                while (true) {
                    if (it.hasNext()) {
                        objLIZJ = ((C17G3) it.next()).LIZJ(routerKey, dynamicLayoutClient.LIZ);
                        if (objLIZJ != null) {
                            Iterator it2 = ((ArrayList) dynamicLayoutClient.LIZ.LJIIIIZZ).iterator();
                            while (it2.hasNext()) {
                                ((C17G3) it2.next()).LIZIZ(routerKey, dynamicLayoutClient.LIZ, objLIZJ);
                            }
                        }
                    } else {
                        objLIZJ = null;
                        break;
                    }
                }
                C17F6 c17f6 = (C17F6) objLIZJ;
                if (c17f6 != null) {
                    LIZ(routerKey, c17f6);
                    return;
                }
                C17F4 c17f42 = this.d;
                AObjectS204S0200000_43 aObjectS204S0200000_43 = new AObjectS204S0200000_43(this, routerKey, 7);
                AObjectS133S0000000_42 aObjectS133S0000000_42 = new AObjectS133S0000000_42(0);
                c17f42.getClass();
                this.h = c17f42.LIZ.LIZJ(routerKey, aObjectS204S0200000_43, aObjectS133S0000000_42);
            }
        }
    }

    public final void LIZ(AbstractC284170AyC abstractC284170AyC, C17F6 c17f6) {
        int iOrdinal;
        int iLJIJJLI;
        int containerHeight;
        ArrayList arrayList;
        AbstractC20975316vs c20976316w2;
        Object next;
        C20971516vG c20971516vG;
        C21223317um.LIZJ(4, "DomainManualLayout", "doRequestLayout", null);
        if (abstractC284170AyC instanceof C212677184q) {
            iOrdinal = AnchorHeightFixMode.OriginContainerHeight.ordinal();
        } else {
            C21039617Ex c21039617ExLIZ = c17f6.LIZ(DeviceType.NORMAL_MOBILE, 2);
            if (c21039617ExLIZ != null) {
                iOrdinal = c21039617ExLIZ.LIZLLL();
            } else {
                iOrdinal = AnchorHeightFixMode.RationTransformHeight.ordinal();
            }
        }
        int iLJIJJLI2 = this.c.LJIJJLI();
        if (iOrdinal == AnchorHeightFixMode.OriginContainerHeight.ordinal()) {
            containerHeight = this.c.getContainerHeight();
        } else {
            if (iOrdinal == AnchorHeightFixMode.RationTransformHeight.ordinal()) {
                iLJIJJLI = this.c.LJIJJLI();
            } else {
                iLJIJJLI = this.c.LJIJJLI();
            }
            containerHeight = (int) ((iLJIJJLI / 9.0d) * 16.0d);
        }
        List<C170L> list = c17f6.LJ().get(2);
        if (list == null) {
            C21223317um.LIZJ(4, "DomainManualLayout", "return for no region", null);
            return;
        }
        boolean z = false;
        if (Intrinsics.areEqual(abstractC284170AyC, C212677184q.LJ)) {
            arrayList = new ArrayList();
            if (this.f) {
                arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{30000, 20001, 20002}));
            } else {
                arrayList.add(0);
            }
            if (this.g) {
                arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{30001, 20003, 20004}));
            } else {
                arrayList.add(1);
            }
        } else if (!Intrinsics.areEqual(abstractC284170AyC, C212680184t.LJ) && !Intrinsics.areEqual(abstractC284170AyC, C212681184u.LJ)) {
            C21223317um.LIZJ(4, "DomainManualLayout", "return for no validPositions", null);
            return;
        } else {
            arrayList = new ArrayList();
            arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1, 10001}));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (((C170M) next).LIZIZ() == iIntValue) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C170M c170m = (C170M) next;
            if (c170m == null) {
                c20971516vG = null;
            } else {
                float f = iLJIJJLI2;
                float f2 = containerHeight;
                c20971516vG = new C20971516vG(null, "", (int) (c170m.LJFF() * f), (int) (c170m.LJI() * f2), (int) (f * c170m.LJ()), (int) (f2 * c170m.LIZ()), true, true, c170m.LIZJ(), iIntValue);
            }
            arrayList2.add(c20971516vG);
            z = false;
        }
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList2);
        C20973216vX c20973216vX = this.a;
        c20973216vX.LIZ = null;
        c20973216vX.LIZIZ = null;
        this.b.cd().setValue(new C20971816vJ(listFilterNotNull, null, null));
        Matrix matrixLIZ = C20976516w4.LIZ(new RectF(0.0f, 0.0f, 1.0f, 1.0f), new RectF(0.0f, 0.0f, iLJIJJLI2, containerHeight));
        NextLiveData<AbstractC20975316vs> uiLayout = this.c.getUiLayout();
        if (Intrinsics.areEqual(abstractC284170AyC, C212677184q.LJ)) {
            c20976316w2 = new C20976616w5(this.f, this.g, this.c.Y5(), "");
        } else if (!Intrinsics.areEqual(abstractC284170AyC, C212680184t.LJ) && !Intrinsics.areEqual(abstractC284170AyC, C212681184u.LJ)) {
            c20976316w2 = C20907916l0.LIZ(this.c);
        } else {
            c20976316w2 = new C20976316w2(z);
        }
        uiLayout.setValue(c20976316w2);
        this.c.LIZ().W1().setValue(new C20977616wF(listFilterNotNull, C20976516w4.LJ(listFilterNotNull), C20976516w4.LJ(listFilterNotNull), matrixLIZ, abstractC284170AyC));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update layoutStatus ");
        sb.append(this.c.W1().getValue());
        C21223317um.LIZJ(4, "DomainManualLayout", StringBuilderCache.release(sb), null);
    }

    public C20976416w3(C20973216vX dynamicContextSeiDependencies, C20893616ih dynamicContextDependencyImpl, C20974816vn context, C17F4 dynamicLayoutClient) {
        Intrinsics.checkNotNullParameter(dynamicContextSeiDependencies, "dynamicContextSeiDependencies");
        Intrinsics.checkNotNullParameter(dynamicContextDependencyImpl, "dynamicContextDependencyImpl");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dynamicLayoutClient, "dynamicLayoutClient");
        this.a = dynamicContextSeiDependencies;
        this.b = dynamicContextDependencyImpl;
        this.c = context;
        this.d = dynamicLayoutClient;
    }
}
