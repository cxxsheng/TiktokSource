package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineInfos;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0INW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0INW implements VideoEngineInfoListener {
    public static final C0INW a = new C0INW();

    @Override // com.ss.ttvideoengine.VideoEngineInfoListener
    public final void onVideoEngineInfos(VideoEngineInfos videoEngineInfos) {
        String key;
        if (videoEngineInfos != null) {
            key = videoEngineInfos.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "mdlhitcachesize")) {
            String usingMDLPlayTaskKey = videoEngineInfos.getUsingMDLPlayTaskKey();
            long usingMDLHitCacheSize = videoEngineInfos.getUsingMDLHitCacheSize();
            String str = videoEngineInfos.getmUsingMDLPlayFilePath();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("usingKey: ");
            sb.append(usingMDLPlayTaskKey);
            sb.append(",hitCacheSize:");
            sb.append(usingMDLHitCacheSize);
            sb.append(", usingPath:");
            sb.append(str);
            C652010Pb2.LIZLLL(StringBuilderCache.release(sb));
        }
    }
}
