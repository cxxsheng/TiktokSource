package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@ABKey("text_view_opt")
/* renamed from: X.0840, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0840 {

    @Group(isDefault = true, value = "disable")
    public static final C20988083z LIZ;
    public static C20988083z LIZIZ;

    static {
        new C20988083z(1, new C20985083w(1, CollectionsKt__CollectionsKt.arrayListOf(UGCMonitor.EVENT_COMMENT, "message", "friends")), 0L);
        LIZ = new C20988083z(0, new C20985083w(1, new ArrayList()), 0L);
    }

    public static C20988083z LIZ() {
        C20988083z c20988083z = LIZIZ;
        if (c20988083z != null) {
            Intrinsics.checkNotNull(c20988083z);
            return c20988083z;
        }
        ABManager aBManager = ABManager.getInstance();
        C20988083z c20988083z2 = LIZ;
        C20988083z c20988083z3 = (C20988083z) aBManager.getValueSafely(true, "text_view_opt", 31744, C20988083z.class, c20988083z2);
        LIZIZ = c20988083z3;
        if (c20988083z3 != null) {
            return c20988083z3;
        }
        return c20988083z2;
    }
}
