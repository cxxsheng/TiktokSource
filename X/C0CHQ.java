package X;

import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CHQ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CHQ {
    public final List<ILinkPlayerInfoBridge> LIZ;
    public final long LIZIZ;
    public final IWaitingListUser LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WaitingListMergeData(waitingList=");
        sb.append(this.LIZ);
        sb.append(", totalCount=");
        sb.append(this.LIZIZ);
        sb.append(", waitingUser=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        List<ILinkPlayerInfoBridge> list = this.LIZ;
        int iHashCode2 = 0;
        if (list != null) {
            iHashCode = list.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = ((int) ((iHashCode * 37) + this.LIZIZ)) * 37;
        IWaitingListUser iWaitingListUser = this.LIZJ;
        if (iWaitingListUser != null) {
            iHashCode2 = iWaitingListUser.hashCode();
        }
        return i + iHashCode2;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C0CHQ.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.datamerge.entity.WaitingListMergeData");
        C0CHQ c0chq = (C0CHQ) obj;
        List<ILinkPlayerInfoBridge> list = this.LIZ;
        if (list != null ? !list.equals(c0chq.LIZ) || this.LIZIZ != c0chq.LIZIZ || this.LIZJ != null || c0chq.LIZJ != null : c0chq.LIZ != null) {
            IWaitingListUser iWaitingListUser = this.LIZJ;
            if (iWaitingListUser == null || !iWaitingListUser.equals(c0chq.LIZJ)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0CHQ(List<? extends ILinkPlayerInfoBridge> list, long j, IWaitingListUser iWaitingListUser) {
        this.LIZ = list;
        this.LIZIZ = j;
        this.LIZJ = iWaitingListUser;
    }
}
