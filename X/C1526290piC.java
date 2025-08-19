package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.monitor.deviceperf.bridge.BulletStartRecordBridge;
import com.bytedance.ies.bullet.service.monitor.deviceperf.bridge.BulletStopRecordBridge;
import com.bytedance.ies.bullet.service.monitor.tracert.BulletSetTracertBridge;
import com.bytedance.ies.bullet.service.preload.WebPreRenderBridge;
import com.bytedance.ies.bullet.service.preload.WebPreloadBridge;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0piC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1526290piC extends BaseBulletService implements InterfaceC1525490pgu {
    @Override // X.InterfaceC1525490pgu
    public final List LJJIZ(ContextProviderFactory providerFactory, String bid) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(bid, "bid");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new WebPreloadBridge(providerFactory));
        arrayList.add(new WebPreRenderBridge(providerFactory));
        arrayList.add(new C1161630gE2(providerFactory));
        arrayList.add(new C1505380pAT(providerFactory));
        arrayList.add(new BulletSetTracertBridge(providerFactory));
        arrayList.add(new BulletStartRecordBridge(providerFactory));
        arrayList.add(new BulletStopRecordBridge(providerFactory));
        return arrayList;
    }
}
