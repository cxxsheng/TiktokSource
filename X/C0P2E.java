package X;

import com.bytedance.live.livelink.kmp.impl.extend.ExtendContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.type.SubtitleConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2E, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P2E implements C0P4F, C0P4R {
    public final ExtendContext LIZ;

    @Override // X.C0P4R
    public final ExtendContext LIZJ() {
        return this.LIZ;
    }

    @Override // X.C0P4F
    public final int LJLJLLL() {
        C0P9S.LIZ("SubtitleManager", "stopSubtitle");
        C0P20 c0p20LIZLLL = C642490P1w.LIZLLL(this);
        if (c0p20LIZLLL != null) {
            return c0p20LIZLLL.LJLJLLL();
        }
        return -1;
    }

    public C0P2E(ExtendContext extendContext) {
        Intrinsics.checkNotNullParameter(extendContext, "extendContext");
        this.LIZ = extendContext;
    }

    @Override // X.C0P4F
    public final int LJJLIL(SubtitleConfig subtitleConfig) {
        Intrinsics.checkNotNullParameter(subtitleConfig, "subtitleConfig");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startSubtitle with config: ");
        sb.append(subtitleConfig);
        C0P9S.LIZ("SubtitleManager", StringBuilderCache.release(sb));
        C0P20 c0p20LIZLLL = C642490P1w.LIZLLL(this);
        if (c0p20LIZLLL != null) {
            return c0p20LIZLLL.LJJLIL(subtitleConfig);
        }
        return -1;
    }
}
