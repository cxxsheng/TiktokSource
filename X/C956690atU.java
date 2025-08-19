package X;

import android.os.SystemClock;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.profile.NewLiveProfileDialogFragment;
import com.bytedance.android.live.profile.model.ProfileRoomProxy;
import com.bytedance.android.live.profile.monitor.EndType;
import com.bytedance.android.live.profile.monitor.ProfileMonitor;
import com.bytedance.android.live.profile.p008enum.ProfileMode;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0atU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956690atU {
    public static NewLiveProfileDialogFragment LIZ(ProfileMonitor profileMonitor, DataCenter dataCenter, boolean z, IRoom iRoom, String str, UserProfileEvent userProfileEvent, C1430760nE7 c1430760nE7, long j, ProfileMode profileMode, boolean z2) {
        String idString;
        Intrinsics.checkNotNullParameter(profileMonitor, "profileMonitor");
        Intrinsics.checkNotNullParameter(userProfileEvent, "userProfileEvent");
        Intrinsics.checkNotNullParameter(profileMode, "profileMode");
        String str2 = "";
        if (SystemClock.uptimeMillis() - NewLiveProfileDialogFragment.lastOpenTime < 200 && profileMode == ProfileMode.NONE) {
            ALogger.i("NewUserProfile", "stop_quick_click");
            profileMonitor.LIZ(EndType.ClickFrequently, "");
            return null;
        }
        IBaseUser iBaseUser = userProfileEvent.user;
        if (iBaseUser == null) {
            idString = userProfileEvent.getUserIdStr();
        } else {
            idString = iBaseUser.getIdString();
        }
        if (idString == null) {
            idString = "0";
        }
        NewLiveProfileDialogFragment newLiveProfileDialogFragment = new NewLiveProfileDialogFragment();
        newLiveProfileDialogFragment.profileMonitor = profileMonitor;
        newLiveProfileDialogFragment.reqStartTime = j;
        newLiveProfileDialogFragment.response = c1430760nE7;
        newLiveProfileDialogFragment.setVertical(z);
        newLiveProfileDialogFragment.mDataCenter = dataCenter;
        C956780atd c956780atd = new C956780atd();
        c956780atd.LIZ = idString;
        c956780atd.LIZIZ = userProfileEvent.secUserId;
        c956780atd.LIZJ = new ProfileRoomProxy(iRoom);
        c956780atd.LIZLLL = iRoom;
        if (str == null) {
            str = "";
        }
        c956780atd.LJFF = str;
        String str3 = userProfileEvent.mSource;
        if (str3 != null) {
            str2 = str3;
        }
        c956780atd.LJ = str2;
        c956780atd.LJI = userProfileEvent;
        c956780atd.LJII = profileMode;
        c956780atd.LJIIIIZZ = profileMonitor;
        c956780atd.LJIIIZ = z2;
        newLiveProfileDialogFragment.inputData = c956780atd;
        NewLiveProfileDialogFragment.lastOpenTime = SystemClock.uptimeMillis();
        return newLiveProfileDialogFragment;
    }
}
