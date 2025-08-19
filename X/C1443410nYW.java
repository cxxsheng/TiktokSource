package X;

import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nYW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1443410nYW extends C1904207Rd {
    /* JADX WARN: Illegal instructions before constructor call */
    public C1443410nYW() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a398);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        Boolean boolLIZ = LivePluginProperties.LIVE_RECORD_OPEN.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        super(boolLIZ.booleanValue(), false, false, strLJJIII, null, null, 122);
    }

    @Override // X.C1904207Rd
    public final void LIZLLL(C07RT holder, boolean z) {
        String str;
        Object obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.n = z;
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_RECORD_OPEN;
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        String str2 = "0";
        if (C1441540nVV.LIZ().booleanValue()) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            HashMap map = new HashMap();
            if (z) {
                str = "open";
            } else {
                str = "close";
            }
            map.put("is_open", str);
            map.put("request_page", "live_start");
            if (C1621630sBy.LJI().getResources().getConfiguration().orientation == 1) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("room_orientation", obj);
            iLiveLoggerLIZLLL.sendLog("livesdk_anchor_record_status", map, new Object[0]);
        }
        if (C1621630sBy.LJI().getResources().getConfiguration().orientation != 1) {
            str2 = ProfileManager.VERSION;
        }
        LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("room_orientation", str2)));
    }
}
