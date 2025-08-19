package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XKc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851070XKc extends RecyclerView.ViewHolder {
    public final SmartAvatarImageView a;
    public final TextView b;
    public final ImageView c;
    public final /* synthetic */ C851060XKb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C851070XKc(C851060XKb c851060XKb, View view) {
        RoundingParams roundingParams;
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = c851060XKb;
        SmartAvatarImageView smartAvatarImageView = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.an7);
        this.a = smartAvatarImageView;
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_name);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lnb);
        GenericDraweeHierarchy hierarchy = smartAvatarImageView.getHierarchy();
        if (hierarchy != null && (roundingParams = hierarchy.getRoundingParams()) != null) {
            roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f0600f2));
            roundingParams.setBorderWidth(UIUtils.dip2Px(this.itemView.getContext(), 0.5f));
        }
    }
}
