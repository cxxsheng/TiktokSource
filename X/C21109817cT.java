package X;

import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new.GiftPreloadManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new.GiftPreloadResType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.EndScrollGiftVerticalPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.StartScrollGiftVerticalPanel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;

/* renamed from: X.17cT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21109817cT extends RecyclerView.OnScrollListener {
    public final TransmitHandler a;
    public final RunnableC21110417cZ b;
    public int c;
    public final /* synthetic */ AbstractC21109717cS<MVIState<?>> d;
    public final /* synthetic */ Ref.BooleanRef e;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.c = i;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.a.postDelayed(this.b, 20L);
                    return;
                }
                return;
            }
            IntRange intRange = new IntRange(0, 0);
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null && adapter.getItemCount() > 12) {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && layoutManager != null) {
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    intRange = new IntRange(linearLayoutManager.findFirstVisibleItemPosition(), linearLayoutManager.findLastVisibleItemPosition());
                } else {
                    intRange = new IntRange(-1, -1);
                }
            }
            HashMap<GiftPreloadResType, InterfaceC1650740swv<?>> map = GiftPreloadManager.LIZ;
            AbstractC21109717cS<MVIState<?>> abstractC21109717cS = this.d;
            GiftPreloadManager.LIZIZ(new C1649940svd(abstractC21109717cS.LJJI, abstractC21109717cS.LJIIJJI, intRange));
            AbstractC21109717cS<MVIState<?>> abstractC21109717cS2 = this.d;
            abstractC21109717cS2.LJJI = false;
            if (abstractC21109717cS2.LJIJI > 0) {
                ((InterfaceC21106717by) C658270Pl8.LIZ(InterfaceC21106717by.class)).requestBlockGc(this.d.LJIJI);
            }
            C1487130oh2.LIZ("scroll", Boolean.TRUE);
            AbstractC21109717cS<MVIState<?>> abstractC21109717cS3 = this.d;
            abstractC21109717cS3.LJIILJJIL(new StartScrollGiftVerticalPanel(abstractC21109717cS3.LJIIJJI));
            return;
        }
        this.e.element = true;
        AbstractC21109717cS<MVIState<?>> abstractC21109717cS4 = this.d;
        abstractC21109717cS4.LJIILJJIL(new EndScrollGiftVerticalPanel(abstractC21109717cS4.LJIIJJI));
        C1487130oh2.LIZ("scroll", Boolean.FALSE);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.17cZ] */
    public C21109817cT(final RecyclerView recyclerView, AbstractC21109717cS<MVIState<?>> abstractC21109717cS, Ref.BooleanRef booleanRef) {
        this.d = abstractC21109717cS;
        this.e = booleanRef;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "BaseGiftPagerItem$recyclerView$1$5_<init>_cancelHandler");
        this.a = transmitHandler;
        this.b = new Runnable() { // from class: X.17cZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.c = -1;
                recyclerView.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
        };
        this.c = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0143  */
    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onScrolled(androidx.recyclerview.widget.RecyclerView r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21109817cT.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
