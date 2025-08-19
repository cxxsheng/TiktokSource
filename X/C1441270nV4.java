package X;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0nV4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1441270nV4 {
    public static final void LIZIZ(int i, InterfaceC1441250nV2<C1441220nUz> interfaceC1441250nV2, InterfaceC1441250nV2<C1441220nUz> interfaceC1441250nV22) {
        if (i == 0) {
            if (interfaceC1441250nV2 != null) {
                interfaceC1441250nV2.onLoading();
            }
        } else {
            if (interfaceC1441250nV22 == null) {
                return;
            }
            interfaceC1441250nV22.onLoading();
        }
    }

    public static final void LIZ(int i, Throwable th, InterfaceC1441250nV2<C1441220nUz> interfaceC1441250nV2, InterfaceC1441250nV2<C1441220nUz> interfaceC1441250nV22) {
        if (i == 0) {
            if (interfaceC1441250nV2 != null) {
                interfaceC1441250nV2.onError(th);
            }
        } else {
            if (interfaceC1441250nV22 == null) {
                return;
            }
            interfaceC1441250nV22.onError(th);
        }
    }

    public static final void LIZJ(int i, List<? extends C1441220nUz> list, boolean z, InterfaceC1441250nV2<C1441220nUz> interfaceC1441250nV2, InterfaceC1441250nV2<C1441220nUz> interfaceC1441250nV22) {
        if (i == 0) {
            if (interfaceC1441250nV2 != null) {
                interfaceC1441250nV2.LIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) list), z);
            }
        } else {
            if (interfaceC1441250nV22 == null) {
                return;
            }
            interfaceC1441250nV22.LIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) list), z);
        }
    }
}
