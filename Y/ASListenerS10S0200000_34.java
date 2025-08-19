package Y;

import X.C1738000vDf;
import X.C1738050vDk;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListUI;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.view.ChatContentListFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.vm.ChatContentViewModel;
import com.ss.android.ugc.aweme.im.sdk.widget.AccessibilityTouchRecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ASListenerS10S0200000_34 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        if (3 - this.$t != 0) {
            super.onScrolled(recyclerView, i, i2);
        } else {
            onScrolled$0(this, recyclerView, i, i2);
        }
    }

    public ASListenerS10S0200000_34(ChatListUI chatListUI, int i) {
        this.$t = i;
        this.l1 = chatListUI;
    }

    public ASListenerS10S0200000_34(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onScrollStateChanged$2(ASListenerS10S0200000_34 aSListenerS10S0200000_34, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        Integer num = (Integer) aSListenerS10S0200000_34.l0;
        if ((num == null || num.intValue() != i) && i == 0) {
            ((ChatListUI) aSListenerS10S0200000_34.l1).getSessionInfo().setScrollTime(((ChatListUI) aSListenerS10S0200000_34.l1).getSessionInfo().getScrollTime() + 1);
        }
        aSListenerS10S0200000_34.l0 = Integer.valueOf(i);
    }

    public static final void onScrollStateChanged$0(ASListenerS10S0200000_34 aSListenerS10S0200000_34, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            if (i != 1) {
                if (!((C1738000vDf) aSListenerS10S0200000_34.l1).LIZLLL) {
                    ((FpsTracer) aSListenerS10S0200000_34.l0).start();
                    ((C1738000vDf) aSListenerS10S0200000_34.l1).LIZLLL = true;
                    return;
                }
                return;
            }
            if (((C1738000vDf) aSListenerS10S0200000_34.l1).LIZLLL) {
                return;
            }
            ((FpsTracer) aSListenerS10S0200000_34.l0).start();
            ((C1738000vDf) aSListenerS10S0200000_34.l1).LIZLLL = true;
            return;
        }
        ((FpsTracer) aSListenerS10S0200000_34.l0).stop();
        ((C1738000vDf) aSListenerS10S0200000_34.l1).LIZLLL = false;
    }

    public static final void onScrollStateChanged$1(ASListenerS10S0200000_34 aSListenerS10S0200000_34, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            if (i != 1) {
                if (!((C1738050vDk) aSListenerS10S0200000_34.l1).LIZIZ) {
                    ((FpsTracer) aSListenerS10S0200000_34.l0).start();
                    ((C1738050vDk) aSListenerS10S0200000_34.l1).LIZIZ = true;
                    return;
                }
                return;
            }
            if (((C1738050vDk) aSListenerS10S0200000_34.l1).LIZIZ) {
                return;
            }
            ((FpsTracer) aSListenerS10S0200000_34.l0).start();
            ((C1738050vDk) aSListenerS10S0200000_34.l1).LIZIZ = true;
            return;
        }
        ((FpsTracer) aSListenerS10S0200000_34.l0).stop();
        ((C1738050vDk) aSListenerS10S0200000_34.l1).LIZIZ = false;
    }

    public static final void onScrolled$0(ASListenerS10S0200000_34 aSListenerS10S0200000_34, RecyclerView recyclerView, int i, int i2) {
        ChatContentViewModel chatContentViewModelWV;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView.LayoutManager layoutManager = ((AccessibilityTouchRecyclerView) aSListenerS10S0200000_34.l0).getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.widget.WrapGridLayoutManager");
        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        if (i2 < 0) {
            List<Integer> list = ChatContentListFragment.l;
            if (iFindFirstVisibleItemPosition <= 3 && (chatContentViewModelWV = ((ChatContentListFragment) aSListenerS10S0200000_34.l1).wV()) != null && !chatContentViewModelWV.f10606t && chatContentViewModelWV.v) {
                chatContentViewModelWV.f10606t = true;
                chatContentViewModelWV.el1().LJ(chatContentViewModelWV.p);
            }
        }
    }
}
