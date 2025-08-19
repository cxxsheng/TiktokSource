package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y9W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1850750y9W extends C1850730y9U {
    public static final /* synthetic */ int h = 0;
    public final View e;
    public final View f;
    public final View g;

    @Override // X.C1850730y9U
    public final void bind() {
        h2();
    }

    public final void h2() {
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChallengeViewHolder bind, challengeName is ");
        sb.append((String) null);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.itemView.getContext();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1850750y9W(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.user_name);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bed);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4mh_res_0x7f0ac6a0);
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4tn_res_0x7f0ac7c1);
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ojm);
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        C2030107qa.LIZ(itemView, null, Float.valueOf(106.0f));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C2030107qa.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Float.valueOf(56.0f), Float.valueOf(56.0f));
            IMViewExtKt.setTopMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext(), -4.0f));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            C2030107qa.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, Float.valueOf(64.0f), Float.valueOf(64.0f));
            IMViewExtKt.setTopMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getContext(), -4.0f));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            IMViewExtKt.setTopMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getContext(), -6.0f));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackground(SkinResourceManager.INSTANCE.getDotBackground(itemView.getContext(), R.drawable.im_bg_im_online_list_cell_dot_hint));
        }
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0y9c
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.register(this.a);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                EventBusWrapper.unregister(this.a);
            }
        });
    }
}
