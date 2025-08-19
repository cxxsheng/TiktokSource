package X;

import com.bytedance.common.utility.collection.WeakContainer;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.interfaces.OnWSPayloadListener;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.TenantPublishers;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DGg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257191DGg implements InterfaceC202425142i {
    public final ConcurrentHashMap<String, Pair<TenantPublishers, InterfaceC2257751DIk>> a = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, WeakContainer<InterfaceC944980aab>> b = new ConcurrentHashMap<>();
    public C1DIQ c = new C1DIQ();

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
    public final boolean isWSConnected() {
        return false;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
    public final boolean sendWSPayload(PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        return false;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
    public final void setOnWSPayloadListener(OnWSPayloadListener onWSPayloadListener) {
    }

    @Override // X.InterfaceC202425142i
    public final void start() {
    }

    @Override // X.InterfaceC202425142i
    public final void LIZIZ(C1DIQ config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.c = config;
    }

    @Override // X.InterfaceC202425142i
    public final void LJFF(String tenantId) {
        Intrinsics.checkNotNullParameter(tenantId, "tenantId");
        this.a.remove(tenantId);
    }

    @Override // X.InterfaceC202425142i
    public final void LIZJ(InterfaceC944980aab listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.b.isEmpty()) {
            Iterator<Map.Entry<String, WeakContainer<InterfaceC944980aab>>> it = this.b.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().remove(listener);
            }
        }
    }

    @Override // X.InterfaceC202425142i
    public final void LJII(String method, InterfaceC944980aab listener) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        WeakContainer<InterfaceC944980aab> weakContainer = this.b.get(method);
        if (weakContainer == null) {
            weakContainer = new WeakContainer<>();
            this.b.put(method, weakContainer);
        }
        weakContainer.add(listener);
    }

    @Override // X.InterfaceC202425142i
    public final void LIZLLL(String tenantId, TenantPublishers publishers, InterfaceC2257751DIk interfaceC2257751DIk) {
        Intrinsics.checkNotNullParameter(tenantId, "tenantId");
        Intrinsics.checkNotNullParameter(publishers, "publishers");
        this.a.put(tenantId, TuplesKt.to(publishers, interfaceC2257751DIk));
    }
}
