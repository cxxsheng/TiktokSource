package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.model.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ueG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716050ueG extends RecyclerView.OnScrollListener implements Observer<C1716060ueH> {
    public final TransmitHandler a;
    public final List<Message> b;
    public final /* synthetic */ C1725140usv c;

    public C1716050ueG(C1725140usv c1725140usv) {
        this.c = c1725140usv;
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "InteractiveCommonLogic$CheckObserver_<init>_mHandler");
        this.a = transmitHandler;
        this.b = new ArrayList();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C1716060ueH event = (C1716060ueH) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((ArrayList) this.b).clear();
        ((ArrayList) this.b).addAll(event.LIZ);
        C1725140usv c1725140usv = this.c;
        if (c1725140usv.LJFF) {
            RunnableC1711550uX0 runnableC1711550uX0 = new RunnableC1711550uX0(c1725140usv, true, this.b);
            long jLIZJ = c1725140usv.LIZJ();
            QmiHandler.removeCallbacksAndMessages2(this.a, null);
            this.a.postDelayed(runnableC1711550uX0, jLIZJ);
            this.c.LJFF = false;
            return;
        }
        if (!c1725140usv.LJI) {
            return;
        }
        RunnableC1711550uX0 runnableC1711550uX02 = new RunnableC1711550uX0(c1725140usv, false, this.b);
        long jLIZJ2 = c1725140usv.LIZJ();
        QmiHandler.removeCallbacksAndMessages2(this.a, null);
        this.a.postDelayed(runnableC1711550uX02, jLIZJ2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            List<Message> list = this.b;
            C1725140usv c1725140usv = this.c;
            RunnableC1711550uX0 runnableC1711550uX0 = new RunnableC1711550uX0(c1725140usv, false, list);
            long j = c1725140usv.LJIIJ;
            QmiHandler.removeCallbacksAndMessages2(this.a, null);
            this.a.postDelayed(runnableC1711550uX0, j);
        }
    }
}
