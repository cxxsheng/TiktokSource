package X;

import Y.ACListenerS29S0200000_16;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RUc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700790RUc extends RecyclerView.ViewHolder {
    public final EffectResourceStickerView a;
    public final ImageView b;
    public ObjectAnimator c;
    public String d;
    public int e;
    public final /* synthetic */ C700800RUd f;

    public final void h2() {
        ObjectAnimator objectAnimator = this.c;
        if (objectAnimator != null) {
            Intrinsics.checkNotNull(objectAnimator);
            if (objectAnimator.isRunning()) {
                ObjectAnimator objectAnimator2 = this.c;
                Intrinsics.checkNotNull(objectAnimator2);
                objectAnimator2.cancel();
            }
        }
        this.b.setRotation(0.0f);
        this.b.setImageResource(R.drawable.__res_0x7f080652);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C700790RUc(C700800RUd c700800RUd, View itemView) throws Resources.NotFoundException {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f = c700800RUd;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mxl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = 1;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        EffectResourceStickerView.Builder builder = new EffectResourceStickerView.Builder(context);
        builder.setCircle(true);
        builder.setEnableText(true);
        builder.setEnableDotView(false);
        builder.setImageWidth((int) UIUtils.dip2Px(52.0f));
        builder.setImageHeight((int) UIUtils.dip2Px(52.0f));
        builder.setPlaceHolderRes(R.drawable.__res_0x7f0840d4);
        builder.setBorderColorRes(R.color.__res_0x7f061c03);
        builder.setTextSelectedColor(R.color.__res_0x7f061c03);
        EffectResourceStickerView effectResourceStickerViewBuild = builder.build();
        C1369740ldh.LJFF(effectResourceStickerViewBuild);
        effectResourceStickerViewBuild.LJIIZILJ(false);
        effectResourceStickerViewBuild.LJIJ(false);
        this.a = effectResourceStickerViewBuild;
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.by)).addView(effectResourceStickerViewBuild);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(effectResourceStickerViewBuild, new ACListenerS29S0200000_16(this, c700800RUd, 74));
    }
}
