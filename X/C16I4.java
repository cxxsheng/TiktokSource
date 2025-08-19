package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.photodraweeview.transition.TransitionPhotoDraweeView;
import com.bytedance.photodraweeview.transition.TransitionViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16I4, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16I4 extends TransitionViewHolder {
    public final View a;
    public final TransitionPhotoDraweeView b;
    public final DmtLoadingLayout c;
    public final SmartAvatarImageView d;
    public final TextView e;
    public final ImageView f;
    public final ImageView g;
    public final View h;
    public final View i;
    public final /* synthetic */ C16I3 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16I4(C16I3 c16i3, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.j = c16i3;
        this.a = itemView;
        TransitionPhotoDraweeView transitionPhotoDraweeView = (TransitionPhotoDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o_j_res_0x7f0a65fd);
        this.b = transitionPhotoDraweeView;
        this.c = (DmtLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y09);
        this.d = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mgm);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1ie_res_0x7f0ab312);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mg1);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mg4);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a_6_res_0x7f0a0cba);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b83);
        transitionPhotoDraweeView.setMaxScaleFactor(4.0f);
    }
}
