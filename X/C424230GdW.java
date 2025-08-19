package X;

import android.graphics.Color;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0GdW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424230GdW extends RecyclerView.ViewHolder {
    public final TextureView a;
    public final SmartImageView b;
    public final View c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final ViewGroup g;
    public final TextView h;
    public final SmartImageView i;
    public final TextView j;
    public final ViewGroup k;
    public final SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f1574m;
    public final ViewGroup n;
    public final ViewGroup o;

    public final void i2(List<String> list) {
        SmartImageView smartImageView = this.l;
        if (smartImageView == null) {
            return;
        }
        if (list != null) {
            smartImageView.setImageAlpha(255);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
            lightenImageRequestBuilderLoad.with(this.l.getContext());
            lightenImageRequestBuilderLoad.callerId("InspireRVAdapter");
            lightenImageRequestBuilderLoad.into(this.l);
            lightenImageRequestBuilderLoad.display();
            return;
        }
        smartImageView.setActualImageResource(R.drawable.__res_0x7f080ce7);
    }

    public final void h2(String str, String str2) {
        if (this.f1574m == null) {
            return;
        }
        if (Intrinsics.areEqual(str, "96972139640")) {
            this.f1574m.setText(R.string.__res_0x7f117409);
        } else if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            this.f1574m.setText(str2);
        } else {
            this.f1574m.setText(R.string.__res_0x7f11740a);
        }
    }

    public final void j2(List<String> urlList, boolean z) {
        int iAlpha;
        int i;
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        SmartImageView smartImageView = this.i;
        if (smartImageView == null) {
            return;
        }
        if (z) {
            iAlpha = 255;
        } else {
            iAlpha = Color.alpha(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f061742));
        }
        smartImageView.setImageAlpha(iAlpha);
        TextView textView = this.h;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (z) {
                    i = 4;
                } else {
                    i = 2;
                }
                marginLayoutParams.setMarginStart(DuxUnitExtensionKt.dp2px(i));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlList));
        lightenImageRequestBuilderLoad.with(this.i.getContext());
        lightenImageRequestBuilderLoad.callerId("InspireRVAdapter");
        lightenImageRequestBuilderLoad.into(this.i);
        lightenImageRequestBuilderLoad.display();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C424230GdW(View itemView, C424250GdY adapterConfig) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(adapterConfig, "adapterConfig");
        this.a = (TextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4ed_res_0x7f0ac55a);
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b3);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mtt);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_title);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3if_res_0x7f0abfac);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2pz_res_0x7f0aba8f);
        this.g = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.prx);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l0v);
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l0u);
        SmartImageView smartImageView2 = null;
        if (smartImageView != null) {
            smartImageView.getHierarchy().setPlaceholderImage(R.drawable.__res_0x7f0804bc, ScalingUtils.ScaleType.CENTER_CROP);
        } else {
            smartImageView = null;
        }
        this.i = smartImageView;
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2hf_res_0x7f0ab934);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2hg_res_0x7f0ab935);
        this.k = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lzp);
        SmartImageView smartImageView3 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l0m);
        if (smartImageView3 != null) {
            smartImageView3.setActualImageResource(R.drawable.__res_0x7f080ce7);
            smartImageView2 = smartImageView3;
        }
        this.l = smartImageView2;
        this.f1574m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l0n);
        this.n = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pdu);
        this.o = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lto);
        if (adapterConfig.LJIILLIIL.invoke().booleanValue()) {
            C423870Gcw.LIZIZ(new ALambdaS840S0100000_9(this, 546), new ALambdaS840S0100000_9(this, 547), false);
        }
    }
}
