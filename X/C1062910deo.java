package X;

import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0deo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1062910deo {
    @JvmStatic
    public static C1062920dep LIZ(SummonFriendItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        C1062920dep c1062920dep = new C1062920dep();
        item.getLabel();
        c1062920dep.LIZIZ(item.getSegments());
        item.getType();
        c1062920dep.LJ = item.isChecked();
        c1062920dep.LIZJ(C1918420zuf.LIZ(item.getUser()));
        c1062920dep.LIZLLL = item.sugMonitorBean;
        return c1062920dep;
    }
}
