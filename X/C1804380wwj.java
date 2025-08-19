package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.NotImplementedError;

/* renamed from: X.0wwj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1804380wwj {
    public void LIZ(C301140BkT c301140BkT) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("default impl");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }
}
