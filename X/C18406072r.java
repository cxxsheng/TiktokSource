package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.072r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18406072r {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(DataCenter dataCenter, String str, String str2, boolean z) {
        String str3;
        if (dataCenter != null) {
            C1721806hx c1721806hxLIZ = C1721806hx.LIZ(dataCenter);
            Pair[] pairArr = new Pair[3];
            if (z) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            pairArr[0] = TuplesKt.to("success", str3);
            pairArr[1] = TuplesKt.to("old_resolution", String.valueOf(str));
            pairArr[2] = TuplesKt.to("playback_resolution", String.valueOf(str2));
            c1721806hxLIZ.LJ("livesdk_replay_switch_resolution", MapsKt__MapsKt.mutableMapOf(pairArr), new Object[0]);
        }
    }
}
