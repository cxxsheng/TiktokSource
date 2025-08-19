package X;

import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lZu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367390lZu extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int b = 0;
    public final C08NF a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1367390lZu(View itemView, C08NF c08nf) throws Resources.NotFoundException {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = c08nf;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        EffectResourceStickerView.Builder builder = new EffectResourceStickerView.Builder(context);
        builder.setCircle(false);
        builder.setEnableText(true);
        builder.setEnableDotView(false);
        builder.setRoundRadius((int) UIUtils.dip2Px(2.0f));
        builder.setImageWidth((int) UIUtils.dip2Px(70.0f));
        builder.setImageHeight((int) UIUtils.dip2Px(70.0f));
        builder.setPlaceHolderRes(R.drawable.__res_0x7f0840d4);
        builder.setBorderColorRes(R.color.__res_0x7f061c03);
        builder.setTextSelectedColor(R.color.__res_0x7f061c03);
        EffectResourceStickerView effectResourceStickerViewBuild = builder.build();
        C1369740ldh.LJFF(effectResourceStickerViewBuild);
        effectResourceStickerViewBuild.LJIIZILJ(false);
        effectResourceStickerViewBuild.LJIJ(false);
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.by)).addView(effectResourceStickerViewBuild);
        effectResourceStickerViewBuild.setText("更多");
        Drawable drawable = itemView.getContext().getResources().getDrawable(R.drawable.__res_0x7f08293c);
        if (drawable != null) {
            effectResourceStickerViewBuild.getImageView().setImageDrawable(drawable);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(effectResourceStickerViewBuild, new ACListenerS18S0200000_4(this, itemView, 348));
    }
}
