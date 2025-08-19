package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.profile.monitor.ProfileMonitor;
import com.bytedance.android.live.profile.p008enum.ProfileMode;
import com.bytedance.android.live.profile.usecase.NewProfileTrackUseCase;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;

/* renamed from: X.0atV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC956700atV {
    DataCenter Bc();

    C957410aue Bq0();

    ProfileMonitor Fe();

    NewProfileUser I();

    IBaseUser L5();

    boolean LLIIIL();

    C955830as6 Qi();

    void dismiss();

    IRoom f50();

    InterfaceC955840as7 getRoom();

    UserProfileEvent ic();

    ProfileMode lb();

    NewProfileTrackUseCase ph();

    boolean vV();

    Map<String, String> yy0();
}
