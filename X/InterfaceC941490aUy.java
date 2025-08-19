package X;

import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0aUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC941490aUy {
    void LIZ(boolean z, Room room, FrameLayout frameLayout, C0ZP5 c0zp5, Function1 function1);

    InterfaceC669630Q8g LJJIIJZLJL();

    void LJJIIZ(boolean z, C0ZP4 c0zp4, Room room, FrameLayout frameLayout, String str, Function1<? super LifecycleOwner, Unit> function1);

    void destroy();

    LivePlayerView getPlayerView();

    void setMute(boolean z);

    void stop();
}
