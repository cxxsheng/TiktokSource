package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_lynx_reload_method")
/* renamed from: X.0Z9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899260Z9l {
    public static final C899270Z9m LIZ;

    static {
        C899270Z9m c899270Z9m = new C899270Z9m(2, 1, 0, 0, 1, 0, 1, 2);
        C899270Z9m c899270Z9m2 = (C899270Z9m) ABManager.getInstance().getValueSafely(true, "search_lynx_reload_method", 31744, C899270Z9m.class, c899270Z9m);
        if (c899270Z9m2 != null) {
            c899270Z9m = c899270Z9m2;
        }
        LIZ = c899270Z9m;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @JvmStatic
    public static final int LIZ(int i, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (type.hashCode()) {
            case -1413299531:
                if (type.equals("anchor")) {
                    return LIZ.LIZ();
                }
                return i;
            case -85567126:
                if (type.equals("experience")) {
                    return LIZ.LIZIZ();
                }
                return i;
            case -80148248:
                if (type.equals("general")) {
                    return LIZ.LIZJ();
                }
                return i;
            case 111178:
                if (type.equals("poi")) {
                    return LIZ.LJI();
                }
                return i;
            case 3322092:
                if (type.equals("live")) {
                    return LIZ.LIZLLL();
                }
                return i;
            case 3599307:
                if (type.equals("user")) {
                    return LIZ.LJII();
                }
                return i;
            case 104263205:
                if (type.equals("music")) {
                    return LIZ.LJ();
                }
                return i;
            case 1562537046:
                if (type.equals("music_create")) {
                    return LIZ.LJFF();
                }
                return i;
            default:
                return i;
        }
    }
}
