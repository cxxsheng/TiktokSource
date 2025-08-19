package X;

import Y.AActionS571S0100000_3;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.castscreen.padandpc.adapter.PadAndPcDeviceListAdapter;
import com.bytedance.android.livesdk.castscreen.utils.LivePadAndPcPlayUtil;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposables;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07HD, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07HD extends AbstractC1673106a6 {
    public final ImageView b;
    public final LottieAnimationView c;
    public final TextView d;
    public final View e;
    public final /* synthetic */ PadAndPcDeviceListAdapter f;

    @Override // X.AbstractC1673106a6
    public final void h2(C07HE model) {
        Property<C07HE> propertyRS0;
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = model;
        TextView textView = this.d;
        C07HE value = null;
        if (textView != null) {
            C2517009mv c2517009mv = model.LIZIZ;
            if (c2517009mv != null) {
                str = c2517009mv.c;
            } else {
                str = null;
            }
            textView.setText(str);
        }
        C07HB c07hb = this.f.c;
        if (c07hb != null && (propertyRS0 = c07hb.RS0()) != null) {
            value = propertyRS0.getValue();
        }
        i2(value);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2(X.C07HE r8) {
        /*
            r7 = this;
            X.07HE r0 = r7.a
            r6 = 0
            if (r0 == 0) goto L85
            X.09mv r0 = r0.LIZIZ
            if (r0 == 0) goto L85
            java.lang.Long r0 = r0.b
            if (r0 == 0) goto L85
            long r4 = r0.longValue()
            r3 = 1
            if (r8 == 0) goto L85
            X.09mv r0 = r8.LIZIZ
            if (r0 == 0) goto L85
            java.lang.Long r0 = r0.b
            if (r0 == 0) goto L85
            long r1 = r0.longValue()
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 != 0) goto L85
        L24:
            android.widget.ImageView r1 = r7.b
            if (r1 == 0) goto L2e
            if (r3 == 0) goto L83
            r0 = 4
        L2b:
            r1.setVisibility(r0)
        L2e:
            com.airbnb.lottie.LottieAnimationView r0 = r7.c
            if (r0 == 0) goto L39
            if (r3 != 0) goto L36
            r6 = 8
        L36:
            r0.setVisibility(r6)
        L39:
            com.airbnb.lottie.LottieAnimationView r1 = r7.c
            if (r1 == 0) goto L49
            if (r3 == 0) goto L4c
            boolean r0 = r1.isAnimating()
            if (r0 != 0) goto L48
            r1.playAnimation()
        L48:
            return
        L49:
            if (r3 != 0) goto L48
            goto L55
        L4c:
            boolean r0 = r1.isAnimating()
            if (r0 == 0) goto L55
            r1.cancelAnimation()
        L55:
            boolean r0 = com.bytedance.android.livesdk.castscreen.utils.LivePadAndPcPlayUtil.LJII()
            if (r0 == 0) goto L48
            android.widget.ImageView r1 = r7.b
            com.bytedance.android.livesdk.castscreen.padandpc.adapter.PadAndPcDeviceListAdapter r0 = r7.f
            boolean r0 = r0.LLLLIL()
            if (r1 == 0) goto L71
            if (r0 == 0) goto L7f
            r0 = 2131258043(0x7f086abb, float:1.8132918E38)
        L6a:
            android.graphics.drawable.Drawable r0 = X.C1621630sBy.LJIIJJI(r0)
            r1.setBackground(r0)
        L71:
            android.widget.TextView r1 = r7.d
            if (r1 == 0) goto L48
            com.bytedance.android.livesdk.castscreen.padandpc.adapter.PadAndPcDeviceListAdapter r0 = r7.f
            boolean r0 = r0.LLLLIL()
            com.bytedance.android.livesdk.castscreen.utils.LivePadAndPcPlayUtil.LJ(r1, r0)
            return
        L7f:
            r0 = 2131258042(0x7f086aba, float:1.8132916E38)
            goto L6a
        L83:
            r0 = 0
            goto L2b
        L85:
            r3 = 0
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07HD.i2(X.07HE):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07HD(PadAndPcDeviceListAdapter padAndPcDeviceListAdapter, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f = padAndPcDeviceListAdapter;
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mhx);
        this.c = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p8n);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1i3_res_0x7f0ab32b);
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS41S0100000_3(this, 103));
        C07HB c07hb = padAndPcDeviceListAdapter.c;
        if (c07hb != null) {
            RxUtilKt.LIZIZ(RxUtilKt.LJ(c07hb.RS0()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 177), 83)), padAndPcDeviceListAdapter.f);
        }
        RxUtilKt.LIZIZ(Disposables.LIZ(new AActionS571S0100000_3(this, 8)), padAndPcDeviceListAdapter.f);
    }
}
