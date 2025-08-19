package X;

import com.bytedance.android.livesdkapi.roomplayer.PlayerError;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectCallback;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectInitConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.videoarch.liveplayer.effect.VeLivePlayerVideoEffectManager;
import com.ss.videoarch.liveplayer.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0ZYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905700ZYf implements VeLivePlayerVideoEffectManager.VeLivePlayerVideoEffectCallback {
    public final /* synthetic */ Function1<String, Unit> LIZ;
    public final /* synthetic */ VideoEffectInitConfig LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C905700ZYf(Function1<? super String, Unit> function1, VideoEffectInitConfig videoEffectInitConfig) {
        this.LIZ = function1;
        this.LIZIZ = videoEffectInitConfig;
    }

    public final void LIZ(w wVar) {
        Function1<String, Unit> function1 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("effect setup callback, ");
        sb.append(wVar);
        function1.invoke(StringBuilderCache.release(sb));
        VideoEffectCallback videoEffectCallback = this.LIZIZ.LJIIIZ;
        if (videoEffectCallback != null) {
            videoEffectCallback.onResult(new PlayerError(wVar.LIZ, wVar.LIZIZ));
        }
    }
}
