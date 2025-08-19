package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeBusinessTabStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUP, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UUP implements State {
    public List<NoticeBusinessTabStruct> a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0UUP) && Intrinsics.areEqual(this.a, ((C0UUP) obj).a);
    }

    public final int hashCode() {
        List<NoticeBusinessTabStruct> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralNoticeTopBusinessTabState(businessSubTabList=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UUP() {
        this(null);
    }

    public C0UUP(List<NoticeBusinessTabStruct> list) {
        this.a = list;
    }
}
