package X;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915900Zph extends FrameLayout {
    public final View a;
    public final SmartImageView b;
    public final DuxTextView c;
    public final DuxTextView d;
    public final DuxTextView e;

    public final View getContainerView() {
        return this.a;
    }

    public final DuxTextView getNextText() {
        return this.d;
    }

    public final SmartImageView getPreIcon() {
        return this.b;
    }

    public final DuxTextView getPreText() {
        return this.c;
    }

    public final DuxTextView getTimeText() {
        return this.e;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.act18.com4.PreviewHotCommentView", "com_ss_android_ugc_aweme_feed_widget_activities_comment_PreviewHotCommentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C915900Zph(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d225a, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.krm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.krn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kro);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.krp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }

    public final void LIZ(ImageModel imageModel, AbstractC915910Zpi hotComment) {
        List<String> list;
        String strRelease;
        Intrinsics.checkNotNullParameter(hotComment, "hotComment");
        Spannable emojiV2 = null;
        if (imageModel != null) {
            list = imageModel.mUrls;
        } else {
            list = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
        lightenImageRequestBuilderLoad.into(this.b);
        lightenImageRequestBuilderLoad.display();
        this.c.setText(hotComment.getGuideText());
        DuxTextView duxTextView = this.d;
        C912940Zkv.LIZ.getClass();
        ILiveService iLiveServiceLIZIZ = C912940Zkv.LIZIZ();
        if (iLiveServiceLIZIZ != null) {
            emojiV2 = iLiveServiceLIZIZ.parseEmojiV2(new SpannableString(hotComment.getFeaturedChat()), C915890Zpg.LIZIZ(18));
        }
        duxTextView.setText(emojiV2);
        if (hotComment.getType() == 2) {
            this.e.setVisibility(8);
            return;
        }
        this.e.setVisibility(0);
        DuxTextView duxTextView2 = this.e;
        Long eventTime = hotComment.getEventTime();
        if (eventTime != null) {
            eventTime.longValue();
            long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - eventTime.longValue();
            if (jCurrentTimeMillis <= 30) {
                strRelease = "刚刚";
            } else if (jCurrentTimeMillis < 60) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(jCurrentTimeMillis);
                sb.append("秒前");
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(jCurrentTimeMillis / 60);
                sb2.append("分钟前");
                strRelease = StringBuilderCache.release(sb2);
            }
        } else {
            strRelease = "";
        }
        duxTextView2.setText(strRelease);
    }
}
