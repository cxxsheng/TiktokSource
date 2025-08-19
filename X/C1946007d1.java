package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.bytedance.android.live.core.utils.LiveGameNewTagAbUtil;
import com.bytedance.android.livesdk.utils.SPHelper;
import com.bytedance.android.livesdk.utils.landscape.LiveLandscapeSlideConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07d1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1946007d1 {
    @JvmStatic
    public static boolean LIZ(IRoom iRoom) {
        Context contextLJI;
        Resources resources;
        Configuration configuration;
        if (C1946107d2.LIZ.getValue().LJ() && (contextLJI = C1621630sBy.LJI()) != null && (resources = contextLJI.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 1) {
            return false;
        }
        if (!SPHelper.getSp().getBoolean("live.key.LIVE_LANDSCAPE_SLIDE_GUIDE", false) || (LiveLandscapeSlideConfig.isSettingExtEnable() && !LiveGameNewTagAbUtil.isGameRoom(iRoom) && !SPHelper.getSp().getBoolean("live.key.LIVE_LANDSCAPE_SLIDE_GUIDE_EXT", false))) {
            return true;
        }
        return false;
    }
}
