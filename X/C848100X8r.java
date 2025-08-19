package X;

import com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C848100X8r implements IDanmakuFilter {
    public final Set<CharSequence> LIZ;

    @Override // com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter
    public int filterType() {
        return 8;
    }

    @Override // com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter
    public final boolean keepVisible() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C848100X8r(Set<? extends CharSequence> filterTextSet) {
        Intrinsics.checkNotNullParameter(filterTextSet, "filterTextSet");
        this.LIZ = filterTextSet;
    }

    @Override // com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter
    public final boolean predict(IDanmakuItem danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        if (danmaku instanceof C0XAQ) {
            C0XAQ c0xaq = (C0XAQ) danmaku;
            if (!c0xaq.LIZLLL() && c0xaq.LIZLLL && this.LIZ.contains(c0xaq.getText())) {
                return true;
            }
            return false;
        }
        return false;
    }
}
