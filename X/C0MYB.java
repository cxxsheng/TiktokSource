package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.Article;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.SubscribeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MYB, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MYB extends BasicViewHolder<C0MTW> {
    public RemoteImageView M4;
    public TextView N4;
    public TextView O4;
    public RemoteImageView P4;
    public TextView Q4;
    public View R4;
    public SubscribeContent S4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final int S2() {
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void B3() {
        List<Article> articleList;
        SubscribeContent subscribeContent = this.S4;
        if (subscribeContent != null) {
            articleList = subscribeContent.getArticleList();
        } else {
            articleList = null;
        }
        if (C1748690vUu.LIZIZ(articleList) && articleList != null) {
            articleList.get(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void F2() {
        IMUser singleChatFromUser;
        UrlModel avatarThumb;
        String nickName = null;
        if (this.u2) {
            singleChatFromUser = this.b2;
        } else {
            SessionInfo sessionInfo = this.n4;
            if (sessionInfo != null) {
                singleChatFromUser = sessionInfo.getSingleChatFromUser();
            } else {
                singleChatFromUser = null;
            }
        }
        RemoteImageView remoteImageView = this.M4;
        if (singleChatFromUser != null) {
            avatarThumb = singleChatFromUser.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        ImFrescoHelper.LIZ(remoteImageView, avatarThumb, "SubscribeViewHolder2");
        TextView textView = this.N4;
        if (textView != null) {
            if (singleChatFromUser != null) {
                nickName = singleChatFromUser.getNickName();
            }
            textView.setText(nickName);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.s3();
        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.z4u);
        this.N4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0pr_res_0x7f0aaddf);
        this.O4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0q2_res_0x7f0aae12);
        this.P4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nmx);
        this.Q4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nmy);
        this.R4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_view);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iLJ = ZoomUtils.LJ(context, 12.0d);
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            int iLJ2 = ZoomUtils.LJ(context2, 12.0d);
            View view = contentViewContainer.LIZ;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.width = -1;
                marginLayoutParams.leftMargin = iLJ;
                marginLayoutParams.rightMargin = iLJ2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MYB(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
        if (c0mysLIZ != null) {
            View view = this.R4;
            if (view != null) {
                view.setBackgroundResource(c0mysLIZ.LJIIJ);
            }
            TextView textView = this.N4;
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), c0mysLIZ.LJIIJJI));
            }
            TextView textView2 = this.O4;
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), c0mysLIZ.LJIIL));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void A2(IMUser iMUser, Message msg, int i) {
        UrlModel avatarThumb;
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.A2(iMUser, msg, i);
        RemoteImageView remoteImageView = this.M4;
        String nickName = null;
        if (iMUser != null) {
            avatarThumb = iMUser.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        ImFrescoHelper.LIZ(remoteImageView, avatarThumb, "SubscribeViewHolder1");
        TextView textView = this.N4;
        if (textView != null) {
            if (iMUser != null) {
                nickName = iMUser.getNickName();
            }
            textView.setText(nickName);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        List<Article> articleList;
        Article article;
        String title;
        long jLongValue;
        Long receiveTime;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        this.S4 = (SubscribeContent) item.LIZIZ;
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZ.setTag(50331648, 70);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.avatar_iv);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            TextView textView = this.O4;
            if (textView != null) {
                Context context = textView.getContext();
                SubscribeContent subscribeContent = this.S4;
                if (subscribeContent != null && (receiveTime = subscribeContent.getReceiveTime()) != null) {
                    jLongValue = receiveTime.longValue();
                } else {
                    jLongValue = 0;
                }
                textView.setText(TimeUtils.getCreateTimeDescription(context, jLongValue));
            }
            SubscribeContent subscribeContent2 = this.S4;
            UrlModel articleImg = null;
            if (subscribeContent2 != null) {
                articleList = subscribeContent2.getArticleList();
            } else {
                articleList = null;
            }
            if (C1748690vUu.LIZIZ(articleList)) {
                if (articleList != null) {
                    article = articleList.get(0);
                } else {
                    article = null;
                }
                TextView textView2 = this.Q4;
                if (textView2 != null) {
                    if (article != null) {
                        title = article.getTitle();
                    } else {
                        title = null;
                    }
                    textView2.setText(title);
                }
                RemoteImageView remoteImageView = this.P4;
                if (article != null) {
                    articleImg = article.getArticleImg();
                }
                ImFrescoHelper.LIZ(remoteImageView, articleImg, "SubscribeViewHolder");
            }
            this.V1.LJIIL(this.x);
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 274));
        }
    }
}
