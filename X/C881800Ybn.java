package X;

import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;

/* renamed from: X.0Ybn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881800Ybn {
    public static int LIZ;

    static {
        int screenWidth;
        if (C0Z27.LIZ) {
            screenWidth = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
        } else {
            screenWidth = 0;
        }
        LIZ = screenWidth;
    }
}
