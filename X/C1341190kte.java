package X;

import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kte, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final /* synthetic */ class C1341190kte implements InterfaceC1341310ktq, FunctionAdapter {
    public final /* synthetic */ CollectClient<InterfaceC1340790kt0, InterfaceC1341160ktb<Object>, InterfaceC1340780ksz, Object> a;

    public C1341190kte(CollectClient<InterfaceC1340790kt0, InterfaceC1341160ktb<Object>, InterfaceC1340780ksz, Object> collectClient) {
        this.a = collectClient;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC1341310ktq) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(3, this.a, CollectClient.class, "onCollectStatusChange", "onCollectStatusChange(Lcom/ss/android/ugc/aweme/platform/collect/base/ICollectData;Lcom/ss/android/ugc/aweme/platform/collect/base/ICollectEventManager$CollectEventReason;Ljava/lang/String;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // X.InterfaceC1341310ktq
    public final void LIZ(InterfaceC1340790kt0 p0, ICollectEventManager.CollectEventReason p1, String p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        this.a.LJII(p0, p1, p2);
    }
}
