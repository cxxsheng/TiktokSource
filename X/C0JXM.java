package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.services.video.IEffectCacheManager;
import com.ss.android.ugc.aweme.setting.CameraAnchorsSupportCancelSwitch;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.EffectCacheManagerImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JXM, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0JXM implements IEffectCacheManager {
    public static final C0JXM LIZIZ = new C0JXM();
    public final /* synthetic */ IEffectCacheManager LIZ;

    @Override // com.ss.android.ugc.aweme.services.video.IEffectCacheManager
    public final IEffectCacheManager.EffectInfo getEffectInfo(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.LIZ.getEffectInfo(id);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IEffectCacheManager
    public final IEffectCacheManager.EffectInfo observeEffectLoad(LifecycleOwner owner, String id, IEffectCacheManager.LazyNotifier lazyNotifier) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(lazyNotifier, "lazyNotifier");
        return this.LIZ.observeEffectLoad(owner, id, lazyNotifier);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IEffectCacheManager
    public final void preloadEffectInfo(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ.preloadEffectInfo(id);
    }

    public C0JXM() {
        IEffectCacheManager effectCacheManagerImpl;
        if (CameraAnchorsSupportCancelSwitch.INSTANCE.isOpen()) {
            effectCacheManagerImpl = new EffectCacheManagerImpl();
        } else {
            effectCacheManagerImpl = new IEffectCacheManager() { // from class: X.0JXJ
                @Override // com.ss.android.ugc.aweme.services.video.IEffectCacheManager
                public final IEffectCacheManager.EffectInfo getEffectInfo(String id) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.services.video.IEffectCacheManager
                public final IEffectCacheManager.EffectInfo observeEffectLoad(LifecycleOwner owner, String id, IEffectCacheManager.LazyNotifier lazyNotifier) {
                    Intrinsics.checkNotNullParameter(owner, "owner");
                    Intrinsics.checkNotNullParameter(id, "id");
                    Intrinsics.checkNotNullParameter(lazyNotifier, "lazyNotifier");
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.services.video.IEffectCacheManager
                public final void preloadEffectInfo(String id) {
                    Intrinsics.checkNotNullParameter(id, "id");
                }
            };
        }
        this.LIZ = effectCacheManagerImpl;
    }
}
