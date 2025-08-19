package X;

import com.bef.effectsdk.AssetResourceFinder;
import com.bef.effectsdk.ResourceFinder;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;

/* renamed from: X.0vwI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765670vwI implements ResourceFinder {
    public final AssetResourceFinder LIZ = new AssetResourceFinder(C442650HHg.LIZ().getAssets(), "");

    @Override // com.bef.effectsdk.ResourceFinder
    public final void release(long j) {
        this.LIZ.release(j);
    }

    @Override // com.bef.effectsdk.ResourceFinder
    public final long createNativeResourceFinder(long j) {
        this.LIZ.createNativeResourceFinder(j);
        return DownloadableModelSupport.getInstance().getResourceFinder().getNativeResourceFinder();
    }
}
