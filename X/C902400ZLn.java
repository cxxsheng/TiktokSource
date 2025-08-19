package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.utils.LiveBgPlayUtil;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.common.util.NetworkUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZLn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C902400ZLn {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        if (LiveBgPlayUtil.LIZ().LIZ() && !LiveBgPlayUtil.LIZIZ) {
            if (liveMode != LiveMode.AUDIO) {
                return true;
            }
            return false;
        }
        if (C0ZLV.LIZ.getValue().isTurnon() && liveMode != LiveMode.AUDIO && !NetworkUtils.isWifi(C1621630sBy.LJI()) && !C1606010rmm.LIZIZ.config().LJJLIIIJLLLLLLLZ().LIZIZ()) {
            return true;
        }
        return false;
    }
}
