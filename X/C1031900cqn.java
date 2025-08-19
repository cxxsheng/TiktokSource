package X;

import Y.ACListenerS37S0200000_24;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce.service.models.ShopAnchorInfoExtra;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cqn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031900cqn {
    public final Aweme LIZ;
    public final View LIZIZ;
    public final Context LIZJ;
    public final int LIZLLL;
    public final RoundedLinearLayout LJ;
    public final RemoteImageView LJFF;
    public final DuxTextView LJI;

    public final void LIZ() {
        AnchorInfo anchorInfo;
        ShopAnchorInfoExtra shopAnchorInfoExtraLIZIZ;
        String urlKey;
        this.LJ.setVisibility(8);
        Aweme aweme = this.LIZ;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (shopAnchorInfoExtraLIZIZ = C928940aAj.LIZIZ(anchorInfo)) != null) {
            this.LJ.setVisibility(0);
            RemoteImageView remoteImageView = this.LJFF;
            UrlModel icon = anchorInfo.getIcon();
            if (icon != null) {
                urlKey = icon.getUrlKey();
            } else {
                urlKey = null;
            }
            remoteImageView.setImageURI(urlKey);
            this.LJI.setText(shopAnchorInfoExtraLIZIZ.LIZJ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJ, new ACListenerS37S0200000_24(shopAnchorInfoExtraLIZIZ, this, 0));
            LearningMob.LJIIIIZZ(this.LIZ, true);
        }
    }

    public C1031900cqn(int i, Context context, View itemView, Aweme aweme) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = aweme;
        this.LIZIZ = itemView;
        this.LIZJ = context;
        this.LIZLLL = i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pi5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = (RoundedLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m8b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJFF = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2ke_res_0x7f0ab9ae);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJI = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
