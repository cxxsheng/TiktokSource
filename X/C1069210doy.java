package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.util.FontName;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.comment.ab.SearchAdNewCommentStyleAb;
import com.ss.android.ugc.aweme.ad.comment.view.AdEllipsizeEndTextView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchViewCheckShowService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* renamed from: X.0doy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069210doy extends C1069200dox {
    public final int L;
    public final int M;
    public ImageView N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f2894O;

    @Override // X.C1069200dox
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // X.C1069200dox
    public String getEventType() {
        return "general_search";
    }

    @Override // X.C1069200dox
    public final void LIZJ() {
        EventBusWrapper.register(this);
    }

    @Override // X.C1069200dox, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    @Override // X.C1069200dox
    public final int LJFF() {
        Lazy lazy = SearchAdNewCommentStyleAb.LIZ;
        if (((Boolean) SearchAdNewCommentStyleAb.LIZ.getValue()).booleanValue()) {
            return R.layout.__res_0x7f0d1e81;
        }
        return R.layout.__res_0x7f0d1d92;
    }

    @Override // X.C1069200dox
    public Drawable getCommentLikeBeforeDrawable() {
        this.D.LIZIZ();
        InterfaceC1069290dp6 interfaceC1069290dp6 = this.D;
        Context context = this.l.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Drawable drawableLIZ = interfaceC1069290dp6.LIZ(context, false);
        Intrinsics.checkNotNull(drawableLIZ);
        return drawableLIZ;
    }

    @Override // X.C1069200dox
    public final void LIZLLL() {
        boolean z;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        SearchData searchAdData;
        Integer commentMaxLine;
        AwemeRawAd awemeRawAdLIZIZ3;
        SearchData searchAdData2;
        Integer commentRaw;
        Aweme aweme2;
        AwemeRawAd awemeRawAdLIZIZ4;
        SearchData searchAdData3;
        Aweme aweme3 = this.y;
        if (aweme3 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && (searchAdData2 = awemeRawAdLIZIZ3.getSearchAdData()) != null && (commentRaw = searchAdData2.getCommentRaw()) != null && commentRaw.intValue() == 1 && (aweme2 = this.y) != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (searchAdData3 = awemeRawAdLIZIZ4.getSearchAdData()) != null && Intrinsics.areEqual(searchAdData3.isWeakStyle(), Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Aweme aweme4 = this.y;
            if (aweme4 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme4)) != null && (searchAdData = awemeRawAdLIZIZ2.getSearchAdData()) != null && (commentMaxLine = searchAdData.getCommentMaxLine()) != null) {
                int iIntValue = commentMaxLine.intValue();
                MentionTextView mentionTextView = this.d;
                Intrinsics.checkNotNull(mentionTextView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ad.comment.view.AdEllipsizeEndTextView");
                ((AdEllipsizeEndTextView) mentionTextView).setEllipsizeEnable(true);
                this.d.setMaxLines(iIntValue);
            } else {
                MentionTextView mentionTextView2 = this.d;
                Intrinsics.checkNotNull(mentionTextView2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ad.comment.view.AdEllipsizeEndTextView");
                ((AdEllipsizeEndTextView) mentionTextView2).setEllipsizeEnable(false);
                this.d.setMaxLines(UserPublishActiveness.INVALID_VALUE);
            }
        } else if ((this.d instanceof AdEllipsizeEndTextView) && (aweme = this.y) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getSearchAdData() != null) {
            MentionTextView mentionTextView3 = this.d;
            Intrinsics.checkNotNull(mentionTextView3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ad.comment.view.AdEllipsizeEndTextView");
            ((AdEllipsizeEndTextView) mentionTextView3).setEllipsizeEnable(true);
            this.d.setMaxLines(1);
            MentionTextView mentionTextView4 = this.d;
            Intrinsics.checkNotNull(mentionTextView4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ad.comment.view.AdEllipsizeEndTextView");
            ((AdEllipsizeEndTextView) mentionTextView4).setEndText("... 更多");
            MentionTextView mentionTextView5 = this.d;
            Intrinsics.checkNotNull(mentionTextView5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ad.comment.view.AdEllipsizeEndTextView");
            ((AdEllipsizeEndTextView) mentionTextView5).setClickEndTextCallBack(new ALambdaS855S0100000_24(this, 179));
            this.d.setMovementMethod(LinkMovementMethod.getInstance());
        }
        this.d.setTextColor(this.M);
        this.d.setText(getData().getCommentInfo());
    }

    @Override // X.C1069200dox
    public final void LJ() {
        User author;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        super.LJ();
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        this.f.setVisibility(8);
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = this.N;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        this.c.setTextColor(this.L);
        C0X2Q.LIZIZ(this.c, getCommentColorMode());
        this.c.setFontType(FontName.REGULAR);
        Aweme aweme2 = this.y;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null && author.isAdFake() && (aweme = this.y) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getAdAvatarLinkTagStyle() == 1) {
            if (this.N == null) {
                ImageView imageView3 = new ImageView(getContext());
                this.N = imageView3;
                imageView3.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0825a1));
                FrameLayout frameLayout = this.b;
                if (frameLayout != null) {
                    frameLayout.setClipChildren(false);
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                float f = 2;
                layoutParams.leftMargin = (int) (UIUtils.dip2Px(getContext(), 33.0f) / f);
                layoutParams.topMargin = (int) (UIUtils.dip2Px(getContext(), 24.0f) / f);
                FrameLayout frameLayout2 = this.b;
                if (frameLayout2 != null) {
                    frameLayout2.addView(this.N, layoutParams);
                }
            }
            ImageView imageView4 = this.N;
            if (imageView4 != null) {
                imageView4.setVisibility(0);
                return;
            }
            return;
        }
        ImageView imageView5 = this.N;
        if (imageView5 == null) {
            return;
        }
        imageView5.setVisibility(8);
    }

    @Subscribe
    public final void onAdCommentDiggEvent(C1069400dpH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIJJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1069210doy(Context context) {
        super(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.L = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060198);
        this.M = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextPrimary);
        SearchViewCheckShowService.LJI().LIZLLL(this, new Runnable() { // from class: X.0doz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                AwemeRawAd awemeRawAdLIZIZ;
                Aweme aweme = this.a.y;
                if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                    C197M.LJIIJ("othershow", String.valueOf(awemeRawAdLIZIZ.getCreativeId()), awemeRawAdLIZIZ.getLogExtra());
                }
            }
        });
    }

    @Override // X.C1069200dox
    public final void LIZIZ(boolean z) {
        super.LIZIZ(z);
        ImageView imageView = this.l;
        if (imageView != null) {
            imageView.getLayoutParams().height = UnitUtils.dp2px(18.0d);
            this.l.getLayoutParams().width = UnitUtils.dp2px(18.0d);
            this.l.requestLayout();
        }
    }

    @Override // X.C1069200dox, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.com4.v.SearchAdCommentView", "com_ss_android_ugc_aweme_ad_comment_view_SearchAdCommentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C1069200dox
    public final void LJIILLIIL(View view) throws JSONException {
        Aweme aweme;
        int i;
        String string;
        InterfaceC1069260dp3 interfaceC1069260dp3;
        if (view != null && getData() != null && (aweme = this.y) != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.y);
            Intrinsics.checkNotNull(awemeRawAdLIZIZ);
            this.B = view.getId();
            int id = view.getId();
            int i2 = 0;
            if (id == R.id.oa8) {
                if (LJIIJ()) {
                    return;
                }
                CommentStruct data = getData();
                if (getData().getUserDigged() != 1) {
                    i2 = 1;
                }
                data.setUserDigged(i2);
                LJIJJ();
                this.z.storeInt(getDiggSpKey(), getData().getUserDigged());
                return;
            }
            if (id != R.id.title && id != R.id.avatar && id != R.id.ean) {
                if (id == R.id.comment_container || id == R.id.e42 || id == R.id.content || id == R.id.eda) {
                    if (view.getId() == R.id.content && this.f2894O) {
                        this.f2894O = false;
                        return;
                    }
                    WeakReference<InterfaceC1069260dp3> weakReference = this.A;
                    if (weakReference != null && (interfaceC1069260dp3 = weakReference.get()) != null) {
                        interfaceC1069260dp3.LIZJ(this);
                    }
                    LJJ(awemeRawAdLIZIZ, false);
                    return;
                }
                return;
            }
            if (C1069410dpI.LIZ(getEventType())) {
                i = 22;
            } else {
                i = 4;
            }
            LJIILL(i);
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            if (awemeRawAdLIZIZ.getCreativeId() != null) {
                string = awemeRawAdLIZIZ.getCreativeId().toString();
            } else {
                string = "";
            }
            C197M.LJIIJ("click", string, logExtra);
            C1678580tfp.LIZIZ(this.y, "click");
        }
    }

    public final void LJJ(AwemeRawAd awemeRawAd, boolean z) {
        String str;
        Integer numValueOf;
        Integer numValueOf2;
        String str2;
        C21403318ii c21403318ii = (C21403318ii) ((LinkedHashMap) C21403418ij.LIZ).get(awemeRawAd.getCreativeIdStr());
        String str3 = null;
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("result_ad", awemeRawAd, "otherclick", null);
        if (z) {
            str = "comment_all";
        } else {
            str = "comment_sign";
        }
        c19818112ZcLJ.LIZLLL(str, "refer");
        if (c21403318ii != null) {
            numValueOf = Integer.valueOf(c21403318ii.LIZ);
        } else {
            numValueOf = null;
        }
        c19818112ZcLJ.LIZJ(numValueOf, "ad_rit");
        if (c21403318ii != null) {
            numValueOf2 = Integer.valueOf(c21403318ii.LIZIZ);
        } else {
            numValueOf2 = null;
        }
        c19818112ZcLJ.LIZJ(numValueOf2, "pricing_type");
        if (c21403318ii != null) {
            str2 = c21403318ii.LIZJ;
        } else {
            str2 = null;
        }
        c19818112ZcLJ.LIZJ(str2, "business_type");
        if (c21403318ii != null) {
            str3 = c21403318ii.LIZLLL;
        }
        c19818112ZcLJ.LIZJ(str3, Scene.SCENE_SERVICE);
        c19818112ZcLJ.LIZJ(Long.valueOf(C877410YNk.LIZJ(this.y)), "comment_count");
        c19818112ZcLJ.LJIIIZ();
    }
}
