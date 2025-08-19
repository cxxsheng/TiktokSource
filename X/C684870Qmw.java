package X;

import Y.ACListenerS29S0200000_16;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerCommerceBean;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qmw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684870Qmw {
    public final LinearLayout LIZ;
    public final InterfaceC684860Qmv LIZIZ;
    public final String LIZJ;
    public SimpleDraweeView LIZLLL;
    public TextView LJ;

    public final boolean LIZ(Effect effect) {
        FaceStickerCommerceBean faceStickerCommerceBean;
        String str;
        FaceStickerBean faceStickerBeanLIZ = C0RV0.LIZ(effect);
        Intrinsics.checkNotNullExpressionValue(faceStickerBeanLIZ, "covert(...)");
        if (effect != null && effect.isBusiness() && (faceStickerCommerceBean = faceStickerBeanLIZ.getFaceStickerCommerceBean()) != null && 1 == faceStickerCommerceBean.LIZJ()) {
            this.LIZIZ.LIZJ(String.valueOf(faceStickerBeanLIZ.getStickerId()));
            this.LIZ.setVisibility(0);
            SimpleDraweeView simpleDraweeView = this.LIZLLL;
            List<String> urlList = faceStickerBeanLIZ.getIconUrl().getUrlList();
            String strLIZ = null;
            if (urlList != null) {
                str = urlList.get(0);
            } else {
                str = null;
            }
            AVFrescoHelper.bindImage(simpleDraweeView, str);
            TextView textView = this.LJ;
            if (textView != null) {
                FaceStickerCommerceBean faceStickerCommerceBean2 = faceStickerBeanLIZ.getFaceStickerCommerceBean();
                if (faceStickerCommerceBean2 != null) {
                    strLIZ = faceStickerCommerceBean2.LIZ();
                }
                textView.setText(strLIZ);
            }
            TextView textView2 = this.LJ;
            if (textView2 != null) {
                C0X0R.LJFF(textView2, this.LIZJ);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS29S0200000_16(this, faceStickerBeanLIZ, 70));
            return true;
        }
        this.LIZ.setVisibility(8);
        return false;
    }

    public C684870Qmw(LinearLayout commerceStickerGoodsLayout, InterfaceC684860Qmv mobHelper, String fontType) {
        Intrinsics.checkNotNullParameter(commerceStickerGoodsLayout, "commerceStickerGoodsLayout");
        Intrinsics.checkNotNullParameter(mobHelper, "mobHelper");
        Intrinsics.checkNotNullParameter(fontType, "fontType");
        this.LIZ = commerceStickerGoodsLayout;
        this.LIZIZ = mobHelper;
        this.LIZJ = fontType;
        this.LIZLLL = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commerceStickerGoodsLayout, R.id.eh0);
        this.LJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commerceStickerGoodsLayout, R.id.eh2);
    }
}
