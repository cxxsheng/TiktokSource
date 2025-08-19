package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorTabLabel;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ryz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1613580ryz extends AbstractC1612520rxH<AnchorTabLabel> {
    public final InterfaceC1613670rz8 LIZ;
    public boolean LIZIZ;
    public View LIZJ;

    @Override // X.AbstractC1612520rxH
    public final void LIZIZ() {
        this.LIZIZ = false;
        ViewGroup container = this.LIZ.getContainer();
        if (container != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
            container.setVisibility(8);
        }
        this.LIZ.onUnload();
    }

    public final void LIZJ() {
        Object systemService;
        Context context;
        ViewGroup container = this.LIZ.getContainer();
        if (container != null) {
            this.LIZ.LIZ();
            if (container.getChildCount() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
            }
            container.setVisibility(8);
            ViewGroup container2 = this.LIZ.getContainer();
            if (container2 != null && (context = container2.getContext()) != null) {
                systemService = context.getSystemService("layout_inflater");
            } else {
                systemService = null;
            }
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) systemService, R.layout.__res_0x7f0d41d6, container, false);
            this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            container.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            this.LIZIZ = false;
        }
    }

    public C1613580ryz(C1612570rxM callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
    }

    @Override // X.AbstractC1612520rxH
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final void LIZ(AnchorTabLabel tabLabel) {
        ViewGroup container;
        final ImageView imageView;
        Intrinsics.checkNotNullParameter(tabLabel, "tabLabel");
        if (!this.LIZIZ && (container = this.LIZ.getContainer()) != null) {
            this.LIZIZ = true;
            View view = this.LIZJ;
            TextView textView = null;
            if (view != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t26);
            } else {
                imageView = null;
            }
            View view2 = this.LIZJ;
            if (view2 != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.t_l_res_0x7f0a8524);
            }
            ImageModel imageModel = tabLabel.icon;
            if (imageModel != null) {
                if (imageView != null) {
                    int i = imageModel.width;
                    int i2 = 10;
                    if (i <= 0) {
                        i = 10;
                    }
                    int iLJIIIZ = (int) UtilityKotlinExtentionsKt.LJIIIZ(i);
                    int i3 = imageModel.height;
                    if (i3 > 0) {
                        i2 = i3;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new RelativeLayout.LayoutParams(iLJIIIZ, (int) UtilityKotlinExtentionsKt.LJIIIZ(i2)));
                }
                ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJLIIIJL(imageModel, new InterfaceC915670ZpK() { // from class: X.0rz6
                    @Override // X.InterfaceC915670ZpK
                    public final void LIZ(Bitmap bitmap) {
                        ImageView imageView2;
                        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                        this.LIZ.LIZIZ = false;
                        if (!bitmap.isRecycled() && (imageView2 = imageView) != null && imageView2.getParent() != null) {
                            imageView.setImageBitmap(bitmap.copy(Bitmap.Config.ARGB_8888, false));
                            this.LIZ.LIZ.onShow();
                        }
                    }
                });
            }
            String str = tabLabel.content;
            if (str != null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                if (imageView != null) {
                    layoutParams.addRule(1, imageView.getId());
                    layoutParams.leftMargin = C1621630sBy.LIZJ(2.8f);
                }
                if (textView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
                    textView.setTextSize(1, 8.0f);
                    textView.setText(str);
                }
            }
            container.setVisibility(0);
        }
    }
}
