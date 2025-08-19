package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Ls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1380505Ls extends AbstractC1380805Lv<C1016000cR9> {
    public final Function1<C1016000cR9, Unit> b;
    public TextView c;
    public SmartImageView d;
    public C1016000cR9 e;

    @Override // X.AbstractC1380805Lv
    public final void i2() {
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3n__res_0x7f0ac09b);
        this.d = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lje);
        View view = this.itemView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3657));
        }
    }

    @Override // X.AbstractC1380805Lv
    public final void h2(InterfaceC1381205Lz interfaceC1381205Lz) {
        C1016000cR9 c1016000cR9 = (C1016000cR9) interfaceC1381205Lz;
        this.e = c1016000cR9;
        if (c1016000cR9 == null) {
            this.itemView.setVisibility(8);
            return;
        }
        this.itemView.setVisibility(0);
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(c1016000cR9.LIZJ());
        }
        if (this.d == null) {
            return;
        }
        String strLIZ = c1016000cR9.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        if (strLIZ.length() == 0) {
            SmartImageView smartImageView = this.d;
            if (smartImageView != null) {
                smartImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0875f7);
            CircleOptions.Builder builder = new CircleOptions.Builder();
            builder.roundAsCircle(false);
            lightenImageRequestBuilderLoad.circle(builder.build());
            lightenImageRequestBuilderLoad.into(this.d);
            lightenImageRequestBuilderLoad.display();
            return;
        }
        SmartImageView smartImageView2 = this.d;
        if (smartImageView2 != null) {
            smartImageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(strLIZ);
        CircleOptions.Builder builder2 = new CircleOptions.Builder();
        builder2.roundAsCircle(true);
        lightenImageRequestBuilderLoad2.circle(builder2.build());
        lightenImageRequestBuilderLoad2.into(this.d);
        lightenImageRequestBuilderLoad2.display();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1380505Ls(Context ctx, ViewGroup viewGroup, Function1 function1) throws Throwable {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(ctx), R.layout.__res_0x7f0d4589, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.b = function1;
    }
}
