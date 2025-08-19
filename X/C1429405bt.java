package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05bt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1429405bt extends AbstractC841160WsR {
    public final AppCompatImageView LJII;
    public final Lazy LJIIIIZZ;

    @Override // com.bytedance.dux.panel.header.BasicPanelHeader
    public final View LIZLLL() {
        View viewLJFF = LJFF();
        Intrinsics.checkNotNullExpressionValue(viewLJFF, "<get-rootView>(...)");
        return viewLJFF;
    }

    @Override // com.bytedance.dux.panel.header.BasicPanelHeader
    public final View LJ() {
        View viewLJFF = LJFF();
        Intrinsics.checkNotNullExpressionValue(viewLJFF, "<get-rootView>(...)");
        return viewLJFF;
    }

    public final View LJFF() {
        return (View) this.LJIIIIZZ.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1429405bt(Context context, ACListenerS40S0100000_2 aCListenerS40S0100000_2) {
        super(context, false, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, 362));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJFF(), R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJII = appCompatImageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, aCListenerS40S0100000_2);
        final View viewLJFF = LJFF();
        Intrinsics.checkNotNullExpressionValue(viewLJFF, "<get-rootView>(...)");
        if (ViewCompat.isAttachedToWindow(viewLJFF)) {
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            View viewLJFF2 = LJFF();
            Intrinsics.checkNotNullExpressionValue(viewLJFF2, "access$getRootView(...)");
            ViewExtensionsKt.increaseHitAreaForViews(viewLJFF2, iRoundToInt, iRoundToInt, appCompatImageView);
            return;
        }
        viewLJFF.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.05bu
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                viewLJFF.removeOnAttachStateChangeListener(this);
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                View viewLJFF3 = this.LJFF();
                Intrinsics.checkNotNullExpressionValue(viewLJFF3, "access$getRootView(...)");
                ViewExtensionsKt.increaseHitAreaForViews(viewLJFF3, iRoundToInt2, iRoundToInt2, this.LJII);
            }
        });
    }
}
