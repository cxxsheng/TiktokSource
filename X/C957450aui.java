package X;

import android.os.SystemClock;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.profile.NewLiveProfileDialogFragment;
import com.bytedance.android.live.profile.monitor.EndType;
import com.bytedance.android.live.profile.monitor.ProfileMonitor;
import com.bytedance.android.live.profile.mysteriousman.MysteriousManDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957450aui {
    public static MysteriousManDialogFragment LIZ(ProfileMonitor profileMonitor, DataCenter dataCenter, boolean z, IRoom iRoom, UserProfileEvent userProfileEvent, C1430760nE7 c1430760nE7) {
        Intrinsics.checkNotNullParameter(profileMonitor, "profileMonitor");
        Intrinsics.checkNotNullParameter(userProfileEvent, "userProfileEvent");
        if (SystemClock.uptimeMillis() - MysteriousManDialogFragment.lastOpenTime < 200) {
            ALogger.i("MysteriousManProfile", "stop_quick_click");
            profileMonitor.LIZ(EndType.ClickFrequently, "");
            return null;
        }
        MysteriousManDialogFragment mysteriousManDialogFragment = new MysteriousManDialogFragment();
        mysteriousManDialogFragment.setProfileMonitor(profileMonitor);
        mysteriousManDialogFragment.setVertical(z);
        mysteriousManDialogFragment.setDataCenter(dataCenter);
        mysteriousManDialogFragment.setRoom(iRoom);
        mysteriousManDialogFragment.setUserProfileEvent(userProfileEvent);
        mysteriousManDialogFragment.setResponse(c1430760nE7);
        C956690atU c956690atU = NewLiveProfileDialogFragment.Companion;
        long jUptimeMillis = SystemClock.uptimeMillis();
        c956690atU.getClass();
        NewLiveProfileDialogFragment.lastOpenTime = jUptimeMillis;
        return mysteriousManDialogFragment;
    }
}
