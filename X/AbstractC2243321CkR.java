package X;

import com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CkR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2243321CkR extends AbstractC19823812aX<InterfaceC856300Xbl> implements InterfaceC856400Xbv {
    public final C2243471Ckg b;
    public final C2243451Cke c;
    public final IDynamicPopViewHandler d;

    @Override // X.InterfaceC856400Xbv
    public Map<String, String> LLIIZ() {
        Map<String, String> mapLLIIZ;
        IDynamicPopViewHandler iDynamicPopViewHandler = this.d;
        if (iDynamicPopViewHandler == null || (mapLLIIZ = iDynamicPopViewHandler.LLIIZ()) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return mapLLIIZ;
    }

    @Override // X.InterfaceC856400Xbv
    public Map<String, String> getExtraMobParams() {
        Map<String, String> extraMobParams;
        IDynamicPopViewHandler iDynamicPopViewHandler = this.d;
        if (iDynamicPopViewHandler == null || (extraMobParams = iDynamicPopViewHandler.getExtraMobParams()) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return extraMobParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(final X.C112J r14) {
        /*
            r13 = this;
            java.lang.String r7 = "context"
            r9 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r7)
            r8 = r13
            X.1Ckg r0 = r8.b
            X.1CkQ r12 = r0.LIZJ()
            r11 = 0
            if (r12 == 0) goto Le1
            Y.ACallableS139S0200000_48 r1 = new Y.ACallableS139S0200000_48
            r0 = 3
            r1.<init>(r12, r8, r0)
            bolts.Task.callInBackground(r1)
            androidx.fragment.app.FragmentActivity r4 = r9.LIZJ()
            if (r4 != 0) goto L2b
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r4 = r0.getCurrentActivity()
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Le1
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
        L2b:
            if (r4 == 0) goto Le1
            boolean r0 = r12.LJIIL()
            if (r0 == 0) goto L43
            java.lang.String r0 = r12.LJI()
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
            java.lang.String r0 = "dynamic_pop_view"
            r1.callerId(r0)
            r1.loadBitmap()
        L43:
            X.1Ckg r0 = r8.b
            X.1CkQ r6 = r0.LIZJ()
            if (r6 == 0) goto Le1
            X.1Ccn r1 = new java.lang.Object() { // from class: X.1Ccn
                static {
                    /*
                        X.1Ccn r0 = new X.1Ccn
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.1Ccn) X.1Ccn.LIZ X.1Ccn
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2238581Ccn.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2238581Ccn.<init>():void");
                }
            }
            com.ss.android.ugc.aweme.api.popview.NativeDynamicPopViewStyle r5 = r6.LJIIIIZZ()
            if (r5 == 0) goto Le1
            android.content.Context r3 = r9.LIZ
            kotlin.jvm.internal.ALambdaS270S0300000_48 r2 = new kotlin.jvm.internal.ALambdaS270S0300000_48
            r0 = 4
            r2.<init>(r6, r8, r9, r0)
            r1.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r7)
            int[] r1 = X.C2238571Ccm.LIZ
            int r0 = r5.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto Lce
            r0 = 2
            if (r1 == r0) goto Lc1
            r0 = 3
            if (r1 != r0) goto Ldb
            X.1CkO r0 = new X.1CkO
            r0.<init>()
            r2.invoke(r0)
            X.1CkX r10 = r0.LJIIJJI(r3)
        L7e:
            if (r10 == 0) goto Le1
            boolean r0 = r12.LIZIZ()
            if (r0 != 0) goto Lad
            X.1Ckg r0 = r8.b
            java.lang.Integer r0 = r0.LIZLLL()
            if (r0 == 0) goto Lad
            X.1Ckg r0 = r8.b
            java.lang.Integer r0 = r0.LIZLLL()
            if (r0 == 0) goto Lad
            int r0 = r0.intValue()
            X.12h3 r11 = new X.12h3
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS
            long r0 = (long) r0
            long r0 = r2.toMillis(r0)
            kotlin.jvm.internal.ALambdaS879S0100000_48 r3 = new kotlin.jvm.internal.ALambdaS879S0100000_48
            r2 = 163(0xa3, float:2.28E-43)
            r3.<init>(r8, r2)
            r11.<init>(r10, r0, r3)
        Lad:
            X.1Ckc r7 = new X.1Ckc
            r7.<init>()
            r10.SQ(r7)
            X.1Ckb r7 = new X.1Ckb
            r7.<init>()
            r10.addOnDismissListener(r7)
            r10.PB(r4)
            return r10
        Lc1:
            X.1CkM r0 = new X.1CkM
            r0.<init>()
            r2.invoke(r0)
            X.1CkX r10 = r0.LJIIJJI(r3)
            goto L7e
        Lce:
            com.ss.android.ugc.aweme.homepage.popview.dialog.bottom.BottomPopViewBuilder r0 = new com.ss.android.ugc.aweme.homepage.popview.dialog.bottom.BottomPopViewBuilder
            r0.<init>()
            r2.invoke(r0)
            X.1CkX r10 = r0.LJIIJJI(r3)
            goto L7e
        Ldb:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        Le1:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2243321CkR.LIZLLL(X.112J):java.lang.Object");
    }

    public AbstractC2243321CkR(C2243471Ckg config, C2243451Cke registryMsg, IDynamicPopViewHandler iDynamicPopViewHandler) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(registryMsg, "registryMsg");
        this.b = config;
        this.c = registryMsg;
        this.d = iDynamicPopViewHandler;
    }
}
