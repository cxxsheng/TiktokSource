package X;

import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.larus.business.markdown.api.view.text.IUnderlineTextView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CST, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CST extends AppCompatTextView implements IUnderlineTextView {
    public int a;
    public boolean b;
    public final Paint c;

    @Override // com.larus.business.markdown.api.view.text.IUnderlineTextView
    public boolean getDrawLine() {
        return this.b;
    }

    @Override // com.larus.business.markdown.api.view.text.IUnderlineTextView
    public int getLineColor() {
        return this.a;
    }

    @Override // com.larus.business.markdown.api.view.text.IUnderlineTextView
    public void setDrawLine(boolean z) {
        this.b = z;
    }

    @Override // com.larus.business.markdown.api.view.text.IUnderlineTextView
    public void setLineColor(int i) {
        this.a = i;
    }

    @Override // com.larus.business.markdown.api.view.text.IUnderlineTextView
    public void setBottomLineWeight(float f) {
        this.c.setStrokeWidth(f);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x01de  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r27) {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CST.onDraw(android.graphics.Canvas):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1CST(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1CST(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0615e5);
        this.c = new Paint();
    }
}
