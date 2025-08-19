package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i84, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234810i84 {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public List<String> LIZLLL;

    public final String LIZ() {
        List<String> list = this.LIZLLL;
        if (list == null) {
            return null;
        }
        Intrinsics.checkNotNull(list);
        if (list.isEmpty() || TextUtils.isEmpty(this.LIZ)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        List<String> list2 = this.LIZLLL;
        Intrinsics.checkNotNull(list2);
        sb.append(list2.get(0));
        String str = this.LIZ;
        Intrinsics.checkNotNull(str);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        boolean z;
        List<String> list = this.LIZLLL;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z || TextUtils.isEmpty(this.LIZIZ)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        List<String> list2 = this.LIZLLL;
        Intrinsics.checkNotNull(list2);
        sb.append(list2.get(0));
        String str = this.LIZIZ;
        Intrinsics.checkNotNull(str);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
