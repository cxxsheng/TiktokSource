package X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.sticker.helper.border.StickerBorderHelper;
import com.ss.android.ugc.tools.sticker.info.InfoStickerView;
import com.ss.android.ugc.tools.sticker.info.VEStickerRender;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.ui.StickerHelpBoxView;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SlT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734920SlT extends VEStickerRender<C733480Sj9> {
    public final int LJFF;
    public final String LJI;
    public final C734930SlU LJII;
    public final C733480Sj9 LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public final float LJIIL;
    public final Lazy LJIILIIL;

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender
    public final BaseSticker LJJIII() {
        return this.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender
    public final int LJJIIJ() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender
    public final String LJJIIJZLJL() {
        return this.LJI;
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender
    public final InfoStickerView LJJIIZ() {
        return this.LJII;
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender, X.InterfaceC733390Sj0
    public final float getCenterX() {
        return this.LJIIIZ;
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender, X.InterfaceC733390Sj0
    public final float getCenterY() {
        return this.LJIIJ;
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender, X.InterfaceC733390Sj0
    public final float getScale() {
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender
    public final StickerBorderHelper LJJII() {
        return (StickerBorderHelper) this.LJIILIIL.getValue();
    }

    @Override // X.AbstractC733370Siy
    public final void LJJI(float f) {
        this.LJIIJJI = f;
        LJIIL(f);
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender, X.InterfaceC733390Sj0
    public final void LIZLLL(float f) {
        super.LIZLLL(f);
        this.LJIIIZ = f;
        setInnerCenterX(f);
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender, X.InterfaceC733390Sj0
    public final void LJ(float f) {
        super.LJ(f);
        this.LJIIJ = f;
        setInnerCenterY(f);
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender, X.InterfaceC733390Sj0
    public final void setScale(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BufferInfoStickerRender:setScale] scale: ");
        sb.append(f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        float f2 = this.LJIIJJI * f;
        if (f != 1.0f && !Float.isInfinite(f) && !Float.isNaN(f)) {
            this.LJIIJJI = f2;
            this.LIZIZ.LJIIIZ().invoke(this.LJIIIIZZ, Integer.valueOf(this.LJFF), this.LJI, Float.valueOf(f), this.LJIIIIZZ.j);
            if (this.LIZ.LJJIJLIJ) {
                LJIIL(f);
            } else {
                LJIIL(f2);
            }
        }
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender, X.InterfaceC733390Sj0
    public final void LJII(float f, float f2) {
        super.LJII(f, f2);
        this.LJIIIZ = f;
        this.LJIIJ = f2;
        LJIIJJI(f, f2);
    }

    @Override // X.AbstractC733370Siy
    public final boolean LJIIL(float f, float f2) {
        if (C0S4R.LIZ()) {
            return false;
        }
        StickerHelpBoxView helpBoxView = getHelpBoxView();
        helpBoxView.getClass();
        RectF rectF = helpBoxView.c;
        return new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom).contains(f, f2);
    }

    @Override // X.AbstractC733370Siy
    public final boolean LJIILIIL(float f, float f2) {
        if (C0S4R.LIZ()) {
            return false;
        }
        StickerHelpBoxView helpBoxView = getHelpBoxView();
        helpBoxView.getClass();
        RectF rectF = helpBoxView.l;
        return new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom).contains(f, f2);
    }

    @Override // X.AbstractC733370Siy
    public final boolean LJIILL(float f, float f2) {
        if (C0S4R.LIZ()) {
            return false;
        }
        StickerHelpBoxView helpBoxView = getHelpBoxView();
        helpBoxView.getClass();
        RectF rectF = helpBoxView.f;
        return new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom).contains(f, f2);
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender, X.InterfaceC733390Sj0
    public final void LJIIIZ(float f, float f2) {
        ViewGroup viewGroup;
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        float fLIZ = C734990Sla.LIZ(this.LJIIIIZZ, f, viewGroup);
        float fLIZIZ = C734990Sla.LIZIZ(this.LJIIIIZZ, f2, viewGroup);
        C733290Siq c733290Siq = this.LIZ;
        if (c733290Siq.LJJIIJZLJL) {
            this.LJIIIZ += fLIZ;
        }
        if (c733290Siq.LJJIIZ) {
            this.LJIIJ += fLIZIZ;
        }
        this.LIZIZ.LJIILLIIL().invoke(this.LJIIIIZZ, Integer.valueOf(this.LJFF), this.LJI, Float.valueOf(this.LJIIIZ), Float.valueOf(this.LJIIJ), this.LJIIIIZZ.j);
        LJIIJJI(this.LJIIIZ, this.LJIIJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0SlU] */
    public C734920SlT(final Context context, final C0SFO model, final InterfaceC734980SlZ editor, final C733480Sj9 sticker) {
        super(model.LIZ, editor);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        final int index = model.LIZIZ.getIndex();
        this.LJFF = index;
        final String stickerUuid = model.LIZIZ.getStickerUuid();
        this.LJI = stickerUuid;
        this.LJII = new InfoStickerView(context, model, sticker, index, stickerUuid, editor) { // from class: X.0SlU
            public final C0SFO o;
            public float p;
            public float q;
            public float r;

            @Override // com.ss.android.ugc.tools.sticker.info.InfoStickerView
            public float getInnerCenterX() {
                return this.p;
            }

            @Override // com.ss.android.ugc.tools.sticker.info.InfoStickerView
            public float getInnerCenterY() {
                return this.q;
            }

            @Override // com.ss.android.ugc.tools.sticker.info.InfoStickerView
            public float getInnerScale() {
                return this.r;
            }

            public final C0SFO getModel() {
                return this.o;
            }

            @Override // com.ss.android.ugc.tools.sticker.info.InfoStickerView
            public final void LJII() {
                if (C0S4R.LIZ()) {
                    return;
                }
                if (!getConfig().LJJIJLIJ) {
                    StickerHelpBoxView helpBoxView = getHelpBoxView();
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    helpBoxView.setHelpBoxBtnPadding(C05BW.LIZIZ(context2, 2.0f));
                    RectF helpBoxRectF = getHelpBoxRectF();
                    Rect rect = new Rect();
                    rect.left = (int) helpBoxRectF.left;
                    rect.right = (int) helpBoxRectF.right;
                    rect.top = (int) helpBoxRectF.top;
                    rect.bottom = (int) helpBoxRectF.bottom;
                    getHelpBoxView().LJIL(rect);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[BufferInfoStickerView:redrawHelpBox] , ");
                    sb.append(rect);
                    C737430SpW.LIZ(StringBuilderCache.release(sb));
                    return;
                }
                getHelpBoxView().setHelpBoxBtnPadding(0.0f);
                super.LJII();
            }

            @Override // com.ss.android.ugc.tools.sticker.info.InfoStickerView, X.InterfaceC735000Slb
            public RectF getHelpBoxRectF() {
                ViewGroup viewGroup;
                if (this.o.LIZIZ.getSupportCanvas()) {
                    if (!getConfig().LJJIJLIJ) {
                        ViewParent parent = getParent();
                        if (parent instanceof ViewGroup) {
                            viewGroup = (ViewGroup) parent;
                        } else {
                            viewGroup = null;
                        }
                        C736350Snm.LIZ.getClass();
                        int iLIZJ = C736350Snm.LIZJ(viewGroup);
                        int iLJIILIIL = C736350Snm.LJIILIIL(viewGroup);
                        float f = 2;
                        float fLJII = C736350Snm.LJII(viewGroup) / iLIZJ;
                        RectF rectF = new RectF(getInnerCenterX() - ((getConfig().LJ / f) * getInnerScale()), getInnerCenterY() - (((getConfig().LJFF * fLJII) / f) * getInnerScale()), getInnerCenterX() + ((getConfig().LJ / f) * getInnerScale()), getInnerCenterY() + (((getConfig().LJFF * fLJII) / f) * getInnerScale()));
                        RectF rectF2 = new RectF();
                        rectF2.left = rectF.left * C736350Snm.LJIIJJI(null);
                        float f2 = iLIZJ;
                        float f3 = iLJIILIIL;
                        rectF2.top = (rectF.top * f2) + f3;
                        rectF2.right = rectF.right * C736350Snm.LJIIJJI(null);
                        rectF2.bottom = (rectF.bottom * f2) + f3;
                        return rectF2;
                    }
                    return super.getHelpBoxRectF();
                }
                if (!getConfig().LJJIJLIJ) {
                    float f4 = 2;
                    RectF rectF3 = new RectF(getInnerCenterX() - ((getConfig().LJ / f4) * getInnerScale()), getInnerCenterY() - ((getConfig().LJFF / f4) * getInnerScale()), getInnerCenterX() + ((getConfig().LJ / f4) * getInnerScale()), getInnerCenterY() + ((getConfig().LJFF / f4) * getInnerScale()));
                    RectF rectF4 = new RectF();
                    float f5 = rectF3.left;
                    C736350Snm.LIZ.getClass();
                    rectF4.left = f5 * C736350Snm.LJIIJJI(null);
                    rectF4.top = rectF3.top * C736350Snm.LJII(null);
                    rectF4.right = rectF3.right * C736350Snm.LJIIJJI(null);
                    rectF4.bottom = rectF3.bottom * C736350Snm.LJII(null);
                    return rectF4;
                }
                return super.getHelpBoxRectF();
            }

            @Override // com.ss.android.ugc.tools.sticker.info.InfoStickerView
            public final void LJIIIZ(float f) {
                setInnerCenterX(f);
            }

            @Override // com.ss.android.ugc.tools.sticker.info.InfoStickerView
            public final void LJIIJ(float f) {
                setInnerCenterY(f);
            }

            @Override // com.ss.android.ugc.tools.sticker.info.InfoStickerView
            public void setInnerCenterX(float f) {
                this.p = f;
            }

            @Override // com.ss.android.ugc.tools.sticker.info.InfoStickerView
            public void setInnerCenterY(float f) {
                this.q = f;
            }

            @Override // com.ss.android.ugc.tools.sticker.info.InfoStickerView
            public void setInnerScale(float f) {
                this.r = f;
            }

            @Override // com.ss.android.ugc.tools.sticker.info.InfoStickerView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.t.st.inf7.BufferInfoStickerView", "com_ss_android_ugc_tools_sticker_info_BufferInfoStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // com.ss.android.ugc.tools.sticker.info.InfoStickerView
            public final void LJIIJJI(float f, float f2) {
                setInnerCenterX(f);
                setInnerCenterY(f2);
                LJII();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0, model.LIZ, sticker, index, stickerUuid, editor);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
                Intrinsics.checkNotNullParameter(editor, "editor");
                this.o = model;
                this.p = getConfig().LIZ;
                this.q = getConfig().LIZIZ;
                this.r = getConfig().LJIIIIZZ;
            }
        };
        this.LJIIIIZZ = sticker;
        this.LJIIIZ = 0.5f;
        this.LJIIJ = 0.5f;
        this.LJIIJJI = 1.0f;
        this.LJIIL = UIUtils.dip2Px(context, 25.0f);
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1328));
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender, X.AbstractC733370Siy
    public final void LJIJJLI(float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        float f7;
        float f8;
        float f9 = f6;
        this.LIZIZ.LJIILL().invoke(this.LJIIIIZZ.j);
        C733290Siq c733290Siq = this.LIZ;
        boolean z2 = c733290Siq.LJJIIJZLJL;
        if (z2) {
            f7 = f;
        } else {
            f7 = 0.0f;
        }
        boolean z3 = c733290Siq.LJJIIZ;
        if (z3) {
            f8 = f2;
        } else {
            f8 = 0.0f;
        }
        if (z2) {
            this.LJIIIZ += f;
        }
        if (z3) {
            this.LJIIJ += f2;
        }
        if (!c733290Siq.LJJIJIIJI) {
            f9 = 1.0f;
        }
        setScale(f9);
        float rotation = getRotation();
        if (!this.LIZ.LJJIIJ) {
            f5 = 0.0f;
        }
        LIZ(rotation + f5);
        this.LIZIZ.LJIJ().invoke(this.LJIIIIZZ, Integer.valueOf(this.LJFF), this.LJI, Float.valueOf(getInnerCenterX() + f7), Float.valueOf(getInnerCenterY() + f8), Float.valueOf(f7), Float.valueOf(f8), Float.valueOf(0.0f), Float.valueOf(1.0f), Boolean.valueOf(z), this.LJIIIIZZ.j);
        LJIIJJI(this.LJIIIZ, this.LJIIJ);
        this.LIZIZ.LJIILIIL().invoke(this.LJIIIIZZ.j);
    }

    @Override // com.ss.android.ugc.tools.sticker.info.VEStickerRender, X.AbstractC733370Siy
    public final void LJIJJ(float f, float f2, float f3, float f4, boolean z, boolean z2, float f5, float f6) {
        float f7;
        float f8;
        float f9 = f6;
        this.LIZIZ.LJIILL().invoke(this.LJIIIIZZ.j);
        C733290Siq c733290Siq = this.LIZ;
        boolean z3 = c733290Siq.LJJIIJZLJL;
        float f10 = 0.0f;
        Float fValueOf = Float.valueOf(0.0f);
        if (z3 && z2) {
            f7 = f;
        } else {
            f7 = 0.0f;
        }
        boolean z4 = c733290Siq.LJJIIZ;
        if (z4 && z2) {
            f8 = f2;
        } else {
            f8 = 0.0f;
        }
        if (z2) {
            if (z3) {
                this.LJIIIZ += f;
            }
            if (z4) {
                this.LJIIJ += f2;
            }
            this.LIZIZ.LJIJ().invoke(this.LJIIIIZZ, Integer.valueOf(this.LJFF), this.LJI, Float.valueOf(getInnerCenterX() + f7), Float.valueOf(getInnerCenterY() + f8), Float.valueOf(f7), Float.valueOf(f8), fValueOf, Float.valueOf(1.0f), Boolean.valueOf(z), this.LJIIIIZZ.j);
            LJIIJJI(this.LJIIIZ, this.LJIIJ);
            this.LIZIZ.LJIILIIL().invoke(this.LJIIIIZZ.j);
            return;
        }
        if (!c733290Siq.LJJIJIIJI) {
            f9 = 1.0f;
        }
        setScale(f9);
        float rotation = getRotation();
        if (this.LIZ.LJJIIJ) {
            f10 = f5;
        }
        LIZ(rotation + f10);
        this.LIZIZ.LJIJ().invoke(this.LJIIIIZZ, Integer.valueOf(this.LJFF), this.LJI, Float.valueOf(getInnerCenterX() + f7), Float.valueOf(getInnerCenterY() + f8), Float.valueOf(f7), Float.valueOf(f8), fValueOf, Float.valueOf(1.0f), Boolean.valueOf(z), this.LJIIIIZZ.j);
        this.LIZIZ.LJIILIIL().invoke(this.LJIIIIZZ.j);
    }
}
