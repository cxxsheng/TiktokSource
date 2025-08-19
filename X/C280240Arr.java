package X;

import android.util.SparseBooleanArray;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.livelite.LiveLiteFragment;
import com.bytedance.android.livelite.LiveVerticalViewPager;
import com.bytedance.android.livelite.event.LiveLiteEvent;
import com.bytedance.android.livelite.room.LiveLiteRoomListProvider;
import com.bytedance.android.livelite.utils.ALogger;
import com.bytedance.android.livelite.view.LiveLiteCoverView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Iterator;

/* renamed from: X.0Arr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280240Arr implements ViewPager.OnPageChangeListener {
    public int a;
    public LiveLiteCoverView c;
    public final /* synthetic */ LiveLiteFragment e;
    public int b = -1;
    public final SparseBooleanArray d = new SparseBooleanArray();

    public C280240Arr(LiveLiteFragment liveLiteFragment) {
        this.e = liveLiteFragment;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        this.b = i;
        if (this.a == 0) {
            LIZIZ(i, this.e.zV(i));
        }
    }

    public final void LIZJ(int i) {
        C280460AsD c280460AsD = this.e.h;
        if (c280460AsD == null) {
            return;
        }
        int count = c280460AsD.getCount();
        if (i < 0 || i >= count || this.e.zV(i) == null || this.d.get(i)) {
            return;
        }
        this.d.put(i, true);
        ALogger.LIZJ("LiveLiteFragment", "pullStream(false)");
        this.e.FV(i, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        LiveLiteFragment liveLiteFragment;
        LiveVerticalViewPager liveVerticalViewPager;
        C280460AsD c280460AsD;
        this.a = i;
        if (i == 0 && (liveVerticalViewPager = (liveLiteFragment = this.e).f) != null) {
            LiveLiteCoverView liveLiteCoverViewXV = liveLiteFragment.xV();
            if (liveLiteCoverViewXV != null && (c280460AsD = this.e.h) != null && !c280460AsD.c.isEmpty()) {
                Iterator it = c280460AsD.c.keySet().iterator();
                while (it.hasNext()) {
                    LiveLiteCoverView liveLiteCoverView = (LiveLiteCoverView) c280460AsD.c.get(it.next());
                    if (liveLiteCoverView != null && liveLiteCoverView != liveLiteCoverViewXV) {
                        liveLiteCoverView.LJIILIIL();
                    }
                }
            }
            this.d.clear();
            this.d.put(liveVerticalViewPager.getCurrentItem(), true);
        }
    }

    public final void LIZIZ(int i, LiveLiteCoverView liveLiteCoverView) {
        LiveLiteCoverView liveLiteCoverView2;
        Room room;
        if (liveLiteCoverView != null && liveLiteCoverView != (liveLiteCoverView2 = this.c)) {
            if (liveLiteCoverView2 != null) {
                liveLiteCoverView2.LJIIIZ();
            }
            LiveLiteRoomListProvider liveLiteRoomListProvider = this.e.j;
            if (liveLiteRoomListProvider != null && i >= 0 && i < liveLiteRoomListProvider.LJ.size()) {
                room = liveLiteRoomListProvider.LIZLLL.get(i);
            } else {
                room = null;
            }
            if (room != null) {
                liveLiteCoverView.getMRoomArgs().putString("action_type", "draw");
                LiveLiteEvent liveLiteEvent = LiveLiteEvent.LIZ;
                liveLiteEvent.LJFF(liveLiteCoverView.getMRoomArgs(), room, this.e.o);
                liveLiteEvent.LJII(liveLiteCoverView.getMRoomArgs(), room, this.e.o);
            }
            if (liveLiteCoverView.LJII()) {
                ALogger.LIZJ("LiveLiteFragment", "doChangePage onShow");
                liveLiteCoverView.LJIIIIZZ();
            } else {
                ALogger.LIZJ("LiveLiteFragment", "doChangePage pullStream(true)");
                this.e.FV(i, true);
            }
            this.c = liveLiteCoverView;
            this.b = -1;
            this.e.tryLoadMore();
        }
    }

    public final boolean LIZ(float f, int i, boolean z) {
        C280460AsD c280460AsD = this.e.h;
        if (c280460AsD == null) {
            return false;
        }
        int count = c280460AsD.getCount();
        if (i < 0 || i >= count || this.e.zV(i) == null || this.d.get(i)) {
            return false;
        }
        if (z) {
            if (f > 0.05f) {
                return true;
            }
        } else if (f < 0.95f) {
            return true;
        }
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        LiveVerticalViewPager liveVerticalViewPager = this.e.f;
        if (liveVerticalViewPager == null) {
            return;
        }
        int currentItem = liveVerticalViewPager.getCurrentItem();
        this.d.put(currentItem, true);
        if (i == currentItem) {
            int i3 = i + 1;
            if (LIZ(f, i3, true)) {
                LIZJ(i3);
            }
        } else if (i == currentItem - 1 && LIZ(f, i, false)) {
            LIZJ(i);
        }
        if (i == this.b && f < 1.0E-10f) {
            LIZIZ(i, this.e.zV(i));
        }
    }
}
