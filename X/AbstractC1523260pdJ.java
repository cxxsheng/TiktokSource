package X;

import X.InterfaceC1523270pdK;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1523260pdJ<T extends InterfaceC1523270pdK<T>> implements InterfaceC1523270pdK<T> {
    public void merge(T other, boolean z) {
        InterfaceC1523290pdM<?> value;
        Intrinsics.checkNotNullParameter(other, "other");
        for (Map.Entry<String, InterfaceC1523290pdM<?>> entry : other.getProperties().entrySet()) {
            InterfaceC1523290pdM<?> interfaceC1523290pdM = getProperties().get(entry.getKey());
            if (interfaceC1523290pdM != null && (value = entry.getValue()) != null) {
                interfaceC1523290pdM.LIZ(value, z);
            }
        }
    }
}
