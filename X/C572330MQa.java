package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C572330MQa extends RecyclerView.ViewHolder {
    public final View a;
    public final C0MQR b;
    public final FrameLayout c;
    public final ConstraintLayout d;
    public final DuxCheckBox e;
    public final DuxTextView f;
    public boolean g;

    public final void h2(C0MQN state) {
        InterfaceC572350MQc interfaceC572350MQcLIZIZ;
        InterfaceC572350MQc interfaceC572350MQcLIZIZ2;
        Intrinsics.checkNotNullParameter(state, "state");
        IMModuleTag iMModuleTag = IMModuleTag.PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" SectionHeaderViewHolder state: ");
        sb.append(state);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.a.setVisibility(0);
        C0MQR c0mqr = this.b;
        if (c0mqr != null) {
            interfaceC572350MQcLIZIZ = c0mqr.LIZIZ();
        } else {
            interfaceC572350MQcLIZIZ = null;
        }
        if (interfaceC572350MQcLIZIZ != null) {
            this.c.setVisibility(0);
            this.d.setVisibility(8);
            if (!this.g) {
                this.g = true;
                C0MQR c0mqr2 = this.b;
                if (c0mqr2 != null && (interfaceC572350MQcLIZIZ2 = c0mqr2.LIZIZ()) != null) {
                    Context context = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    View viewLIZ = interfaceC572350MQcLIZIZ2.LIZ(context, state);
                    if (viewLIZ != null) {
                        this.c.addView(viewLIZ);
                    }
                }
            }
        } else {
            this.c.setVisibility(8);
            this.d.setVisibility(0);
            this.f.setText(state.LIZIZ);
            this.f.setTextSize(0, PlatformAbility.LIZIZ.getFont().getFontMode().LIZ * UExKt.dp(13));
            if (state.LIZLLL.LIZ) {
                this.e.setVisibility(0);
                IMLog2.LJIIJ(IMModuleTag.CONTACT_PICKER, "bindData", null);
                this.e.setChecked(state.LIZJ);
                IMViewExtKt.LIZJ(this.f, UExKt.LIZIZ(6));
            } else {
                this.e.setVisibility(8);
                IMViewExtKt.LIZJ(this.f, 0);
            }
        }
        C0MQR c0mqr3 = this.b;
        if (c0mqr3 != null && c0mqr3.LIZLLL()) {
            this.a.setBackgroundResource(R.color.__res_0x7f060004);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C572330MQa(View itemView, C0MQR c0mqr) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        this.b = c0mqr;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fis);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ft8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.checkbox);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (DuxCheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }
}
