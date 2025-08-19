package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;

/* renamed from: X.06KL, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06KL extends SettingKey<C06KQ> {
    public static final C06KL LIZ = new C06KL();

    public C06KL() {
        super("live_online_user_ui_opt", "在线人数榜框架优化", new C06KQ(), new C06KQ());
    }

    @JvmStatic
    public static final int LIZ(DataCenter dataCenter) {
        C06KL c06kl = LIZ;
        c06kl.getClass();
        if (LIZLLL(dataCenter)) {
            return c06kl.getValue().LIZ();
        }
        return 0;
    }

    @JvmStatic
    public static final boolean LIZIZ(DataCenter dataCenter) {
        C06KL c06kl = LIZ;
        c06kl.getClass();
        if (LIZLLL(dataCenter) && c06kl.getValue().LIZIZ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ(DataCenter dataCenter) {
        LIZ.getClass();
        if (!LIZLLL(dataCenter)) {
            return false;
        }
        int iLIZ = LIZ(dataCenter);
        if (iLIZ != 1 && iLIZ != 2) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(DataCenter dataCenter) {
        if (dataCenter != null && !DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false) && DataCenterMiddlewareExKt.isMiddlewarePortrait(dataCenter, true) && !DataCenterMiddlewareExKt.isInPreview(dataCenter)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ(DataCenter dataCenter) {
        LIZ.getClass();
        if (LIZLLL(dataCenter) && LIZ(dataCenter) == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJFF(DataCenter dataCenter) {
        LIZ.getClass();
        if (LIZLLL(dataCenter) && LIZ(dataCenter) == 2) {
            return true;
        }
        return false;
    }
}
