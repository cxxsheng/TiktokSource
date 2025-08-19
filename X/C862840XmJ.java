package X;

import O.O;
import Y.ACListenerS58S0100000_21;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0XmJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862840XmJ extends SearchBasePresenter {
    public final void onDescClickEvent() {
        C861140XjZ c861140XjZ;
        QLiveData<C861570XkG> qLiveData;
        QContext qContext = getQContext();
        if (qContext != null && (c861140XjZ = (C861140XjZ) qContext.vmOfManager(C861140XjZ.class)) != null && (qLiveData = c861140XjZ.n) != null) {
            C861570XkG c861570XkG = new C861570XkG(null, 65535);
            c861570XkG.LIZ(SearchCardParams.EnterDetailMethod.SINGLE_COMMENT);
            c861570XkG.LIZJ = 0;
            c861570XkG.LIZLLL = 0;
            c861570XkG.LJIIIIZZ = null;
            c861570XkG.LJIIIZ = null;
            c861570XkG.LJIIJ = "click_search_single_comment_card";
            qLiveData.postValue(c861570XkG);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        SimpleDraweeView simpleDraweeView;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AppCompatImageView appCompatImageView;
        String strC;
        Video video;
        UrlModel originCover;
        Comment comment;
        List<CommentImageStruct> imageList;
        CommentImageStruct commentImageStruct;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(model, "model");
        Aweme aweme = model.f8617m;
        if (aweme == null || (simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.k92)) == null || (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.tv_desc)) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.root)) == null || (appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.llo)) == null) {
            return;
        }
        appCompatImageView.setImageDrawable(ContextCompat.getDrawable(getView().getContext(), R.drawable.__res_0x7f0856ca));
        List<Comment> list = model.n;
        String strLIZLLL = null;
        if (list != null && (comment = (Comment) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && (imageList = comment.getImageList()) != null && (commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList, 0)) != null && commentImageStruct.getOriginUrl() != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = DimensUtilKt.LIZIZ(16);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
            }
        }
        Aweme aweme2 = getAweme();
        if (aweme2 != null && (video = aweme2.getVideo()) != null && (originCover = video.getOriginCover()) != null && (!C0G0D.LIZIZ(originCover.getUrlList()).isEmpty())) {
            FrescoHelper.LIZLLL(simpleDraweeView, originCover, simpleDraweeView.getWidth(), simpleDraweeView.getHeight(), null);
        }
        String desc = aweme.getDesc();
        if (desc != null && desc.length() != 0) {
            Regex regex = new Regex("#([^#]*)#");
            String desc2 = aweme.getDesc();
            if (desc2 == null) {
                desc2 = "";
            }
            strC = regex.replace(desc2, "");
        } else {
            User author = aweme.getAuthor();
            if (author != null) {
                strLIZLLL = UserNameUtils.LIZLLL(author);
            }
            strC = O.C("@", strLIZLLL, "发布的视频");
        }
        textView.setText(O.C("来源：", strC));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS58S0100000_21(this, 8));
    }
}
