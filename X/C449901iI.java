package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01iI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C449901iI implements InterfaceC449801iH {
    public final List<InterfaceC449801iH> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C449901iI(List<? extends InterfaceC449801iH> paramProviders) {
        Intrinsics.checkNotNullParameter(paramProviders, "paramProviders");
        this.LIZ = paramProviders;
    }

    @Override // X.InterfaceC449801iH
    public final Object LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator<InterfaceC449801iH> it = this.LIZ.iterator();
        while (it.hasNext()) {
            Object objLIZ = it.next().LIZ(key);
            if (objLIZ != null) {
                return objLIZ;
            }
        }
        return null;
    }
}
