package X;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848120X8t extends C848100X8r {
    @Override // X.C848100X8r, com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter
    public final int filterType() {
        return 32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C848120X8t(Set<? extends CharSequence> filterTextSet) {
        super(filterTextSet);
        Intrinsics.checkNotNullParameter(filterTextSet, "filterTextSet");
    }
}
