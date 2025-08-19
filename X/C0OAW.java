package X;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.livesdk.livecommerce.iron.listheader.ListHeaderTagWidget;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.facebook.drawee.view.GenericDraweeView;
import java.util.List;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OAW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OAW implements C08XW<ECDraweeView> {
    public List<ECRitTag> LIZ;
    public C622090OLk LIZIZ;
    public final /* synthetic */ ListHeaderTagWidget LIZJ;

    @Override // X.C08XW
    public final View LIZ() {
        Context context = this.LIZJ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, new LinearLayout.LayoutParams(-2, -2));
        return eCDraweeView;
    }

    public C0OAW(ListHeaderTagWidget listHeaderTagWidget) {
        this.LIZJ = listHeaderTagWidget;
    }

    @Override // X.C08XW
    public final void LIZIZ(int i, View view) {
        ECRitTag eCRitTag;
        String firstUrl;
        GenericDraweeView genericDraweeView = (GenericDraweeView) view;
        if (genericDraweeView != null) {
            ListHeaderTagWidget listHeaderTagWidget = this.LIZJ;
            List<ECRitTag> list = this.LIZ;
            if (list != null && (eCRitTag = list.get(i)) != null) {
                if (i != 0) {
                    C291470BNu.LJ(genericDraweeView, UtilityKotlinExtentionsKt.LIZJ(4));
                }
                ECUrlModel textIcon = eCRitTag.getTextIcon();
                if (textIcon != null) {
                    firstUrl = textIcon.getFirstUrl();
                } else {
                    firstUrl = null;
                }
                ECFrescoHelper.bindImageResize(genericDraweeView, firstUrl, UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(eCRitTag.getIconWidth())), UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(eCRitTag.getIconHeight())));
                C621410OIu.LIZLLL(this.LIZIZ, eCRitTag.getTrackTag(), eCRitTag.getEventParam(), false);
                C321390Cc2.LIZIZ(genericDraweeView, null, "bind_key_live_promotion_list", new ALambdaS237S0300000_14(listHeaderTagWidget, eCRitTag, this, 5));
            }
        }
    }
}
