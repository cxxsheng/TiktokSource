package X;

import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.1D4M, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D4M {
    public static final C1D4M LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1024190ceM LIZJ;
    public static final C1024200ceN LIZLLL;
    public static final C1024200ceN LJ;

    public static int LIZ() {
        Integer numLJII;
        C205105157k c205105157kLIZIZ = NoticeManager.LIZIZ(53);
        if (c205105157kLIZIZ != null && (numLJII = c205105157kLIZIZ.LJII()) != null) {
            return numLJII.intValue();
        }
        return 0;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1D4M.class, "pullTypeKeva", "getPullTypeKeva()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1D4M.class, "lastLeaveTimeMillis", "getLastLeaveTimeMillis()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1D4M.class, "realLastLeaveTimeMillis", "getRealLastLeaveTimeMillis()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        LIZ = new C1D4M();
        LIZJ = new C1024190ceM(8, "pull_type", "FamiliarSocialCountPullTypeManager", true);
        LIZLLL = new C1024200ceN(8, "last_leave_time_mills", "FamiliarSocialCountPullTypeManager", true);
        LJ = new C1024200ceN(8, "last_leave_time_mills_real", "FamiliarSocialCountPullTypeManager", true);
    }
}
