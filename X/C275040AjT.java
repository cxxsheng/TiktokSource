package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AjT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275040AjT {
    public static final C275260Ajp LIZ(C277150Ams c277150Ams, InterfaceC272740Afl interfaceC272740Afl, int i, int i2) {
        AbstractC272200Aet abstractC272200Aet;
        Intrinsics.checkNotNullParameter(c277150Ams, "<this>");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if ((interfaceC272740Afl instanceof AbstractC272200Aet) && (abstractC272200Aet = (AbstractC272200Aet) interfaceC272740Afl) != null) {
            int iMin = Math.min(interfaceC272740Afl.size() - 1, i2 + i);
            for (int iMax = Math.max(0, i - i2); iMax < i; iMax++) {
                try {
                    Result.m1866constructorimpl(Boolean.valueOf(arrayList.add(String.valueOf(abstractC272200Aet.LJJIIJ().get(iMax).getId()))));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.ada.liv241", "gnea1roids", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            int i3 = i + 1;
            if (i3 <= iMin) {
                while (true) {
                    try {
                        Result.m1866constructorimpl(Boolean.valueOf(arrayList2.add(String.valueOf(abstractC272200Aet.LJJIIJ().get(i3).getId()))));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.li.ch.ada.liv241", "gnea1roids", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (i3 == iMin) {
                        break;
                    }
                    i3++;
                }
            }
            return new C275260Ajp(arrayList, arrayList2);
        }
        return new C275260Ajp(arrayList, arrayList2);
    }
}
