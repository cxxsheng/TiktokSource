package com.bytedance.android.ec.core.hybrid;

import com.bytedance.android.ec.host.api.hybrid.IECBridgeProvider;
import com.bytedance.android.ec.host.api.hybrid.IECBridgeProviderFactory;
import com.bytedance.android.ec.model.hybrid.IECBridgeMethod;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public final class ECBridgeProviderInjector implements IECBridgeProvider {
    public static final Companion Companion = new Companion();
    public static final Lazy<ECBridgeProviderInjector> INSTANCE$delegate = LazyKt__LazyJVMKt.lazy((ECBridgeProviderInjector$Companion$INSTANCE$2) new Function0<ECBridgeProviderInjector>() { // from class: com.bytedance.android.ec.core.hybrid.ECBridgeProviderInjector$Companion$INSTANCE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ECBridgeProviderInjector invoke() {
            return new ECBridgeProviderInjector();
        }
    });
    public List<IECBridgeProviderFactory> mIBridgeProviderFactory = new CopyOnWriteArrayList();

    public static final class Companion {
        public final ECBridgeProviderInjector getINSTANCE() {
            return ECBridgeProviderInjector.INSTANCE$delegate.getValue();
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECBridgeProvider
    public List<IECBridgeMethod> createBulletBridges() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.mIBridgeProviderFactory.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((IECBridgeProviderFactory) it.next()).getBulletBridgeProvider().invoke());
        }
        return arrayList;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECBridgeProvider
    public List<IECBridgeMethod> createHostBridges() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.mIBridgeProviderFactory.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((IECBridgeProviderFactory) it.next()).getHostBridgeProvider().invoke());
        }
        return arrayList;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECBridgeProvider
    public List<IECBridgeMethod> createLiveBridges() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.mIBridgeProviderFactory.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((IECBridgeProviderFactory) it.next()).getLiveBridgeProvider().invoke());
        }
        return arrayList;
    }

    public final void injectExternalBridges(IECBridgeProviderFactory iECBridgeProviderFactory) {
        if (iECBridgeProviderFactory != null) {
            this.mIBridgeProviderFactory.add(iECBridgeProviderFactory);
        }
    }
}
