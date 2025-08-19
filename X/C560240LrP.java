package X;

import Y.ACListenerS26S0200000_13;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LrP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C560240LrP extends RecyclerView.ViewHolder {
    public final ImageView a;
    public final DmtTextView b;
    public SheetAction c;

    public final void h2(SheetAction actn) {
        Intrinsics.checkNotNullParameter(actn, "actn");
        this.a.setImageResource(actn.iconId());
        actn.setLabel(this.b);
        this.c = actn;
        if (actn instanceof C1087780eIv) {
            int iDip2Px = (int) UIUtils.dip2Px(8.0f);
            this.a.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
            Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), actn.iconId());
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.TextReverse2));
                this.a.setImageDrawable(drawableMutate);
                return;
            }
            return;
        }
        this.a.setPadding(0, 0, 0, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C560240LrP(View itemView, InterfaceC549260LZh interfaceC549260LZh) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x05);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x0__res_0x7f0a9cc2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS26S0200000_13(this, interfaceC549260LZh, 85));
    }
}
