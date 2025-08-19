package X;

import com.bytedance.android.live.network.proxy.LiveClientProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aMQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936190aMQ implements InterfaceC1927907a6 {
    @Override // X.InterfaceC1927907a6
    public final <T> T getService(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        return (T) LiveClientProxy.INSTANCE.getService(cls);
    }
}
