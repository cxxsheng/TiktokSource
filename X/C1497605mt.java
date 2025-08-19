package X;

import Y.ACListenerS1S0201000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionCard;
import com.ss.android.ugc.aweme.im.sdk.module.subscription.SubscriptionArticleUIModel;
import com.ss.android.ugc.aweme.im.sdk.module.subscription.SubscriptionCardUIModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS11S1100100_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05mt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1497605mt extends AbstractC1334170kiK {
    public final Function2<SubscriptionCardUIModel, Integer, Unit> v;
    public List<SubscriptionCardUIModel> w;
    public final Set<Long> x;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        List<SubscriptionCardUIModel> list = this.w;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C1497605mt(Function2 clickCallBack) {
        Intrinsics.checkNotNullParameter(clickCallBack, "clickCallBack");
        this.v = clickCallBack;
        this.x = new LinkedHashSet();
    }

    public final SubscriptionCardUIModel LLLLLZ(long j) {
        List<SubscriptionCardUIModel> list = this.w;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((SubscriptionCardUIModel) next).getRawServerData().getCardId() == j) {
                obj = next;
                break;
            }
        }
        return (SubscriptionCardUIModel) obj;
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(parent.getContext(), R.color.__res_0x7f060198);
        this.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(parent);
        AppCompatTextView appCompatTextView = new AppCompatTextView(parent.getContext());
        appCompatTextView.setGravity(17);
        appCompatTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        appCompatTextView.setTextSize(13.0f);
        appCompatTextView.setText("加载中");
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(parent.getContext());
        appCompatTextView2.setGravity(17);
        appCompatTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        appCompatTextView2.setTextSize(13.0f);
        appCompatTextView2.setText(R.string.__res_0x7f11226e);
        View view = viewHolderOnCreateFooterViewHolder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
        DmtStatusView dmtStatusView = (DmtStatusView) view;
        DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
        builderNewBuilder.setEmptyView(appCompatTextView2);
        dmtStatusView.setBuilder(builderNewBuilder);
        Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a57, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C13323053e(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.v);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        long cardId;
        C13323053e c13323053e;
        SubscriptionArticleUIModel subscriptionArticleUIModel;
        GenericDraweeHierarchy genericDraweeHierarchy;
        SubscriptionCard rawServerData;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<SubscriptionCardUIModel> list = this.w;
        SubscriptionCardUIModel subscriptionCardUIModel = null;
        if (list != null && (subscriptionCardUIModel = list.get(i)) != null && (rawServerData = subscriptionCardUIModel.getRawServerData()) != null) {
            cardId = rawServerData.getCardId();
        } else {
            cardId = 0;
        }
        if (!this.x.contains(Long.valueOf(cardId)) && subscriptionCardUIModel != null) {
            C1866710yZG.LJFF("box_message_card_show", C1498005mx.LIZIZ(subscriptionCardUIModel, i));
        }
        this.x.add(Long.valueOf(cardId));
        if ((holder instanceof C13323053e) && (c13323053e = (C13323053e) holder) != null) {
            if (subscriptionCardUIModel == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pos:");
                sb.append(i);
                sb.append(" uimodel null");
                IMLog.e("SubscriptionMessage", StringBuilderCache.release(sb));
                return;
            }
            UrlModel avatar = subscriptionCardUIModel.getAvatar();
            if (avatar != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(C2227308hI.LIZ(avatar));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_callerId(lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load, "SubscriptionMessageHeader");
                lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13323053e.itemView, R.id.iv_avatar));
                lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.display();
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13323053e.itemView, R.id._2r__res_0x7f0abaea)).setText(subscriptionCardUIModel.getName());
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13323053e.itemView, R.id.yep)).setText(subscriptionCardUIModel.getTs());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13323053e.itemView, R.id.nf__res_0x7f0a5a76), new ACListenerS1S0201000_2(i, c13323053e, subscriptionCardUIModel, 35));
            subscriptionCardUIModel.getRawServerData().getCardId();
            List<SubscriptionArticleUIModel> articleList = subscriptionCardUIModel.getArticleList();
            if (articleList == null || (subscriptionArticleUIModel = articleList.get(0)) == null) {
                return;
            }
            if (!PlatformAbility.LIZIZ.getApplication().isNightMode() && (genericDraweeHierarchy = (GenericDraweeHierarchy) ((DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13323053e.itemView, R.id.j7v)).getHierarchy()) != null) {
                genericDraweeHierarchy.setFailureImage(R.drawable.__res_0x7f080945);
            }
            UrlModel img = subscriptionArticleUIModel.getImg();
            if (img != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(C2227308hI.LIZ(img));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_callerId(lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load2, "SubscriptionMessagecontent");
                lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load2.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13323053e.itemView, R.id.j7v));
                lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load2.display();
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13323053e.itemView, R.id.tv_title)).setText(subscriptionArticleUIModel.getTitle());
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13323053e.itemView, R.id._23a_res_0x7f0abcaa)).setText(subscriptionArticleUIModel.getReadCount());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c13323053e.itemView, new ACListenerS1S0201000_2(i, subscriptionArticleUIModel, subscriptionCardUIModel, 32));
            ALambdaS11S1100100_8 aLambdaS11S1100100_8 = new ALambdaS11S1100100_8(c13323053e, subscriptionCardUIModel.getRawServerData().getUserId(), subscriptionCardUIModel.getRawServerData().getSecUid(), 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13323053e.itemView, R.id.iv_avatar), new ACListenerS1S0201000_2(i, subscriptionCardUIModel, aLambdaS11S1100100_8, 33));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c13323053e.itemView, R.id._2r__res_0x7f0abaea), new ACListenerS1S0201000_2(i, subscriptionCardUIModel, aLambdaS11S1100100_8, 34));
        }
    }
}
