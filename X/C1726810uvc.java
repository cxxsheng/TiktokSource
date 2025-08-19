package X;

import com.bytedance.im.core.model.Message;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uvc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726810uvc {
    @JvmStatic
    public static void LIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1726800uvb.LIZ((Message) it.next());
        }
    }
}
