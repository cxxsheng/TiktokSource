package X;

import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912870Zko implements InterfaceC912890Zkq, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC912890Zkq
    public final <T> T LIZ(String name, T t2, Type type, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        return (T) C912850Zkm.LIZ(name, t2, type, z);
    }
}
