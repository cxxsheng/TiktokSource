package X;

import com.bytedance.ies.abmock.ABManager;

/* renamed from: X.0j2Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269840j2Z {
    public static final boolean LIZ = ABManager.getInstance().getBooleanValue(true, "feed_support_netxchunk_enable", 31744, false);
    public static final boolean LIZIZ = ABManager.getInstance().getBooleanValue(true, "feed_support_netxchunk_enable_test", 31744, false);
    public static final boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static boolean LJI;

    static {
        ABManager.getInstance().getIntValue(true, "feed_netxchunk_first_size", 31744, 1);
        LIZJ = ABManager.getInstance().getBooleanValue(true, "feed_netxchunk_first_render", 31744, false);
        LIZLLL = true;
        LJ = false;
        LJFF = false;
        LJI = false;
    }
}
