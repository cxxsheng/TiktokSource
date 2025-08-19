package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.services.video.ISicilyCacheManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.SicilyCacheManagerImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505780Jll implements ISicilyCacheManager {
    public static final C505780Jll LIZIZ = new C505780Jll();
    public final /* synthetic */ SicilyCacheManagerImpl LIZ = new SicilyCacheManagerImpl();

    @Override // com.ss.android.ugc.aweme.services.video.ISicilyCacheManager
    public final String observeAnchorLoad(LifecycleOwner owner, String sourceInfo, String str, ISicilyCacheManager.LazyNotifier lazyNotifier) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(lazyNotifier, "lazyNotifier");
        return this.LIZ.observeAnchorLoad(owner, sourceInfo, str, lazyNotifier);
    }

    @Override // com.ss.android.ugc.aweme.services.video.ISicilyCacheManager
    public final void preloadAnchorInfo(String sourceInfo, String appName, String str) {
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(appName, "appName");
        this.LIZ.preloadAnchorInfo(sourceInfo, appName, str);
    }
}
