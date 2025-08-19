package X;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import com.ss.android.ugc.playerkit.utils.ScreenUtils;

/* renamed from: X.13h7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class ComponentCallbacksC20119413h7 implements ComponentCallbacks {
    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        ScreenUtils.LIZJ = 0;
        ScreenUtils.LIZIZ = 0;
    }
}
