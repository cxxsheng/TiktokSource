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
import com.ss.android.ugc.aweme.school.select.config.SameCitySchoolTextSetting;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Lr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1380405Lr extends AbstractC1380805Lv<C16NP> {
    public final Function0<Unit> b;
    public TextView c;
    public SmartImageView d;

    @Override // X.AbstractC1380805Lv
    public final void i2() {
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3n__res_0x7f0ac09b);
        this.d = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lje);
        View view = this.itemView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3656));
        }
    }

    @Override // X.AbstractC1380805Lv
    public final void h2(InterfaceC1381205Lz interfaceC1381205Lz) {
        String str;
        TextView textView = this.c;
        if (textView != null) {
            Lazy lazy = SameCitySchoolTextSetting.LIZ;
            if (((String) lazy.getValue()).length() == 0) {
                str = "查看同城校园";
            } else {
                str = (String) lazy.getValue();
            }
            textView.setText(str);
        }
        SmartImageView smartImageView = this.d;
        if (smartImageView != null) {
            smartImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0875fc);
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.roundAsCircle(false);
        lightenImageRequestBuilderLoad.circle(builder.build());
        lightenImageRequestBuilderLoad.into(this.d);
        lightenImageRequestBuilderLoad.display();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1380405Lr(Context ctx, ViewGroup viewGroup, Function0 function0) throws Throwable {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(ctx), R.layout.__res_0x7f0d4589, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.b = function0;
    }
}
