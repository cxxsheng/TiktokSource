package X;

import com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X8s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C848110X8s implements IDanmakuFilter {
    public final Set<String> LIZ;

    @Override // com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter
    public int filterType() {
        return 16;
    }

    @Override // com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter
    public final boolean keepVisible() {
        return false;
    }

    public C848110X8s(Set<String> danmakuIds) {
        Intrinsics.checkNotNullParameter(danmakuIds, "danmakuIds");
        this.LIZ = danmakuIds;
    }

    @Override // com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter
    public final boolean predict(IDanmakuItem danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        if ((danmaku instanceof C0XAQ) && this.LIZ.contains(((C0XAQ) danmaku).LIZ())) {
            return true;
        }
        return false;
    }
}
