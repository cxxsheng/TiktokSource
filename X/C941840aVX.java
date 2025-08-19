package X;

import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.banner.BannerStyle;
import com.bytedance.dux.banner.BannerViewHolder;
import com.bytedance.dux.banner.IBannerViewHolderFactory;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.channel.widget.RadiusConstraintLayout;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0aVX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941840aVX implements IBannerViewHolderFactory {
    public final BannerStyle LIZ;

    @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
    public final String getKey() {
        return "PadDuxBannerViewHolder";
    }

    public C941840aVX(BannerStyle mBannerStyle) {
        Intrinsics.checkNotNullParameter(mBannerStyle, "mBannerStyle");
        this.LIZ = mBannerStyle;
    }

    @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
    public final BannerViewHolder newInstance(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36fe, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        final BannerStyle bannerStyle = this.LIZ;
        return new BannerViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, bannerStyle) { // from class: X.0aVW
            public final BannerStyle h;

            @Override // com.bytedance.dux.banner.BannerViewHolder
            public final void onSelect() {
                super.onSelect();
                delayPlayDone(5000L);
            }

            @Override // com.bytedance.dux.banner.BannerViewHolder
            public final void onBind(BannerData data) {
                RadiusConstraintLayout radiusConstraintLayout;
                float titleTextSize;
                RadiusConstraintLayout radiusConstraintLayout2;
                Intrinsics.checkNotNullParameter(data, "data");
                if (data instanceof C941850aVY) {
                    View view = this.itemView;
                    if (C941820aVV.LIZ[this.h.ordinal()] == 1) {
                        if ((view instanceof RadiusConstraintLayout) && (radiusConstraintLayout2 = (RadiusConstraintLayout) view) != null) {
                            radiusConstraintLayout2.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                    } else if ((view instanceof RadiusConstraintLayout) && (radiusConstraintLayout = (RadiusConstraintLayout) view) != null) {
                        radiusConstraintLayout.setRadius(0.0f);
                    }
                    AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bo1);
                    if (appCompatTextView != null) {
                        C10CE c10ce = C10CE.LIZ;
                        Integer numValueOf = Integer.valueOf(((C941850aVY) data).g);
                        c10ce.getClass();
                        Triple tripleLJI = C10CE.LJI(C10CE.LJIIIZ(numValueOf));
                        if (tripleLJI != null) {
                            appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) tripleLJI.getFirst()));
                            appCompatTextView.setBackgroundResource(((Number) tripleLJI.getSecond()).intValue());
                            appCompatTextView.setText((CharSequence) tripleLJI.getThird());
                            appCompatTextView.setVisibility(0);
                        } else {
                            appCompatTextView.setVisibility(8);
                        }
                    }
                    SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bn2);
                    if (smartImageView != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(String.valueOf(((C941850aVY) data).b));
                        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
                        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display();
                    }
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bm7);
                    if (textView != null) {
                        C941850aVY c941850aVY = (C941850aVY) data;
                        textView.setText(c941850aVY.c);
                        InterfaceC941860aVZ interfaceC941860aVZ = c941850aVY.h;
                        if (interfaceC941860aVZ != null) {
                            titleTextSize = interfaceC941860aVZ.getTitleTextSize();
                        } else {
                            titleTextSize = 13.0f;
                        }
                        textView.setTextSize(titleTextSize);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                Intrinsics.checkNotNullParameter(bannerStyle, "mBannerStyle");
                this.h = bannerStyle;
            }
        };
    }
}
