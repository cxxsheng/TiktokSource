package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.logic.model.api.response.ProfileNaviStuffDataModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AaC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186011AaC extends RecyclerView.ViewHolder {
    public final List<ProfileNaviStuffDataModel> a;
    public final SimpleDraweeView b;
    public final View c;
    public final TextView d;
    public final SmartImageView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2186011AaC(View itemView, List<ProfileNaviStuffDataModel> list) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = list;
        this.b = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wz_);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uzp);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._20v_res_0x7f0abc47);
        this.e = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zi__res_0x7f0aa68b);
    }
}
