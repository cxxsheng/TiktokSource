package X;

import androidx.lifecycle.ViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699650RPs extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final Map<String, InterfaceC708950Rkg> a = new LinkedHashMap();

    public final InterfaceC708950Rkg Yk1(C0RWK c0rwk, String category, C0GDR c0gdr) {
        Intrinsics.checkNotNullParameter(category, "category");
        InterfaceC708950Rkg interfaceC708950Rkg = (InterfaceC708950Rkg) ((LinkedHashMap) this.a).get(category);
        if (interfaceC708950Rkg == null) {
            C0RWJ c0rwj = new C0RWJ(c0rwk, c0gdr);
            this.a.put(category, c0rwj);
            return c0rwj;
        }
        return interfaceC708950Rkg;
    }
}
