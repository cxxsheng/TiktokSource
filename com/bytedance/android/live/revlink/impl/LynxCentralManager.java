package com.bytedance.android.live.revlink.impl;

import X.C1638160scd;
import X.C170D;
import X.C17AI;
import X.C17MI;
import X.InterfaceC20968816up;
import Y.AObjectS46S0000000_43;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LynxCentralManager implements InterfaceC20968816up {
    public final FrameLayout LIZ;
    public final C17AI LIZIZ;
    public final Lazy LIZJ;

    @Override // X.InterfaceC20968816up
    public final void removeAll() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZ);
    }

    @Override // X.InterfaceC20968816up
    public final void LIZ(C17MI c17mi, boolean z) {
        View viewMd;
        if (c17mi != null && (viewMd = c17mi.Md()) != null) {
            C1638160scd.LJFF(viewMd, z);
        }
    }

    public LynxCentralManager(FrameLayout containerView, C17AI hybridService) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(hybridService, "hybridService");
        this.LIZ = containerView;
        this.LIZIZ = hybridService;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(339));
    }

    @Override // X.InterfaceC20968816up
    public final void LIZLLL(C17MI c17mi, String tag) {
        View viewMd;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (c17mi != null && (viewMd = c17mi.Md()) != null && Intrinsics.areEqual(viewMd.getParent(), this.LIZ)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, viewMd);
        }
    }

    @Override // X.InterfaceC20968816up
    public final void LIZIZ(C170D lynxLayout, C17MI c17mi, String tag) {
        View viewMd;
        Intrinsics.checkNotNullParameter(lynxLayout, "lynxLayout");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (c17mi != null && (viewMd = c17mi.Md()) != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(lynxLayout.LIZ, lynxLayout.LIZIZ);
            layoutParams.leftMargin = lynxLayout.LIZJ;
            layoutParams.topMargin = lynxLayout.LIZLLL;
            if (this.LIZ.indexOfChild(viewMd) == -1) {
                this.LIZ.addView(viewMd, layoutParams);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewMd, layoutParams);
            }
            viewMd.setTranslationZ(lynxLayout.LJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    @Override // X.InterfaceC20968816up
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C17MI LIZJ(com.bytedance.android.live.revlink.scopeui.LynxBizType r6, X.C171Q r7, android.net.Uri r8, kotlin.jvm.functions.Function1<? super X.InterfaceC1641530si4, kotlin.Unit> r9) {
        /*
            r5 = this;
            java.lang.String r0 = "bizType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "loadSource"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int[] r1 = X.C20968916uq.LIZ
            int r0 = r6.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L21
            r0 = 2
            if (r1 == r0) goto L57
            r0 = 3
            if (r1 == r0) goto L90
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L21:
            X.170P r4 = X.C170P.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r4)
            if (r0 == 0) goto L42
            X.1700 r3 = X.AnonymousClass1700.LIZ
            r3.getClass()
            kotlin.properties.ReadOnlyProperty r2 = X.AnonymousClass1700.LJJI
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.AnonymousClass1700.LIZIZ
            r0 = 22
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r3, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L70
        L42:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r4)
            if (r0 != 0) goto L90
            kotlin.Lazy r0 = r5.LIZJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L90
            goto L70
        L57:
            X.1700 r3 = X.AnonymousClass1700.LIZ
            r3.getClass()
            kotlin.properties.ReadOnlyProperty r2 = X.AnonymousClass1700.LJJII
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.AnonymousClass1700.LIZIZ
            r0 = 24
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r3, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L90
        L70:
            com.bytedance.android.live.revlink.impl.LynxCentralManager$createCardOrNull$createCard$1 r3 = new com.bytedance.android.live.revlink.impl.LynxCentralManager$createCardOrNull$createCard$1
            X.17AI r0 = r5.LIZIZ
            r3.<init>(r0)
        L77:
            android.widget.FrameLayout r0 = r5.LIZ
            android.content.Context r2 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            Y.AObjectS179S0300000_43 r1 = new Y.AObjectS179S0300000_43
            r0 = 10
            r1.<init>(r9, r5, r8, r0)
            java.lang.Object r0 = r3.invoke(r2, r8, r1)
            X.17MI r0 = (X.C17MI) r0
            return r0
        L90:
            com.bytedance.android.live.revlink.impl.LynxCentralManager$createCardOrNull$createCard$2 r3 = new com.bytedance.android.live.revlink.impl.LynxCentralManager$createCardOrNull$createCard$2
            X.17AI r0 = r5.LIZIZ
            r3.<init>(r0)
            goto L77
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.LynxCentralManager.LIZJ(com.bytedance.android.live.revlink.scopeui.LynxBizType, X.171Q, android.net.Uri, kotlin.jvm.functions.Function1):X.17MI");
    }
}
