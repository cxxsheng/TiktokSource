package X;

import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.ss.android.excitingvideo.IResourcePreloadListener;
import java.util.List;

/* renamed from: X.18to, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21472118to implements IResourcePreloadListener {
    public abstract void LIZ();

    @Override // com.ss.android.excitingvideo.IResourcePreloadListener
    public final void preload(String str, List<String> list) {
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class, null);
        if (iAppContextDepend != null && iAppContextDepend.isDebug()) {
            throw new IllegalAccessError("继承IResourcePreloadListenerV2时不应访问无ad的preload，请使用有ad的preload");
        }
    }
}
