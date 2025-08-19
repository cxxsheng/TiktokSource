package X;

import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.ss.android.ugc.aweme.live.player.PlayerConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Zex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC909240Zex {
    InterfaceC669630Q8g LJJIIJZLJL();

    void LJJIIZ(boolean z, C0ZP4 c0zp4, Room room, FrameLayout frameLayout, String str, Function1<? super LifecycleOwner, Unit> function1);

    void LJJIIZI(InterfaceC906620Zaj interfaceC906620Zaj);

    void LJJIJ(boolean z, Room room, FrameLayout frameLayout, C0ZP4 c0zp4, Function1<? super LifecycleOwner, Unit> function1);

    void LJJIJIIJI(Room room, FrameLayout frameLayout);

    void LJJIJIIJIL(PlayerConfig playerConfig, Room room, FrameLayout frameLayout, Function1<? super LifecycleOwner, Unit> function1);

    void LJJJJZ(boolean z);

    void destroy();

    ILivePlayerClient getLivePlayerClient();

    LivePlayerView getPlayerView();

    void setMute(boolean z);

    boolean showCover();

    void stop();
}
