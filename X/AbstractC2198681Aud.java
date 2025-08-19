package X;

import X.AbstractC2198811Auq;
import X.AbstractC2198871Auw;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2198681Aud<HolderData extends AbstractC2198871Auw, Holder extends AbstractC2198811Auq> extends RecyclerView.Adapter<Holder> {
    public List<? extends HolderData> a = CollectionsKt__CollectionsKt.emptyList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        try {
            return this.a.get(i).LIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.rec155.bas240", "gitvty", "java/lang/Exception", ProfileManager.VERSION);
            IllegalStateException illegalStateException = new IllegalStateException("getItemViewType() failed in : ".concat(getClass().getName()));
            illegalStateException.initCause(e);
            throw illegalStateException;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        throw new IllegalAccessError("this method should not be invoked");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        AbstractC2198811Auq holder = (AbstractC2198811Auq) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        HolderData holderdata = this.a.get(i);
        if (payloads.isEmpty()) {
            holder.h2(holderdata);
        } else {
            holder.i2(holderdata, payloads);
        }
    }
}
