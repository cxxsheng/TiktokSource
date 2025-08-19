package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q1H, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q1H implements C0Q1L {
    public final /* synthetic */ C0Q1G LIZ;

    public C0Q1H(C0Q1G c0q1g) {
        this.LIZ = c0q1g;
    }

    @Override // X.C0Q1L
    public final void onError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sticker download error: ");
        sb.append(e);
        ALogger.w("CommonLokiEffectManager", StringBuilderCache.release(sb));
    }

    @Override // X.C0Q1L
    public final void LIZIZ(Sticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.LIZ.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sticker download success: ");
        sb.append(sticker.getId());
        sb.append(", ");
        sb.append(sticker.getEffectId());
        ALogger.w("CommonLokiEffectManager", StringBuilderCache.release(sb));
    }
}
