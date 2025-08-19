package X;

import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* renamed from: X.1EOR, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EOR extends C1EOT {
    public final Random g;
    public final List<Integer> h;
    public final List<Integer> i;
    public final C1EOV j;
    public final /* synthetic */ C1EOQ k;

    @Override // X.C1EOT
    public final void reset() {
        super.reset();
        ((ArrayList) this.h).clear();
        ((ArrayList) this.i).clear();
        QmiHandler.removeCallbacksAndMessages2(this.j, null);
    }

    @Override // X.C1EOT
    public final void LLJJJJLIIL() {
        View viewFindViewByPosition = this.k.a.getLayoutManager().findViewByPosition(this.a);
        if (viewFindViewByPosition != null && viewFindViewByPosition.getBottom() > 0 && this.k.a.getParent() != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.k.d.getLayoutParams();
            marginLayoutParams.topMargin = viewFindViewByPosition.getTop() + ((View) this.k.a.getParent()).getPaddingTop();
            marginLayoutParams.rightMargin = (((((View) this.k.a.getParent()).getWidth() - viewFindViewByPosition.getLeft()) - viewFindViewByPosition.getWidth()) - this.k.a.getPaddingLeft()) + this.k.a.getPaddingRight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k.d, marginLayoutParams);
            return;
        }
        this.k.d.setVisibility(4);
        this.k.LJI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1EOR(C1EOQ c1eoq) {
        super(c1eoq);
        this.k = c1eoq;
        this.g = new Random();
        this.h = new ArrayList();
        this.i = new ArrayList();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1EOV
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    super.handleMessage(message);
                    C1EOR c1eor = this.r;
                    if (c1eor.k.h && c1eor.LLJJJJ(false) == -1) {
                        this.r.LLJJJJ(true);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "LiveFeedRoomPlayComponent$SmallPerspectiveWindowScrollListener_<init>_handler");
        this.j = (C1EOV) transmitHandler;
    }

    @Override // X.C1EOT
    public final int LLJJJJ(boolean z) {
        Room room;
        int childAdapterPosition;
        FeedItem feedItemLLLLLZIL;
        if (this.k.a == null) {
            return -1;
        }
        if (Lists.isEmpty(this.h) && Lists.isEmpty(this.h)) {
            RecyclerView.LayoutManager layoutManager = this.k.a.getLayoutManager();
            int childCount = layoutManager.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = layoutManager.getChildAt(i);
                if (layoutManager.isViewPartiallyVisible(childAt, true, true) && (feedItemLLLLLZIL = this.k.b.LLLLLZIL((childAdapterPosition = this.k.a.getChildAdapterPosition(childAt)))) != null && feedItemLLLLLZIL.type == 1) {
                    ((ArrayList) this.h).add(Integer.valueOf(childAdapterPosition));
                }
            }
        }
        if (Lists.isEmpty(this.i)) {
            ((ArrayList) this.i).addAll(this.h);
        }
        if (((ArrayList) this.i).contains(Integer.valueOf(this.a))) {
            ((ArrayList) this.i).remove(Integer.valueOf(this.a));
            if (z) {
                return this.a;
            }
        }
        while (((ArrayList) this.i).size() > 0) {
            Integer num = (Integer) ((ArrayList) this.i).remove(this.g.nextInt(((ArrayList) this.i).size()));
            FeedItem feedItemLLLLLZIL2 = this.f.b.LLLLLZIL(num.intValue());
            if (feedItemLLLLLZIL2 != null && feedItemLLLLLZIL2.type == 1 && (room = (Room) feedItemLLLLLZIL2.item) != null && room.getMosaicStatus() == 0 && !room.isLiveTypeAudio() && room.getStatus() == 2) {
                return num.intValue();
            }
        }
        return -1;
    }

    @Override // X.C1EOT, androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        ((ArrayList) this.h).clear();
        ((ArrayList) this.i).clear();
    }
}
