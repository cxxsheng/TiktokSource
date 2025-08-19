package X;

import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.castscreen.padandpc.adapter.PadAndPcDeviceListAdapter;
import com.bytedance.android.livesdk.castscreen.utils.LivePadAndPcPlayUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07HC, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07HC extends AbstractC1673106a6 {
    public final ImageView b;
    public final TextView c;
    public final ImageView d;
    public final View e;
    public final /* synthetic */ PadAndPcDeviceListAdapter f;

    @Override // X.AbstractC1673106a6
    public final void h2(C07HE model) {
        Property<C07HE> propertyRS0;
        String name;
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = model;
        TextView textView = this.c;
        C07HE value = null;
        if (textView != null) {
            C07HG c07hg = model.LIZ;
            if (c07hg != null) {
                name = c07hg.getName();
            } else {
                name = null;
            }
            textView.setText(name);
        }
        C07HB c07hb = this.f.c;
        if (c07hb != null && (propertyRS0 = c07hb.RS0()) != null) {
            value = propertyRS0.getValue();
        }
        i2(value);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2(X.C07HE r5) {
        /*
            r4 = this;
            X.07HE r0 = r4.a
            r3 = 0
            if (r0 == 0) goto L5f
            X.07HG r2 = r0.LIZ
            if (r2 == 0) goto L5f
            r1 = 1
            if (r5 == 0) goto L5f
            X.07HG r0 = r5.LIZ
            if (r0 == 0) goto L5f
            boolean r0 = r2.LIZ(r0)
            if (r0 != r1) goto L5f
        L16:
            android.widget.ImageView r0 = r4.d
            if (r0 == 0) goto L21
            if (r1 != 0) goto L1e
            r3 = 8
        L1e:
            r0.setVisibility(r3)
        L21:
            android.widget.TextView r0 = r4.c
            if (r0 == 0) goto L28
            r0.setSelected(r1)
        L28:
            android.widget.ImageView r0 = r4.b
            if (r0 == 0) goto L2f
            r0.setSelected(r1)
        L2f:
            if (r1 != 0) goto L5a
            boolean r0 = com.bytedance.android.livesdk.castscreen.utils.LivePadAndPcPlayUtil.LJII()
            if (r0 == 0) goto L5a
            android.widget.ImageView r1 = r4.b
            com.bytedance.android.livesdk.castscreen.padandpc.adapter.PadAndPcDeviceListAdapter r0 = r4.f
            boolean r0 = r0.LLLLIL()
            if (r1 == 0) goto L4d
            if (r0 == 0) goto L5b
            r0 = 2131258041(0x7f086ab9, float:1.8132914E38)
        L46:
            android.graphics.drawable.Drawable r0 = X.C1621630sBy.LJIIJJI(r0)
            r1.setBackground(r0)
        L4d:
            android.widget.TextView r1 = r4.c
            if (r1 == 0) goto L5a
            com.bytedance.android.livesdk.castscreen.padandpc.adapter.PadAndPcDeviceListAdapter r0 = r4.f
            boolean r0 = r0.LLLLIL()
            com.bytedance.android.livesdk.castscreen.utils.LivePadAndPcPlayUtil.LJ(r1, r0)
        L5a:
            return
        L5b:
            r0 = 2131258040(0x7f086ab8, float:1.8132912E38)
            goto L46
        L5f:
            r1 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07HC.i2(X.07HE):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07HC(PadAndPcDeviceListAdapter padAndPcDeviceListAdapter, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f = padAndPcDeviceListAdapter;
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mhn);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1i3_res_0x7f0ab32b);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mhk);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._34f_res_0x7f0ac328);
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (LivePadAndPcPlayUtil.LJII()) {
            ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = UtilityKotlinExtentionsKt.LJIIJ(48);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS41S0100000_3(this, 101));
        C07HB c07hb = padAndPcDeviceListAdapter.c;
        if (c07hb != null) {
            RxUtilKt.LIZIZ(RxUtilKt.LJ(c07hb.RS0()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 176), 83)), padAndPcDeviceListAdapter.f);
        }
    }
}
