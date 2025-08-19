package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.FontStyle;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.head.view.CommentInfoVO;
import com.bytedance.android.shopping.anchorv4.voavhs.head.view.FeaturedComment;
import com.bytedance.android.shopping.anchorv4.voavhs.head.view.HeadCommentInfoView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Cca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321730Cca extends FrameLayout {
    public final Lazy a;

    private final SimpleDraweeView getBgView() {
        return (SimpleDraweeView) this.a.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C321730Cca(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(context, 456));
        addView(getBgView(), -1, -1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0cca, this, true), R.id.icn).setBackgroundColor(C333640Cvn.LIZIZ(R.color.__res_0x7f061982));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.v.AnchorV4FeaturedCommentView", "com_bytedance_android_shopping_anchorv4_voavhs_head_view_AnchorV4FeaturedCommentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(C0CWX c0cwx, InterfaceC321340Cbx interfaceC321340Cbx, boolean z) {
        ECUrlModel eCUrlModel;
        String str;
        FeaturedComment featuredComment;
        FeaturedComment featuredComment2;
        List<CommentInfoVO> featuredCommentList;
        CommentInfoVO commentInfoVO;
        ECUrlModel remote;
        FontStyle fontStyle;
        TextWithOneIconElementView textWithOneIconElementView;
        ECUrlModel remote2;
        TextWithOneIconElement featuredTitle;
        FeaturedComment featuredComment3;
        SimpleDraweeView bgView = getBgView();
        TextWithOneIconElement moreCommentTitle = null;
        if (c0cwx != null) {
            eCUrlModel = c0cwx.LIZIZ;
        } else {
            eCUrlModel = null;
        }
        ECFrescoHelper.bindImage(bgView, eCUrlModel);
        TextWithOneIconElementView textWithOneIconElementView2 = (TextWithOneIconElementView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icy);
        if (textWithOneIconElementView2 != null) {
            if (c0cwx != null && (featuredComment3 = c0cwx.LIZ) != null) {
                featuredTitle = featuredComment3.getFeaturedTitle();
            } else {
                featuredTitle = null;
            }
            TextWithOneIconElementView.LIZ(textWithOneIconElementView2, featuredTitle, null, false, null, 14);
        }
        int i = 0;
        for (Object obj : CollectionsKt__CollectionsKt.listOf((Object[]) new HeadCommentInfoView[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icl), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icm)})) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj;
            if (c0cwx != null && (featuredComment2 = c0cwx.LIZ) != null && (featuredCommentList = featuredComment2.getFeaturedCommentList()) != null && (commentInfoVO = (CommentInfoVO) CollectionsKt___CollectionsKt.getOrNull(featuredCommentList, i)) != null) {
                Intrinsics.checkNotNull(view);
                view.setVisibility(0);
                ImageModel userAvatar = commentInfoVO.getUserAvatar();
                if (userAvatar != null && (remote2 = userAvatar.getRemote()) != null) {
                    ECFrescoHelper.bindImage((GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icp), remote2);
                }
                TextWithOneIconElement userName = commentInfoVO.getUserName();
                if (userName != null && (textWithOneIconElementView = (TextWithOneIconElementView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icr)) != null) {
                    TextWithOneIconElementView.LIZ(textWithOneIconElementView, userName, null, false, null, 14);
                }
                TextElement content = commentInfoVO.getContent();
                if (content != null && (fontStyle = content.getFontStyle()) != null) {
                    fontStyle.setLine(2);
                }
                TextElementView textElementView = (TextElementView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ico);
                if (textElementView != null) {
                    textElementView.LJIJJ(content);
                }
                ImageModel photo = commentInfoVO.getPhoto();
                if (photo != null && (remote = photo.getRemote()) != null) {
                    ECFrescoHelper.bindImage((GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icq), remote);
                }
            } else {
                Intrinsics.checkNotNull(view);
                view.setVisibility(8);
            }
            i = i2;
        }
        TextWithOneIconElementView textWithOneIconElementView3 = (TextWithOneIconElementView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ics);
        if (textWithOneIconElementView3 != null) {
            if (z) {
                textWithOneIconElementView3.setVisibility(8);
            } else {
                textWithOneIconElementView3.setVisibility(0);
                if (c0cwx != null && (featuredComment = c0cwx.LIZ) != null) {
                    moreCommentTitle = featuredComment.getMoreCommentTitle();
                }
                TextWithOneIconElementView.LIZ(textWithOneIconElementView3, moreCommentTitle, null, false, null, 14);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textWithOneIconElementView3, new ACListenerS40S0100000_2(interfaceC321340Cbx, 862));
            }
        }
        if (c0cwx == null || (str = c0cwx.LIZJ) == null) {
            str = "图片，商品评论";
        }
        setContentDescription(str);
        if (z) {
            setBackgroundColor(-1);
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0Cdx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ImageView imageView = new ImageView(this.a.getContext());
                    this.a.addView(imageView, -1, -1);
                    this.a.buildDrawingCache();
                    Bitmap drawingCache = this.a.getDrawingCache();
                    if (drawingCache != null) {
                        imageView.setImageBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(drawingCache));
                    }
                }
            }, 300L);
        }
        if (c0cwx != null && c0cwx.LIZLLL) {
            return;
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.08Gi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.icn);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    int i3 = marginLayoutParams.leftMargin;
                    marginLayoutParams.bottomMargin = i3;
                    marginLayoutParams.topMargin = i3;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
                }
            }
        });
    }
}
