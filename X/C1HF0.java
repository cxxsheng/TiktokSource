package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.banner.BannerViewHolder;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.nearby.card.MobHelper;
import com.ss.android.ugc.aweme.poi.widget.PoiGradientAlphaImageView;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HF0, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HF0 extends BannerViewHolder {
    public final PoiGradientAlphaImageView h;
    public final DmtTextView i;

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onSelect() {
        long autoSwitchIntervalMs;
        super.onSelect();
        InterfaceC941710aVK interfaceC941710aVK = this.c;
        if (interfaceC941710aVK != null) {
            autoSwitchIntervalMs = interfaceC941710aVK.getAutoSwitchIntervalMs();
        } else {
            autoSwitchIntervalMs = 5000;
        }
        delayPlayDone(autoSwitchIntervalMs);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1HF0(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.h = (PoiGradientAlphaImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mmy);
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1rn_res_0x7f0ab488);
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onBind(BannerData data) {
        C1HF1 c1hf1;
        String uri;
        List<Float> listLIZ;
        boolean z;
        List<Float> listLIZ2;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        Context context = null;
        if ((data instanceof C1HF1) && (c1hf1 = (C1HF1) data) != null) {
            DmtTextView dmtTextView = this.i;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            Integer num = c1hf1.c;
            if (num != null) {
                int iIntValue = num.intValue();
                PoiGradientAlphaImageView poiGradientAlphaImageView = this.h;
                if (poiGradientAlphaImageView != null) {
                    poiGradientAlphaImageView.setImageDrawable(new ColorDrawable(iIntValue));
                }
            }
            List<String> list = c1hf1.b;
            if (list != null) {
                String str2 = list.get(0);
                if (str2 != null) {
                    listLIZ = C355301Jk.LIZ(str2);
                } else {
                    listLIZ = null;
                }
                if (listLIZ != null) {
                    z = !listLIZ.isEmpty();
                } else {
                    z = false;
                }
                if (!z || listLIZ == null || listLIZ.size() < 2) {
                    listLIZ = null;
                }
                if (list == null || (str = list.get(1)) == null || (listLIZ2 = C355301Jk.LIZ(str)) == null || !(!listLIZ2.isEmpty()) || listLIZ2 == null || listLIZ2.size() < 2) {
                    listLIZ2 = null;
                }
                if (listLIZ != null && listLIZ2 != null) {
                    PoiGradientAlphaImageView poiGradientAlphaImageView2 = this.h;
                    if (poiGradientAlphaImageView2 != null) {
                        float fFloatValue = listLIZ.get(0).floatValue();
                        float fFloatValue2 = listLIZ.get(1).floatValue();
                        poiGradientAlphaImageView2.a = 0.0f;
                        poiGradientAlphaImageView2.b = fFloatValue;
                        poiGradientAlphaImageView2.c = 0.0f;
                        poiGradientAlphaImageView2.d = fFloatValue2;
                        poiGradientAlphaImageView2.l = null;
                        poiGradientAlphaImageView2.invalidate();
                    }
                    PoiGradientAlphaImageView poiGradientAlphaImageView3 = this.h;
                    if (poiGradientAlphaImageView3 != null) {
                        float fFloatValue3 = listLIZ2.get(0).floatValue();
                        float fFloatValue4 = listLIZ2.get(1).floatValue();
                        poiGradientAlphaImageView3.e = fFloatValue3;
                        poiGradientAlphaImageView3.f = fFloatValue4;
                        poiGradientAlphaImageView3.l = null;
                        poiGradientAlphaImageView3.invalidate();
                    }
                }
            }
            Lazy lazy = MobHelper.LIZ;
            String str3 = c1hf1.d;
            UrlModel urlModel = c1hf1.a;
            if (urlModel != null) {
                uri = urlModel.getUri();
            } else {
                uri = null;
            }
            final C1004110c7y c1004110c7yLIZ = MobHelper.LIZ(str3, uri);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(c1hf1.a));
            PoiGradientAlphaImageView poiGradientAlphaImageView4 = this.h;
            if (poiGradientAlphaImageView4 != null) {
                context = poiGradientAlphaImageView4.getContext();
            }
            lightenImageRequestBuilderLoad.with(context);
            lightenImageRequestBuilderLoad.loadBitmap(new AbstractC1006660cC5(c1004110c7yLIZ) { // from class: X.1HEy
                @Override // X.AbstractC1006660cC5, com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    super.onCompleted(bitmap);
                    if (bitmap != null && bitmap.getHeight() > 0 && bitmap.getWidth() > 0) {
                        DmtTextView dmtTextView2 = this.i;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setVisibility(8);
                        }
                        PoiGradientAlphaImageView poiGradientAlphaImageView5 = this.h;
                        if (poiGradientAlphaImageView5 != null) {
                            poiGradientAlphaImageView5.setImageDrawable(new BitmapDrawable(C817760Vvn.LJ(), bitmap));
                        }
                        CrashlyticsWrapper.log(4, FunctoolsKt.LIZIZ(this), "load background image successfully");
                    }
                }

                @Override // X.AbstractC1006660cC5, com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    String message;
                    super.onFailed(th);
                    FunctoolsKt.LIZIZ(this);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load  background image failed: ");
                    String message2 = null;
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    StringBuilderCache.release(sb);
                    String strLIZIZ = FunctoolsKt.LIZIZ(this);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("load background image failed: ");
                    if (th != null) {
                        message2 = th.getMessage();
                    }
                    sb2.append(message2);
                    CrashlyticsWrapper.log(5, strLIZIZ, StringBuilderCache.release(sb2));
                }
            });
        }
    }
}
