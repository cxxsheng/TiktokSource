package X;

import com.lynx.devtoolwrapper.LynxDevtoolCardListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0qfi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1563190qfi {
    public static final List<InterfaceC1563740qgb> LIZ = new ArrayList();
    public static final C1563180qfh LIZIZ = new LynxDevtoolCardListener() { // from class: X.0qfh
        @Override // com.lynx.devtoolwrapper.LynxDevtoolCardListener
        public final void open(String str) {
            Iterator it = ((ArrayList) C1563190qfi.LIZ).iterator();
            while (it.hasNext() && !((InterfaceC1563740qgb) it.next()).LIZ()) {
            }
        }
    };
}
