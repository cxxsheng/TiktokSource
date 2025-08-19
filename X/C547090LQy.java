package X;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C547090LQy extends AbstractC547100LQz<InterfaceC568000M9j> {
    public final /* synthetic */ C0LWV e = InterfaceC547080LQx.LLLLIL;
    public final AtomicInteger f = new AtomicInteger();

    @Override // X.InterfaceC547080LQx
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final String n71(InterfaceC568000M9j data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.e.getClass();
        return data.getPath();
    }

    @Override // X.InterfaceC547080LQx
    public String R91(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return this.e.R91(data);
    }

    @Override // X.InterfaceC547080LQx
    public Uri Nq0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.e.getClass();
        return data.getUri();
    }

    @Override // X.InterfaceC547080LQx
    public final boolean nz0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.e.getClass();
        return C0M9E.LIZLLL(data);
    }

    @Override // X.InterfaceC547080LQx
    public final C0GRD us0(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        this.e.getClass();
        return data.getSourceType();
    }

    @Override // X.AbstractC547050LQu, X.InterfaceC546890LQe
    public final int mg(Object obj) {
        InterfaceC568000M9j data = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator it = ((ArrayList) this.a).iterator();
        int i = 0;
        while (it.hasNext()) {
            InterfaceC568000M9j interfaceC568000M9j = (InterfaceC568000M9j) it.next();
            if (Intrinsics.areEqual(n71(interfaceC568000M9j), n71(data)) && (data.getVersion() == -1 || interfaceC568000M9j.getVersion() == -1 || interfaceC568000M9j.getVersion() == data.getVersion())) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
