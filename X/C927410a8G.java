package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.List;
import kotlin.jvm.JvmStatic;

@ABKey("live_detail_use_new_preview_container")
/* renamed from: X.0a8G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927410a8G {
    public static final C927400a8F LIZ;

    static {
        C927400a8F c927400a8F = new C927400a8F();
        C927400a8F c927400a8F2 = new C927400a8F();
        c927400a8F2.LJII();
        c927400a8F2.LJI();
        LIZ = (C927400a8F) ABManager.getInstance().getValueSafely(true, "live_detail_use_new_preview_container", 31744, C927400a8F.class, c927400a8F);
    }

    @JvmStatic
    public static final boolean LIZ(String str) {
        List<String> listLIZJ;
        if (C927380a8D.LIZJ()) {
            return true;
        }
        C927400a8F c927400a8F = LIZ;
        if ((c927400a8F != null && !c927400a8F.LJFF()) || str == null || str.length() == 0) {
            return false;
        }
        if (c927400a8F == null || c927400a8F.LIZJ() == null || ((listLIZJ = c927400a8F.LIZJ()) != null && listLIZJ.isEmpty())) {
            return true;
        }
        List<String> listLIZJ2 = c927400a8F.LIZJ();
        if (listLIZJ2 == null) {
            return false;
        }
        return listLIZJ2.contains(str);
    }
}
