package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ugs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783030Ugs {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String str, Map map) {
        C2359291HGy.LIZLLL().sendLog(str, map, Room.class);
    }

    public static void LIZ(String source, String str) {
        Intrinsics.checkNotNullParameter(source, "source");
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("btn_location", source);
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("code", str);
        LIZJ("livesdk_continue_live_icon_click", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    public static void LIZLLL(String source, String str) {
        Intrinsics.checkNotNullParameter(source, "source");
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("btn_location", source);
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("code", str);
        LIZJ("livesdk_continue_live_icon_show", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    public static void LIZIZ(String source, String str, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(source, "source");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("window_source", source);
        if (z) {
            str2 = "go_start";
        } else {
            str2 = "cancel";
        }
        pairArr[1] = TuplesKt.to("btn_type", str2);
        if (str == null) {
            str = "";
        }
        pairArr[2] = TuplesKt.to("code", str);
        LIZJ("livesdk_start_screen_click", MapsKt__MapsKt.hashMapOf(pairArr));
    }
}
