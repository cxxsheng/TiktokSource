package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fHN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125260fHN {
    public final ConcurrentHashMap<Class<? extends InterfaceC1125270fHO>, InterfaceC1125270fHO> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, InterfaceC1125270fHO> LIZIZ = new ConcurrentHashMap<>();

    public final List<InterfaceC1125270fHO> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        Enumeration<InterfaceC1125270fHO> enumerationElements = this.LIZ.elements();
        Intrinsics.checkNotNullExpressionValue(enumerationElements, "elements(...)");
        ArrayList list = Collections.list(enumerationElements);
        Intrinsics.checkNotNullExpressionValue(list, "list(...)");
        arrayList.addAll(list);
        Enumeration<InterfaceC1125270fHO> enumerationElements2 = this.LIZIZ.elements();
        Intrinsics.checkNotNullExpressionValue(enumerationElements2, "elements(...)");
        ArrayList list2 = Collections.list(enumerationElements2);
        Intrinsics.checkNotNullExpressionValue(list2, "list(...)");
        arrayList.addAll(list2);
        return arrayList;
    }

    public final <T extends InterfaceC1125270fHO> T LIZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            InterfaceC1125270fHO interfaceC1125270fHO = this.LIZ.get(clazz);
            if (interfaceC1125270fHO instanceof InterfaceC1125270fHO) {
                return (T) interfaceC1125270fHO;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gol11.abi6", "q", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }
}
