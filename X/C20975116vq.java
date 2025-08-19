package X;

import com.bytedance.android.live.revlink.link.core.service.AnchorDynamicLayoutImpl;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20975116vq implements C07VH, InterfaceC20973316vY {
    public final InterfaceC20873116fO a;
    public final AnchorDynamicLayoutImpl b;
    public final NextLiveData<C20977516wE> c;

    @Override // X.InterfaceC20973316vY
    public final NextLiveData<C20977516wE> AG0() {
        return this.c;
    }

    @Override // X.C07VH
    public final void onStart() {
        Iterator<T> it = this.b.LJFF.LJIIIIZZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC20978916wS) it.next()).LIZIZ();
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        C20977316wC c20977316wC = this.b.LJFF;
        Iterator<T> it = c20977316wC.LJIIIIZZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC20978916wS) it.next()).detach();
        }
        c20977316wC.LIZ = null;
    }

    public C20975116vq(C17F4 dynamicLayoutClient, InterfaceC20873116fO rtcDataContext, C20974716vm context) {
        Intrinsics.checkNotNullParameter(dynamicLayoutClient, "dynamicLayoutClient");
        Intrinsics.checkNotNullParameter(rtcDataContext, "rtcDataContext");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = rtcDataContext;
        C20977116wA c20977116wA = new C20977116wA(context);
        this.b = new AnchorDynamicLayoutImpl(dynamicLayoutClient, rtcDataContext, context.LJJLJLI(), c20977116wA, context);
        this.c = c20977116wA.b;
    }
}
