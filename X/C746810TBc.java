package X;

import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishFlashStickerHelper;

/* renamed from: X.0TBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class C746810TBc implements InterfaceC746820TBd {
    public final /* synthetic */ C0TH7 LIZ;

    public /* synthetic */ C746810TBc(C0TH7 c0th7) {
        this.LIZ = c0th7;
    }

    public final void LIZ(AVChallenge aVChallenge, boolean z) {
        C0TH7 c0th7 = this.LIZ;
        c0th7.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnRecommendHashTagClick ");
        sb.append(aVChallenge);
        PublishFlashStickerHelper.LJI(StringBuilderCache.release(sb));
        PublishFlashStickerHelper publishFlashStickerHelper = PublishFlashStickerHelper.LIZ;
        VideoPublishEditModel videoPublishEditModel = c0th7.F;
        String str = aVChallenge.challengeName;
        publishFlashStickerHelper.getClass();
        if (!PublishFlashStickerHelper.LIZJ(videoPublishEditModel, str)) {
            PublishFlashStickerHelper.LJI("not support show FlashStickerBtn");
            return;
        }
        if (c0th7.l) {
            return;
        }
        c0th7.l = true;
        PublishFlashStickerHelper.LIZIZ = aVChallenge;
        c0th7.j.setVisibility(0);
        CommonItemView commonItemView = c0th7.j;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("加入挑战 · ");
        sb2.append(aVChallenge.challengeName);
        commonItemView.setLeftText(StringBuilderCache.release(sb2));
        c0th7.j.getTvwLeft().setMaxLines(1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0th7.S, R.id.h4w);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        layoutParams.topMargin = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        if (ABManager.getInstance().getIntValue(true, "enable_publish_flash_stickers", 31744, 0) == 2) {
            boolean z2 = C748050TFw.LIZIZ.getBoolean("PUBLISH_FLASH_STICKERS_BTN_STATUS", false);
            c0th7.j.setChecked(z2);
            PublishFlashStickerHelper.LIZJ = z2;
        }
        c0th7.q.LIZIZ.LJIIZILJ(true);
        PublishFlashStickerHelper.LIZLLL = z;
        PublishFlashStickerHelper.LJIIIIZZ(c0th7.F);
    }
}
