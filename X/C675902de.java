package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;

@ABKey("live_collect_unread_enable_hts")
/* renamed from: X.02de, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C675902de {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "live_collect_unread_enable_hts", 31744, false) || !AppContextManager.INSTANCE.isHotsoon()) {
            z = false;
        }
        LIZ = z;
    }
}
