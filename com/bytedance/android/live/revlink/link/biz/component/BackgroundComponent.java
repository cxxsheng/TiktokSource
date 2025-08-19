package com.bytedance.android.live.revlink.link.biz.component;

import X.C17AR;
import X.C20911216lX;
import X.InterfaceC20523115Cg;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class BackgroundComponent implements InterfaceC20523115Cg {
    public final InterfaceC20901616jz a;
    public final String b;
    public final CompositeDisposable c;
    public C20911216lX d;
    public boolean e;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkBaseComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.c.clear();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        DisposableKt.bind(C17AR.LJIIIIZZ(this.a.W1(), new BackgroundComponent$attach$1(this)), this.c);
        LIZLLL();
    }

    public final void LIZLLL() {
        Function0 backgroundComponent$refreshBg$refreshBgFn$1;
        if (!this.e) {
            this.a.getCommonService().LIZIZ();
        }
        if (!this.a.LLLLLL() && !this.e) {
            backgroundComponent$refreshBg$refreshBgFn$1 = new BackgroundComponent$refreshBg$refreshBgFn$2(this);
        } else {
            backgroundComponent$refreshBg$refreshBgFn$1 = new BackgroundComponent$refreshBg$refreshBgFn$1(this);
        }
        backgroundComponent$refreshBg$refreshBgFn$1.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C20921816nF LIZJ() {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.component.BackgroundComponent.LIZJ():X.16nF");
    }

    public BackgroundComponent(InterfaceC20901616jz context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = "BackgroundComponent";
        this.c = new CompositeDisposable();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        r1 = "";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZ(com.bytedance.android.live.api.IImageModel r3) {
        /*
            java.util.List r1 = r3.getUrls()
            java.lang.String r0 = "<get-urls>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r2 = r1.iterator()
        Ld:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r1 = r2.next()
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto Ld
            if (r1 != 0) goto L29
        L27:
            java.lang.String r1 = ""
        L29:
            boolean r0 = r3.isAnimated()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.component.BackgroundComponent.LIZ(com.bytedance.android.live.api.IImageModel):kotlin.Pair");
    }
}
