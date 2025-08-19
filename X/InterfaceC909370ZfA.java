package X;

import android.widget.FrameLayout;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;

/* renamed from: X.0ZfA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC909370ZfA extends InterfaceC1684020tob<FrameLayout> {
    InterfaceC669630Q8g LJJIIJZLJL();

    void LJJIJIIJIL(C941480aUx c941480aUx);

    void LJJIJLIJ(boolean z);

    void LJJIZ();

    void LJJJI(RenderType renderType);

    void LJJJJI(InterfaceC942190aW6 interfaceC942190aW6);

    void LJJJLIIL(boolean z);

    void LJJLIIIJJI(C942170aW4 c942170aW4);

    void LJJLIIIJLJLI(InterfaceC942190aW6 interfaceC942190aW6);

    void LJLJLJ(boolean z);

    C2362191HSc LJLLLLLL();

    void LLILIL(boolean z, C0ZP5 c0zp5, Room room);

    void LLILL();

    ILivePlayerClient getLivePlayClient();

    LivePlayerView getPlayerView();

    void stopLive();
}
