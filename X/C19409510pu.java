package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.cardentry.cardmanage.NoticeType;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10pu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19409510pu extends AbstractC19412610qP implements InterfaceC19413910qc, InterfaceC19418310rK {
    public static final /* synthetic */ int F = 0;
    public final InterpolatorC836940Wld A;
    public final InterpolatorC836940Wld B;
    public boolean C;
    public C19411410qD D;
    public final RunnableC19409610pv E;
    public final C19410610q5 g;
    public final IProfileCardEntryView.CardAppearance h;
    public final InterfaceC19411510qE i;
    public final C841760WtP j;
    public final DmtTextView k;
    public final SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final View f3958m;
    public final SmartImageView n;
    public final DmtTextView o;
    public final int p;
    public final InterfaceC19414010qd q;
    public final AnimatorSet r;
    public final AnimatorSet s;

    /* renamed from: t, reason: collision with root package name */
    public final AnimatorSet f3959t;
    public final AnimatorSet u;
    public int v;
    public final InterpolatorC836940Wld w;
    public final InterpolatorC836940Wld x;
    public final InterpolatorC836940Wld y;
    public final InterpolatorC836940Wld z;

    @Override // X.AbstractC19412610qP
    public final void LJIL(CharSequence charSequence) {
    }

    public final C19410610q5 getBuilder() {
        return this.g;
    }

    public final InterpolatorC836940Wld getCubic1() {
        return this.w;
    }

    public final InterpolatorC836940Wld getCubic2() {
        return this.x;
    }

    public final InterpolatorC836940Wld getCubic3() {
        return this.y;
    }

    public final InterpolatorC836940Wld getCubic4() {
        return this.z;
    }

    public final InterpolatorC836940Wld getCubic5() {
        return this.A;
    }

    public final InterpolatorC836940Wld getCubic6() {
        return this.B;
    }

    @Override // X.AbstractC19412610qP
    public SmartImageView getIconView() {
        return this.l;
    }

    public final boolean getShouldNotPop() {
        return this.C;
    }

    @Override // X.InterfaceC19418310rK
    public View getEditIconView() {
        return this.j.getEditIcon();
    }

    public final boolean getNoticeVisible() {
        if (this.v != 0) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC19412610qP
    public View getTitleView() {
        return this.j.getTitleText();
    }

    public final String getIconStatusMobString() {
        C19411410qD c19411410qD = this.D;
        if (c19411410qD != null && c19411410qD.LIZ != null) {
            return "dynamic";
        }
        return "";
    }

    @Override // X.AbstractC19412610qP, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public boolean getPointVisible() {
        View view = this.f3958m;
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC19412610qP
    public final void LJIJJ() {
        SmartImageView smartImageView = this.l;
        Intrinsics.checkNotNull(smartImageView);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(smartImageView, "rotation", 0.0f, 15.0f, -15.0f, 15.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.start();
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LJIILLIIL(boolean z) {
        LJIIL(z);
    }

    public final void setShouldNotPop(boolean z) {
        this.C = z;
    }

    @Override // X.AbstractC19412610qP
    public final void LJJ(CharSequence charSequence) {
        DmtTextView dmtTextView = this.k;
        if (dmtTextView != null) {
            dmtTextView.setText(charSequence);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LJIIL(boolean z) {
        if (z) {
            ViewUtils.LJIILLIIL(this.f3958m);
        } else {
            ViewUtils.LJ(this.f3958m);
        }
    }

    @Override // X.AbstractC19412610qP
    public final void LJIJJLI(UrlModel urlModel) {
        SmartImageView smartImageView = this.l;
        int i = this.p;
        LJIIZILJ(smartImageView, i, i, urlModel, R.drawable.__res_0x7f0826b5);
    }

    public final void setMaxWidth(int i) {
        DmtTextView dmtTextView = this.k;
        if (dmtTextView != null) {
            dmtTextView.setMaxWidth(i);
        }
        DmtTextView dmtTextView2 = this.o;
        if (dmtTextView2 != null) {
            dmtTextView2.setMaxWidth(i);
        }
    }

    public final void setMinWidth(int i) {
        DmtTextView dmtTextView = this.k;
        if (dmtTextView != null) {
            dmtTextView.setMinWidth(i);
        }
        DmtTextView dmtTextView2 = this.o;
        if (dmtTextView2 != null) {
            dmtTextView2.setMinWidth(i);
        }
    }

    @Override // X.AbstractC19412610qP, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final boolean LIZIZ(String str) {
        InterfaceC19411510qE interfaceC19411510qE;
        if (str == null || this.C || (interfaceC19411510qE = this.i) == null) {
            return false;
        }
        return interfaceC19411510qE.LIZIZ(str, this, null);
    }

    @Override // X.AbstractC19412610qP, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LIZJ(C19408410pj c19408410pj) {
        CardEntry cardEntry;
        UrlModel urlModel;
        if (c19408410pj != null && (cardEntry = c19408410pj.LIZLLL) != null) {
            DmtTextView dmtTextView = this.k;
            if (dmtTextView != null) {
                dmtTextView.setText(cardEntry.title);
            }
            if (TiktokSkinHelper.isNightMode()) {
                urlModel = cardEntry.iconDark;
            } else {
                urlModel = cardEntry.iconLight;
            }
            SmartImageView smartImageView = this.l;
            int i = this.p;
            LJIIZILJ(smartImageView, i, i, urlModel, R.drawable.__res_0x7f0826b5);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.cardmanage.cardview.FunctionCardEntryView", "com_ss_android_ugc_aweme_profile_cardentry_cardmanage_cardview_FunctionCardEntryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C19409510pu(C19410610q5 builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Context context = builder.LIZ;
        IProfileCardEntryView.CardAppearance cardAppearance = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        IProfileCardEntryView.CardAppearance cardAppearance2 = builder.LIZIZ;
        if (cardAppearance2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appearance");
            cardAppearance2 = null;
        }
        String str = builder.LIZJ;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardId");
            str = null;
        }
        super(builder.LIZLLL, context, cardAppearance2, str);
        this.g = builder;
        Context context2 = builder.LIZ;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        IProfileCardEntryView.CardAppearance cardAppearance3 = builder.LIZIZ;
        if (cardAppearance3 != null) {
            cardAppearance = cardAppearance3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("appearance");
        }
        this.h = cardAppearance;
        this.i = builder.LJ;
        C841760WtP c841760WtP = new C841760WtP(context2);
        this.j = c841760WtP;
        this.p = C841760WtP.i;
        this.q = builder.LJFF;
        this.r = new AnimatorSet();
        this.s = new AnimatorSet();
        this.f3959t = new AnimatorSet();
        this.u = new AnimatorSet();
        this.w = new InterpolatorC836940Wld(0.33f, 1.0f, 0.68f, 1.0f);
        this.x = new InterpolatorC836940Wld(0.65f, 0.0f, 0.35f, 1.0f);
        this.y = new InterpolatorC836940Wld(0.76f, 0.0f, 0.24f, 1.0f);
        this.z = new InterpolatorC836940Wld(0.5f, 1.0f, 0.89f, 1.0f);
        this.A = new InterpolatorC836940Wld(0.32f, 0.0f, 0.67f, 0.0f);
        this.B = new InterpolatorC836940Wld(0.0f, 0.55f, 0.45f, 1.0f);
        this.E = new RunnableC19409610pv(this);
        this.k = c841760WtP.getTitleText();
        this.l = c841760WtP.getIconView();
        this.f3958m = c841760WtP.getYellowPoint();
        this.n = c841760WtP.getNoticeIconView();
        this.o = c841760WtP.getNoticeTitleText();
        addView(c841760WtP);
        setClipToPadding(false);
        setClipChildren(false);
    }

    @Override // X.InterfaceC19418310rK
    public final void LIZ(int i, int i2) {
        this.j.setPadding(0, i, 0, i2);
        this.j.setClipToPadding(false);
    }

    @Override // X.InterfaceC19413910qc
    public final void LJFF(C19411410qD c19411410qD, Runnable runnable) {
        InterfaceC19414010qd interfaceC19414010qd = this.q;
        if (interfaceC19414010qd != null && interfaceC19414010qd.LIZIZ(NoticeType.DYNAMIC)) {
            this.v = 2;
            this.D = c19411410qD;
            this.E.run();
            if (runnable != null) {
                runnable.run();
            }
            InterfaceC19414010qd interfaceC19414010qd2 = this.q;
            if (interfaceC19414010qd2 != null) {
                interfaceC19414010qd2.LIZ(NoticeType.DYNAMIC);
            }
        }
    }

    @Override // X.InterfaceC19418310rK
    public final void LJIIJJI(Drawable src, Drawable background, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(background, "background");
        this.j.getEditIcon().setImageDrawable(src);
        this.j.getEditIcon().setBackground(background);
        ImageView editIcon = this.j.getEditIcon();
        if (z) {
            str = "添加";
        } else {
            str = "删除";
        }
        editIcon.setContentDescription(str);
    }

    @Override // X.AbstractC19412610qP, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final boolean LIZLLL(String str, boolean z, long j, Runnable runnable) {
        InterfaceC19411510qE interfaceC19411510qE;
        if (this.C || (interfaceC19411510qE = this.i) == null) {
            return false;
        }
        return interfaceC19411510qE.LIZ(str, this, z, j, runnable);
    }

    @Override // X.AbstractC19412610qP
    public final void LJIJI(UrlModel urlModel, String str, int i, Runnable runnable) {
        this.v = 2;
        if (urlModel != null && str != null && str.length() != 0) {
            C19411410qD c19411410qD = new C19411410qD();
            c19411410qD.LIZ = urlModel;
            c19411410qD.LIZIZ = str;
            c19411410qD.LIZLLL = i;
            InterfaceC19414010qd interfaceC19414010qd = this.q;
            if (interfaceC19414010qd != null && interfaceC19414010qd.LIZIZ(NoticeType.DYNAMIC_REAL_TIME)) {
                this.v = 2;
                this.D = c19411410qD;
                this.E.run();
                runnable.run();
                InterfaceC19414010qd interfaceC19414010qd2 = this.q;
                if (interfaceC19414010qd2 != null) {
                    interfaceC19414010qd2.LIZ(NoticeType.DYNAMIC_REAL_TIME);
                }
            }
        }
    }

    public final ObjectAnimator LJJIFFI(SmartImageView smartImageView, float f, float f2, InterpolatorC836940Wld interpolatorC836940Wld, long j) {
        Intrinsics.checkNotNull(smartImageView);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(smartImageView, "scaleX", f, f2);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(interpolatorC836940Wld);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    public final ObjectAnimator LJJII(SmartImageView smartImageView, float f, float f2, InterpolatorC836940Wld interpolatorC836940Wld, long j) {
        Intrinsics.checkNotNull(smartImageView);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(smartImageView, "scaleY", f, f2);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(interpolatorC836940Wld);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }
}
