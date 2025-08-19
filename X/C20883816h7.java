package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.scope.ScopeManager;

/* renamed from: X.16h7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20883816h7 {
    public static final void LIZ() {
        C20883916h8 c20883916h8;
        MutableLiveData mutableLiveDataRy0;
        ScopeManager.LIZ.getClass();
        InterfaceC1530005s7 interfaceC1530005s7LIZJ = ScopeManager.LIZJ(ScopeManager.LJ, RevenueInstanceScope.class);
        if (interfaceC1530005s7LIZJ != null && (c20883916h8 = (C20883916h8) ScopeManager.LJFF(interfaceC1530005s7LIZJ, C20883916h8.class)) != null) {
            c20883916h8.c = c20883916h8.b.U1();
            c20883916h8.d = c20883916h8.b.h().LJII();
            InterfaceC20912116lg interfaceC20912116lg = c20883916h8.c;
            if (interfaceC20912116lg != null && (mutableLiveDataRy0 = interfaceC20912116lg.ry0()) != null) {
                mutableLiveDataRy0.observeForever(c20883916h8.g);
            }
        }
    }
}
