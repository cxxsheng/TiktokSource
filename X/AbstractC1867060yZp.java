package X;

import com.im.platform.PlatformAbility;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yZp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1867060yZp implements InterfaceC1867210ya4 {
    public static int LIZLLL(int i) {
        Integer num = PlatformAbility.LIZIZ.getAwemeNotice().getNoticeUnReadCountInUseArray().get(Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static int LIZJ(int i, Collection unreadCountInfoList) {
        Intrinsics.checkNotNullParameter(unreadCountInfoList, "unreadCountInfoList");
        Iterator it = unreadCountInfoList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            C1867040yZn c1867040yZn = (C1867040yZn) it.next();
            if (i == c1867040yZn.LIZIZ) {
                i2 += c1867040yZn.LIZ;
            }
        }
        return i2;
    }
}
