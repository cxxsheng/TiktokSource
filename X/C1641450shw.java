package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0shw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641450shw implements InterfaceC212580180x {
    public final InterfaceC20969616ux a;
    public final InterfaceC1641570si8 b;
    public C17MI c;
    public final Map<String, String> d;
    public boolean e;
    public InterfaceC1641490si0 f;
    public final C1641470shy g;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.InterfaceC212579180w
    public final boolean isIdle() {
        return this.e;
    }

    @Override // X.InterfaceC212579180w
    public final void Oe1() {
        this.e = true;
        C17MI c17mi = this.c;
        if (c17mi != null) {
            c17mi.dispose();
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        C17MI c17mi = this.c;
        if (c17mi != null) {
            c17mi.dispose();
        }
        this.c = null;
    }

    @Override // X.InterfaceC212580180x
    public final void sendJsEvent(String str, Object data) {
        C17NE<?> c17neM8;
        Intrinsics.checkNotNullParameter(data, "data");
        C21223317um.LIZ("whd-effect-lynx", "sendJsEvent");
        C17MI c17mi = this.c;
        if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
            c17neM8.sendJsEvent("H5_webcastNotification", data);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0shy] */
    public C1641450shw(InterfaceC20969616ux lynxCardService, InterfaceC1641570si8 assetService) {
        Intrinsics.checkNotNullParameter(lynxCardService, "lynxCardService");
        Intrinsics.checkNotNullParameter(assetService, "assetService");
        this.a = lynxCardService;
        this.b = assetService;
        this.d = new LinkedHashMap();
        this.e = true;
        this.g = new C1641510si2() { // from class: X.0shy
            @Override // X.C1641510si2
            public final void LIZIZ() {
                C1641450shw c1641450shw = this.LIZ;
                c1641450shw.e = false;
                InterfaceC1641490si0 interfaceC1641490si0 = c1641450shw.f;
                if (interfaceC1641490si0 != null) {
                    interfaceC1641490si0.onStart();
                }
            }

            @Override // X.C1641510si2
            public final void LIZ() {
                C1641450shw c1641450shw = this.LIZ;
                c1641450shw.e = true;
                C17MI c17mi = c1641450shw.c;
                if (c17mi != null) {
                    c17mi.dispose();
                }
                C1641450shw c1641450shw2 = this.LIZ;
                c1641450shw2.c = null;
                InterfaceC1641490si0 interfaceC1641490si0 = c1641450shw2.f;
                if (interfaceC1641490si0 != null) {
                    interfaceC1641490si0.onCancel();
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x024e  */
    @Override // X.InterfaceC212579180w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void UL0(X.C1639480sel r14, X.InterfaceC1641490si0 r15) {
        /*
            Method dump skipped, instructions count: 665
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1641450shw.UL0(X.0sel, X.0si0):void");
    }
}
