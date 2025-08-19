package X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.sticker.view.AvatarWithBorderView;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.CircleImageView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SbU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728730SbU extends FrameLayout implements InterfaceC730060Sdd {
    public View a;
    public View b;
    public AvatarWithBorderView c;
    public CircleImageView d;
    public CircleImageView e;
    public DmtTextView f;
    public DmtTextView g;
    public DmtTextView h;
    public View i;
    public boolean j;
    public String k;

    public final View getBottomLine() {
        return this.i;
    }

    @Override // X.InterfaceC730060Sdd
    public View getContentView() throws Throwable {
        LIZLLL();
        return this;
    }

    public final View getGroupBottomLine() {
        return this.b;
    }

    public final View getGroupRightLine() {
        return this.a;
    }

    public final boolean getHasInit() {
        return this.j;
    }

    public final CircleImageView getIvOriginMusicCover() {
        return this.e;
    }

    public final AvatarWithBorderView getMAvatarView() {
        return this.c;
    }

    public final CircleImageView getMMusicCoverView() {
        return this.d;
    }

    public final String getTipsText() {
        return this.k;
    }

    public final DmtTextView getTvMusic() {
        return this.g;
    }

    public final DmtTextView getTvName() {
        return this.f;
    }

    public final DmtTextView getTvTips() {
        return this.h;
    }

    public final void LIZLLL() throws Throwable {
        UrlModel avatarThumb;
        if (this.j) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d447b, this, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j_l_res_0x7f0a45de);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j92);
        this.c = (AvatarWithBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.user_avatar);
        this.d = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rqq);
        this.e = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sqk);
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_name);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2p2_res_0x7f0aba92);
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_tips);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bxh);
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        AvatarWithBorderView avatarWithBorderView = this.c;
        if (avatarWithBorderView != null) {
            avatarWithBorderView.setBorderColor(R.color.__res_0x7f0603c5);
        }
        View view = this.a;
        if (view != null) {
            view.setVisibility(4);
        }
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C0TIK currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser();
        UrlModel avatarThumb2 = null;
        if (currentUser != null) {
            avatarThumb = currentUser.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        if (avatarThumb != null) {
            AvatarWithBorderView avatarWithBorderView2 = this.c;
            UrlModel avatarThumb3 = currentUser.getAvatarThumb();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iDip2Px = (int) UIUtils.dip2Px(context, 49.0f);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            AVFrescoHelper.bindImage(avatarWithBorderView2, avatarThumb3, iDip2Px, (int) UIUtils.dip2Px(context2, 49.0f));
        } else {
            AVFrescoHelper.bindDrawableResource(this.c, R.drawable.__res_0x7f08289a);
        }
        DmtTextView dmtTextView = this.f;
        if (dmtTextView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            sb.append(LIZJ(currentUser, resources));
            dmtTextView.setText(StringBuilderCache.release(sb));
        }
        CircleImageView circleImageView = this.e;
        if (currentUser != null) {
            avatarThumb2 = currentUser.getAvatarThumb();
        }
        AVFrescoHelper.bindImage(circleImageView, avatarThumb2, 27, 27);
        AVFrescoHelper.bindDrawableResource(this.d, R.drawable.__res_0x7f082895);
        DmtTextView dmtTextView2 = this.g;
        if (dmtTextView2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            Resources resources2 = context3.getResources();
            Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
            String string = context3.getString(R.string.__res_0x7f118c8f, LIZJ(currentUser, resources2));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            sb2.append(string);
            dmtTextView2.setText(StringBuilderCache.release(sb2));
        }
        this.j = true;
    }

    public final void setBottomLine(View view) {
        this.i = view;
    }

    public final void setGroupBottomLine(View view) {
        this.b = view;
    }

    public final void setGroupRightLine(View view) {
        this.a = view;
    }

    public final void setHasInit(boolean z) {
        this.j = z;
    }

    public final void setIvOriginMusicCover(CircleImageView circleImageView) {
        this.e = circleImageView;
    }

    public final void setMAvatarView(AvatarWithBorderView avatarWithBorderView) {
        this.c = avatarWithBorderView;
    }

    public final void setMMusicCoverView(CircleImageView circleImageView) {
        this.d = circleImageView;
    }

    public final void setTvMusic(DmtTextView dmtTextView) {
        this.g = dmtTextView;
    }

    public final void setTvName(DmtTextView dmtTextView) {
        this.f = dmtTextView;
    }

    public final void setTvTips(DmtTextView dmtTextView) {
        this.h = dmtTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C728730SbU(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC730060Sdd
    public final void LIZ(boolean z) throws Throwable {
        int i;
        LIZLLL();
        View view = this.b;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 4;
            }
            view.setVisibility(i);
        }
    }

    @Override // X.InterfaceC730060Sdd
    public final void LIZIZ(boolean z) throws Throwable {
        int i;
        LIZLLL();
        View view = this.a;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 4;
            }
            view.setVisibility(i);
        }
    }

    public void setTips(String tips) throws Throwable {
        Intrinsics.checkNotNullParameter(tips, "tips");
        LIZLLL();
        setTipsText(tips);
    }

    public final void setTipsText(String str) {
        DmtTextView dmtTextView = this.h;
        if (dmtTextView != null) {
            dmtTextView.setText(str);
        }
        this.k = str;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.v.FakeFeedView", "com_ss_android_ugc_aweme_sticker_view_FakeFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static String LIZJ(C0TIK c0tik, Resources resources) {
        String nickname;
        C2268221DjV.LIZ().getUiService().getClass();
        if (c0tik != null) {
            nickname = c0tik.getNickname();
        } else {
            nickname = null;
        }
        if (TextUtils.isEmpty(nickname)) {
            return resources.getText(R.string.app_name).toString();
        }
        return nickname;
    }
}
