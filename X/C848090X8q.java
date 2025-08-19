package X;

import com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0X8q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848090X8q implements IDanmakuFilter {
    public final Set<String> LIZ;

    @Override // com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter
    public final int filterType() {
        return 2;
    }

    @Override // com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter
    public final boolean keepVisible() {
        return false;
    }

    public C848090X8q(Set<String> blockingWords) {
        Intrinsics.checkNotNullParameter(blockingWords, "blockingWords");
        this.LIZ = blockingWords;
    }

    @Override // com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter
    public final boolean predict(IDanmakuItem danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        if (danmaku.getWillExpire()) {
            Set<String> set = this.LIZ;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    if (StringsKt__StringsKt.contains$default(danmaku.getText(), (CharSequence) it.next(), false, 2, (Object) null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
