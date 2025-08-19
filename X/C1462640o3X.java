package X;

import Y.ACListenerS2S0301000_4;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o3X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462640o3X extends AbstractC1462760o3j<C1462500o3J> {
    public final InterfaceC1462830o3q a;
    public final TextView b;
    public final TextView c;
    public final HSImageView d;
    public final View e;
    public final View f;
    public final View g;
    public final View h;

    @Override // X.AbstractC1462760o3j
    public final void h2(C1462500o3J c1462500o3J) {
        C1462500o3J item = c1462500o3J;
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(item.f3369t);
        }
        TextView titleView = this.b;
        Intrinsics.checkNotNullExpressionValue(titleView, "titleView");
        HSImageView iconView = this.d;
        Intrinsics.checkNotNullExpressionValue(iconView, "iconView");
        View view = this.e;
        View view2 = this.g;
        View view3 = this.h;
        View view4 = this.f;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        InterfaceC1462830o3q interfaceC1462830o3q = this.a;
        int adapterPosition = getAdapterPosition();
        titleView.setText(item.LJIIIIZZ(false));
        GenericDraweeHierarchy hierarchy = iconView.getHierarchy();
        iconView.setActualImageResource(item.f6380m);
        hierarchy.setPlaceholderImage(item.f6380m);
        hierarchy.setFailureImage(item.f6380m);
        iconView.setHierarchy(hierarchy);
        if ((!item.i.isEmpty()) && item.i.get(0).length() > 0) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            pipelineDraweeControllerBuilder.setUri(Uri.parse(item.i.get(0)));
            iconView.setController(pipelineDraweeControllerBuilder.build());
        }
        float f = 1.0f;
        if (item.LJIIIZ()) {
            iconView.setAlpha(0.64f);
            titleView.setAlpha(0.64f);
            view.setAlpha(0.0f);
        } else {
            iconView.setAlpha(1.0f);
            titleView.setAlpha(1.0f);
            view.setAlpha(1.0f);
        }
        if (C1462730o3g.LIZ[item.b.ordinal()] == 1) {
            f = 0.5f;
        }
        view4.setAlpha(f);
        if (item.y) {
            UtilityKotlinExtentionsKt.LJIJJLI(view2, true);
            UtilityKotlinExtentionsKt.LJIJJLI(view, false);
            UtilityKotlinExtentionsKt.LJIJJLI(view3, false);
        } else if (item.z) {
            UtilityKotlinExtentionsKt.LJIJJLI(view3, true);
            UtilityKotlinExtentionsKt.LJIJJLI(view2, false);
            UtilityKotlinExtentionsKt.LJIJJLI(view, false);
        } else if (item.LJIIJ()) {
            UtilityKotlinExtentionsKt.LJIJJLI(view, true);
            UtilityKotlinExtentionsKt.LJIJJLI(view2, false);
            UtilityKotlinExtentionsKt.LJIJJLI(view3, false);
            String strLJII = item.LJII();
            if (strLJII != null && strLJII.length() > 0) {
                ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).getBroadcastDotManager().LJFF(strLJII);
            }
        } else {
            UtilityKotlinExtentionsKt.LJIJJLI(view2, false);
            UtilityKotlinExtentionsKt.LJIJJLI(view, false);
            UtilityKotlinExtentionsKt.LJIJJLI(view3, false);
        }
        if (interfaceC1462830o3q != null) {
            interfaceC1462830o3q.LIZJ(itemView, item, adapterPosition);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS2S0301000_4(adapterPosition, itemView, item, interfaceC1462830o3q, 32));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1462640o3X(View itemView, InterfaceC1462830o3q interfaceC1462830o3q) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = interfaceC1462830o3q;
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3pa_res_0x7f0ac0c5);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3pb_res_0x7f0ac0c6);
        this.d = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kz__res_0x7f0a4a8c);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.red_dot);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f_2_res_0x7f0a2d01);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bzz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }
}
