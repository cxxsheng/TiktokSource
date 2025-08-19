package X;

import Y.ACListenerS54S0100000_17;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleImageView;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;

/* renamed from: X.0Sw8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C741530Sw8 extends RecyclerView.ViewHolder {
    public final EffectResourceStickerView a;
    public final StyleImageView b;
    public ObjectAnimator c;
    public int d;
    public final /* synthetic */ C741470Sw2 e;

    public final void h2() {
        ObjectAnimator objectAnimator = this.c;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.c.cancel();
        }
        this.b.setRotation(0.0f);
        this.b.setImageResource(R.drawable.__res_0x7f080652);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C741530Sw8(C741470Sw2 c741470Sw2, View view) {
        super(view);
        this.e = c741470Sw2;
        this.d = 1;
        EffectResourceStickerView.Builder builder = new EffectResourceStickerView.Builder(view.getContext());
        builder.setTextSelectedColor(R.color.__res_0x7f061c03);
        builder.setCircle(false);
        int iDip2Px = (int) UIUtils.dip2Px(48.0f);
        builder.setImageWidth(iDip2Px);
        builder.setImageHeight(iDip2Px);
        builder.setBorderColorRes(R.color.__res_0x7f061c03);
        builder.setRoundRadius((int) UIUtils.dip2Px(6.0f));
        EffectResourceStickerView effectResourceStickerViewBuild = builder.build();
        this.a = effectResourceStickerViewBuild;
        effectResourceStickerViewBuild.setShowDownloadIcon(false);
        effectResourceStickerViewBuild.LJIIZILJ(false);
        if (effectResourceStickerViewBuild.getTextView() != null) {
            effectResourceStickerViewBuild.getTextView().setTextSize(11.0f);
        }
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.by)).addView(effectResourceStickerViewBuild);
        this.b = (StyleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mxl);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(effectResourceStickerViewBuild, new ACListenerS54S0100000_17(this, 12));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(effectResourceStickerViewBuild, new ViewOnTouchListenerC1018903rs(1.1f, 100L, effectResourceStickerViewBuild, null));
    }
}
