package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntriesScrollView;
import com.ss.android.ugc.aweme.profile.cardentry.DiamondCardEntryUtils;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotOptExp;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.10pg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19408110pg extends AbstractC19412610qP {
    public static final /* synthetic */ int B = 0;
    public final RunnableC19408210ph A;
    public final DmtTextView g;
    public final SmartImageView h;
    public final View i;
    public final SmartImageView j;
    public final DmtTextView k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public ProfileBubbleManager f3956m;
    public final AnimatorSet n;
    public final AnimatorSet o;
    public final AnimatorSet p;
    public final AnimatorSet q;
    public int r;
    public final InterpolatorC836940Wld s;

    /* renamed from: t, reason: collision with root package name */
    public final InterpolatorC836940Wld f3957t;
    public final InterpolatorC836940Wld u;
    public final InterpolatorC836940Wld v;
    public final InterpolatorC836940Wld w;
    public final InterpolatorC836940Wld x;
    public boolean y;
    public C19411410qD z;

    @Override // X.AbstractC19412610qP
    public final void LJIL(CharSequence charSequence) {
    }

    public final InterpolatorC836940Wld getCubic1() {
        return this.s;
    }

    public final InterpolatorC836940Wld getCubic2() {
        return this.f3957t;
    }

    public final InterpolatorC836940Wld getCubic3() {
        return this.u;
    }

    public final InterpolatorC836940Wld getCubic4() {
        return this.v;
    }

    public final InterpolatorC836940Wld getCubic5() {
        return this.w;
    }

    public final InterpolatorC836940Wld getCubic6() {
        return this.x;
    }

    @Override // X.AbstractC19412610qP
    public SmartImageView getIconView() {
        return this.h;
    }

    public final ProfileBubbleManager getProfileBubbleManager() {
        return this.f3956m;
    }

    public final boolean getShouldNotPop() {
        return this.y;
    }

    public final boolean getNoticeVisible() {
        if (this.r != 0) {
            return true;
        }
        return false;
    }

    public final String getIconStatusMobString() {
        C19411410qD c19411410qD = this.z;
        if (c19411410qD != null && c19411410qD.LIZ != null) {
            return "dynamic";
        }
        return "";
    }

    @Override // X.AbstractC19412610qP, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public boolean getPointVisible() {
        View view = this.i;
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public final void LJJIFFI() {
        if (this.n.isRunning()) {
            this.n.cancel();
        }
        if (this.o.isRunning()) {
            this.o.cancel();
        }
        if (this.p.isRunning()) {
            this.p.cancel();
        }
        if (this.q.isRunning()) {
            this.q.cancel();
        }
        this.z = null;
    }

    public final void setProfileBubbleManager(ProfileBubbleManager profileBubbleManager) {
        this.f3956m = profileBubbleManager;
    }

    public final void setShouldNotPop(boolean z) {
        this.y = z;
    }

    @Override // X.AbstractC19412610qP
    public final void LJJ(CharSequence charSequence) {
        DmtTextView dmtTextView = this.g;
        if (dmtTextView != null) {
            dmtTextView.setText(charSequence);
        }
    }

    public final void setNoticeData(C19411410qD info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.z = info;
    }

    @Override // X.AbstractC19412610qP, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final boolean LIZIZ(String str) {
        ProfileBubbleManager profileBubbleManager;
        if (this.y || (profileBubbleManager = this.f3956m) == null) {
            return false;
        }
        return ProfileBubbleManager.LJIIIIZZ(profileBubbleManager, str, this);
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LJIIL(boolean z) {
        if (z) {
            ViewUtils.LJIILLIIL(this.i);
        } else {
            ViewUtils.LJ(this.i);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LJIILLIIL(boolean z) {
        String cardId = getCardId();
        if (ProfileDotOptExp.LIZ() && cardId != null) {
            EventBusWrapper.post(new C19352110ge(cardId));
        } else {
            LJIIL(z);
        }
    }

    @Override // X.AbstractC19412610qP
    public final void LJIJJLI(UrlModel urlModel) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        int i = this.l;
        lightenImageRequestBuilderLoad.LJIILIIL = i;
        lightenImageRequestBuilderLoad.LJIILJJIL = i;
        lightenImageRequestBuilderLoad.into(this.h);
        lightenImageRequestBuilderLoad.display();
    }

    @Override // X.AbstractC19412610qP, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LIZJ(C19408410pj c19408410pj) {
        CardEntry cardEntry;
        UrlModel urlModel;
        if (c19408410pj != null && (cardEntry = c19408410pj.LIZLLL) != null) {
            DmtTextView dmtTextView = this.g;
            if (dmtTextView != null) {
                dmtTextView.setText(cardEntry.title);
            }
            if (TiktokSkinHelper.isNightMode()) {
                urlModel = cardEntry.iconDark;
            } else {
                urlModel = cardEntry.iconLight;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            int i = this.l;
            lightenImageRequestBuilderLoad.LJIILIIL = i;
            lightenImageRequestBuilderLoad.LJIILJJIL = i;
            lightenImageRequestBuilderLoad.into(this.h);
            lightenImageRequestBuilderLoad.display();
        }
    }

    @Override // X.AbstractC19412610qP, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.DiamondCardEntryView", "com_ss_android_ugc_aweme_profile_cardentry_DiamondCardEntryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJIIJ(UrlModel urlModel, String str, Runnable runnable) {
        this.r = 1;
        ProfileBubbleManager profileBubbleManager = this.f3956m;
        if (profileBubbleManager != null) {
            C10U2 c10u2LIZJ = profileBubbleManager.LIZJ();
            c10u2LIZJ.getClass();
            if (!c10u2LIZJ.LIZ.q.LIZLLL() && !c10u2LIZJ.LJIIIIZZ && !c10u2LIZJ.LJI) {
                if (urlModel != null || str != null) {
                    c10u2LIZJ.LJII = true;
                    if (urlModel != null) {
                        SmartImageView smartImageView = this.h;
                        if (smartImageView != null) {
                            smartImageView.setVisibility(8);
                        }
                        SmartImageView smartImageView2 = this.j;
                        if (smartImageView2 != null) {
                            smartImageView2.setVisibility(0);
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                        int i = this.l;
                        lightenImageRequestBuilderLoad.LJIILIIL = i;
                        lightenImageRequestBuilderLoad.LJIILJJIL = i;
                        lightenImageRequestBuilderLoad.into(this.j);
                        lightenImageRequestBuilderLoad.display();
                    }
                    if (str != null && str.length() != 0) {
                        DmtTextView dmtTextView = this.g;
                        if (dmtTextView != null) {
                            dmtTextView.setVisibility(8);
                        }
                        DmtTextView dmtTextView2 = this.k;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setVisibility(0);
                        }
                        DmtTextView dmtTextView3 = this.k;
                        if (dmtTextView3 != null) {
                            dmtTextView3.setText(str);
                        }
                    }
                    if (runnable != null) {
                        runnable.run();
                    }
                }
            }
        }
    }

    @Override // X.AbstractC19412610qP
    public final void LJIJI(UrlModel urlModel, String str, int i, final Runnable runnable) {
        String str2;
        this.r = 2;
        C19411410qD c19411410qD = new C19411410qD();
        c19411410qD.LIZ = urlModel;
        c19411410qD.LIZIZ = str;
        c19411410qD.LIZLLL = i;
        ProfileBubbleManager profileBubbleManager = this.f3956m;
        if (profileBubbleManager != null) {
            C10U2 c10u2LIZJ = profileBubbleManager.LIZJ();
            c10u2LIZJ.getClass();
            if (c10u2LIZJ.LJIIIZ && SystemClock.elapsedRealtime() - c10u2LIZJ.LJIIJ <= 2000 && !c10u2LIZJ.LIZ.q.LIZLLL() && !c10u2LIZJ.LJIIIIZZ && !c10u2LIZJ.LJI && c19411410qD.LIZ != null && (str2 = c19411410qD.LIZIZ) != null && str2.length() != 0) {
                c10u2LIZJ.LJI = true;
                final CardEntriesScrollView cardEntriesScrollViewLJIIIIZZ = c10u2LIZJ.LIZ.LJIIIIZZ();
                if (cardEntriesScrollViewLJIIIIZZ != null) {
                    setNoticeData(c19411410qD);
                    TimonTransmit.android_view_View_postDelayed(cardEntriesScrollViewLJIIIIZZ, new Runnable() { // from class: X.10q9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            final C19408110pg c19408110pg = this.a;
                            CardEntriesScrollView cardEntriesScrollView = cardEntriesScrollViewLJIIIIZZ;
                            final Runnable runnable2 = runnable;
                            C1222390ho2.LIZ(c19408110pg, cardEntriesScrollView, true, new int[]{0, 0}, new Runnable() { // from class: X.10qB
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c19408110pg.A.run();
                                    Runnable runnable3 = runnable2;
                                    if (runnable3 != null) {
                                        runnable3.run();
                                    }
                                }
                            });
                        }
                    }, 1000L);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19408110pg(int i, FragmentActivity context, IProfileCardEntryView.CardAppearance appearance, String str) {
        boolean z;
        super(i, context, appearance, str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        DiamondCardEntryUtils diamondCardEntryUtils = DiamondCardEntryUtils.LIZ;
        DiamondCardEntryUtils.LIZ.getClass();
        if (appearance.LIZJ == IProfileCardEntryView.CardAppearance.CardShowingStyle.DIAMOND_ICON) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = C841740WtN.h;
            ProfileLargeFontModeUtil.LIZ.getClass();
            C841740WtN.h = ProfileLargeFontModeUtil.LJIILL(24);
            C841740WtN.i = UnitUtils.dp2px(4.0d);
            C841740WtN.j = (-UnitUtils.dp2px(7.0d)) / 2;
        }
        if (appearance.LIZJ == IProfileCardEntryView.CardAppearance.CardShowingStyle.DIAMOND_WITH_BACKGROUND) {
            int i3 = C841740WtN.h;
            ProfileLargeFontModeUtil.LIZ.getClass();
            C841740WtN.h = ProfileLargeFontModeUtil.LJIILL(36);
            C841740WtN.i = UnitUtils.dp2px(8.0d);
            C841740WtN.j = -UnitUtils.dp2px(7.0d);
        }
        C841740WtN c841740WtN = new C841740WtN(context);
        this.l = C841740WtN.h;
        this.n = new AnimatorSet();
        this.o = new AnimatorSet();
        this.p = new AnimatorSet();
        this.q = new AnimatorSet();
        this.s = new InterpolatorC836940Wld(0.33f, 1.0f, 0.68f, 1.0f);
        this.f3957t = new InterpolatorC836940Wld(0.65f, 0.0f, 0.35f, 1.0f);
        this.u = new InterpolatorC836940Wld(0.76f, 0.0f, 0.24f, 1.0f);
        this.v = new InterpolatorC836940Wld(0.5f, 1.0f, 0.89f, 1.0f);
        this.w = new InterpolatorC836940Wld(0.32f, 0.0f, 0.67f, 0.0f);
        this.x = new InterpolatorC836940Wld(0.0f, 0.55f, 0.45f, 1.0f);
        this.A = new RunnableC19408210ph(this, appearance);
        this.g = c841740WtN.getMTitleText();
        this.h = c841740WtN.getMIconView();
        this.i = c841740WtN.getMYellowPoint();
        this.j = c841740WtN.getMNoticeIconView();
        this.k = c841740WtN.getMNoticeTitleText();
        addView(c841740WtN);
        setClipChildren(false);
    }

    public final ObjectAnimator LJJII(SmartImageView smartImageView, float f, float f2, InterpolatorC836940Wld interpolatorC836940Wld, long j) {
        Intrinsics.checkNotNull(smartImageView);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(smartImageView, "scaleX", f, f2);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(interpolatorC836940Wld);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    public final ObjectAnimator LJJIII(SmartImageView smartImageView, float f, float f2, InterpolatorC836940Wld interpolatorC836940Wld, long j) {
        Intrinsics.checkNotNull(smartImageView);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(smartImageView, "scaleY", f, f2);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(interpolatorC836940Wld);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }
}
