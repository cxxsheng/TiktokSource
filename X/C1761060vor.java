package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatEditText;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextGradientOrientation;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextGradientType;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextBgConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextCoverConfig;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0vor, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1761060vor extends AppCompatEditText {
    public InnerEffectTextConfig a;
    public final Paint b;
    public final List<Tuple3<InnerEffectTextCoverConfig, TextPaint, List<TextPaint>>> c;
    public final List<TextPaint> d;
    public final List<Tuple4<InnerEffectTextBgConfig, Bitmap, NinePatch, Rect>> e;
    public final C0XDI f;
    public final C0XDL g;
    public int h;
    public int i;
    public boolean j;
    public final CoroutineScope k;
    public final Paint.FontMetrics l;

    public final InnerEffectTextConfig getInnerTextConfig() {
        return this.a;
    }

    public final boolean getLoadBitmapSync() {
        return this.j;
    }

    public final int getMaxViewWidth() {
        return this.i;
    }

    public final void setLoadBitmapSync(boolean z) {
        this.j = z;
    }

    public final void setMaxViewWidth(int i) {
        if (i > 0) {
            this.i = i;
        }
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        if (i > 0) {
            super.setMaxWidth(i);
        }
    }

    public final void setTextColor(boolean z) {
        InnerEffectTextConfig innerEffectTextConfig = this.a;
        if (innerEffectTextConfig != null) {
            if (z) {
                setTextColor(innerEffectTextConfig.getReplaceStringColor());
            } else {
                if (innerEffectTextConfig.getGradientType() != EffectTextGradientType.NONE) {
                    return;
                }
                setTextColor(innerEffectTextConfig.getTextColorStart());
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.ef.eff17", "com_ss_android_ugc_aweme_editSticker_text_effect_EffectEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(Canvas canvas) {
        Layout layout;
        if (canvas != null && (layout = getLayout()) != null) {
            Iterator it = ((ArrayList) this.d).iterator();
            while (it.hasNext()) {
                TextPaint textPaint = (TextPaint) it.next();
                C0XDI c0xdi = this.f;
                String strValueOf = String.valueOf(getText());
                int width = layout.getWidth();
                Layout.Alignment alignment = layout.getAlignment();
                Intrinsics.checkNotNullExpressionValue(alignment, "getAlignment(...)");
                C835000WiV.LIZ(C0XDI.LIZ(c0xdi, strValueOf, textPaint, width, alignment, layout.getSpacingMultiplier(), layout.getSpacingAdd(), layout.getEllipsizedWidth()), canvas, 0.0f, 0.0f);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Canvas canvas) {
        Layout layout;
        if (canvas != null && (layout = getLayout()) != null) {
            Iterator it = ((ArrayList) this.c).iterator();
            while (it.hasNext()) {
                Tuple3 tuple3 = (Tuple3) it.next();
                for (TextPaint textPaint : (Iterable) tuple3.LIZJ) {
                    C0XDI c0xdi = this.f;
                    String strValueOf = String.valueOf(getText());
                    int width = layout.getWidth();
                    Layout.Alignment alignment = layout.getAlignment();
                    Intrinsics.checkNotNullExpressionValue(alignment, "getAlignment(...)");
                    C835000WiV.LIZ(C0XDI.LIZ(c0xdi, strValueOf, textPaint, width, alignment, layout.getSpacingMultiplier(), layout.getSpacingAdd(), layout.getEllipsizedWidth()), canvas, ((InnerEffectTextCoverConfig) tuple3.LIZ).getOffsetX(), ((InnerEffectTextCoverConfig) tuple3.LIZ).getOffsetY());
                }
                C0XDI c0xdi2 = this.f;
                String strValueOf2 = String.valueOf(getText());
                TextPaint textPaint2 = (TextPaint) tuple3.LIZIZ;
                int width2 = layout.getWidth();
                Layout.Alignment alignment2 = layout.getAlignment();
                Intrinsics.checkNotNullExpressionValue(alignment2, "getAlignment(...)");
                StaticLayout staticLayoutLIZ = C0XDI.LIZ(c0xdi2, strValueOf2, textPaint2, width2, alignment2, layout.getSpacingMultiplier(), layout.getSpacingAdd(), layout.getEllipsizedWidth());
                LIZJ((TextPaint) tuple3.LIZIZ, ((InnerEffectTextCoverConfig) tuple3.LIZ).getTextColorStart(), ((InnerEffectTextCoverConfig) tuple3.LIZ).getTextColorEnd(), ((InnerEffectTextCoverConfig) tuple3.LIZ).getGradientType(), ((InnerEffectTextCoverConfig) tuple3.LIZ).getGradientOrientation(), staticLayoutLIZ.getWidth(), staticLayoutLIZ.getHeight());
                C835000WiV.LIZ(staticLayoutLIZ, canvas, ((InnerEffectTextCoverConfig) tuple3.LIZ).getOffsetX(), ((InnerEffectTextCoverConfig) tuple3.LIZ).getOffsetY());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Layout layout;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.a != null) {
            Iterator it = ((ArrayList) this.e).iterator();
            while (it.hasNext()) {
                Tuple4 tuple4 = (Tuple4) it.next();
                NinePatch ninePatch = (NinePatch) tuple4.LIZJ;
                if (ninePatch != null) {
                    ninePatch.draw(canvas, (Rect) tuple4.LIZLLL);
                } else {
                    canvas.drawBitmap((Bitmap) tuple4.LIZIZ, (Rect) null, (Rect) tuple4.LIZLLL, this.b);
                }
            }
            getPaint().getFontMetrics(this.l);
            float paddingLeft = getPaddingLeft();
            float baseline = getBaseline() + this.l.top;
            int iSave = canvas.save();
            canvas.translate(paddingLeft, baseline);
            try {
                LIZ(canvas);
                LIZIZ(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
        InnerEffectTextConfig innerEffectTextConfig = this.a;
        if (innerEffectTextConfig != null && innerEffectTextConfig.getGradientType() != EffectTextGradientType.NONE && (layout = getLayout()) != null) {
            TextPaint paint = getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            LIZJ(paint, innerEffectTextConfig.getTextColorStart(), innerEffectTextConfig.getTextColorEnd(), innerEffectTextConfig.getGradientType(), innerEffectTextConfig.getGradientOrientation(), layout.getWidth(), layout.getHeight());
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:95:0x030a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x026d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setInnerTextConfig(com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextConfig r21) {
        /*
            Method dump skipped, instructions count: 844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1761060vor.setInnerTextConfig(com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextConfig):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1761060vor(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new Paint(3);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new C0XDI();
        this.g = new C0XDL();
        this.h = 1;
        this.i = getMaxWidth();
        this.k = C744230T1e.LIZ();
        addTextChangedListener(new TextWatcher() { // from class: X.0T1u
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                C1761060vor c1761060vor = this.a;
                int i = c1761060vor.h;
                C0T12 c0t12 = C744690T2y.LIZ;
                if (c0t12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("effectTextConfig");
                    c0t12 = null;
                }
                int i2 = c0t12.LIZJ;
                C1761060vor c1761060vor2 = this.a;
                int maxViewWidth = c1761060vor2.getMaxViewWidth();
                ViewGroup.LayoutParams layoutParams = c1761060vor2.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    maxViewWidth = (((maxViewWidth - c1761060vor2.getPaddingLeft()) - c1761060vor2.getPaddingRight()) - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin;
                }
                C811990VmU.LIZ(c1761060vor, i, i2, Integer.valueOf(maxViewWidth));
            }
        });
        this.l = new Paint.FontMetrics();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01ab  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r12, int r13) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1761060vor.onMeasure(int, int):void");
    }

    public final void LIZJ(TextPaint textPaint, int i, int i2, EffectTextGradientType effectTextGradientType, EffectTextGradientOrientation effectTextGradientOrientation, int i3, int i4) {
        int i5 = C1760920vod.LIZIZ[effectTextGradientType.ordinal()];
        if (i5 != 1) {
            if (i5 == 2) {
                textPaint.setColor(i);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        int i6 = C1760920vod.LIZ[effectTextGradientOrientation.ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                textPaint.setShader(this.g.LIZ(i, i2, i3, 0));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        textPaint.setShader(this.g.LIZ(i, i2, 0, i4));
    }
}
