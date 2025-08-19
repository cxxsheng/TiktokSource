package X;

import Y.ACListenerS20S0200000_7;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.AwemeWrapper;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.CommonCard;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import defpackage.v2;
import java.text.SimpleDateFormat;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344210DUq extends FrameLayout {
    public final ECDraweeView a;
    public final TextView b;
    public final ECDraweeView c;
    public final TextView d;
    public final TextView e;
    public Aweme f;
    public Integer g;
    public DoubleFeedViewModel h;
    public LifecycleOwner i;
    public InterfaceC202620149v j;
    public CommonCard k;
    public final SimpleDateFormat l;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.videoexpandcontent.videodoublefeeddetail.v.DoubleFeedEvaluationCardView", "com_ss_android_ugc_aweme_commerce_sdk_videoexpandcontent_videodoublefeeddetail_view_DoubleFeedEvaluationCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C344210DUq(Context context) throws Exception {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = new SimpleDateFormat("mm:ss");
        if (C1027220cjF.LIZIZ().getViewByAsyncInflater(context, R.layout.__res_0x7f0d0d1b, this, true) == null) {
            C618600O7z.LIZ(context, R.layout.__res_0x7f0d0d1b, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hzd);
        this.a = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hzf);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hzg);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hzb);
        this.c = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hza);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hzc);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hzh);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS20S0200000_7(context, this, 40));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS20S0200000_7(context, this, 41));
        }
    }

    private final void setAuthorInfo(User user) {
        UrlModel avatarThumb;
        List<String> urlList;
        String uri;
        int iIntValue;
        String str;
        ECDraweeView eCDraweeView;
        Integer height;
        Integer width;
        String nickname = null;
        if (user != null) {
            avatarThumb = user.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        ECUrlModel eCUrlModel = new ECUrlModel();
        if (avatarThumb != null) {
            urlList = avatarThumb.getUrlList();
        } else {
            urlList = null;
        }
        eCUrlModel.setUrlList(urlList);
        if (avatarThumb != null) {
            uri = avatarThumb.getUri();
        } else {
            uri = null;
        }
        eCUrlModel.setUri(uri);
        int iIntValue2 = -1;
        if (avatarThumb != null && (width = avatarThumb.getWidth()) != null) {
            iIntValue = width.intValue();
        } else {
            iIntValue = -1;
        }
        eCUrlModel.setWidth(iIntValue);
        if (avatarThumb != null && (height = avatarThumb.getHeight()) != null) {
            iIntValue2 = height.intValue();
        }
        eCUrlModel.setHeight(iIntValue2);
        List<String> urlList2 = eCUrlModel.getUrlList();
        if (urlList2 != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2);
        } else {
            str = null;
        }
        if (C1027390cjW.LIZ(str) && (eCDraweeView = this.c) != null) {
            C1894460zI1 c1894460zI1 = C1894460zI1.LIZ;
            C0DOK.LIZ(c1894460zI1).setCallerContext(eCDraweeView, "ec_goods_feed", "glass_evaluation_card_author");
            C0DOK.LIZ(c1894460zI1).bindImage(eCDraweeView, eCUrlModel, eCUrlModel.getWidth(), eCUrlModel.getHeight());
        }
        TextView textView = this.d;
        if (textView != null) {
            if (user != null) {
                nickname = user.getNickname();
            }
            textView.setText(nickname);
        }
    }

    private final void setVideoInfo(Aweme aweme) {
        List<String> urlList;
        String uri;
        int iIntValue;
        String str;
        int duration;
        Video video;
        ECDraweeView eCDraweeView;
        Video video2;
        UrlModel cover;
        Integer height;
        Video video3;
        UrlModel cover2;
        Integer width;
        Video video4;
        UrlModel cover3;
        Video video5;
        UrlModel cover4;
        ECUrlModel eCUrlModel = new ECUrlModel();
        String desc = null;
        if (aweme != null && (video5 = aweme.getVideo()) != null && (cover4 = video5.getCover()) != null) {
            urlList = cover4.getUrlList();
        } else {
            urlList = null;
        }
        eCUrlModel.setUrlList(urlList);
        if (aweme != null && (video4 = aweme.getVideo()) != null && (cover3 = video4.getCover()) != null) {
            uri = cover3.getUri();
        } else {
            uri = null;
        }
        eCUrlModel.setUri(uri);
        int iIntValue2 = -1;
        if (aweme != null && (video3 = aweme.getVideo()) != null && (cover2 = video3.getCover()) != null && (width = cover2.getWidth()) != null) {
            iIntValue = width.intValue();
        } else {
            iIntValue = -1;
        }
        eCUrlModel.setWidth(iIntValue);
        if (aweme != null && (video2 = aweme.getVideo()) != null && (cover = video2.getCover()) != null && (height = cover.getHeight()) != null) {
            iIntValue2 = height.intValue();
        }
        eCUrlModel.setHeight(iIntValue2);
        List<String> urlList2 = eCUrlModel.getUrlList();
        if (urlList2 != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2);
        } else {
            str = null;
        }
        if (C1027390cjW.LIZ(str) && (eCDraweeView = this.a) != null) {
            C1894460zI1 c1894460zI1 = C1894460zI1.LIZ;
            C0DOK.LIZ(c1894460zI1).setCallerContext(eCDraweeView, "ec_goods_feed", "glass_evaluation_card_cover");
            C0DOK.LIZ(c1894460zI1).bindImage(eCDraweeView, eCUrlModel, eCUrlModel.getWidth(), eCUrlModel.getHeight());
        }
        TextView textView = this.b;
        if (textView != null) {
            SimpleDateFormat simpleDateFormat = this.l;
            if (aweme != null && (video = aweme.getVideo()) != null) {
                duration = video.getDuration();
            } else {
                duration = 0;
            }
            textView.setText(simpleDateFormat.format(Integer.valueOf(duration)));
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            if (aweme != null) {
                desc = aweme.getDesc();
            }
            textView2.setText(desc);
        }
    }

    public final void LIZ(CommonCard commonCard, Integer num, DoubleFeedViewModel doubleFeedViewModel, LifecycleOwner lifecycleOwner, InterfaceC202620149v onAwemeListExitListener) {
        Aweme aweme;
        AwemeWrapper videoCardInfo;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(onAwemeListExitListener, "onAwemeListExitListener");
        this.k = commonCard;
        User author = null;
        if (commonCard != null && (videoCardInfo = commonCard.getVideoCardInfo()) != null) {
            aweme = videoCardInfo.getAweme();
        } else {
            aweme = null;
        }
        this.f = aweme;
        this.g = num;
        this.h = doubleFeedViewModel;
        this.i = lifecycleOwner;
        this.j = onAwemeListExitListener;
        setVideoInfo(aweme);
        Aweme aweme2 = this.f;
        if (aweme2 != null) {
            author = aweme2.getAuthor();
        }
        setAuthorInfo(author);
    }
}
