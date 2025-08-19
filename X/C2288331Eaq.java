package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.LynxListEvent;
import com.lynx.tasm.fluency.FluencyTraceHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Eaq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2288331Eaq extends RecyclerView.OnScrollListener {
    public boolean a;
    public boolean b;
    public final EventEmitter c;
    public final RecyclerView d;
    public final LynxUI<?> e;
    public final int f;
    public long g;
    public int h;
    public FluencyTraceHelper i;

    public final void LLJJIJIL(int i) {
        if (!this.b) {
            return;
        }
        LynxListEvent lynxListEventCreateListEvent = LynxListEvent.createListEvent(this.e.getSign(), "scrollstatechange");
        lynxListEventCreateListEvent.setListScrollStateChangeParams(i, null);
        this.c.sendCustomEvent(lynxListEventCreateListEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.e.recognizeGesturere();
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    LLJJIJIL(3);
                    if (this.e.isEnableScrollMonitor()) {
                        this.e.getLynxContext().getLynxViewClient().onFling(new LynxViewClient.ScrollInfo(recyclerView, this.e.getTagName(), this.e.getScrollMonitorTag()));
                    }
                    this.e.notifyScrollStateChanged(2);
                    return;
                }
                return;
            }
            if (this.i == null) {
                this.i = new FluencyTraceHelper(this.e.getLynxContext(), "scroll", this.e.getScrollMonitorTag());
            }
            FluencyTraceHelper fluencyTraceHelper = this.i;
            Intrinsics.checkNotNull(fluencyTraceHelper);
            fluencyTraceHelper.start();
            LLJJIJIL(2);
            if (this.e.isEnableScrollMonitor()) {
                this.e.getLynxContext().getLynxViewClient().onScrollStart(new LynxViewClient.ScrollInfo(recyclerView, this.e.getTagName(), this.e.getScrollMonitorTag()));
            }
            this.e.notifyScrollStateChanged(1);
            return;
        }
        FluencyTraceHelper fluencyTraceHelper2 = this.i;
        if (fluencyTraceHelper2 != null) {
            Intrinsics.checkNotNull(fluencyTraceHelper2);
            fluencyTraceHelper2.stop();
        }
        LLJJIJIL(1);
        if (this.e.isEnableScrollMonitor()) {
            this.e.getLynxContext().getLynxViewClient().onScrollStop(new LynxViewClient.ScrollInfo(recyclerView, this.e.getTagName(), this.e.getScrollMonitorTag()));
        }
        this.e.notifyScrollStateChanged(0);
    }

    public C2288331Eaq(EventEmitter eventEmitter, GuessLikeRecyclerView recyclerView, LynxUI lynxUI) {
        Intrinsics.checkNotNullParameter(eventEmitter, "eventEmitter");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(lynxUI, "lynxUI");
        this.f = 100;
        this.c = eventEmitter;
        this.d = recyclerView;
        recyclerView.addOnScrollListener(this);
        this.e = lynxUI;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0 && i2 == 0) {
            return;
        }
        if (1 == this.d.getLayoutDirection()) {
            i3 = -i2;
        } else {
            i3 = i2;
        }
        this.h += i3;
        if (System.currentTimeMillis() - this.g > this.f) {
            int i4 = this.h;
            if (this.a) {
                LynxListEvent lynxListEventCreateListEvent = LynxListEvent.createListEvent(this.e.getSign(), "scroll");
                lynxListEventCreateListEvent.setScrollParams(i4, i4, i, i2, null);
                this.c.sendCustomEvent(lynxListEventCreateListEvent);
            }
            this.g = System.currentTimeMillis();
        }
    }
}
