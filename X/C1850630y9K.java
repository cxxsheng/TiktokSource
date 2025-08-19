package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y9K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1850630y9K extends RecyclerView.ViewHolder {
    public BaseInfo a;
    public InterfaceC1850640y9L b;

    public void detachView() {
    }

    public void n() {
    }

    public final int h2() {
        InterfaceC1850640y9L interfaceC1850640y9L = this.b;
        if (interfaceC1850640y9L == null) {
            Intrinsics.throwUninitializedPropertyAccessException("provider");
            interfaceC1850640y9L = null;
        }
        return interfaceC1850640y9L.LJJLIIIIJ(this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1850630y9K(View itemView) {
        GenericDraweeHierarchy genericDraweeHierarchy;
        RoundingParams roundingParams;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wnj);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mxo);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nlg);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_description);
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        C1720520ulT.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        C1720520ulT.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        C1720520ulT.LJ(4.0f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        if (C1720520ulT.LIZJ) {
            int i = C1720520ulT.LIZLLL;
            DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wnn);
            if (draweeView != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null && (roundingParams = genericDraweeHierarchy.getRoundingParams()) != null) {
                roundingParams.setOverlayColor(i);
            }
        }
    }
}
