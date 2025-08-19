package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Azq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201911Azq<Element> {
    public final CopyOnWriteArrayList<Element> LIZ = new CopyOnWriteArrayList<>();

    public final void LIZ(Element element) {
        if (!this.LIZ.contains(element)) {
            this.LIZ.add(element);
        }
    }

    public final void LIZIZ(final Function1<? super Element, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC2201921Azr<Element> interfaceC2201921Azr = new InterfaceC2201921Azr<Element>() { // from class: X.1Azp
            @Override // X.InterfaceC2201921Azr
            public final void LIZ(Element element) {
                action.invoke(element);
            }
        };
        Iterator<Element> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                interfaceC2201921Azr.LIZ(it.next());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.def3.pl.eng.im.com.mut5", "dis2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
