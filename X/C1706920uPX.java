package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media.IMOnceViewMsgHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706920uPX {
    public Message LIZ;
    public List<Long> LIZIZ;
    public List<Long> LIZJ;
    public final ConcurrentLinkedDeque<IMUser> LIZLLL;

    public C1706920uPX() {
        this(null, null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1706920uPX)) {
            return false;
        }
        C1706920uPX c1706920uPX = (C1706920uPX) obj;
        return Intrinsics.areEqual(this.LIZ, c1706920uPX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1706920uPX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1706920uPX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1706920uPX.LIZLLL);
    }

    public final int hashCode() {
        Message message = this.LIZ;
        return ((((((message == null ? 0 : message.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelfMsgState(msg=");
        sb.append(this.LIZ);
        sb.append(", readerIdList=");
        sb.append(this.LIZIZ);
        sb.append(", allUserIdList=");
        sb.append(this.LIZJ);
        sb.append(", snapReaderUserList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ.size();
    }

    public final int LIZJ() {
        Message message = this.LIZ;
        if (message == null) {
            return 0;
        }
        if (C539450Kyy.LIZLLL(message)) {
            return IMOnceViewMsgHelper.LIZLLL(message);
        }
        return this.LIZIZ.size();
    }

    public final int LIZIZ() {
        if (CommonExtKt.LJJJI(this.LIZ)) {
            return 13;
        }
        Message message = this.LIZ;
        boolean z = false;
        if (message != null && C539450Kyy.LIZLLL(message)) {
            z = true;
        }
        if (z) {
            if (LIZJ() == LIZ()) {
                return 12;
            }
            if (LIZJ() != 0 && LIZJ() < LIZ()) {
                return 11;
            }
            if (LIZJ() == 0) {
                return -1;
            }
        }
        if (LIZJ() > 0 && LIZ() > 0 && LIZJ() == LIZ()) {
            return 12;
        }
        if (LIZJ() > 0 && LIZ() > 0 && LIZJ() < LIZ()) {
            return 11;
        }
        return -1;
    }

    public C1706920uPX(Message message, List readerIdList, List allUserIdList, int i) {
        message = (i & 1) != 0 ? null : message;
        readerIdList = (i & 2) != 0 ? new ArrayList() : readerIdList;
        allUserIdList = (i & 4) != 0 ? new ArrayList() : allUserIdList;
        ConcurrentLinkedDeque<IMUser> snapReaderUserList = (i & 8) != 0 ? new ConcurrentLinkedDeque<>() : null;
        Intrinsics.checkNotNullParameter(readerIdList, "readerIdList");
        Intrinsics.checkNotNullParameter(allUserIdList, "allUserIdList");
        Intrinsics.checkNotNullParameter(snapReaderUserList, "snapReaderUserList");
        this.LIZ = message;
        this.LIZIZ = readerIdList;
        this.LIZJ = allUserIdList;
        this.LIZLLL = snapReaderUserList;
    }
}
