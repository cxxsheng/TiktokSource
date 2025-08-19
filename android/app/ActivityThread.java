package android.app;

import android.content.pm.ProviderInfo;
import java.util.List;

/* loaded from: classes3.dex */
public final class ActivityThread {
    public AppBindData mBoundApplication;

    public static final class AppBindData {
        public List<ProviderInfo> providers;
    }

    public static ActivityThread currentActivityThread() {
        throw new UnsupportedOperationException();
    }

    public final void installSystemProviders(List<ProviderInfo> list) {
        throw new UnsupportedOperationException();
    }
}
