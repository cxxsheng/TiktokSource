package X;

import Y.ACListenerS61S0100000_24;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eB9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082960eB9 extends AbstractC1082970eBA {
    public final InterfaceC1083010eBE e;
    public final FrameLayout f;
    public final TextView g;

    @Override // X.AbstractC1082970eBA
    public final void h2() {
    }

    @Override // X.AbstractC1082970eBA
    public final void j2(boolean z) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1082960eB9(View itemView, InterfaceC1083010eBE interfaceC1083010eBE) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.e = interfaceC1083010eBE;
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k45);
        this.f = frameLayout;
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k47);
        if (frameLayout != null) {
            C1362860lSb.LIZIZ(0.75f, frameLayout);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS61S0100000_24(this, 136));
        }
    }

    @Override // X.AbstractC1082970eBA
    public final void i2(C1083310eBi contactItem, boolean z) {
        Intrinsics.checkNotNullParameter(contactItem, "contactItem");
        if (z && Intrinsics.areEqual(this.itemView.getTag(), Integer.valueOf(contactItem.a.hashCode()))) {
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.setBackgroundResource(R.drawable.__res_0x7f085f4e);
            }
            TextView textView = this.g;
            if (textView != null) {
                textView.setText(ResUtilKt.getString(R.string.__res_0x7f111b20));
            }
            TextView textView2 = this.g;
            if (textView2 != null) {
                textView2.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060156));
            }
            TextView textView3 = this.g;
            if (textView3 != null) {
                textView3.setBackgroundResource(R.drawable.__res_0x7f081302);
                return;
            }
            return;
        }
        FrameLayout frameLayout2 = this.f;
        if (frameLayout2 != null) {
            frameLayout2.setBackgroundResource(R.drawable.__res_0x7f085f4e);
        }
        TextView textView4 = this.g;
        if (textView4 != null) {
            textView4.setText(ResUtilKt.getString(R.string.__res_0x7f11811e));
        }
        TextView textView5 = this.g;
        if (textView5 != null) {
            textView5.setTextColor(ResUtilKt.getColor(R.color.ConstTextInverse));
        }
        TextView textView6 = this.g;
        if (textView6 == null) {
            return;
        }
        textView6.setBackgroundResource(R.drawable.__res_0x7f0812fc);
    }
}
