package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfilePoiInfo;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.base.model.user.ProfileTagContent;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0acU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946150acU extends FrameLayout implements InterfaceC946160acV {
    public ViewGroup a;
    public ImageView b;
    public ImageView c;
    public ImageView d;
    public TextView e;
    public HSImageView f;
    public C946140acT g;

    public final ViewGroup getContentView() {
        return this.a;
    }

    public final C946140acT getDataModel() {
        return this.g;
    }

    public final HSImageView getImageIcon() {
        return this.f;
    }

    public final ImageView getLeftImage() {
        return this.b;
    }

    public final ImageView getRightImage() {
        return this.c;
    }

    public final TextView getTextView() {
        return this.e;
    }

    public final ImageView getVerifyRightImage() {
        return this.d;
    }

    public final void setContentView(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.a = viewGroup;
    }

    public final void setImageIcon(HSImageView hSImageView) {
        Intrinsics.checkNotNullParameter(hSImageView, "<set-?>");
        this.f = hSImageView;
    }

    public final void setLeftImage(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.b = imageView;
    }

    public final void setRightImage(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.c = imageView;
    }

    public final void setTextView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.e = textView;
    }

    public final void setVerifyRightImage(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.d = imageView;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.sta7.tag.v.PoiTagView", "com_bytedance_android_live_profile_standard_tag_view_PoiTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C946150acU(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        if (ProfilePreInflateUtil.LIZ()) {
            ProfilePreInflateViewInfo profilePreInflateViewInfo = ProfilePreInflateViewInfo.TTLIVE_PROFILE_POI_TAG;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            ProfilePreInflateUtil.LIZJ(profilePreInflateViewInfo, context, layoutInflaterFrom, this, true);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d405a, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u1b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u1d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u1e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u0__res_0x7f0a89cd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u1c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u1s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C946140acT r8, com.bytedance.android.live.base.model.user.NewProfileUser r9) {
        /*
            r7 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "user"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r7.g = r8
            java.lang.Integer r0 = r8.LIZJ
            if (r0 == 0) goto L21
            int r1 = r0.intValue()
            android.widget.ImageView r0 = r7.b
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r0)
            r0 = -1
            if (r1 == r0) goto L21
            android.widget.ImageView r0 = r7.b
            r0.setImageResource(r1)
        L21:
            java.lang.String r0 = r8.LIZIZ
            r2 = 0
            if (r0 == 0) goto Lce
            int r1 = r0.length()
            r0 = 1
            if (r1 <= 0) goto Lce
        L2d:
            r6 = 2131107079(0x7f061d07, float:1.7826727E38)
            if (r0 == 0) goto L42
            android.widget.TextView r1 = r7.e
            java.lang.String r0 = r8.LIZIZ
            r1.setText(r0)
            android.widget.TextView r1 = r7.e
            int r0 = X.C1621630sBy.LJ(r6)
            r1.setTextColor(r0)
        L42:
            com.bytedance.android.live.api.IImageModel r5 = r8.LIZLLL
            r4 = 1092616192(0x41200000, float:10.0)
            if (r5 == 0) goto L7a
            com.bytedance.android.live.core.widget.HSImageView r3 = r7.f
            android.view.ViewGroup$LayoutParams r1 = r3.getLayoutParams()
            if (r1 == 0) goto Lcc
            r0 = 1091567616(0x41100000, float:9.0)
            int r0 = X.C1621630sBy.LIZJ(r0)
            r1.width = r0
            int r0 = X.C1621630sBy.LIZJ(r4)
            r1.height = r0
        L5e:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, r1)
            com.bytedance.android.live.core.widget.HSImageView r1 = r7.f
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.CENTER_INSIDE
            r1.setScaleType(r0)
            com.bytedance.android.live.core.widget.HSImageView r0 = r7.f
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r0)
            com.bytedance.android.live.core.widget.HSImageView r3 = r7.f
            int r1 = r7.getWidth()
            int r0 = r7.getHeight()
            com.bytedance.android.live.core.utils.ImageLoader.LJI(r3, r5, r1, r0)
        L7a:
            android.widget.ImageView r0 = r7.c
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r0)
            X.0rPs r0 = X.C0BZY.LIZ()
            if (r0 == 0) goto Lcb
            java.lang.Boolean r1 = r0.isAnchor()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lcb
            android.widget.TextView r1 = r7.e
            if (r1 == 0) goto L9c
            int r0 = X.C1621630sBy.LJ(r6)
            r1.setTextColor(r0)
        L9c:
            android.widget.ImageView r0 = r7.c
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            r0 = 1082130432(0x40800000, float:4.0)
            int r0 = X.C1621630sBy.LIZJ(r0)
            r1.setMargins(r0, r2, r2, r2)
            int r0 = X.C1621630sBy.LIZJ(r4)
            r1.width = r0
            int r0 = X.C1621630sBy.LIZJ(r4)
            r1.height = r0
            android.widget.ImageView r0 = r7.c
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
            android.widget.ImageView r1 = r7.c
            r0 = 2131256827(0x7f0865fb, float:1.8130452E38)
            r1.setImageResource(r0)
        Lcb:
            return
        Lcc:
            r1 = 0
            goto L5e
        Lce:
            r0 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C946150acU.LIZ(X.0acT, com.bytedance.android.live.base.model.user.NewProfileUser):void");
    }

    @Override // X.InterfaceC946160acV
    public final void LJ(NewProfileUser user, ProfileTagContent tagContent, InterfaceC954200apT tagItem, InterfaceC954850aqW profileContext) {
        Intrinsics.checkNotNullParameter(tagContent, "tagContent");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        Intrinsics.checkNotNullParameter(tagItem, "tagItem");
        LIZLLL(user, tagContent, tagItem, profileContext);
    }

    @Override // X.InterfaceC946160acV
    public final void LIZLLL(NewProfileUser user, ProfileTagContent tagContent, InterfaceC954200apT tagItem, InterfaceC954850aqW profileContext) {
        String content;
        ProfileCustomSkin profileCustomSkin;
        ProfileCustomSkin.TagUI tagUI;
        Intrinsics.checkNotNullParameter(tagContent, "tagContent");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        Intrinsics.checkNotNullParameter(tagItem, "tagItem");
        ProfilePoiInfo profilePoiInfo = user.baseProfileInfo.poiInfo;
        if (profilePoiInfo != null && profilePoiInfo.getPoiId() > 0) {
            C946140acT c946140acT = new C946140acT(7);
            IImageModel icon = null;
            if (profilePoiInfo != null) {
                content = profilePoiInfo.getContent();
            } else {
                content = null;
            }
            c946140acT.LIZIZ = content;
            if (profilePoiInfo != null) {
                icon = profilePoiInfo.getIcon();
            }
            c946140acT.LIZLLL = icon;
            String str = c946140acT.LIZIZ;
            if (str != null && str.length() > 0) {
                LIZ(c946140acT, user);
                ProfileSkin profileSkin = user.mProfileSkin;
                if (profileSkin != null && (profileCustomSkin = profileSkin.skin) != null && (tagUI = profileCustomSkin.tagSkin) != null) {
                    String str2 = tagUI.wordColor;
                    String str3 = tagUI.backgroundColor;
                    C953670aoc.LJ(this.b, str2);
                    C953670aoc.LJFF(this.a, str3);
                    C953670aoc.LJ(this.e, str2);
                }
            }
        }
    }
}
