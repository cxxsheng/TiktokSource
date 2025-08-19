package X;

import Y.ACListenerS40S0100000_2;
import Y.ATListenerS630S0100000_24;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import com.ss.android.ugc.aweme.comment.model.IMFastChatEmoji;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.IMFeedGuideBigFontV2Exp;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e5g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079570e5g extends MultiTypeViewHolder<CommentEmoji> {
    public final FrameLayout a;
    public final ImageView b;
    public final RemoteImageView c;
    public Function3<? super View, ? super CommentEmoji, ? super Integer, Unit> d;
    public CommentEmoji e;
    public final Drawable f;
    public String g;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1079570e5g(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d107d, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.hlz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mha);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.f = EmojiServiceProxy.get().getSmartAdapter().getRealDrawable(context, "[赞]");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 4661));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, new ATListenerS630S0100000_24(this, 22));
    }

    public final void h2(View view, boolean z) {
        float f;
        view.animate().cancel();
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        float f2 = 1.2f;
        if (z) {
            f = 1.2f;
        } else {
            f = 1.0f;
        }
        ViewPropertyAnimator viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(f);
        if (!z) {
            f2 = 1.0f;
        }
        viewPropertyAnimatorScaleX.scaleY(f2).setDuration(100L).start();
    }

    @Override // com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public final void bind(CommentEmoji commentEmoji, int i) {
        String displayName;
        UrlModel staticUrl;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        CommentEmoji item = commentEmoji;
        Intrinsics.checkNotNullParameter(item, "item");
        this.e = item;
        String str = "0";
        String displayName2 = null;
        if (item.LIZLLL() == null && item.LIZ() == null) {
            displayName = item.LJ();
            this.b.setVisibility(0);
            this.c.setVisibility(8);
            Drawable drawableLIZJ = item.LIZJ();
            if (drawableLIZJ != null) {
                this.b.setImageDrawable(drawableLIZJ);
            } else {
                this.b.setImageDrawable(this.f);
            }
            this.b.setContentDescription(displayName + ',' + this.b.getContext().getString(R.string.__res_0x7f11016c));
        } else {
            this.b.setVisibility(8);
            this.c.setVisibility(0);
            if (item.LIZ() != null) {
                ImFrescoUtils.INSTANCE.bindImage(this.c, item.LIZ(), "CommentEmojiBarAdapter");
                str = ProfileManager.VERSION;
                displayName = null;
            } else {
                Emoji emojiLIZLLL = item.LIZLLL();
                if (emojiLIZLLL != null) {
                    displayName = emojiLIZLLL.getDisplayName();
                } else {
                    displayName = null;
                }
                LoadParams.Builder builder = new LoadParams.Builder(this.c);
                Emoji emojiLIZLLL2 = item.LIZLLL();
                if (emojiLIZLLL2 != null) {
                    staticUrl = emojiLIZLLL2.getStaticUrl();
                } else {
                    staticUrl = null;
                }
                LoadParams loadParams = builder.LIZIZ;
                loadParams.LIZIZ = staticUrl;
                loadParams.LJI = false;
                C1883590z0U.LIZIZ(builder.LIZ());
            }
        }
        if (item instanceof IMFastChatEmoji) {
            if (IMFeedGuideBigFontV2Exp.LIZ()) {
                ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
                    marginLayoutParams.width = eCDensityUtil.getDp(34);
                    marginLayoutParams.height = eCDensityUtil.getDp(34);
                    marginLayoutParams.setMarginEnd(eCDensityUtil.getDp(6));
                    marginLayoutParams.setMargins(0, 0, eCDensityUtil.getDp(6), 0);
                }
            } else if (IMProxy.get().getFeedService().LIZJ()) {
                C19452010wl.LIZIZ.LIZIZ().LIZLLL(this.b, 32, 32, LargeFontRule.MAX_115);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            IMFastChatEmoji iMFastChatEmoji = (IMFastChatEmoji) item;
            eventMapBuilderNewBuilder.appendParam("source", iMFastChatEmoji.LJIIJ());
            Emoji emojiLIZLLL3 = item.LIZLLL();
            if (emojiLIZLLL3 != null) {
                displayName2 = emojiLIZLLL3.getDisplayName();
            }
            eventMapBuilderNewBuilder.appendParam("text", displayName2);
            eventMapBuilderNewBuilder.appendParam("is_recommend", iMFastChatEmoji.LJIIJJI() ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("index", i);
            eventMapBuilderNewBuilder.appendParam("group_id", iMFastChatEmoji.LJIIIZ());
            eventMapBuilderNewBuilder.appendParam("emoji_log_id", iMFastChatEmoji.LJIIIIZZ());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("im_aweme_fast_emoji_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.feedguide.unreadshare.view.CommentEmojiViewHolder", "com.ss.android.ugc.aweme.im.feedguide.unreadshare.view.CommentEmojiViewHolder", "bind", "(Lcom/ss/android/ugc/aweme/comment/model/CommentEmoji;I)V", "0");
            return;
        }
        C19452010wl.LIZIZ.LIZ().LIZIZ(this.b, 32, 32);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("is_preview_pic", str);
        if (displayName != null) {
            eventMapBuilder.appendParam("emoji_name", displayName);
        }
        eventMapBuilder.appendParam("enter_from", this.g);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_interaction_section_emoji_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.im.feedguide.unreadshare.view.CommentEmojiViewHolder", "com.ss.android.ugc.aweme.im.feedguide.unreadshare.view.CommentEmojiViewHolder", "bind", "(Lcom/ss/android/ugc/aweme/comment/model/CommentEmoji;I)V", "0");
    }
}
