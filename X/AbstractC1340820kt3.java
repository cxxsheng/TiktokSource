package X;

import X.InterfaceC1340780ksz;
import X.InterfaceC1340790kt0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kt3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1340820kt3<T extends InterfaceC1340790kt0, V extends InterfaceC1340780ksz, RS> implements InterfaceC1340810kt2<T, V, RS> {
    public InterfaceC1340110kru a;
    public T b;
    public V c;

    @Override // X.InterfaceC1340810kt2
    public void unBind() {
        this.a = null;
        this.b = null;
    }

    @Override // X.InterfaceC1340810kt2
    public void LIZIZ(V collectView, T collectData, InterfaceC1340110kru client) {
        Intrinsics.checkNotNullParameter(collectView, "collectView");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(client, "client");
        this.c = collectView;
        this.a = client;
        this.b = collectData;
    }
}
