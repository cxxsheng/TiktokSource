package X;

import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nSf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1439780nSf extends AbstractC1620380s9x<Object> implements InterfaceC912780Zkf {
    public final C1439790nSg<Object, Object> b;
    public final InterfaceC912590ZkM c;

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return this.b.LIZJ;
    }

    @Override // X.AbstractC1620380s9x
    public final void LJ() {
        InterfaceC912590ZkM interfaceC912590ZkM = this.c;
        if (interfaceC912590ZkM != null) {
            interfaceC912590ZkM.LJIIJ(this);
        }
    }

    @Override // X.AbstractC1620380s9x
    public final void LIZLLL() {
        InterfaceC912590ZkM interfaceC912590ZkM = this.c;
        if (interfaceC912590ZkM != null) {
            interfaceC912590ZkM.LJIILLIIL(this, CollectionsKt__CollectionsJVMKt.listOf(this.b.LIZ));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    @Override // X.AbstractC1620380s9x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ() {
        /*
            r3 = this;
            X.0ZkM r2 = r3.c
            if (r2 == 0) goto L10
            X.0nSg<java.lang.Object, java.lang.Object> r0 = r3.b
            java.lang.String r1 = r0.LIZ
            T r0 = r0.LIZIZ
            java.lang.Object r1 = r2.getFeature(r1, r0)
            if (r1 != 0) goto L14
        L10:
            X.0nSg<java.lang.Object, java.lang.Object> r0 = r3.b
            T r1 = r0.LIZIZ
        L14:
            X.0nSg<java.lang.Object, java.lang.Object> r0 = r3.b
            X.0nSh<T, R> r0 = r0.LJ
            java.lang.Object r0 = r0.convert(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1439780nSf.LIZ():java.lang.Object");
    }

    public C1439780nSf(C1439790nSg<Object, Object> mixFeature) {
        InterfaceC912590ZkM featureManager;
        Intrinsics.checkNotNullParameter(mixFeature, "mixFeature");
        this.b = mixFeature;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null) {
            featureManager = iFeatureService.getFeatureManager();
        } else {
            featureManager = null;
        }
        this.c = featureManager;
    }

    @Override // X.InterfaceC912780Zkf
    public final void LIZJ(Object obj, String name) {
        final Object objConvert;
        Intrinsics.checkNotNullParameter(name, "name");
        if (obj != null && (objConvert = this.b.LJ.convert(obj)) != null) {
            MainThreadPostUtils.LJ(new Runnable() { // from class: X.0nSi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJFF(objConvert);
                }
            });
        }
    }
}
