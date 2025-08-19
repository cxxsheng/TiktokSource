package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RU5, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RU5 extends C0RU3 {
    public final String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cancel_");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0RU5(String effectId, String cancelScene) {
        super(effectId);
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(cancelScene, "cancelScene");
        this.LIZIZ = cancelScene;
    }
}
