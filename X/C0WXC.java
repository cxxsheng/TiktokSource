package X;

import com.bytedance.android.gamecp.business.GamePromoteTrack;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WXC, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WXC {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String clickPosition) {
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_position", clickPosition));
        GamePromoteTrack.LIZIZ(mapMutableMapOf);
        C19552811Vb.LJI("livesdk_mini_game_window_setting_ignore", new String[]{"Room", "PageSourceLog"}, mapMutableMapOf);
    }
}
