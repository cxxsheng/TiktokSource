package X;

import android.util.Range;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.play.INearbyC2PlayStateListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0biI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC988190biI extends AbstractC988210biK<C2ItemViewHolder> {
    public final InterfaceC988160biF d;

    public AbstractC988190biI(InterfaceC988160biF interfaceC988160biF, INearbyC2PlayStateListener iNearbyC2PlayStateListener) {
        this.d = interfaceC988160biF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardDisplayRange(Range<Float> range, C2ItemViewHolder holder) {
        InterfaceC988160biF interfaceC988160biF;
        InterfaceC988160biF interfaceC988160biF2;
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(holder, "holder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardDisplayRange : ");
        sb.append(range);
        sb.append(" ; position: ");
        sb.append(holder.getAdapterPosition());
        CrashlyticsWrapper.log("BaseNearbyC2Card", StringBuilderCache.release(sb));
        if (holder instanceof AbstractC988070bi6) {
            InterfaceC997150bwk interfaceC997150bwkLLJILJILJ = ((AbstractC988070bi6) holder).LLJILJILJ();
            if (interfaceC997150bwkLLJILJILJ != null && (interfaceC988160biF2 = this.d) != null) {
                interfaceC988160biF2.LIZJ(interfaceC997150bwkLLJILJILJ, range);
                return;
            }
            return;
        }
        if (!(holder instanceof InterfaceC990540bm5) || (interfaceC988160biF = this.d) == null) {
            return;
        }
        interfaceC988160biF.LIZJ((InterfaceC990540bm5) holder, range);
    }
}
