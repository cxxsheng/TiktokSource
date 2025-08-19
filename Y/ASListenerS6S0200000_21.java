package Y;

import X.C0ZF9;
import X.C850710XIs;
import X.C860140Xhx;
import X.C883280YeB;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.LiveTabMultiColumnAutoPlayModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.MultiColumnModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.VideoTabMultiColumnModule;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.DualColumnAutoplaySpeedThreshold;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchTriggerLineConfigSettings;
import com.ss.android.ugc.aweme.search.api.business.OnScrollListenerOnce;
import com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class ASListenerS6S0200000_21 extends RecyclerView.OnScrollListener {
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
            case 3:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$4(this, recyclerView, i);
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
            case 2:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 3:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 4:
                onScrolled$3(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS6S0200000_21(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onScrollStateChanged$0(ASListenerS6S0200000_21 aSListenerS6S0200000_21, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$1(ASListenerS6S0200000_21 aSListenerS6S0200000_21, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$2(ASListenerS6S0200000_21 aSListenerS6S0200000_21, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$3(ASListenerS6S0200000_21 aSListenerS6S0200000_21, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ((GeneralFeedContainerCore) aSListenerS6S0200000_21.l0).p = false;
            C0ZF9 c0zf9 = (C0ZF9) aSListenerS6S0200000_21.l1;
            if (c0zf9 != null) {
                c0zf9.onStop();
            }
            ((GeneralFeedContainerCore) aSListenerS6S0200000_21.l0).LJJIFFI();
            ((GeneralFeedContainerCore) aSListenerS6S0200000_21.l0).LJJIIZI().removeOnScrollListener(aSListenerS6S0200000_21);
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS6S0200000_21 aSListenerS6S0200000_21, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((OnScrollListenerOnce) aSListenerS6S0200000_21.l0).onScrollStateChanged(i);
        if (((OnScrollListenerOnce) aSListenerS6S0200000_21.l0).shouldRemove(i)) {
            ((RecyclerView) aSListenerS6S0200000_21.l1).removeOnScrollListener(aSListenerS6S0200000_21);
        }
    }

    public static final void onScrolled$3(ASListenerS6S0200000_21 aSListenerS6S0200000_21, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((OnScrollListenerOnce) aSListenerS6S0200000_21.l0).onScrolled(i, i2);
    }

    public static final void onScrolled$0(ASListenerS6S0200000_21 aSListenerS6S0200000_21, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if ((!SearchIterationCodeSettings.LIZIZ("fix_search_stagger_auto_play_slip_jump")) && ((LiveTabMultiColumnAutoPlayModule) aSListenerS6S0200000_21.l0).e != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LiveTabMultiColumnAutoPlayModule liveTabMultiColumnAutoPlayModule = (LiveTabMultiColumnAutoPlayModule) aSListenerS6S0200000_21.l0;
            if (jCurrentTimeMillis - liveTabMultiColumnAutoPlayModule.g > 100) {
                liveTabMultiColumnAutoPlayModule.g = System.currentTimeMillis();
                Rect rect = new Rect();
                View view = (View) aSListenerS6S0200000_21.l1;
                if (view != null) {
                    view.getGlobalVisibleRect(rect);
                }
                C883280YeB c883280YeB = ((LiveTabMultiColumnAutoPlayModule) aSListenerS6S0200000_21.l0).e;
                if (c883280YeB != null) {
                    c883280YeB.P = rect.top;
                    c883280YeB.f2620O = (int) C850710XIs.LIZIZ(8);
                }
            }
        }
        C883280YeB c883280YeB2 = ((LiveTabMultiColumnAutoPlayModule) aSListenerS6S0200000_21.l0).e;
        if (c883280YeB2 != null) {
            c883280YeB2.LJJIII(i2, false);
        }
        ((LiveTabMultiColumnAutoPlayModule) aSListenerS6S0200000_21.l0).getClass();
        if (DualColumnAutoplaySpeedThreshold.LIZ() > 0 && ((LiveTabMultiColumnAutoPlayModule) aSListenerS6S0200000_21.l0).e != null) {
            Math.abs(i2);
            DualColumnAutoplaySpeedThreshold.LIZ();
        }
    }

    public static final void onScrolled$1(ASListenerS6S0200000_21 aSListenerS6S0200000_21, RecyclerView recyclerView, int i, int i2) {
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if ((!SearchIterationCodeSettings.LIZIZ("fix_search_stagger_auto_play_slip_jump")) && ((MultiColumnModule) aSListenerS6S0200000_21.l0).n != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            MultiColumnModule multiColumnModule = (MultiColumnModule) aSListenerS6S0200000_21.l0;
            if (jCurrentTimeMillis - multiColumnModule.e > 100) {
                multiColumnModule.e = System.currentTimeMillis();
                Rect rect = new Rect();
                View view = (View) aSListenerS6S0200000_21.l1;
                if (view != null) {
                    view.getGlobalVisibleRect(rect);
                }
                C883280YeB c883280YeB = ((MultiColumnModule) aSListenerS6S0200000_21.l0).n;
                if (c883280YeB != null) {
                    c883280YeB.P = rect.top;
                    if (C860140Xhx.LIZ()) {
                        View view2 = (View) aSListenerS6S0200000_21.l1;
                        if (view2 != null) {
                            iLIZIZ = view2.getPaddingTop();
                        } else {
                            iLIZIZ = 0;
                        }
                    } else {
                        iLIZIZ = (int) C850710XIs.LIZIZ(SearchTriggerLineConfigSettings.LIZ().getTopPadding());
                    }
                    c883280YeB.f2620O = iLIZIZ;
                }
            }
        }
        C883280YeB c883280YeB2 = ((MultiColumnModule) aSListenerS6S0200000_21.l0).n;
        if (c883280YeB2 != null) {
            c883280YeB2.LJJIII(i2, false);
        }
        ((MultiColumnModule) aSListenerS6S0200000_21.l0).getClass();
        if (DualColumnAutoplaySpeedThreshold.LIZ() > 0 && ((MultiColumnModule) aSListenerS6S0200000_21.l0).n != null) {
            Math.abs(i2);
            DualColumnAutoplaySpeedThreshold.LIZ();
        }
    }

    public static final void onScrolled$2(ASListenerS6S0200000_21 aSListenerS6S0200000_21, RecyclerView recyclerView, int i, int i2) {
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if ((!SearchIterationCodeSettings.LIZIZ("fix_search_stagger_auto_play_slip_jump")) && ((VideoTabMultiColumnModule) aSListenerS6S0200000_21.l0).e != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            VideoTabMultiColumnModule videoTabMultiColumnModule = (VideoTabMultiColumnModule) aSListenerS6S0200000_21.l0;
            if (jCurrentTimeMillis - videoTabMultiColumnModule.g > 100) {
                videoTabMultiColumnModule.g = System.currentTimeMillis();
                Rect rect = new Rect();
                View view = (View) aSListenerS6S0200000_21.l1;
                if (view != null) {
                    view.getGlobalVisibleRect(rect);
                }
                C883280YeB c883280YeB = ((VideoTabMultiColumnModule) aSListenerS6S0200000_21.l0).e;
                if (c883280YeB != null) {
                    c883280YeB.P = rect.top;
                    if (C860140Xhx.LIZ()) {
                        View view2 = (View) aSListenerS6S0200000_21.l1;
                        if (view2 != null) {
                            iLIZIZ = view2.getPaddingTop();
                        } else {
                            iLIZIZ = 0;
                        }
                    } else {
                        iLIZIZ = (int) C850710XIs.LIZIZ(SearchTriggerLineConfigSettings.LIZ().getTopPadding());
                    }
                    c883280YeB.f2620O = iLIZIZ;
                }
            }
        }
        C883280YeB c883280YeB2 = ((VideoTabMultiColumnModule) aSListenerS6S0200000_21.l0).e;
        if (c883280YeB2 != null) {
            c883280YeB2.LJJIII(i2, false);
        }
        ((VideoTabMultiColumnModule) aSListenerS6S0200000_21.l0).getClass();
        if (DualColumnAutoplaySpeedThreshold.LIZ() > 0 && ((VideoTabMultiColumnModule) aSListenerS6S0200000_21.l0).e != null) {
            Math.abs(i2);
            DualColumnAutoplaySpeedThreshold.LIZ();
        }
    }
}
