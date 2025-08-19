package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextLayoutConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0T0j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744020T0j extends C744010T0i {
    public final C744170T0y D;
    public final C744360T1r E;
    public final View F;
    public final View G;
    public final View H;
    public final View I;

    /* renamed from: J, reason: collision with root package name */
    public InnerEffectTextLayoutConfig f2276J;
    public boolean K;

    public final InnerEffectTextLayoutConfig getEffectTextLayoutConfig() {
        return this.f2276J;
    }

    public final boolean getEffectTextMode() {
        return this.K;
    }

    @Override // X.C744010T0i
    public int getContentViewHeight() {
        if (this.K) {
            return MathKt__MathJVMKt.roundToInt(getEffectTextRect().height());
        }
        return super.getContentViewHeight();
    }

    @Override // X.C744010T0i
    public int getContentViewWidth() {
        if (this.K) {
            return MathKt__MathJVMKt.roundToInt(getEffectTextRect().width());
        }
        return super.getContentViewWidth();
    }

    @Override // X.C744010T0i
    public RectF getCurrentHelpBoxRect() {
        if (this.K) {
            return getEffectTextRect();
        }
        RectF rectFLIZLLL = this.j.LIZLLL();
        Intrinsics.checkNotNull(rectFLIZLLL);
        return rectFLIZLLL;
    }

    private final RectF getEffectTextRect() {
        C744360T1r c744360T1r = this.E;
        Matrix matrixCom_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(c744360T1r);
        Intrinsics.checkNotNullExpressionValue(matrixCom_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix, "getMatrix(...)");
        Context context = c744360T1r.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (UIUtils.isRTL(context)) {
            matrixCom_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix.setTranslate(c744360T1r.getX(), c744360T1r.getY());
            matrixCom_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix.preTranslate(c744360T1r.getScaleX(), c744360T1r.getScaleY());
        }
        Rect rect = new Rect();
        c744360T1r.getDrawingRect(rect);
        RectF rectF = new RectF(rect);
        matrixCom_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix.mapRect(rectF);
        return rectF;
    }

    @Override // X.C744030T0k
    public final void LJIIIZ() {
        TextStickerData textStickerData = this.k;
        if (textStickerData != null && textStickerData.hasPositionData()) {
            if (!this.D.LJIIIIZZ || this.k.getCoverExtraData().isPortrait() == this.D.LJIIIZ) {
                this.a = this.k.getX();
                this.b = this.k.getY();
                this.c = this.k.isLeftAxis();
                return;
            }
            return;
        }
        C744130T0u c744130T0u = this.d;
        c744130T0u.LIZIZ = 0.0f;
        c744130T0u.LIZ = 1.0f;
    }

    @Override // X.C744010T0i
    public PointF[] getAnglePointList() {
        if (this.K) {
            RectF effectTextRect = getEffectTextRect();
            return new PointF[]{new PointF(effectTextRect.left, effectTextRect.top), new PointF(effectTextRect.right, effectTextRect.top), new PointF(effectTextRect.right, effectTextRect.bottom), new PointF(effectTextRect.left, effectTextRect.bottom)};
        }
        PointF[] anglePointList = super.getAnglePointList();
        Intrinsics.checkNotNull(anglePointList);
        return anglePointList;
    }

    @Override // X.C744010T0i
    public PointF[] getAnglePointListForBlock() {
        if (this.K) {
            RectF effectTextRect = getEffectTextRect();
            return new PointF[]{new PointF(effectTextRect.left, effectTextRect.top), new PointF(effectTextRect.right, effectTextRect.top), new PointF(effectTextRect.right, effectTextRect.bottom), new PointF(effectTextRect.left, effectTextRect.bottom)};
        }
        PointF[] anglePointListForBlock = super.getAnglePointListForBlock();
        Intrinsics.checkNotNull(anglePointListForBlock);
        return anglePointListForBlock;
    }

    @Override // X.C744010T0i
    public final TextStickerData LJIIJJI() {
        if (this.k == null) {
            TextStickerData textStickerData = new TextStickerData("", this.g.getFlag(), this.h, this.d.LIZLLL, this.i, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -32, 4194303, null);
            this.k = textStickerData;
            List<TextStickerTextWrap> mTextWrapList = this.f;
            Intrinsics.checkNotNullExpressionValue(mTextWrapList, "mTextWrapList");
            textStickerData.setTextWrapList(mTextWrapList);
        }
        this.k.setX(this.a);
        this.k.setLeftAxis(this.c);
        this.k.setY(this.b);
        this.k.setRotation(this.d.LIZIZ);
        this.k.setScale(this.d.LIZ);
        TextStickerData textStickerData2 = this.k;
        List<TextStickerTextWrap> mTextWrapList2 = this.f;
        Intrinsics.checkNotNullExpressionValue(mTextWrapList2, "mTextWrapList");
        textStickerData2.setTextWrapList(mTextWrapList2);
        this.k.setBgMode(this.g.getFlag());
        this.k.setColor(this.h);
        this.k.setAlign(this.d.LIZLLL);
        this.k.setFontTypeWithIdAndPath(this.i);
        TextStickerData mData = this.k;
        Intrinsics.checkNotNullExpressionValue(mData, "mData");
        return mData;
    }

    public final void setEffectTextLayoutConfig(InnerEffectTextLayoutConfig innerEffectTextLayoutConfig) {
        this.f2276J = innerEffectTextLayoutConfig;
    }

    public final void setEffectTextMode(boolean z) {
        this.K = z;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.ef.EffectTextStickerView", "com_ss_android_ugc_aweme_editSticker_text_effect_EffectTextStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJIJIL(boolean z) {
        C744170T0y c744170T0y = this.D;
        if (!c744170T0y.LIZJ) {
            return;
        }
        if (z) {
            if (c744170T0y.LJIIIZ) {
                this.F.setVisibility(0);
                this.G.setVisibility(0);
                this.H.setVisibility(4);
                this.I.setVisibility(4);
                return;
            }
            this.F.setVisibility(4);
            this.G.setVisibility(4);
            this.H.setVisibility(0);
            this.I.setVisibility(0);
            return;
        }
        this.F.setVisibility(4);
        this.G.setVisibility(4);
        this.H.setVisibility(4);
        this.I.setVisibility(4);
    }

    @Override // X.C744010T0i, X.C744030T0k, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.K) {
            C744360T1r c744360T1r = this.E;
            float width = this.a - (c744360T1r.getWidth() / 2.0f);
            float height = this.b - (c744360T1r.getHeight() / 2.0f);
            c744360T1r.setX(width);
            c744360T1r.setY(height);
            c744360T1r.setRotation(this.d.LIZIZ);
            c744360T1r.setScaleX(this.d.LIZ);
            c744360T1r.setScaleY(this.d.LIZ);
            C744360T1r c744360T1r2 = this.E;
            if (this.r.LJIIIIZZ) {
                drawable = c744360T1r2.k;
            } else {
                drawable = null;
            }
            c744360T1r2.setBackground(drawable);
        } else {
            LIZ(canvas);
        }
        C744100T0r c744100T0r = this.q;
        C744130T0u c744130T0u = this.d;
        c744100T0r.LIZIZ(c744130T0u.LIZ, c744130T0u.LIZIZ, this.a, this.b);
        C744100T0r c744100T0r2 = this.q;
        C744130T0u c744130T0u2 = this.d;
        c744100T0r2.LIZ(c744130T0u2.LIZ, c744130T0u2.LIZIZ, this.a, this.b);
    }

    @Override // X.C744010T0i
    public final boolean LJIIZILJ(float f, float f2) {
        if (this.K) {
            return LJIJI(f, f2, getEffectTextRect());
        }
        return LJIJI(f, f2 - this.p, getHelpRect());
    }

    @Override // X.C744010T0i
    public final boolean LJIJ(float f, float f2) {
        if (this.K) {
            return LJIJI(f, f2, getEffectTextRect());
        }
        return LJIJI(f, f2, getHelpRect());
    }

    @Override // X.C744010T0i
    public final PointF LJIILJJIL(float f, float f2) {
        float f3;
        float f4;
        PointF pointFLJIILJJIL = super.LJIILJJIL(f, f2);
        C744170T0y c744170T0y = this.D;
        float f5 = c744170T0y.LJIIJ;
        if (f5 == 0.0f) {
            f5 = 1.0f;
        }
        if (c744170T0y.LJIIIZ) {
            f3 = pointFLJIILJJIL.x / f5;
            f4 = (((-getHeight()) * (1 - f5)) / 2) + (pointFLJIILJJIL.y / f5);
        } else {
            f3 = pointFLJIILJJIL.x / f5;
            f4 = pointFLJIILJJIL.y / f5;
        }
        return new PointF(f3, f4);
    }

    @Override // X.C744030T0k
    public final void LJIIJ(InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, List textWrapList) {
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        this.f = textWrapList;
        String string = getContext().getString(R.string.__res_0x7f116b7e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = textWrapList.iterator();
        while (it.hasNext()) {
            TextStickerTextWrap textStickerTextWrap = (TextStickerTextWrap) it.next();
            String text = textStickerTextWrap.getText();
            if (text != null && text.length() != 0) {
                arrayList.add(textStickerTextWrap);
            } else {
                arrayList.add(C744300T1l.LIZJ(string, true));
            }
        }
        LJJIJL(innerEffectTextLayoutConfig, arrayList);
    }

    public final void LJJIJL(InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, List list) {
        this.f2276J = innerEffectTextLayoutConfig;
        if (innerEffectTextLayoutConfig != null) {
            this.K = true;
            this.E.setInnerLayoutConfig(innerEffectTextLayoutConfig);
            this.E.setVisibility(0);
            C744360T1r c744360T1r = this.E;
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    TextStickerTextWrap textStickerTextWrap = (TextStickerTextWrap) it.next();
                    arrayList.add(new C0T26(textStickerTextWrap.getText(), textStickerTextWrap.getSelectionStart(), textStickerTextWrap.isReplaceString(), 8));
                }
            }
            c744360T1r.setText(arrayList);
            return;
        }
        this.K = false;
        this.E.setVisibility(4);
        if (!list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            C0T12 c0t12 = C744690T2y.LIZ;
            if (c0t12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("effectTextConfig");
                c0t12 = null;
            }
            int i = c0t12.LIZJ;
            Iterator it2 = list.iterator();
            int length = 0;
            while (it2.hasNext()) {
                TextStickerTextWrap textStickerTextWrap2 = (TextStickerTextWrap) it2.next();
                if (length >= i) {
                    break;
                }
                if (textStickerTextWrap2.getText().length() + length <= i) {
                    arrayList2.add(textStickerTextWrap2);
                    length += textStickerTextWrap2.getText().length();
                } else {
                    String strSubstring = textStickerTextWrap2.getText().substring(0, i - length);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    arrayList2.add(C744300T1l.LIZJ(strSubstring, false));
                    length = i;
                }
            }
            list = arrayList2;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list) {
            if (((TextStickerTextWrap) obj).getStrPair().getFirst().length() > 0) {
                arrayList3.add(obj);
            }
        }
        if (!arrayList3.isEmpty()) {
            this.j.LJFF(arrayList3);
        } else {
            this.j.LJFF(CollectionsKt__CollectionsKt.arrayListOf(C744300T1l.LIZJ("", false)));
        }
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View child, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (Intrinsics.areEqual(child, this.E)) {
            ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            child.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(Math.max(0, View.MeasureSpec.getSize(i3) - ((((getPaddingTop() + getPaddingBottom()) + marginLayoutParams.topMargin) + marginLayoutParams.bottomMargin) + i4)), 0));
            return;
        }
        super.measureChildWithMargins(child, i, i2, i3, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C744020T0j(FragmentActivity context, HandlerC285110Azi handler, TextStickerData textStickerData, C744160T0x bubbleViewFactory, C744170T0y textStickerInitConfig) {
        super(context, handler, textStickerData, bubbleViewFactory, textStickerInitConfig);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(bubbleViewFactory, "bubbleViewFactory");
        Intrinsics.checkNotNullParameter(textStickerInitConfig, "textStickerInitConfig");
        this.D = textStickerInitConfig;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C744360T1r c744360T1r = new C744360T1r(context2);
        c744360T1r.setEditable(textStickerInitConfig.LIZ);
        c744360T1r.setMaxTextWidth(textStickerInitConfig.LJIIJJI);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c744360T1r, new FrameLayout.LayoutParams(-2, -2));
        c744360T1r.setVisibility(4);
        this.E = c744360T1r;
        View view = new View(getContext());
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getContext().getResources(), R.color.__res_0x7f061c08));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 48;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        view.setVisibility(4);
        this.F = view;
        View view2 = new View(getContext());
        view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view2.getContext().getResources(), R.color.__res_0x7f061c08));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
        view2.setVisibility(4);
        this.G = view2;
        View view3 = new View(getContext());
        view3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view3.getContext().getResources(), R.color.__res_0x7f061c08));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams3);
        view3.setVisibility(4);
        this.H = view3;
        View view4 = new View(getContext());
        view4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view4.getContext().getResources(), R.color.__res_0x7f061c08));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams4);
        view4.setVisibility(4);
        this.I = view4;
        addView(c744360T1r);
        if (textStickerInitConfig.LIZJ) {
            addView(view);
            addView(view2);
            addView(view3);
            addView(view4);
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0T0s
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C744020T0j c744020T0j = this.a;
                    C744170T0y c744170T0y = c744020T0j.D;
                    if (c744170T0y.LIZJ) {
                        if (c744170T0y.LJIIIZ) {
                            int width = c744020T0j.getWidth();
                            int height = (c744020T0j.getHeight() - ((c744020T0j.getWidth() * 4) / 3)) / 2;
                            ViewGroup.LayoutParams layoutParams5 = c744020T0j.F.getLayoutParams();
                            layoutParams5.width = width;
                            layoutParams5.height = height;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c744020T0j.F, layoutParams5);
                            ViewGroup.LayoutParams layoutParams6 = c744020T0j.G.getLayoutParams();
                            layoutParams6.width = width;
                            layoutParams6.height = height;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c744020T0j.G, layoutParams6);
                            return;
                        }
                        int height2 = c744020T0j.getHeight();
                        int width2 = (c744020T0j.getWidth() - ((c744020T0j.getHeight() * 3) / 4)) / 2;
                        ViewGroup.LayoutParams layoutParams7 = c744020T0j.H.getLayoutParams();
                        layoutParams7.width = width2;
                        layoutParams7.height = height2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c744020T0j.H, layoutParams7);
                        ViewGroup.LayoutParams layoutParams8 = c744020T0j.I.getLayoutParams();
                        layoutParams8.width = width2;
                        layoutParams8.height = height2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c744020T0j.I, layoutParams8);
                    }
                }
            });
        }
        if (!textStickerInitConfig.LJ) {
            C744060T0n c744060T0n = this.r;
            c744060T0n.LJIJI = null;
            c744060T0n.LJIIJ = 1000;
        }
    }
}
