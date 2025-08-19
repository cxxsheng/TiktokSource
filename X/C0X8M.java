package X;

import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X8M, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X8M {
    public boolean LIZ = true;
    public Set<String> LIZIZ = SetsKt__SetsKt.emptySet();
    public final /* synthetic */ DanmakuConfig LIZJ;

    public final void LIZIZ(boolean z) {
        this.LIZ = z;
        this.LIZJ.LIZ();
    }

    public C0X8M(DanmakuConfig danmakuConfig) {
        this.LIZJ = danmakuConfig;
    }

    public final void LIZ(Set<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ = value;
        this.LIZJ.LIZ();
    }
}
