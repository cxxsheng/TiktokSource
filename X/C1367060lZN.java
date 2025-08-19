package X;

import Y.ACListenerS66S0100000_29;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;

/* renamed from: X.0lZN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1367060lZN extends RecyclerView.ViewHolder {
    public final ImageView a;
    public final EffectResourceStickerView b;
    public FilterState c;
    public ObjectAnimator d;
    public final /* synthetic */ C1367070lZO e;

    public final void h2() {
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.d.cancel();
        }
        this.a.setRotation(0.0f);
        this.a.setImageResource(R.drawable.__res_0x7f080652);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1367060lZN(C1367070lZO c1367070lZO, View view) {
        super(view);
        this.e = c1367070lZO;
        this.c = FilterState.FILTER_STATE_UNKNOWN;
        EffectResourceStickerView.Builder builder = new EffectResourceStickerView.Builder(view.getContext());
        builder.setTextSelectedColor(R.color.__res_0x7f061c03);
        builder.setCircle(true);
        int iDip2Px = (int) UIUtils.dip2Px(52.0f);
        builder.setImageWidth(iDip2Px);
        builder.setImageHeight(iDip2Px);
        if (!c1367070lZO.p) {
            builder.setRoundRadius((int) UIUtils.dip2Px(4.0f));
        }
        builder.setBorderColorRes(R.color.__res_0x7f061c03);
        EffectResourceStickerView effectResourceStickerViewBuild = builder.build();
        this.b = effectResourceStickerViewBuild;
        effectResourceStickerViewBuild.setShowDownloadIcon(false);
        effectResourceStickerViewBuild.LJIIZILJ(false);
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.by)).addView(effectResourceStickerViewBuild);
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mxl);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS66S0100000_29(this, 74));
    }
}
