package Y;

import X.C1G59;
import X.C769070TzS;
import X.C769960U2d;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.UnifyAdjustRangeUIScene;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes11.dex */
public class ASListenerS10S0100000_18 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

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
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 1:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 2:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 3:
                onScrolled$2(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS10S0100000_18(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$0(ASListenerS10S0100000_18 aSListenerS10S0100000_18, RecyclerView recyclerView, int i) {
        HashTagMentionEditText hashTagMentionEditText;
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0 && (hashTagMentionEditText = ((C769960U2d) aSListenerS10S0100000_18.l0).g.LIZIZ) != null) {
            hashTagMentionEditText.clearFocus();
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS10S0100000_18 aSListenerS10S0100000_18, RecyclerView recyclerView, int i) {
        int selectedTabPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int left = recyclerView.getLeft();
            int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
            Function3<Integer, Integer, Integer, Unit> function3 = ((InfiniTemplateListScene) aSListenerS10S0100000_18.l0).getUiActions().LJIIJ;
            StyleTabLayout styleTabLayout = ((InfiniTemplateListScene) aSListenerS10S0100000_18.l0).f;
            if (styleTabLayout != null) {
                selectedTabPosition = styleTabLayout.getSelectedTabPosition();
            } else {
                selectedTabPosition = 0;
            }
            function3.invoke(Integer.valueOf(selectedTabPosition), Integer.valueOf(left), Integer.valueOf(iFindFirstVisibleItemPosition));
            InfiniTemplateListScene infiniTemplateListScene = (InfiniTemplateListScene) aSListenerS10S0100000_18.l0;
            infiniTemplateListScene.v = false;
            infiniTemplateListScene.doTrace();
            return;
        }
        if (2 == i) {
            ((InfiniTemplateListScene) aSListenerS10S0100000_18.l0).v = true;
        } else {
            if (i != 1) {
                return;
            }
            ((InfiniTemplateListScene) aSListenerS10S0100000_18.l0).v = true;
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS10S0100000_18 aSListenerS10S0100000_18, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            if (i == 1) {
                ((UnifyAdjustRangeUIScene) aSListenerS10S0100000_18.l0).getClass();
                return;
            }
            return;
        }
        ((UnifyAdjustRangeUIScene) aSListenerS10S0100000_18.l0).getClass();
        UnifyAdjustRangeUIScene unifyAdjustRangeUIScene = (UnifyAdjustRangeUIScene) aSListenerS10S0100000_18.l0;
        unifyAdjustRangeUIScene.i = MathKt__MathJVMKt.roundToLong(unifyAdjustRangeUIScene.e / unifyAdjustRangeUIScene.f);
        ((UnifyAdjustRangeUIScene) aSListenerS10S0100000_18.l0).getUiActions().LIZLLL.invoke(Long.valueOf(((UnifyAdjustRangeUIScene) aSListenerS10S0100000_18.l0).i));
        ((UnifyAdjustRangeUIScene) aSListenerS10S0100000_18.l0).getUiActions().LIZ.invoke(Long.valueOf(((UnifyAdjustRangeUIScene) aSListenerS10S0100000_18.l0).g), Long.valueOf(((UnifyAdjustRangeUIScene) aSListenerS10S0100000_18.l0).g + r0.j));
    }

    public static final void onScrolled$1(ASListenerS10S0100000_18 aSListenerS10S0100000_18, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (!recyclerView.canScrollHorizontally(1)) {
            View view = ((InfiniTemplateListScene) aSListenerS10S0100000_18.l0).o;
            if (view != null) {
                view.setVisibility(4);
                return;
            }
            return;
        }
        View view2 = ((InfiniTemplateListScene) aSListenerS10S0100000_18.l0).o;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(0);
    }

    public static final void onScrolled$2(ASListenerS10S0100000_18 aSListenerS10S0100000_18, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        UnifyAdjustRangeUIScene unifyAdjustRangeUIScene = (UnifyAdjustRangeUIScene) aSListenerS10S0100000_18.l0;
        if (unifyAdjustRangeUIScene.d) {
            int i3 = unifyAdjustRangeUIScene.e + i;
            unifyAdjustRangeUIScene.e = i3;
            float f = unifyAdjustRangeUIScene.f;
            if (f != 0.0f) {
                long jRoundToLong = MathKt__MathJVMKt.roundToLong(i3 / f) - ((UnifyAdjustRangeUIScene) aSListenerS10S0100000_18.l0).l;
                C769070TzS c769070TzS = C769070TzS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UnifyAdjustRangeUIScene onScrolled: relativeResourceTime");
                sb.append(jRoundToLong);
                sb.append(" timeHeadOffsetTime");
                sb.append(((UnifyAdjustRangeUIScene) aSListenerS10S0100000_18.l0).g);
                sb.append(" startTimeInTrack ");
                sb.append(((UnifyAdjustRangeUIScene) aSListenerS10S0100000_18.l0).j);
                sb.append(", - currentScroll ");
                sb.append(((UnifyAdjustRangeUIScene) aSListenerS10S0100000_18.l0).i);
                C1G59.LIZJ(c769070TzS, StringBuilderCache.release(sb));
                Function2<Long, Long, Unit> function2 = ((UnifyAdjustRangeUIScene) aSListenerS10S0100000_18.l0).getUiActions().LIZ;
                Long lValueOf = Long.valueOf(((UnifyAdjustRangeUIScene) aSListenerS10S0100000_18.l0).g);
                UnifyAdjustRangeUIScene unifyAdjustRangeUIScene2 = (UnifyAdjustRangeUIScene) aSListenerS10S0100000_18.l0;
                function2.invoke(lValueOf, Long.valueOf(((unifyAdjustRangeUIScene2.g + unifyAdjustRangeUIScene2.j) + jRoundToLong) - unifyAdjustRangeUIScene2.i));
            }
        }
    }
}
