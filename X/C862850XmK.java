package X;

import Y.ACListenerS58S0100000_21;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XmK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862850XmK extends SearchBasePresenter {
    public final void onDescClickEvent() {
        C861140XjZ c861140XjZ;
        QLiveData<C861570XkG> qLiveData;
        List<Comment> list;
        Comment comment;
        QContext qContext = getQContext();
        if (qContext != null && (c861140XjZ = (C861140XjZ) qContext.vmOfManager(C861140XjZ.class)) != null && (qLiveData = c861140XjZ.n) != null) {
            String cid = null;
            C861570XkG c861570XkG = new C861570XkG(null, 65535);
            c861570XkG.LIZ(SearchCardParams.EnterDetailMethod.SINGLE_COMMENT);
            c861570XkG.LIZJ = 0;
            c861570XkG.LIZLLL = 0;
            c861570XkG.LJIIIIZZ = 1;
            SearchCardParams searchCardParams = this.h;
            if (searchCardParams != null && (list = searchCardParams.n) != null && (comment = (Comment) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                cid = comment.getCid();
            }
            c861570XkG.LJIIIZ = cid;
            c861570XkG.LJIIJ = "click_search_single_comment_card";
            qLiveData.postValue(c861570XkG);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        UrlModel originUrl;
        ImageView.ScaleType scaleType;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Comment comment;
        List<CommentImageStruct> imageList;
        CommentImageStruct commentImageStruct;
        Intrinsics.checkNotNullParameter(model, "model");
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.k92);
        if (simpleDraweeView == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lmh)) == null) {
            return;
        }
        List<Comment> list = model.n;
        if (list != null && (comment = (Comment) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && (imageList = comment.getImageList()) != null && (commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList, 0)) != null) {
            originUrl = commentImageStruct.getOriginUrl();
        } else {
            originUrl = null;
        }
        if (originUrl == null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.topMargin = 0;
                marginLayoutParams2.bottomMargin = 0;
                marginLayoutParams2.rightMargin = 0;
                marginLayoutParams2.leftMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams2);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            simpleDraweeView.setVisibility(8);
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.topMargin = DimensUtilKt.LIZIZ(8);
            marginLayoutParams.bottomMargin = 0;
            marginLayoutParams.rightMargin = DimensUtilKt.LIZIZ(16);
            marginLayoutParams.leftMargin = DimensUtilKt.LIZIZ(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        simpleDraweeView.setVisibility(0);
        if ((originUrl.getWidth().intValue() * 1.0f) / (originUrl.getHeight().intValue() * 1.0f) < (simpleDraweeView.getWidth() * 1.0f) / (simpleDraweeView.getHeight() * 1.0f)) {
            scaleType = ImageView.ScaleType.CENTER_CROP;
        } else {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        simpleDraweeView.setScaleType(scaleType);
        FrescoHelper.LIZLLL(simpleDraweeView, originUrl, simpleDraweeView.getWidth(), simpleDraweeView.getHeight(), null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS58S0100000_21(this, 7));
    }
}
