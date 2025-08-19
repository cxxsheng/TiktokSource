package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.SwitchFeedStyleEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bjK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988830bjK {
    public static final SwitchFeedStyleEvent LIZ(XReadableMap xReadableMap) {
        String upperCase;
        SwitchFeedStyleEvent.ClickArea clickAreaValueOf;
        if (xReadableMap == null) {
            return new SwitchFeedStyleEvent(SwitchFeedStyleEvent.ClickArea.SWITCH);
        }
        String string = xReadableMap.getString("click_area");
        if (string != null) {
            upperCase = string.toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = "";
        }
        try {
            clickAreaValueOf = SwitchFeedStyleEvent.ClickArea.valueOf(upperCase);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.vie1.nea126", "gen1swfestye", "java/lang/Exception", ProfileManager.VERSION);
            clickAreaValueOf = SwitchFeedStyleEvent.ClickArea.SWITCH;
        }
        return new SwitchFeedStyleEvent(clickAreaValueOf);
    }
}
