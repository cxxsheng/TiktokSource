package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02xT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C798802xT {
    public final List<? extends Aweme> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C798802xT) && Intrinsics.areEqual(this.LIZ, ((C798802xT) obj).LIZ);
    }

    public final int hashCode() {
        List<? extends Aweme> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayletTabInsertAwemeEvent(list=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C798802xT(List<? extends Aweme> list) {
        this.LIZ = list;
    }
}
