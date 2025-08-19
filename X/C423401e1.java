package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01e1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C423401e1 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 4) {
            return false;
        }
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            try {
                int i = Integer.parseInt((String) it.next());
                if (i < 0 || i >= 256) {
                    return false;
                }
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.clo3.clo22", "israip", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return false;
            }
        }
        return true;
    }
}
