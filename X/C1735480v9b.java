package X;

import Y.ACListenerS46S0200000_34;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.experiment.AbEmojiFlashingBlackListSettings;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyViewModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.model.GifReplyBean;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v9b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735480v9b extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int e = 0;
    public final Lazy a;
    public final Lazy b;
    public GifReplyBean c;
    public final Drawable d;

    public final RemoteImageView h2() {
        return (RemoteImageView) this.a.getValue();
    }

    public final GifRecomReplyViewModel i2() {
        return (GifRecomReplyViewModel) this.b.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1735480v9b(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 371));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 249));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS46S0200000_34(itemView, this, 3));
        h2().setOutlineProvider(new ViewOutlineProvider() { // from class: X.0xYi
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                int width = view.getWidth();
                int height = view.getHeight();
                this.LIZ.getClass();
                outline.setRoundRect(0, 0, width, height, UnitUtils.dp2px(6.0d));
            }
        });
        h2().setClipToOutline(true);
        this.d = AppCompatResources.getDrawable(itemView.getContext(), R.drawable.im_placeholder_gif_search);
    }

    public static void k2(GifReplyBean gifReplyBean) {
        if (!AbEmojiFlashingBlackListSettings.LIZ(20)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadCardImg,data=");
        sb.append(gifReplyBean);
        IMLog.LIZIZ("GifRecomReplyViewHolder", StringBuilderCache.release(sb));
        boolean zIsAnimate = gifReplyBean.isAnimate();
        UrlModel animateUrl = gifReplyBean.getAnimateUrl();
        if (animateUrl == null && (animateUrl = gifReplyBean.getStaticUrl()) == null) {
            return;
        }
        Pair pair = new Pair(Integer.valueOf(gifReplyBean.getWidth()), Integer.valueOf(gifReplyBean.getHeight()));
        if (!zIsAnimate) {
            pair = C576710Mcs.LIZ(508, gifReplyBean.getWidth(), gifReplyBean.getHeight());
        }
        LoadParams.Builder builder = new LoadParams.Builder(null);
        builder.LIZIZ.LIZLLL = ((Number) pair.getFirst()).intValue();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        LoadParams loadParams = builder.LIZIZ;
        loadParams.LJ = iIntValue;
        loadParams.LIZIZ = animateUrl;
        loadParams.LJIILJJIL = true;
        BaseRequestListener baseRequestListener = new BaseRequestListener() { // from class: X.0v9d
            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
                super.onRequestSuccess(imageRequest, str, z);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preloadBig-onRequestSuccess() called with: request = ");
                sb2.append(imageRequest);
                sb2.append(", requestId = ");
                sb2.append(str);
                sb2.append(", isPrefetch = ");
                sb2.append(z);
                IMLog.LIZIZ("GifRecomReplyViewHolder", StringBuilderCache.release(sb2));
            }
        };
        LoadParams loadParams2 = builder.LIZIZ;
        loadParams2.LJFF = baseRequestListener;
        loadParams2.LJIIJ = "reply_emoji_thumbnail_preload";
        loadParams2.LJIILIIL = Priority.LOW;
        loadParams2.LJI = zIsAnimate;
        EmojiServiceProxy.get().LJIJI(builder.LIZ());
    }

    public final void l2(Integer num, Integer num2) throws Resources.NotFoundException {
        int iIntValue;
        int i;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        int dimensionPixelSize = ((ContextThemeWrapper) context).getResources().getDimensionPixelSize(R.dimen.__res_0x7f07067d);
        int iIntValue2 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        if (iIntValue != 0 && iIntValue2 != 0) {
            i = (iIntValue * dimensionPixelSize) / iIntValue2;
        } else {
            i = dimensionPixelSize;
        }
        Pair pair = new Pair(Integer.valueOf(i), Integer.valueOf(dimensionPixelSize));
        ViewGroup.LayoutParams layoutParams = h2().getLayoutParams();
        layoutParams.height = ((Number) pair.getSecond()).intValue();
        layoutParams.width = ((Number) pair.getFirst()).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(h2(), layoutParams);
    }

    public final void j2(GifReplyBean gifReplyBean, int i) {
        String conversationId;
        if (gifReplyBean == null || gifReplyBean.isLoadingData()) {
            return;
        }
        GifRecomReplyViewModel gifRecomReplyViewModelI2 = i2();
        gifRecomReplyViewModelI2.getClass();
        if (((List) gifRecomReplyViewModelI2.j.getValue()).contains(gifReplyBean)) {
            IMLog.LIZIZ("GifRecomReplyViewHolder", "logEmojiShow already show");
            return;
        }
        ((List) gifRecomReplyViewModelI2.j.getValue()).add(gifReplyBean);
        String str = null;
        Emoji emojiTransformToEmoji = gifReplyBean.transformToEmoji(true);
        C1739040vFL c1739040vFL = new C1739040vFL();
        c1739040vFL.LIZ.LIZ = "chat";
        c1739040vFL.LIZ.LJJIFFI = "similar_reply";
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        c1739040vFL.LIZ(EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emojiTransformToEmoji.getStickerType())));
        SessionInfo sessionInfo = i2().g;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        C1739000vFH c1739000vFH = c1739040vFL.LIZ;
        c1739000vFH.LJIIIIZZ = conversationId;
        c1739000vFH.LJIILLIIL = "chat";
        SessionInfo sessionInfo2 = i2().g;
        if (sessionInfo2 != null) {
            if (sessionInfo2.isSingleChat()) {
                str = "private";
            } else if (sessionInfo2.isGroupChat()) {
                str = "group";
            } else {
                str = "";
            }
        }
        c1739040vFL.LIZ.LJIIJ = str;
        String str2 = i2().f;
        C1739000vFH c1739000vFH2 = c1739040vFL.LIZ;
        c1739000vFH2.LJIJI = str2;
        c1739000vFH2.LJJI = false;
        String str3 = i2().f10458m;
        C1739000vFH c1739000vFH3 = c1739040vFL.LIZ;
        c1739000vFH3.LJJII = str3;
        c1739000vFH3.LJ = "similar_reply";
        int iHashCode = gifReplyBean.hashCode();
        BaseEmoji baseEmoji = new BaseEmoji();
        baseEmoji.LIZLLL = emojiTransformToEmoji;
        EmojiBusinessMobHelper.LJIIJ(20, c1739000vFH3, iHashCode, baseEmoji, i, true, false, false, 128);
    }
}
