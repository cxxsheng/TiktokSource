package X;

import com.dragon.reader.lib.marking.MarkingHelper;
import com.dragon.reader.lib.marking.MarkingInfo;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Bhy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class RunnableC2216311Bhy implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ IDragonPage a;
    public final /* synthetic */ MarkingHelper b;

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.a.isOriginalPage()) {
            this.b.LJIIZILJ();
        }
        MarkingHelper markingHelper = this.b;
        markingHelper.LJIIJJI = 3;
        MarkingInfo markingInfo = markingHelper.LJIILLIIL;
        markingInfo.LJFF = markingHelper.LJIIIZ(markingInfo);
        MarkingHelper markingHelper2 = this.b;
        markingHelper2.LJIILL(markingHelper2.LJIIJJI);
    }

    public RunnableC2216311Bhy(MarkingHelper markingHelper, IDragonPage iDragonPage) {
        this.b = markingHelper;
        this.a = iDragonPage;
    }
}
