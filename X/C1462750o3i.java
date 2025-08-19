package X;

import Y.ACListenerS2S0301000_4;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o3i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462750o3i extends RecyclerView.ViewHolder {
    public final InterfaceC1462830o3q a;
    public final HSImageView b;
    public final TextView c;
    public final View d;
    public final View e;
    public final View f;
    public final View g;

    public final void h2(C1462500o3J item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        if (item.n == 1) {
            layoutParams.width = UtilityKotlinExtentionsKt.LJIIJ(32);
            layoutParams.height = UtilityKotlinExtentionsKt.LJIIJ(32);
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = UtilityKotlinExtentionsKt.LJIIJ(4);
            }
        } else {
            layoutParams.height = UtilityKotlinExtentionsKt.LJIIJ(44);
            layoutParams.width = UtilityKotlinExtentionsKt.LJIIJ(44);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
        TextView nameView = this.c;
        HSImageView iconView = this.b;
        View redDotView = this.d;
        View doingAreaView = this.f;
        View boundAreaView = this.g;
        View actionView = this.e;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        InterfaceC1462830o3q interfaceC1462830o3q = this.a;
        int adapterPosition = getAdapterPosition();
        Intrinsics.checkNotNullParameter(nameView, "nameView");
        Intrinsics.checkNotNullParameter(iconView, "iconView");
        Intrinsics.checkNotNullParameter(redDotView, "redDotView");
        Intrinsics.checkNotNullParameter(doingAreaView, "doingAreaView");
        Intrinsics.checkNotNullParameter(boundAreaView, "boundAreaView");
        Intrinsics.checkNotNullParameter(actionView, "actionView");
        nameView.setText(item.LJIIIIZZ(true));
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
            nameView.setAlpha(0.64f);
            redDotView.setAlpha(0.0f);
        } else {
            iconView.setAlpha(1.0f);
            nameView.setAlpha(1.0f);
            redDotView.setAlpha(1.0f);
        }
        if (C1462740o3h.LIZ[item.b.ordinal()] == 1) {
            f = 0.5f;
        }
        actionView.setAlpha(f);
        if (item.y) {
            UtilityKotlinExtentionsKt.LJIJJLI(doingAreaView, true);
            UtilityKotlinExtentionsKt.LJIJJLI(redDotView, false);
            UtilityKotlinExtentionsKt.LJIJJLI(boundAreaView, false);
        } else if (item.z) {
            UtilityKotlinExtentionsKt.LJIJJLI(boundAreaView, true);
            UtilityKotlinExtentionsKt.LJIJJLI(doingAreaView, false);
            UtilityKotlinExtentionsKt.LJIJJLI(redDotView, false);
        } else if (item.LJIIJ()) {
            UtilityKotlinExtentionsKt.LJIJJLI(redDotView, true);
            UtilityKotlinExtentionsKt.LJIJJLI(doingAreaView, false);
            UtilityKotlinExtentionsKt.LJIJJLI(boundAreaView, false);
            String strLJII = item.LJII();
            if (strLJII != null && strLJII.length() > 0) {
                ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).getBroadcastDotManager().LJFF(strLJII);
            }
        } else {
            UtilityKotlinExtentionsKt.LJIJJLI(doingAreaView, false);
            UtilityKotlinExtentionsKt.LJIJJLI(redDotView, false);
            UtilityKotlinExtentionsKt.LJIJJLI(boundAreaView, false);
        }
        if (interfaceC1462830o3q != null) {
            interfaceC1462830o3q.LIZJ(itemView, item, adapterPosition);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(actionView, new ACListenerS2S0301000_4(adapterPosition, itemView, item, interfaceC1462830o3q, 31));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1462750o3i(View itemView, InterfaceC1462830o3q interfaceC1462830o3q) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = interfaceC1462830o3q;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ob2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.red_dot);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f_2_res_0x7f0a2d01);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bzz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        if (Intrinsics.areEqual(C1462820o3p.LIZ.getValue(), Boolean.TRUE)) {
            ViewCompat.setAccessibilityDelegate(textView, new AccessibilityDelegateCompat() { // from class: X.0Lwx
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(Button.class.getName());
                }
            });
        }
    }
}
