package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.model.RequestSource;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0En0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379150En0 {
    public final UCTable LIZ;
    public final RequestSource LIZIZ;
    public final String LIZJ;

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append(',');
        sb.append(this.LIZ);
        sb.append(' ');
        sb.append(str);
        C379350EnK.LJFF(StringBuilderCache.release(sb));
    }

    public C379150En0(UCTable table, RequestSource requestSource, String syncId) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        Intrinsics.checkNotNullParameter(syncId, "syncId");
        this.LIZ = table;
        this.LIZIZ = requestSource;
        this.LIZJ = syncId;
    }
}
