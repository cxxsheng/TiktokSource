package X;

import Y.ACListenerS42S0100000_4;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.PublishBtnStyle;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.manager.BelowPublishBtnManager;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.manager.RightPublishBtnManager;
import com.ss.android.ugc.aweme.emoji.utils.TouchAnimationUtils;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0dam, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060410dam {
    public final Map<PublishBtnStyle, ? extends AbstractC1060450daq> LIZ;

    public C1060410dam(final C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(PublishBtnStyle.LANDSCAPE_STYLE, new AbstractC1060450daq(inputContext) { // from class: X.0dan
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(inputContext);
                Intrinsics.checkNotNullParameter(inputContext, "inputContext");
            }

            @Override // X.AbstractC1060450daq
            public final void LIZJ(boolean z, boolean z2) {
                TextView textView = this.LIZIZ;
                if (textView != null) {
                    textView.setEnabled(z);
                }
                ViewGroup viewGroup = this.LIZJ;
                if (viewGroup != null) {
                    viewGroup.setEnabled(z);
                }
                TextView textView2 = this.LIZIZ;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
            }

            @Override // X.AbstractC1060450daq
            public final void LIZ(View rootView, StateViewModel<?> viewModel) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                super.LIZ(rootView, viewModel);
                this.LIZIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ebz);
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ebv);
                this.LIZJ = viewGroup;
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS42S0100000_4(viewModel, 193));
                }
                TouchAnimationUtils.LIZIZ(0.5f, this.LIZJ);
                ViewGroup viewGroup2 = this.LIZJ;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
            }
        }), TuplesKt.to(PublishBtnStyle.BELOW_EDITOR_STYLE, new BelowPublishBtnManager(inputContext)), TuplesKt.to(PublishBtnStyle.RIGHT_STYLE, new RightPublishBtnManager(inputContext)), TuplesKt.to(PublishBtnStyle.EVALUATION_WIDER_STYLE, new BelowPublishBtnManager(inputContext) { // from class: X.0dap
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(inputContext);
                Intrinsics.checkNotNullParameter(inputContext, "inputContext");
            }

            @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.manager.BelowPublishBtnManager
            public final TextView LIZLLL(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                TextView textViewLIZLLL = super.LIZLLL(rootView);
                textViewLIZLLL.setWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 156, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                Intrinsics.checkNotNull(textViewLIZLLL);
                return textViewLIZLLL;
            }
        }), TuplesKt.to(PublishBtnStyle.EVALUATION_TOP_RIGHT_STYLE, new BelowPublishBtnManager(inputContext) { // from class: X.0dar
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(inputContext);
                Intrinsics.checkNotNullParameter(inputContext, "inputContext");
            }

            @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.manager.BelowPublishBtnManager
            public final TextView LIZLLL(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hzj);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                return (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }

            @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.manager.BelowPublishBtnManager
            public final ViewGroup LJ(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.hzk);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }
        }));
    }
}
