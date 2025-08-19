package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element;

import X.C07DV;
import X.InterfaceC1822806yF;
import X.InterfaceC1867507Da;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS940S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class BaseElement<ElementModel extends InterfaceC1867507Da<Object>> implements C07DV<ElementModel> {
    public View LIZ;
    public final Function2<View, ViewGroup, Unit> LIZIZ;

    public View LJI(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return null;
    }

    public abstract Integer LJII();

    public abstract void LJIIIIZZ(View view);

    @Override // X.C07DV
    public final View LJJLIIIJLLLLLLLZ() {
        return this.LIZ;
    }

    public BaseElement(InterfaceC1822806yF session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZIZ = new ALambdaS940S0100000_3(this, 13);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
    
        if (r1 == null) goto L14;
     */
    @Override // X.C07DV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LIZIZ(android.view.ViewGroup r7) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            android.view.View r1 = r6.LIZ
            if (r1 == 0) goto Lf
            kotlin.jvm.functions.Function2<android.view.View, android.view.ViewGroup, kotlin.Unit> r0 = r6.LIZIZ
            r0.invoke(r1, r7)
        Le:
            return r1
        Lf:
            java.lang.Integer r0 = r6.LJII()
            r5 = 0
            if (r0 == 0) goto L40
            int r4 = r0.intValue()
            kotlin.jvm.functions.Function2<android.view.View, android.view.ViewGroup, kotlin.Unit> r3 = r6.LIZIZ
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            int r0 = r2.intValue()
            r1 = 0
            if (r0 <= 0) goto L40
            r2.intValue()
            android.content.Context r0 = r7.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r0, r4, r7, r1)
            if (r3 == 0) goto L3e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r3.invoke(r1, r7)
        L3e:
            if (r1 != 0) goto Le
        L40:
            android.view.View r1 = r6.LJI(r7)
            if (r1 == 0) goto L4c
            kotlin.jvm.functions.Function2<android.view.View, android.view.ViewGroup, kotlin.Unit> r0 = r6.LIZIZ
            r0.invoke(r1, r7)
            return r1
        L4c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.BaseElement.LIZIZ(android.view.ViewGroup):android.view.View");
    }
}
