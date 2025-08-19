package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS7S1200000_13;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05bq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1429105bq extends AbstractC841160WsR {
    public final AppCompatImageView LJII;
    public final Lazy LJIIIIZZ;

    @Override // com.bytedance.dux.panel.header.BasicPanelHeader
    public final View LIZLLL() {
        View viewLJFF = LJFF();
        Intrinsics.checkNotNullExpressionValue(viewLJFF, "<get-rootView>(...)");
        return viewLJFF;
    }

    public final View LJFF() {
        return (View) this.LJIIIIZZ.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1429105bq(Context context, String str, ACListenerS7S1200000_13 aCListenerS7S1200000_13, ACListenerS40S0100000_2 aCListenerS40S0100000_2) {
        String str2;
        super(context, true, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS527S0200000_2(this, context, 52));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJFF(), R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJII = appCompatImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJFF(), R.id._485_res_0x7f0aca34);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJFF(), R.id._484_res_0x7f0aca33);
        if (Intrinsics.areEqual(str, "watch_later_finished_list")) {
            str2 = "最近看完";
        } else {
            str2 = "稍后再看";
        }
        textView.setText(str2);
        ViewExtensionsKt.expandTouchArea(appCompatImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, aCListenerS40S0100000_2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(aCListenerS7S1200000_13, 4397));
        final View viewLJFF = LJFF();
        Intrinsics.checkNotNullExpressionValue(viewLJFF, "<get-rootView>(...)");
        if (ViewCompat.isAttachedToWindow(viewLJFF)) {
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            View viewLJFF2 = LJFF();
            Intrinsics.checkNotNullExpressionValue(viewLJFF2, "access$getRootView(...)");
            ViewExtensionsKt.increaseHitAreaForViews(viewLJFF2, iRoundToInt, iRoundToInt, appCompatImageView);
            return;
        }
        viewLJFF.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.05br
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
