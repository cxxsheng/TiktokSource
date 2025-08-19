package Y;

import X.C1487130oh2;
import X.C658270Pl8;
import X.InterfaceC21106717by;
import X.RunnableC21106617bx;
import X.RunnableC21110317cY;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVISearchView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftCounterPageItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.EndScrollGiftVerticalPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.StartScrollGiftSearchPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.StartScrollGiftVerticalPanel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class ASListenerS0S0301000_43 extends RecyclerView.OnScrollListener {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS0S0301000_43(final RecyclerView recyclerView, GiftMVISearchView giftMVISearchView, int i) {
        this.$t = i;
        this.l2 = giftMVISearchView;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "GiftMVISearchView$onAttach$1$2_<init>_cancelHandler");
        this.l0 = transmitHandler;
        this.l1 = new Runnable() { // from class: X.17bx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.i3 = -1;
                recyclerView.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
        };
        this.i3 = -1;
    }

    public ASListenerS0S0301000_43(final RecyclerView recyclerView, GiftCounterPageItem giftCounterPageItem, int i) {
        this.$t = i;
        this.l2 = giftCounterPageItem;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "GiftCounterPageItem$recyclerView$1$1_<init>_cancelHandler");
        this.l0 = transmitHandler;
        this.l1 = new Runnable() { // from class: X.17cY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.i3 = -1;
                recyclerView.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
        };
        this.i3 = -1;
    }

    public static final void onScrollStateChanged$0(ASListenerS0S0301000_43 aSListenerS0S0301000_43, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        aSListenerS0S0301000_43.i3 = i;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ((TransmitHandler) aSListenerS0S0301000_43.l0).postDelayed((RunnableC21106617bx) aSListenerS0S0301000_43.l1, 20L);
                    return;
                }
                return;
            } else {
                if (((GiftMVISearchView) aSListenerS0S0301000_43.l2).LJIJJ > 0) {
                    ((InterfaceC21106717by) C658270Pl8.LIZ(InterfaceC21106717by.class)).requestBlockGc(((GiftMVISearchView) aSListenerS0S0301000_43.l2).LJIJJ);
                }
                C1487130oh2.LIZ("scroll", Boolean.FALSE);
                ((GiftMVISearchView) aSListenerS0S0301000_43.l2).LJIILJJIL(new StartScrollGiftSearchPanel());
                return;
            }
        }
        C1487130oh2.LIZ("scroll", Boolean.TRUE);
    }

    public static final void onScrollStateChanged$1(ASListenerS0S0301000_43 aSListenerS0S0301000_43, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        aSListenerS0S0301000_43.i3 = i;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ((TransmitHandler) aSListenerS0S0301000_43.l0).postDelayed((RunnableC21110317cY) aSListenerS0S0301000_43.l1, 20L);
                    return;
                }
                return;
            } else {
                if (((GiftCounterPageItem) aSListenerS0S0301000_43.l2).LJIILIIL > 0) {
                    ((InterfaceC21106717by) C658270Pl8.LIZ(InterfaceC21106717by.class)).requestBlockGc(((GiftCounterPageItem) aSListenerS0S0301000_43.l2).LJIILIIL);
                }
                C1487130oh2.LIZ("scroll", Boolean.TRUE);
                GiftCounterPageItem giftCounterPageItem = (GiftCounterPageItem) aSListenerS0S0301000_43.l2;
                giftCounterPageItem.LJIILJJIL(new StartScrollGiftVerticalPanel(giftCounterPageItem.LJIIIIZZ));
                return;
            }
        }
        GiftCounterPageItem giftCounterPageItem2 = (GiftCounterPageItem) aSListenerS0S0301000_43.l2;
        giftCounterPageItem2.LJIILJJIL(new EndScrollGiftVerticalPanel(giftCounterPageItem2.LJIIIIZZ));
        C1487130oh2.LIZ("scroll", Boolean.FALSE);
    }

    public static final void onScrolled$0(ASListenerS0S0301000_43 aSListenerS0S0301000_43, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        QmiHandler.removeCallbacks2((TransmitHandler) aSListenerS0S0301000_43.l0, (RunnableC21106617bx) aSListenerS0S0301000_43.l1);
        if (aSListenerS0S0301000_43.i3 == 2) {
            ((TransmitHandler) aSListenerS0S0301000_43.l0).postDelayed((RunnableC21106617bx) aSListenerS0S0301000_43.l1, 20L);
        }
        ((GiftMVISearchView) aSListenerS0S0301000_43.l2).LJIJI();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onScrolled$1(Y.ASListenerS0S0301000_43 r9, androidx.recyclerview.widget.RecyclerView r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ASListenerS0S0301000_43.onScrolled$1(Y.ASListenerS0S0301000_43, androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
