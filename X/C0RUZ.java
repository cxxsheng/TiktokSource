package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.StickerWrapper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import kotlin.jvm.internal.ALambdaS2S2101100_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RUZ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RUZ extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int g = 0;
    public final ShortVideoContext a;
    public final FrameLayout b;
    public final C0GU1 c;
    public final C0RUW d;
    public final EffectResourceStickerView e;
    public StickerWrapper f;

    public final void h2(final boolean z) {
        StickerWrapper stickerWrapper = this.f;
        StickerWrapper stickerWrapper2 = null;
        if (stickerWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duetLayoutEffect");
            stickerWrapper = null;
        }
        if (stickerWrapper.c == 2) {
            return;
        }
        StickerWrapper stickerWrapper3 = this.f;
        if (stickerWrapper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duetLayoutEffect");
            stickerWrapper3 = null;
        }
        if (stickerWrapper3.c == 1) {
            EffectResourceStickerView effectResourceStickerView = this.e;
            if (effectResourceStickerView != null) {
                C1369740ldh.LJI(effectResourceStickerView, true);
            }
            this.d.LJIILLIIL(getAdapterPosition(), z);
            EffectResourceStickerView effectResourceStickerView2 = this.e;
            if (effectResourceStickerView2 != null) {
                C1369740ldh.LJI(effectResourceStickerView2, true);
                return;
            }
            return;
        }
        StickerWrapper stickerWrapper4 = this.f;
        if (stickerWrapper4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("duetLayoutEffect");
        } else {
            stickerWrapper2 = stickerWrapper4;
        }
        Effect effect = stickerWrapper2.a;
        Intrinsics.checkNotNullExpressionValue(effect, "getEffect(...)");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.c.fetchEffect(effect, new IEffectDownloadProgressListener() { // from class: X.0RUX
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
                StickerWrapper stickerWrapper5 = this.f;
                StickerWrapper stickerWrapper6 = null;
                if (stickerWrapper5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("duetLayoutEffect");
                    stickerWrapper5 = null;
                }
                stickerWrapper5.c = 2;
                C0RUZ c0ruz = this;
                StickerWrapper stickerWrapper7 = c0ruz.f;
                if (stickerWrapper7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("duetLayoutEffect");
                } else {
                    stickerWrapper6 = stickerWrapper7;
                }
                EffectResourceStickerView effectResourceStickerView3 = c0ruz.e;
                if (effectResourceStickerView3 != null) {
                    effectResourceStickerView3.LJIILL(stickerWrapper6.c, stickerWrapper6.e);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) {
                CreativeMonitorExperiment.LJII("duet_progress_layout_download", new ALambdaS2S2101100_16(this, jCurrentTimeMillis, 1, "", "", 0));
                StickerWrapper stickerWrapper5 = this.f;
                StickerWrapper stickerWrapper6 = null;
                if (stickerWrapper5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("duetLayoutEffect");
                    stickerWrapper5 = null;
                }
                stickerWrapper5.c = 1;
                C0RUZ c0ruz = this;
                StickerWrapper stickerWrapper7 = c0ruz.f;
                if (stickerWrapper7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("duetLayoutEffect");
                } else {
                    stickerWrapper6 = stickerWrapper7;
                }
                EffectResourceStickerView effectResourceStickerView3 = c0ruz.e;
                if (effectResourceStickerView3 != null) {
                    effectResourceStickerView3.LJIILL(stickerWrapper6.c, stickerWrapper6.e);
                }
                C0RUZ c0ruz2 = this;
                boolean z2 = z;
                EffectResourceStickerView effectResourceStickerView4 = c0ruz2.e;
                if (effectResourceStickerView4 != null) {
                    C1369740ldh.LJI(effectResourceStickerView4, true);
                }
                c0ruz2.d.LJIILLIIL(c0ruz2.getAdapterPosition(), z2);
                EffectResourceStickerView effectResourceStickerView5 = c0ruz2.e;
                if (effectResourceStickerView5 != null) {
                    C1369740ldh.LJI(effectResourceStickerView5, true);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                long j = jCurrentTimeMillis;
                String strValueOf = String.valueOf(e.getErrorCode());
                String msg = e.getMsg();
                Intrinsics.checkNotNullExpressionValue(msg, "getMsg(...)");
                CreativeMonitorExperiment.LJII("duet_progress_layout_download", new ALambdaS2S2101100_16(this, j, 0, strValueOf, msg, 0));
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11261f, this.b.getContext());
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
            public final void onProgress(Effect effect2, int i, long j) {
                StickerWrapper stickerWrapper5 = this.f;
                StickerWrapper stickerWrapper6 = null;
                if (stickerWrapper5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("duetLayoutEffect");
                    stickerWrapper5 = null;
                }
                stickerWrapper5.c = 5;
                StickerWrapper stickerWrapper7 = this.f;
                if (stickerWrapper7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("duetLayoutEffect");
                    stickerWrapper7 = null;
                }
                stickerWrapper7.e = i;
                C0RUZ c0ruz = this;
                StickerWrapper stickerWrapper8 = c0ruz.f;
                if (stickerWrapper8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("duetLayoutEffect");
                } else {
                    stickerWrapper6 = stickerWrapper8;
                }
                EffectResourceStickerView effectResourceStickerView3 = c0ruz.e;
                if (effectResourceStickerView3 != null) {
                    effectResourceStickerView3.LJIILL(stickerWrapper6.c, stickerWrapper6.e);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0RUZ(ShortVideoContext shortVideoContext, FrameLayout parent, C0GU1 effectPlatform, C0RUW onItemClickListener) throws Resources.NotFoundException {
        super(parent);
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        this.a = shortVideoContext;
        this.b = parent;
        this.c = effectPlatform;
        this.d = onItemClickListener;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0RUY
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.d.h2(true);
            }
        });
        Context context = parent.getContext();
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
        int iDip2Px = (int) UIUtils.dip2Px(10.0f);
        Intrinsics.checkNotNullParameter(effectResourceStickerViewBuild, "<this>");
        effectResourceStickerViewBuild.getImageView().setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
        C1369740ldh.LJFF(effectResourceStickerViewBuild);
        this.e = effectResourceStickerViewBuild;
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.by)).addView(effectResourceStickerViewBuild);
    }
}
