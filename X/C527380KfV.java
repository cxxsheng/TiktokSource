package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KfV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527380KfV {
    public final C527370KfU LIZ;

    public C527380KfV(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("danmaku_");
        sb.append(tag);
        this.LIZ = new C527370KfU(StringBuilderCache.release(sb));
    }
}
