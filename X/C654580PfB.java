package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PfB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654580PfB {
    public final C650640PXf LIZ;
    public NestedScrollView LIZIZ;
    public ViewGroup LIZJ;
    public final ArrayList<InterfaceC656580PiP<?>> LIZLLL;

    public final NestedScrollView LIZIZ() {
        NestedScrollView nestedScrollView = this.LIZIZ;
        if (nestedScrollView != null) {
            return nestedScrollView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("previewContainer");
        return null;
    }

    public final void LIZ(C654560Pf9 p) {
        Intrinsics.checkNotNullParameter(p, "p");
        this.LIZLLL.add(p);
        ViewGroup viewGroup = this.LIZJ;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listContainer");
            viewGroup = null;
        }
        viewGroup.addView(p.LJI);
    }

    public C654580PfB(Context context, C650640PXf vm) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.LIZ = vm;
        this.LIZLLL = new ArrayList<>();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2021, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type androidx.core.widget.NestedScrollView");
        NestedScrollView nestedScrollView = (NestedScrollView) viewInflate;
        Intrinsics.checkNotNullParameter(nestedScrollView, "<set-?>");
        this.LIZIZ = nestedScrollView;
        LIZIZ().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: X.0PfF
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                View childAt;
                if (i2 == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view) && (childAt = this.LIZ.LIZIZ().getChildAt(0)) != null) {
                    if (this.LIZ.LIZIZ().getHeight() + i2 >= childAt.getHeight()) {
                        C654580PfB c654580PfB = this.LIZ;
                        c654580PfB.getClass();
                        ALogger.i("onScrollToEnd", "onScrollToEnd");
                        C650640PXf.Yk1(c654580PfB.LIZ, false, true, null, 4);
                    }
                }
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.kok);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.LIZJ = viewGroup;
    }
}
