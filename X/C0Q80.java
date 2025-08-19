package X;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.MessageHub;

/* renamed from: X.0Q80, reason: invalid class name */
/* loaded from: classes8.dex */
public interface C0Q80 {
    String Kc();

    InterfaceC669630Q8g LJJIIJZLJL();

    int LJJLIIIJLJLI();

    int S6();

    boolean X8();

    void a8(int i, String str, String str2, boolean z);

    FrameLayout getContainerView();

    Context getContext();

    int getDesiredTopSpaceHeight();

    String getEnterFromMerge();

    String getEnterMethod();

    ILivePlayerClient getLivePlayerClient();

    LivePlayerView getLivePlayerView();

    MessageHub getMessageHub();

    IRoom getRoom();

    InterfaceC311710C3q z5();

    void z8();
}
