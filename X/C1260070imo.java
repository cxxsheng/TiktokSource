package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.osfix.NativeToolUtil;

/* renamed from: X.0imo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1260070imo {
    public static boolean LIZ;

    public static void LIZ(String str) {
        C1260080imp c1260080imp;
        if (!LIZ && (c1260080imp = (C1260080imp) ABManager.getInstance().getValueSafely(true, "get_set_env_opt", 31744, C1260080imp.class, null)) != null && c1260080imp.LIZ && str.equals(c1260080imp.LIZIZ)) {
            NativeToolUtil.LIZ(ApplicationHolder.getApplication());
            LIZ = true;
        }
    }
}
