package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19By, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21541519By {
    public final ViewGroup LIZ;
    public final C1090680eNb LIZIZ;
    public C19C4 LIZJ;
    public View LIZLLL;
    public C1478305jm LJ;
    public Function1<? super List<? extends AdFeedbackTag>, Unit> LJFF;
    public Function0<Unit> LJI;
    public final C19C3 LJII;

    public final void LIZ() {
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null) {
            ViewExtensionsKt.makeGone(viewGroup);
        }
        ViewGroup viewGroup2 = this.LIZ;
        if (viewGroup2 != null) {
            View view = this.LIZLLL;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reasonRoot");
                view = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
        }
        LongPressPanelContext longPressPanelContext = this.LIZIZ.LIZIZ;
        C19C3 listener = this.LJII;
        longPressPanelContext.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        longPressPanelContext.LIZIZ.remove(listener);
        Function0<Unit> function0 = this.LJI;
        if (function0 != null) {
            function0.invoke();
        }
        this.LIZJ = C19C5.LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.19C3] */
    public C21541519By(ViewGroup viewGroup, C1090680eNb pUIManager) throws Throwable {
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        this.LIZ = viewGroup;
        this.LIZIZ = pUIManager;
        this.LIZJ = C19C5.LIZ;
        this.LJII = new InterfaceC1091250eOW() { // from class: X.19C3
            @Override // X.InterfaceC1091250eOW
            public final boolean LIZ() {
                C21541519By c21541519By = this.LIZ;
                if (c21541519By.LIZJ instanceof C19C0) {
                    c21541519By.LIZ();
                    return true;
                }
                return false;
            }
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(pUIManager.LIZIZ.LIZIZ()), R.layout.__res_0x7f0d0933, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.khu);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            CJPayViewExtensionsKt.setDebouncingOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS928S0100000_44(this, 117));
        }
        View view = this.LIZLLL;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reasonRoot");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.khv);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            CJPayViewExtensionsKt.setDebouncingOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS928S0100000_44(this, 118));
        }
        View view2 = this.LIZLLL;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reasonRoot");
            view2 = null;
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.khw);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(pUIManager.LIZIZ.LIZIZ()));
            this.LJ = new C1478305jm();
            recyclerView.setItemAnimator(null);
            recyclerView.setAdapter(this.LJ);
        }
    }
}
