package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.browse.GuidePanelViewType;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04u6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1287504u6 {
    public final C1402430mUQ LIZ;
    public final GuidePanelViewType LIZIZ;
    public final Function3<View, C1402430mUQ, String, Unit> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1287504u6)) {
            return false;
        }
        C1287504u6 c1287504u6 = (C1287504u6) obj;
        return Intrinsics.areEqual(this.LIZ, c1287504u6.LIZ) && this.LIZIZ == c1287504u6.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1287504u6.LIZJ);
    }

    public final int hashCode() {
        C1402430mUQ c1402430mUQ = this.LIZ;
        int iHashCode = (c1402430mUQ == null ? 0 : c1402430mUQ.hashCode()) * 31;
        GuidePanelViewType guidePanelViewType = this.LIZIZ;
        int iHashCode2 = (iHashCode + (guidePanelViewType == null ? 0 : guidePanelViewType.hashCode())) * 31;
        Function3<View, C1402430mUQ, String, Unit> function3 = this.LIZJ;
        return iHashCode2 + (function3 != null ? function3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewMomentBrowseRecordGuideParams(momentModel=");
        sb.append(this.LIZ);
        sb.append(", panelType=");
        sb.append(this.LIZIZ);
        sb.append(", clickGoToSeeView=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1287504u6(C1402430mUQ c1402430mUQ, GuidePanelViewType guidePanelViewType, Function3<? super View, ? super C1402430mUQ, ? super String, Unit> function3) {
        this.LIZ = c1402430mUQ;
        this.LIZIZ = guidePanelViewType;
        this.LIZJ = function3;
    }
}
