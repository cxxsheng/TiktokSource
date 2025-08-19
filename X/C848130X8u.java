package X;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X8u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848130X8u extends C848110X8s {
    @Override // X.C848110X8s, com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter
    public final int filterType() {
        return 64;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C848130X8u(Set<String> danmakuIds) {
        super(danmakuIds);
        Intrinsics.checkNotNullParameter(danmakuIds, "danmakuIds");
    }
}
