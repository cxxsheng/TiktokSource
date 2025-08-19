package X;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Sax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728400Sax extends C728380Sav implements InterfaceC734820SlJ {
    public static final float E = C901003Xh.LIZ(56.0f);
    public static final float F = C901003Xh.LIZ(8.0f);
    public static final float G = C901003Xh.LIZ(1.0f);

    @Override // X.InterfaceC734820SlJ
    public final void LJ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIIIIZZ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIIZILJ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public void setCoordinateTransformer(C734710Sl8 c734710Sl8) {
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJI(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIIIZ(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC734820SlJ
    public final boolean LJIIJJI(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return false;
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJIILJJIL(BaseSticker item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C728400Sax(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setEnableFakeFeedView(false);
        this.u = true;
        this.f2212t = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // X.C728380Sav
    public final void LJIILL(Context context) {
        if (this.b == null) {
            this.b = new RectF(getLeftViewXMargin(), this.h, getRightViewXMargin(), C728380Sav.LJIJJLI(context) - this.g);
        }
    }

    @Override // X.C728380Sav, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.ges.int2.TagBoarderLineView", "com_ss_android_ugc_gamora_editor_v2_sticker_gesture_interceptor_TagBoarderLineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC734820SlJ
    public final void LJFF(BaseSticker item, float f, float f2) {
        Intrinsics.checkNotNullParameter(item, "item");
        LIZIZ();
    }

    @Override // X.InterfaceC734820SlJ
    public final boolean LJIIL(BaseSticker item, float f, float f2) {
        Intrinsics.checkNotNullParameter(item, "item");
        if ((item instanceof TextStickerV2) && item.o && f > 1.0f && Math.abs(f2) > 0.01f) {
            TextStickerV2 textStickerV2 = (TextStickerV2) item;
            if (getBorderRect().left > textStickerV2.f14098Y.LJJIII().getLeftX() || getBorderRect().top > textStickerV2.f14098Y.LJJIII().getTopY() || getBorderRect().right < textStickerV2.f14098Y.LJJIII().getRightX() || getBorderRect().bottom < textStickerV2.f14098Y.LJJIII().getBottomY()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C728380Sav
    public final PointF LJIILIIL(PointF[] pointFArr, float f, float f2) {
        RectF rectFLIZJ = C726660SVp.LIZJ(pointFArr);
        rectFLIZJ.offset(f, f2);
        PointF pointF = new PointF();
        pointF.x = f;
        pointF.y = f2;
        if (this.b == null) {
            LJIILL(getContext());
        }
        float f3 = rectFLIZJ.right;
        RectF rectF = this.b;
        float f4 = rectF.right;
        if (f3 - f4 > -1.0f) {
            pointF.x += (f4 - f3) - 1.0f;
        }
        float f5 = rectFLIZJ.left;
        float f6 = rectF.left;
        if (f5 - f6 < 1.0f) {
            pointF.x += (f6 - f5) + 1.0f;
        }
        float f7 = rectFLIZJ.bottom;
        float f8 = rectF.bottom;
        if (f7 - f8 > -1.0f) {
            pointF.y += (f8 - f7) - 1.0f;
        }
        float f9 = rectFLIZJ.top;
        float f10 = rectF.top;
        if (f9 - f10 < 1.0f) {
            pointF.y += (f10 - f9) + 1.0f;
        }
        return pointF;
    }

    public final void LJJIJL(RectF curRectF, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(curRectF, "curRectF");
        if (curRectF.isEmpty()) {
            return;
        }
        if (z2) {
            this.b = curRectF;
            this.d = (int) curRectF.left;
            this.c = C706770RhA.LJIIIZ(getContext()) - ((int) curRectF.right);
            return;
        }
        curRectF.left = getLeftViewXMargin();
        curRectF.right = getRightViewXMargin();
        if (curRectF.width() < curRectF.height() || z) {
            float fLIZ = AVScreenAdaptPresenter.LIZ.LIZ() - C901003Xh.LIZ(201.0f);
            if (curRectF.bottom >= fLIZ) {
                curRectF.bottom = fLIZ;
            }
            float fLIZ2 = C901003Xh.LIZ(86.0f);
            if (curRectF.top <= fLIZ2) {
                curRectF.top = fLIZ2;
            }
        }
        this.b = curRectF;
    }

    public final PointF LJJIJIL(BaseSticker baseSticker, float f, float f2) {
        float fLIZ = C901003Xh.LIZ(2.0f);
        RectF rectFLJJJJIZL = baseSticker.LJJJJIZL();
        rectFLJJJJIZL.inset(fLIZ, fLIZ);
        float topY = rectFLJJJJIZL.top;
        float bottomY = rectFLJJJJIZL.bottom;
        float leftX = rectFLJJJJIZL.left;
        float rightX = rectFLJJJJIZL.right;
        if (baseSticker instanceof TextStickerV2) {
            TextStickerV2 textStickerV2 = (TextStickerV2) baseSticker;
            topY = textStickerV2.f14098Y.LJJIII().getTopY();
            bottomY = textStickerV2.f14098Y.LJJIII().getBottomY();
            leftX = textStickerV2.f14098Y.LJJIII().getLeftX();
            rightX = textStickerV2.f14098Y.LJJIII().getRightX();
        }
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(rectFLJJJJIZL.top, topY);
        float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(rectFLJJJJIZL.bottom, bottomY);
        float fCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(rectFLJJJJIZL.left, leftX);
        float fCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(rectFLJJJJIZL.right, rightX);
        PointF[] pointFArr = {new PointF(fCoerceAtMost2, fCoerceAtMost), new PointF(fCoerceAtLeast2, fCoerceAtMost), new PointF(fCoerceAtMost2, fCoerceAtLeast), new PointF(fCoerceAtLeast2, fCoerceAtLeast)};
        LJII(pointFArr, false, true, true);
        return LJIILIIL(pointFArr, f, f2);
    }

    @Override // X.InterfaceC734820SlJ
    public final boolean LIZJ(BaseSticker item, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!(item instanceof C736840SoZ)) {
            return false;
        }
        PointF pointFLJJIJIL = LJJIJIL(item, f, f2);
        item.LJLLI(pointFLJJIJIL.x, pointFLJJIJIL.y);
        return true;
    }

    @Override // X.InterfaceC734820SlJ
    public final C734800SlH LJIJ(BaseSticker item, int i, float f, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (i != 0) {
            return null;
        }
        if ((!(item instanceof C736840SoZ) && !item.o) || item.LJJJJIZL().height() >= this.b.height() - C901003Xh.LIZ(2.0f) || item.LJJJJIZL().width() > this.b.width() - C901003Xh.LIZ(2.0f)) {
            return null;
        }
        PointF pointFLJJIJIL = LJJIJIL(item, f, f2);
        return new C734800SlH(pointFLJJIJIL.x, pointFLJJIJIL.y, 0.0f, 12);
    }

    @Override // X.InterfaceC734820SlJ
    public final C734800SlH LIZLLL(BaseSticker item, int i, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!(item instanceof C736840SoZ)) {
            return null;
        }
        return LJIJ(item, i, f, f2, f3, f4, f6);
    }
}
