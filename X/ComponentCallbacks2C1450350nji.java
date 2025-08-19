package X;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.bytedance.android.live.broadcast.perftools.BroadcastKevaHelper;
import com.bytedance.android.livesdkapi.depend.model.live.LiveRoomMode;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class ComponentCallbacks2C1450350nji implements ComponentCallbacks2 {
    public static final ComponentCallbacks2C1450350nji a = new ComponentCallbacks2C1450350nji();
    public static long b = LiveRoomMode.Normal.getValue();

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (b == LiveRoomMode.Normal.getValue() && i >= 20) {
            return;
        }
        Keva keva = BroadcastKevaHelper.LIZ;
        BroadcastKevaHelper.LIZJ("trim_level_key", String.valueOf(i));
    }
}
