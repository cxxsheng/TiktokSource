package Y;

import X.C0M7I;
import X.RunnableC558050Lns;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.IMEditPreviewFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.ShootTogetherLaunchDialog;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.utils.WeakHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class ASListenerS0S0201000_13 extends RecyclerView.OnScrollListener {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        if (1 - this.$t != 0) {
            super.onScrollStateChanged(recyclerView, i);
        } else {
            onScrollStateChanged$0(this, recyclerView, i);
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

    public static final void onScrollStateChanged$0(ASListenerS0S0201000_13 aSListenerS0S0201000_13, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        aSListenerS0S0201000_13.i2 = i;
    }

    public ASListenerS0S0201000_13(RecyclerView recyclerView, IMEditPreviewFragment iMEditPreviewFragment, int i) {
        this.$t = i;
        this.l0 = recyclerView;
        this.l1 = iMEditPreviewFragment;
    }

    public ASListenerS0S0201000_13(ShootTogetherLaunchDialog shootTogetherLaunchDialog, final RecyclerView recyclerView, int i) {
        this.$t = i;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), shootTogetherLaunchDialog);
        QmiHandler.setName2(weakHandler, "ShootTogetherLaunchDialog$initView$2$2_<init>_handler");
        this.l0 = weakHandler;
        this.i2 = -1;
        this.l1 = new Runnable() { // from class: X.0Lns
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.i2 = -1;
                recyclerView.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0f, 0.0f, 0));
            }
        };
    }

    public static final void onScrolled$1(ASListenerS0S0201000_13 aSListenerS0S0201000_13, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        QmiHandler.removeCallbacks2((WeakHandler) aSListenerS0S0201000_13.l0, (RunnableC558050Lns) aSListenerS0S0201000_13.l1);
        if (aSListenerS0S0201000_13.i2 == 2) {
            ((WeakHandler) aSListenerS0S0201000_13.l0).postDelayed((RunnableC558050Lns) aSListenerS0S0201000_13.l1, 20L);
        }
    }

    public static final void onScrolled$0(ASListenerS0S0201000_13 aSListenerS0S0201000_13, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView.LayoutManager layoutManager = ((RecyclerView) aSListenerS0S0201000_13.l0).getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null && (numValueOf = Integer.valueOf(linearLayoutManager.findFirstVisibleItemPosition())) != null && numValueOf.intValue() != -1) {
            if (numValueOf.intValue() != aSListenerS0S0201000_13.i2) {
                aSListenerS0S0201000_13.i2 = numValueOf.intValue();
                FragmentActivity activity = ((IMEditPreviewFragment) aSListenerS0S0201000_13.l1).getActivity();
                if (activity != null) {
                    IMEditPreviewFragment iMEditPreviewFragment = (IMEditPreviewFragment) aSListenerS0S0201000_13.l1;
                    MediaModel mediaModelLLLLJI = iMEditPreviewFragment.JV().LLLLJI(aSListenerS0S0201000_13.i2);
                    if (mediaModelLLLLJI != null) {
                        C0M7I.LJFF(mediaModelLLLLJI, activity);
                    }
                    MediaModel mediaModelLLLLJI2 = iMEditPreviewFragment.JV().LLLLJI(aSListenerS0S0201000_13.i2 - 1);
                    if (mediaModelLLLLJI2 != null) {
                        C0M7I.LJFF(mediaModelLLLLJI2, activity);
                    }
                    MediaModel mediaModelLLLLJI3 = iMEditPreviewFragment.JV().LLLLJI(aSListenerS0S0201000_13.i2 + 1);
                    if (mediaModelLLLLJI3 != null) {
                        C0M7I.LJFF(mediaModelLLLLJI3, activity);
                    }
                }
            }
        }
    }
}
