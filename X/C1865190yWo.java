package X;

import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchCellModel;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.conversation.WorkBenchConversationFragment;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.mission.WorkBenchMissionFragment;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.mission.view.WorkBenchMissionFitPanel2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yWo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865190yWo extends FragmentStatePagerAdapter implements InterfaceC840330Wr6 {
    public final SparseArray<Pair<Integer, Fragment>> a;
    public int b;
    public final SparseArray<C1865200yWp> c;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // X.InterfaceC840330Wr6
    public final int LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return DuxUnitExtensionKt.LIZJ(context, 100);
    }

    @Override // X.InterfaceC840330Wr6
    public final int LJIILJJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return DuxUnitExtensionKt.LIZJ(context, 40);
    }

    @Override // X.InterfaceC840330Wr6
    public final void LJIL(int i) {
        C1865200yWp c1865200yWp = this.c.get(i);
        if (c1865200yWp != null) {
            c1865200yWp.LIZJ();
        }
    }

    @Override // X.InterfaceC840330Wr6
    public final void LJIIIIZZ(int i) {
        WorkBenchMissionFitPanel2 workBenchMissionFitPanel2;
        this.b = i;
        C1865200yWp c1865200yWp = this.c.get(i);
        if (c1865200yWp != null) {
            c1865200yWp.LIZIZ();
        }
        if (i != 0) {
            Fragment second = this.a.get(0).getSecond();
            if ((second instanceof WorkBenchMissionFragment) && (workBenchMissionFitPanel2 = ((WorkBenchMissionFragment) second).n) != null) {
                workBenchMissionFitPanel2.LIZJ();
            }
        }
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public final Fragment getItem(int i) {
        Fragment workBenchConversationFragment;
        Pair<Integer, Fragment> pair = this.a.get(i);
        if (pair == null || (workBenchConversationFragment = pair.getSecond()) == null) {
            Integer num = 2;
            workBenchConversationFragment = new WorkBenchConversationFragment();
            if (num != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("enter_card_type", num.intValue());
                workBenchConversationFragment.setArguments(bundle);
            }
        }
        return workBenchConversationFragment;
    }

    @Override // X.InterfaceC840330Wr6
    public final View LJIILLIIL(int i, Context context) {
        Integer first;
        boolean z;
        long jLongValue;
        Long unreadCnt;
        Intrinsics.checkNotNullParameter(context, "context");
        C1865200yWp c1865200yWp = this.c.get(i);
        if (c1865200yWp == null) {
            c1865200yWp = new C1865200yWp(context);
            this.c.put(i, c1865200yWp);
        }
        Pair<Integer, Fragment> pair = this.a.get(i);
        String title = null;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        if (i == this.b) {
            z = true;
        } else {
            z = false;
        }
        c1865200yWp.LJFF = first;
        WorkBenchCellModel workBenchCellModelLIZJ = C0KHD.LIZJ(first);
        c1865200yWp.LJ = workBenchCellModelLIZJ;
        DmtTextView dmtTextView = c1865200yWp.LIZIZ;
        if (workBenchCellModelLIZJ != null) {
            title = workBenchCellModelLIZJ.getTitle();
        }
        dmtTextView.setText(title);
        WorkBenchCellModel workBenchCellModel = c1865200yWp.LJ;
        if (workBenchCellModel != null && (unreadCnt = workBenchCellModel.getUnreadCnt()) != null) {
            jLongValue = unreadCnt.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue > 0) {
            c1865200yWp.LIZLLL.setVisibility(0);
            WorkBenchCellModel workBenchCellModel2 = c1865200yWp.LJ;
            if (workBenchCellModel2 != null && workBenchCellModel2.isMute()) {
                c1865200yWp.LIZLLL.setBadgeCount(0);
                c1865200yWp.LIZJ.setVisibility(0);
            } else {
                c1865200yWp.LIZLLL.setBadgeCount((int) jLongValue);
                c1865200yWp.LIZJ.setVisibility(8);
            }
            c1865200yWp.LJI = true;
        } else {
            c1865200yWp.LIZLLL.setVisibility(8);
            c1865200yWp.LIZJ.setVisibility(8);
            c1865200yWp.LJI = false;
        }
        if (z) {
            c1865200yWp.LIZIZ();
        } else {
            c1865200yWp.LIZJ();
        }
        return c1865200yWp.LIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1865190yWo(FragmentManager fm, SparseArray<Pair<Integer, Fragment>> data, int i) {
        super(fm, 1);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
        this.b = i;
        this.c = new SparseArray<>();
    }
}
