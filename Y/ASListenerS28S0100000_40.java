package Y;

import X.AnonymousClass1414;
import X.AnonymousClass1433;
import X.AnonymousClass1438;
import X.C1067640dmR;
import X.C143A;
import X.C149I;
import X.C149S;
import X.C20295314Mq;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.BackHotGuidePresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.TopDividerPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.groot.questionnaire.c2feed.C2FeedQuestionnaireComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.DynamicInsertComponent;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.DynamicInsertTriggerTiming;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class ASListenerS28S0100000_40 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
            case 2:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 1:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 3:
            case 4:
            case 5:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 6:
                onScrolled$2(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS28S0100000_40(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$1(ASListenerS28S0100000_40 aSListenerS28S0100000_40, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            ((C20295314Mq) aSListenerS28S0100000_40.l0).LLLFFI();
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS28S0100000_40 aSListenerS28S0100000_40, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ((DynamicInsertComponent) aSListenerS28S0100000_40.l0).LJJIJL(DynamicInsertTriggerTiming.SCROLL_FINISH);
        }
    }

    public static final void onScrollStateChanged$0(ASListenerS28S0100000_40 aSListenerS28S0100000_40, RecyclerView recyclerView, int i) {
        Context context;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 1 && (context = ((C149I) aSListenerS28S0100000_40.l0).LIZ.getContext()) != null) {
            C149S c149s = new C149S();
            c149s.LJ = "slide";
            C1067640dmR.LIZIZ(c149s, context, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    public static final void onScrollStateChanged$3(ASListenerS28S0100000_40 aSListenerS28S0100000_40, RecyclerView recyclerView, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C2FeedQuestionnaireComponent c2FeedQuestionnaireComponent = (C2FeedQuestionnaireComponent) aSListenerS28S0100000_40.l0;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        c2FeedQuestionnaireComponent.h = z;
        if (!z && c2FeedQuestionnaireComponent.i) {
            c2FeedQuestionnaireComponent.i = false;
            Aweme aweme = c2FeedQuestionnaireComponent.e;
            if (aweme != null) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    c2FeedQuestionnaireComponent.LJJIIJZLJL(aweme);
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS28S0100000_40 aSListenerS28S0100000_40, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            if (i == 1) {
                if (AnonymousClass1438.LIZJ) {
                    C143A c143a = ((AnonymousClass1433) aSListenerS28S0100000_40.l0).LIZJ;
                    if (c143a != null) {
                        c143a.hide();
                        return;
                    }
                    return;
                }
                Iterator<C143A> it = ((AnonymousClass1433) aSListenerS28S0100000_40.l0).LIZLLL.iterator();
                while (it.hasNext()) {
                    it.next().hide();
                }
                return;
            }
            return;
        }
        AnonymousClass1414.LIZ("onScrollStateChanged: SCROLL_STATE_IDLE");
        ((AnonymousClass1433) aSListenerS28S0100000_40.l0).LIZ();
    }

    public static final void onScrolled$1(ASListenerS28S0100000_40 aSListenerS28S0100000_40, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((BackHotGuidePresenter) aSListenerS28S0100000_40.l0).LLLFZ();
    }

    public static final void onScrolled$2(ASListenerS28S0100000_40 aSListenerS28S0100000_40, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 != 0) {
            DynamicInsertComponent dynamicInsertComponent = (DynamicInsertComponent) aSListenerS28S0100000_40.l0;
            if (dynamicInsertComponent.b) {
                dynamicInsertComponent.getClass();
            }
        }
    }

    public static final void onScrolled$0(ASListenerS28S0100000_40 aSListenerS28S0100000_40, RecyclerView recyclerView, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i2 == 0) {
            return;
        }
        View view = ((TopDividerPresenter) aSListenerS28S0100000_40.l0).h;
        RecyclerView recyclerView2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("divider");
            view = null;
        }
        RecyclerView recyclerView3 = ((TopDividerPresenter) aSListenerS28S0100000_40.l0).i;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView2 = recyclerView3;
        }
        if (recyclerView2.computeVerticalScrollOffset() < TopDividerPresenter.j) {
            z = true;
        } else {
            z = false;
        }
        ViewExtentionKt.LIZIZ(view, !z);
    }
}
