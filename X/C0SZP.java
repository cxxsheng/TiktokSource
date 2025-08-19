package X;

import Y.AObjectS308S0100000_17;
import Y.AObjectS60S1100000_17;
import Y.ARunnableS353S0100000_17;
import Y.AUListenerS0S0100008_17;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.story.gesture.StoryStickerGestureLayout;
import com.ss.android.ugc.aweme.sticker.text.StoryTextStickerViewModel;
import com.ss.android.ugc.aweme.story.shootvideo.IMEditActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0SZP, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SZP implements InterfaceC1363420lTV, InterfaceC741650SwK {
    public VideoPublishEditModel B;
    public final AppCompatActivity a;
    public final FrameLayout c;
    public final View d;
    public StoryStickerGestureLayout e;
    public InterfaceC727130SXk f;
    public C0SEV g;
    public C744010T0i h;
    public InterfaceC726750SVy i;
    public int j;
    public int k;
    public Rect l;

    /* renamed from: m, reason: collision with root package name */
    public HandlerC285110Azi f2208m;
    public C0S1H n;
    public C0SZQ p;
    public int q;
    public TextStickerInputLayout r;
    public AnonymousClass0493 s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2209t;
    public C1363400lTT u;
    public long v;
    public C728380Sav w;
    public C0SYC y;
    public StoryTextStickerViewModel z;
    public final List<C744010T0i> b = new ArrayList();
    public boolean o = true;
    public boolean A = false;
    public final boolean x = false;

    public final StoryTextStickerViewModel LIZLLL() {
        if (this.z == null) {
            this.z = (StoryTextStickerViewModel) C1AO0.LIZ(this.a).LIZ(StoryTextStickerViewModel.class);
        }
        return this.z;
    }

    public final List<String> LIZIZ() {
        List<C744010T0i> list = this.b;
        if (list != null && ((ArrayList) list).size() != 0) {
            ArrayList arrayList = new ArrayList(((ArrayList) this.b).size());
            Iterator it = ((ArrayList) this.b).iterator();
            while (it.hasNext()) {
                arrayList.add(((C744010T0i) it.next()).getText());
            }
            return arrayList;
        }
        return null;
    }

    public final void LJ() {
        List<C744010T0i> list = this.b;
        if (list != null && ((ArrayList) list).size() > 0) {
            Iterator it = ((ArrayList) this.b).iterator();
            while (it.hasNext()) {
                C744010T0i c744010T0i = (C744010T0i) it.next();
                C744130T0u c744130T0u = c744010T0i.d;
                boolean z = c744010T0i.r.LJIIIIZZ;
                c744130T0u.LJI = z;
                if (z) {
                    c744010T0i.setShowHelpBox(false);
                }
            }
        }
    }

    public final int LIZJ() {
        List<C744010T0i> list = this.b;
        if (list == null || ((ArrayList) list).size() == 0) {
            return 0;
        }
        int size = 0;
        for (int i = 0; i < ((ArrayList) this.b).size(); i++) {
            for (TextStickerTextWrap textStickerTextWrap : ((C744030T0k) ((ArrayList) this.b).get(i)).getTextWrapList()) {
                if (textStickerTextWrap != null) {
                    size += textStickerTextWrap.getStrPair().getSecond().size();
                }
            }
        }
        return size;
    }

    public final void LJIIIZ() {
        ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
        this.l = new Rect(0, 0, layoutParams.width, layoutParams.height);
        C728380Sav c728380Sav = this.w;
        if (c728380Sav != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.c, c728380Sav);
        }
        AppCompatActivity appCompatActivity = this.a;
        int i = this.j;
        C728380Sav c728380Sav2 = new C728380Sav(appCompatActivity);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C706770RhA.LJIIIZ(appCompatActivity), C728380Sav.LJIJJLI(appCompatActivity));
        layoutParams2.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c728380Sav2, layoutParams2);
        c728380Sav2.setDeltaX(i);
        this.w = c728380Sav2;
        this.c.addView(c728380Sav2);
    }

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardModify(int i) {
        TextStickerInputLayout textStickerInputLayout = this.r;
        if (!textStickerInputLayout.f9681m) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textStickerInputLayout.r.getLayoutParams();
            layoutParams.bottomMargin += i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textStickerInputLayout.r, layoutParams);
        }
    }

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardShow(int i) {
        if (!this.f2209t) {
            return;
        }
        C744010T0i c744010T0i = this.h;
        if (c744010T0i != null) {
            c744010T0i.LJIIL();
        }
        this.r.LJIIIIZZ();
        this.r.LJIILL(i);
    }

    public final void LJFF(C744010T0i c744010T0i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.c, c744010T0i);
        ((ArrayList) this.b).remove(c744010T0i);
        InterfaceC727130SXk interfaceC727130SXk = this.f;
        if (interfaceC727130SXk != null) {
            C727110SXi c727110SXi = (C727110SXi) interfaceC727130SXk;
            c727110SXi.getClass();
            CreativeMonitorExperiment.LJII("text_delete", new AObjectS308S0100000_17(c727110SXi, 30));
        }
    }

    public final void LJI(boolean z) {
        this.o = z;
        List<C744010T0i> list = this.b;
        if (list != null && list.size() > 0) {
            Iterator<C744010T0i> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().setEnableEdit(z);
            }
        }
    }

    public final void LJII(boolean z) {
        if (((ArrayList) this.b).size() == 0) {
            return;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((C744010T0i) it.next()).LJJIIZI(0.3137255f, z);
        }
    }

    public final void LIZ(C744010T0i c744010T0i) {
        if (this.c != null && c744010T0i != null && this.w != null) {
            StoryStickerGestureLayout storyStickerGestureLayout = this.e;
            if (storyStickerGestureLayout != null) {
                storyStickerGestureLayout.setHightLayerListenerToFirst(this.p);
            }
            if (this.c.getChildCount() > 1) {
                FrameLayout frameLayout = this.c;
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, frameLayout.getChildCount() - 1) != c744010T0i) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.c, c744010T0i);
                    this.c.addView(c744010T0i);
                }
            }
            if (((ArrayList) this.b).size() > 1 && ((ArrayList) this.b).get(0) != c744010T0i) {
                ((ArrayList) this.b).remove(c744010T0i);
                ((ArrayList) this.b).add(0, c744010T0i);
            }
            if (((ArrayList) this.b).size() > 0) {
                ((ArrayList) this.b).get(0);
            }
        }
    }

    public final void LJIIIIZZ(C744010T0i c744010T0i) throws Resources.NotFoundException {
        this.f2209t = true;
        if (c744010T0i == null) {
            TextStickerInputLayout textStickerInputLayout = this.r;
            int flag = TextStickerEditText.FillMode.MODE_TEXT_COLOR.getFlag();
            int iLIZJ = LIZJ();
            textStickerInputLayout.getClass();
            textStickerInputLayout.LJIIIZ(C744300T1l.LJ(""), flag, -1, 2, null, true, 28, iLIZJ);
            this.h = null;
            return;
        }
        this.r.LJIIIZ(c744010T0i.getTextWrapList(), c744010T0i.getCurMode().getFlag(), c744010T0i.getCurColor(), c744010T0i.getCurAlignTxt(), c744010T0i.getCurFontType(), false, c744010T0i.getData().getFontSize(), LIZJ());
    }

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardHide(int i) throws Resources.NotFoundException {
        if (!this.f2209t) {
            return;
        }
        this.r.LIZIZ(true);
        List<TextStickerTextWrap> textWrapList = this.r.getTextWrapList();
        if (C744300T1l.LJIILJJIL(textWrapList)) {
            C744010T0i c744010T0i = this.h;
            int iLJII = 28;
            if (c744010T0i != null) {
                c744010T0i.getData();
                this.h.LJ(TextStickerEditText.FillMode.getFillMode(this.r.getCurTxtMode()), this.r.getCurColor(), this.r.getAlignTxt(), C0T36.LJIIIIZZ().LIZIZ);
                C744010T0i c744010T0i2 = this.h;
                if (C0T36.LJII(C0T36.LJIIIIZZ().LIZIZ) > 0) {
                    iLJII = C0T36.LJII(C0T36.LJIIIIZZ().LIZIZ);
                }
                c744010T0i2.setFontSize(iLJII);
                C744010T0i c744010T0i3 = this.h;
                c744010T0i3.LJI(c744010T0i3.getData().getEffectTextLayoutConfig(), textWrapList);
            } else if (((ArrayList) this.b).size() >= this.q) {
                C0SXE.LIZ(null, "StoryTextStickerController");
            } else {
                final TextStickerData textStickerData = new TextStickerData("", this.r.getCurTxtMode(), this.r.getCurColor(), this.r.getAlignTxt(), C0T36.LJIIIIZZ().LIZIZ);
                textStickerData.setEditCenterPoint(this.r.getEditInputScreenCenterPoint());
                textStickerData.setTextWrapList(textWrapList);
                if (C0T36.LJII(C0T36.LJIIIIZZ().LIZIZ) > 0) {
                    iLJII = C0T36.LJII(C0T36.LJIIIIZZ().LIZIZ);
                }
                textStickerData.setFontSize(iLJII);
                this.r.setData(textStickerData);
                final AppCompatActivity appCompatActivity = this.a;
                final HandlerC285110Azi handlerC285110Azi = this.f2208m;
                final boolean z = this.x;
                final int top = this.c.getTop();
                C744010T0i c744010T0i4 = new C744010T0i(appCompatActivity, handlerC285110Azi, textStickerData, z, top) { // from class: X.0LLD
                    public int D;

                    public final int getTopMargin() {
                        return this.D;
                    }

                    @Override // X.C744010T0i
                    public RectF getBubbleShowLimitRect() {
                        int iLJIILIIL;
                        int i2;
                        int i3;
                        RectF bubbleShowLimitRect = super.getBubbleShowLimitRect();
                        if (this.D > 0 && (i2 = this.D) > (iLJIILIIL = C706770RhA.LJIILIIL(getContext())) && (i3 = i2 - (iLJIILIIL / 2)) > 0) {
                            float f = i3;
                            bubbleShowLimitRect.top += f;
                            bubbleShowLimitRect.bottom += f;
                        }
                        return bubbleShowLimitRect;
                    }

                    public final void setTopMargin(int i2) {
                        this.D = i2;
                    }

                    @Override // X.C744010T0i, X.C744030T0k, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.v.StoryTextStickerView", "com_ss_android_ugc_aweme_editSticker_text_view_StoryTextStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(appCompatActivity, handlerC285110Azi, textStickerData, z);
                        Intrinsics.checkNotNullParameter(appCompatActivity, "context");
                        Intrinsics.checkNotNullParameter(handlerC285110Azi, "handler");
                        Intrinsics.checkNotNullParameter(textStickerData, "data");
                        this.D = top;
                    }
                };
                ((ArrayList) this.b).add(0, c744010T0i4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c744010T0i4, new FrameLayout.LayoutParams(-1, -1));
                this.c.addView(c744010T0i4);
                this.h = c744010T0i4;
                c744010T0i4.setOnEditClickListener(new InterfaceC744180T0z() { // from class: X.0SYb
                    @Override // X.InterfaceC744180T0z
                    public final void LJ(C744010T0i c744010T0i5) {
                    }

                    @Override // X.InterfaceC744180T0z
                    public final void LJFF(C744010T0i c744010T0i5) {
                    }

                    @Override // X.InterfaceC744180T0z
                    public final void LJIIIIZZ(C744010T0i c744010T0i5) {
                        this.LIZ.LJFF(c744010T0i5);
                    }

                    @Override // X.InterfaceC744180T0z
                    public final float LIZ(float f) {
                        C728380Sav c728380Sav = this.LIZ.w;
                        if (c728380Sav != null) {
                            return c728380Sav.LIZ(f);
                        }
                        return f;
                    }

                    @Override // X.InterfaceC744180T0z
                    public final void LJII(C744010T0i c744010T0i5) {
                        boolean hasReadTextAudio;
                        this.LIZ.LIZLLL().cl1(true);
                        this.LIZ.LJ();
                        this.LIZ.getClass();
                        if (c744010T0i5 != null && c744010T0i5.getData() != null) {
                            hasReadTextAudio = c744010T0i5.getData().getHasReadTextAudio();
                        } else {
                            hasReadTextAudio = false;
                        }
                        C2268221DjV.LIZ().LJIIZILJ().ce().LJIILL(this.LIZ.B, hasReadTextAudio);
                    }

                    @Override // X.InterfaceC744180T0z
                    public final void LJI(C744010T0i c744010T0i5, boolean z2) throws Resources.NotFoundException {
                        if (C2268221DjV.LIZ().LJIIZILJ().ce().LJIJ(this.LIZ.a)) {
                            return;
                        }
                        if (z2) {
                            C0SZP c0szp = this.LIZ;
                            if (!c0szp.LIZLLL().Yk1(c0szp.a).getInTimeEditView()) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                C0SZP c0szp2 = this.LIZ;
                                if (jCurrentTimeMillis - c0szp2.v > 500) {
                                    c0szp2.h = c744010T0i5;
                                    c0szp2.LJIIIIZZ(c744010T0i5);
                                    InterfaceC727130SXk interfaceC727130SXk = this.LIZ.f;
                                    if (interfaceC727130SXk != null) {
                                        C0SXI c0sxi = ((C727110SXi) interfaceC727130SXk).LIZ;
                                        c0sxi.getClass();
                                        CreativeMonitorExperiment.LJII("edit_text", new AObjectS60S1100000_17(c0sxi, "click_text", 5));
                                    }
                                    this.LIZ.v = System.currentTimeMillis();
                                    C2268221DjV.LIZ().LJIIZILJ().ce().LJIIL(this.LIZ.B);
                                    return;
                                }
                                return;
                            }
                        }
                        InterfaceC726750SVy interfaceC726750SVy = this.LIZ.i;
                        if (interfaceC726750SVy != null) {
                            interfaceC726750SVy.LIZ();
                            C0SZP c0szp3 = this.LIZ;
                            C744010T0i c744010T0i6 = c0szp3.h;
                            if (c744010T0i6 != null) {
                                c0szp3.LIZ(c744010T0i6);
                            }
                        }
                        this.LIZ.LJ();
                    }

                    @Override // X.InterfaceC744180T0z
                    public final int LIZJ(C744010T0i c744010T0i5, boolean z2, boolean z3) {
                        C728380Sav c728380Sav = this.LIZ.w;
                        if (c728380Sav == null) {
                            return -1;
                        }
                        if (z2) {
                            c728380Sav.LIZIZ();
                        } else if (c744010T0i5 != null) {
                            return c728380Sav.LJII(c744010T0i5.getAnglePointListForBlock(), z3, false, true);
                        }
                        return -1;
                    }

                    @Override // X.InterfaceC744180T0z
                    public final PointF LIZIZ(C744010T0i c744010T0i5, float f, float f2) {
                        if (this.LIZ.w != null && c744010T0i5 != null) {
                            PointF[] anglePointList = c744010T0i5.getAnglePointList();
                            for (PointF pointF : anglePointList) {
                                pointF.x += f;
                                pointF.y += f2;
                            }
                            return this.LIZ.w.LJIIJ(anglePointList, f, f2, false);
                        }
                        return new PointF(0.0f, 0.0f);
                    }

                    @Override // X.InterfaceC744180T0z
                    public final void LIZLLL(final C744010T0i c744010T0i5, RectF rectF, C727320SYd c727320SYd, C726610SVk c726610SVk) {
                        if (c744010T0i5 == null) {
                            return;
                        }
                        if (!c727320SYd.LIZJ) {
                            this.LIZ.LIZ(c744010T0i5);
                        }
                        if (c727320SYd.LIZJ) {
                            AnonymousClass0493 anonymousClass0493 = this.LIZ.s;
                            anonymousClass0493.b.setVisibility(8);
                            anonymousClass0493.a.setVisibility(8);
                        }
                        this.LIZ.getClass();
                        boolean zLIZIZ = C726660SVp.LIZIZ(null, c744010T0i5.getAnglePointList());
                        if (!c727320SYd.LIZLLL && !c727320SYd.LJ) {
                            boolean zLIZ = C726660SVp.LIZ(this.LIZ.l, c744010T0i5.getAnglePointList());
                            C0SEV c0sev = this.LIZ.g;
                            if (c0sev != null) {
                                int iLIZ = c0sev.LIZ(c727320SYd.LIZ, c727320SYd.LIZIZ, c727320SYd.LIZJ, zLIZ);
                                C0SZP c0szp = this.LIZ;
                                c0szp.getClass();
                                if (iLIZ == 1) {
                                    c744010T0i5.LJJIIZI(0.3137255f, false);
                                } else if (iLIZ == 3) {
                                    c0szp.LJFF(c744010T0i5);
                                    c0szp.A = true;
                                } else if (iLIZ == 4) {
                                    c744010T0i5.LJJIIZI(0.3137255f, true);
                                }
                            }
                        }
                        C0SEV c0sev2 = this.LIZ.g;
                        if (c0sev2 != null) {
                            c0sev2.LIZIZ(c727320SYd.LIZ, c727320SYd.LIZIZ, c727320SYd.LIZJ, zLIZIZ);
                            if (zLIZIZ) {
                                c744010T0i5.setAlpha(0.3137255f);
                            } else {
                                c744010T0i5.setAlpha(1.0f);
                            }
                        }
                        if (c727320SYd.LIZJ && zLIZIZ && c726610SVk != null) {
                            float f = c726610SVk.LIZJ;
                            float f2 = c726610SVk.LIZLLL;
                            float stickerRotate = c726610SVk.LIZ - c744010T0i5.getStickerRotate();
                            float stickerScale = c726610SVk.LIZIZ / c744010T0i5.getStickerScale();
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            valueAnimatorOfFloat.setDuration(300L).setInterpolator(new InterpolatorC729390ScY(1.8f));
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100008_17(f, f2, c744010T0i5, stickerRotate, stickerScale, 1));
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0SYe
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animator) {
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animator) {
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    c744010T0i5.w = null;
                                }
                            });
                            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.3137255f, 1.0f);
                            valueAnimatorOfFloat2.setDuration(150L).setInterpolator(new InterpolatorC729390ScY(1.8f));
                            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS192S0100000_4(c744010T0i5, 167));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                            animatorSet.start();
                        }
                        InterfaceC727130SXk interfaceC727130SXk = this.LIZ.f;
                        if (interfaceC727130SXk != null) {
                            C727110SXi c727110SXi = (C727110SXi) interfaceC727130SXk;
                            if (c727320SYd.LIZJ) {
                                c727110SXi.LIZ.LJIIIZ(true, true);
                                c727110SXi.LIZ.LJIILL = false;
                                return;
                            }
                            C0SXI c0sxi = c727110SXi.LIZ;
                            if (!c0sxi.LJIILL) {
                                c0sxi.LJIIIZ(false, true);
                                C0SWH c0swh = c727110SXi.LIZ.LJI;
                                if (c0swh != null) {
                                    c0swh.LIZIZ();
                                }
                                C0SZP c0szp2 = c727110SXi.LIZ.LJIIJ;
                                if (c0szp2 != null) {
                                    c0szp2.LJ();
                                }
                            }
                            c727110SXi.LIZ.LJIILL = true;
                        }
                    }
                });
                c744010T0i4.LJJIJIIJI(this.j, this.k);
                this.r.LIZ();
                if (textStickerData.getAutoSelect()) {
                    TimonTransmit.android_view_View_post(c744010T0i4, new ARunnableS353S0100000_17(c744010T0i4, 11));
                }
            }
        } else {
            C744010T0i c744010T0i5 = this.h;
            if (c744010T0i5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.c, c744010T0i5);
                ((ArrayList) this.b).remove(this.h);
            }
        }
        this.f2209t = false;
        C0SYC c0syc = this.y;
        if (c0syc != null) {
            c0syc.dismiss();
        }
    }

    @Override // X.InterfaceC741650SwK
    public final boolean sP(RectF rectF, InfoStickerModel infoStickerModel) {
        if (!Lists.isEmpty(this.b)) {
            Iterator it = ((ArrayList) this.b).iterator();
            while (it.hasNext()) {
                PointF[] anglePointList = ((C744010T0i) it.next()).getAnglePointList();
                if (anglePointList != null && anglePointList.length > 0) {
                    RectF rectFLIZJ = C726660SVp.LIZJ(anglePointList);
                    if (rectFLIZJ.top < rectF.top || rectFLIZJ.bottom > rectF.bottom) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0SZQ] */
    public C0SZP(IMEditActivity iMEditActivity, ViewGroup viewGroup, FrameLayout frameLayout, VideoPublishEditModel videoPublishEditModel) {
        this.a = iMEditActivity;
        this.c = frameLayout;
        this.d = viewGroup;
        TextStickerInputLayout textStickerInputLayout = (TextStickerInputLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0d2_res_0x7f0aac06);
        this.r = textStickerInputLayout;
        textStickerInputLayout.setTextStickerUpdateListener(new C0T29() { // from class: X.0SZR
            @Override // X.C0T29
            public final void update() {
                this.LIZ.r.LIZJ();
            }
        });
        this.B = videoPublishEditModel;
        C2268221DjV.LIZ().getSpService().getClass();
        int iIntValue = SharePrefCache.inst().getStoryTextStickerMaxCount().getCache().intValue();
        this.q = iIntValue;
        if (iIntValue == 0) {
            this.q = 30;
        }
        C0T35.LIZIZ().LIZLLL(iMEditActivity);
        AnonymousClass0493 anonymousClass0493 = new AnonymousClass0493(iMEditActivity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(anonymousClass0493, new FrameLayout.LayoutParams(-1, -1));
        this.s = anonymousClass0493;
        this.u = new C1363400lTT(iMEditActivity, null, null);
        this.u.LIZIZ(this);
        C728670SbO.LIZJ();
        C728670SbO.LIZJ();
        this.p = new AbstractC707590RiU() { // from class: X.0SZQ
            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onMove(C1FYK c1fyk) {
                C0SZP c0szp = this.a;
                if (!c0szp.o) {
                    return false;
                }
                Iterator it = ((ArrayList) c0szp.b).iterator();
                while (it.hasNext()) {
                    C744010T0i c744010T0i = (C744010T0i) it.next();
                    if (c744010T0i != null && c744010T0i.LJIJJLI(c1fyk)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onRotation(float f) {
                C0SZP c0szp = this.a;
                if (!c0szp.o) {
                    return false;
                }
                Iterator it = ((ArrayList) c0szp.b).iterator();
                while (it.hasNext()) {
                    C744010T0i c744010T0i = (C744010T0i) it.next();
                    if (c744010T0i != null && c744010T0i.LJJI(f)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onRotationBegin(C1FYP c1fyp) {
                C0SZP c0szp = this.a;
                if (!c0szp.o) {
                    return false;
                }
                Iterator it = ((ArrayList) c0szp.b).iterator();
                while (it.hasNext()) {
                    C744010T0i c744010T0i = (C744010T0i) it.next();
                    if (c744010T0i != null && c744010T0i.LJJIFFI(c1fyp)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                C0SZP c0szp = this.a;
                if (!c0szp.o) {
                    return false;
                }
                Iterator it = ((ArrayList) c0szp.b).iterator();
                while (it.hasNext()) {
                    C744010T0i c744010T0i = (C744010T0i) it.next();
                    if (c744010T0i != null && c744010T0i.LJJIII(scaleGestureDetector)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                C0SZP c0szp = this.a;
                if (!c0szp.o) {
                    return false;
                }
                Iterator it = ((ArrayList) c0szp.b).iterator();
                while (it.hasNext()) {
                    C744010T0i c744010T0i = (C744010T0i) it.next();
                    if (c744010T0i != null && c744010T0i.LJJIIJ(scaleGestureDetector)) {
                        this.a.LIZ(c744010T0i);
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                Iterator it = ((ArrayList) this.a.b).iterator();
                while (it.hasNext()) {
                    C744010T0i c744010T0i = (C744010T0i) it.next();
                    if (c744010T0i != null && c744010T0i.r.LJIIIZ != 2) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onUp(MotionEvent motionEvent) {
                C0SZP c0szp = this.a;
                if (!c0szp.o) {
                    return false;
                }
                Iterator it = ((ArrayList) c0szp.b).iterator();
                while (it.hasNext()) {
                    C744010T0i c744010T0i = (C744010T0i) it.next();
                    if (c744010T0i != null && c744010T0i.LJJIIJZLJL(motionEvent)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onDown(MotionEvent motionEvent) {
                C0SZP c0szp = this.a;
                c0szp.A = false;
                if (!c0szp.o) {
                    return false;
                }
                Iterator it = ((ArrayList) c0szp.b).iterator();
                while (it.hasNext()) {
                    ((C744010T0i) it.next()).r.LJIIIZ = 2;
                }
                Iterator it2 = ((ArrayList) this.a.b).iterator();
                while (it2.hasNext()) {
                    C744010T0i c744010T0i = (C744010T0i) it2.next();
                    if (c744010T0i != null && c744010T0i.LJIJJ(motionEvent)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onMoveBegin(C1FYK c1fyk, float f, float f2) {
                C0SZP c0szp = this.a;
                if (!c0szp.o) {
                    return false;
                }
                Iterator it = ((ArrayList) c0szp.b).iterator();
                while (it.hasNext()) {
                    C744010T0i c744010T0i = (C744010T0i) it.next();
                    if (c744010T0i != null && c744010T0i.LJIL(f, f2)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                Iterator it = ((ArrayList) this.a.b).iterator();
                while (it.hasNext()) {
                    C744010T0i c744010T0i = (C744010T0i) it.next();
                    if (c744010T0i != null && c744010T0i.r.LJIIIZ != 2) {
                        return true;
                    }
                }
                C0SZP c0szp = this.a;
                if (!c0szp.A) {
                    return false;
                }
                c0szp.A = false;
                return true;
            }

            @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                Iterator it = ((ArrayList) this.a.b).iterator();
                while (it.hasNext()) {
                    C744010T0i c744010T0i = (C744010T0i) it.next();
                    if (c744010T0i != null && c744010T0i.r.LJIIIZ != 2) {
                        return true;
                    }
                }
                return false;
            }
        };
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(C0R66.LIZLLL(viewGroup, iMEditActivity));
        QmiHandler.setName2(handlerC285110Azi, "StoryTextStickerController_init_mHandler");
        this.f2208m = handlerC285110Azi;
    }
}
