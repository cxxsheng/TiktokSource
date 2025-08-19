package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19lJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21674219lJ implements InterfaceC1152100fyf, InterfaceC21652319hm {
    public static final C21674219lJ LIZ = new C21674219lJ();

    @Override // X.InterfaceC21652319hm
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC21652319hm
    public final String handleEvent(String event, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        return str == null ? "" : str;
    }

    @Override // X.InterfaceC1152100fyf
    public final InterfaceC1152120fyh LIZ(String biz) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        return new InterfaceC1152120fyh() { // from class: X.19lK
            @Override // X.InterfaceC1152120fyh
            public final void LIZ(String key, Object value) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
            }

            @Override // X.InterfaceC1152120fyh
            public final void LIZIZ(String configJsonArray) {
                Intrinsics.checkNotNullParameter(configJsonArray, "configJsonArray");
            }

            @Override // X.InterfaceC1152120fyh
            public final void clear() {
            }

            @Override // X.InterfaceC1152120fyh
            public final Object get(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return null;
            }

            @Override // X.InterfaceC1152120fyh
            public final void remove(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
            }
        };
    }
}
