package X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.ui.AuxiliaryLineView;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2363421HWv extends AuxiliaryLineView {
    public final Function0<RectF> q;
    public final int r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final int f4993t;

    public final Function0<RectF> getRectF() {
        return this.q;
    }

    @Override // com.ss.android.ugc.tools.sticker.ui.AuxiliaryLineView, X.InterfaceC734820SlJ
    public final void LJ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.e = this.e & (-65) & (-129);
    }

    @Override // com.ss.android.ugc.tools.sticker.ui.AuxiliaryLineView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.st.ui.StickerAuxiliaryLineView", "com_ss_android_ugc_tools_sticker_ui_StickerAuxiliaryLineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public /* synthetic */ C2363421HWv(Context context, Function0 function0) {
        this(context, null, null, 0, function0);
    }

    @Override // com.ss.android.ugc.tools.sticker.ui.AuxiliaryLineView
    public final void LIZ(BaseSticker sticker, RectF viewRect) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(viewRect, "viewRect");
        if (this.q != null) {
            getSafeAreaRectF().set(getLeftBorderMargin(), Math.max(this.q.invoke().top, getTopBorderMargin()), getWidth() - getRightBorderMargin(), Math.min(this.q.invoke().bottom, getHeight() - getBottomBorderMargin()));
        } else {
            getSafeAreaRectF().set(getLeftBorderMargin(), getTopBorderMargin(), getWidth() - getRightBorderMargin(), getHeight() - getBottomBorderMargin());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[StickerAuxiliaryLineView:checkBorderMode] leftInterval: ");
        sb.append(Math.abs(viewRect.left - getSafeAreaRectF().left));
        sb.append(", topInterval: ");
        sb.append(Math.abs(viewRect.top - getSafeAreaRectF().top));
        sb.append(", rightInterval: ");
        sb.append(Math.abs(viewRect.right - getSafeAreaRectF().right));
        sb.append(", bottomInterval: ");
        sb.append(Math.abs(viewRect.bottom - getSafeAreaRectF().bottom));
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        float fDip2Px = UIUtils.dip2Px(context, 10.0f);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        viewRect.inset(fDip2Px, UIUtils.dip2Px(context2, 10.0f));
        float fAbs = Math.abs(viewRect.left - getSafeAreaRectF().left);
        float f = this.r;
        if (fAbs < f) {
            if (getLeftPaintColor() != -16717825) {
                LJJ();
            }
            setLeftPaintColor(-16717825);
            LJIILIIL(true, true);
        } else if (fAbs <= this.s) {
            float f2 = 255;
            setLeftPaintColor(Color.argb((int) (f2 - (((fAbs - f) * f2) / this.f4993t)), 255, 255, 255));
            LJIILIIL(true, false);
        } else {
            LJIILIIL(false, true);
        }
        float fAbs2 = Math.abs(viewRect.top - getSafeAreaRectF().top);
        float f3 = this.r;
        if (fAbs2 < f3) {
            if (getTopPaintColor() != -16717825) {
                LJJ();
            }
            setTopPaintColor(-16717825);
            LJIL(true, true);
        } else if (fAbs2 <= this.s) {
            float f4 = 255;
            setTopPaintColor(Color.argb((int) (f4 - (((fAbs2 - f3) * f4) / this.f4993t)), 255, 255, 255));
            LJIL(true, false);
        } else {
            LJIL(false, true);
        }
        float fAbs3 = Math.abs(viewRect.right - getSafeAreaRectF().right);
        float f5 = this.r;
        if (fAbs3 < f5) {
            if (getRightPaintColor() != -16717825) {
                LJJ();
            }
            setRightPaintColor(-16717825);
            LJIILLIIL(true, true);
        } else if (fAbs3 <= this.s) {
            float f6 = 255;
            setRightPaintColor(Color.argb((int) (f6 - (((fAbs3 - f5) * f6) / this.f4993t)), 255, 255, 255));
            LJIILLIIL(true, false);
        } else {
            LJIILLIIL(false, true);
        }
        if (sticker.LJJIJL()) {
            float fAbs4 = Math.abs(viewRect.bottom - getSafeAreaRectF().bottom);
            float f7 = this.r;
            if (fAbs4 < f7) {
                if (getBottomPaintColor() != -16717825) {
                    LJJ();
                }
                setBottomPaintColor(-16717825);
                LIZIZ(true, true);
                return;
            }
            if (fAbs4 <= this.s) {
                float f8 = 255;
                setBottomPaintColor(Color.argb((int) (f8 - (((fAbs4 - f7) * f8) / this.f4993t)), 255, 255, 255));
                LIZIZ(true, false);
                return;
            }
            LIZIZ(false, true);
        }
    }

    public final void LJJI(float f, float f2, float f3, float f4) {
        setLeftBorderMargin(f);
        setTopBorderMargin(f2);
        setRightBorderMargin(f);
        setBottomBorderMargin(f2);
        getSafeAreaRectF().set(f, f2, getWidth() - f3, getHeight() - f4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2363421HWv(Context context, C736370Sno c736370Sno, AttributeSet attributeSet, int i, Function0<? extends RectF> function0) {
        super(context, c736370Sno, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.q = function0;
        this.r = 5;
        this.s = 60;
        this.f4993t = 55;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    @Override // com.ss.android.ugc.tools.sticker.ui.AuxiliaryLineView, X.InterfaceC734820SlJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(com.ss.android.ugc.tools.sticker.manager.BaseSticker r7, float r8, float r9, float r10, float r11) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2363421HWv.LIZJ(com.ss.android.ugc.tools.sticker.manager.BaseSticker, float, float, float, float):boolean");
    }
}
