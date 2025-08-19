package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Uw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2168708Uw extends ViewGroup {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;
    public final TextView f;
    public final ImageView g;
    public final int[] h;
    public List<Rect> i;

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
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

    public C2168708Uw(Context context) throws Throwable {
        super(context, null, 0);
        Resources resources = getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "resources");
        int i = (int) (12 * resources.getDisplayMetrics().density);
        this.a = i;
        Resources resources2 = getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources2, "resources");
        this.b = (int) (16 * resources2.getDisplayMetrics().density);
        Resources resources3 = getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources3, "resources");
        int i2 = (int) (20 * resources3.getDisplayMetrics().density);
        this.c = i2;
        this.d = i;
        Resources resources4 = getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources4, "resources");
        this.e = 2 * resources4.getDisplayMetrics().density;
        Resources resources5 = getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources5, "resources");
        float f = resources5.getDisplayMetrics().density * 6;
        Resources resources6 = getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources6, "resources");
        float f2 = resources6.getDisplayMetrics().density * 10;
        this.h = new int[2];
        this.i = new ArrayList();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2031, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.arrow);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.arrow)");
        this.g = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.text)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.f = textView;
        textView.setBackground(new C393500FOf(f, f2));
        textView.setMovementMethod(ScrollingMovementMethod.getInstance());
        setClipChildren(false);
        setClipToPadding(false);
        setPadding(i2, 0, i2, 0);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.f.getLineCount() == 0) {
            measureChild(this.f, i, i2);
            if (this.f.getLineCount() > 1) {
                TextView textView = this.f;
                int i3 = this.b;
                int i4 = this.a;
                textView.setPadding(i3, i4, i3, i4);
            } else {
                TextView textView2 = this.f;
                int i5 = this.b;
                textView2.setPadding(i5, i5, i5, i5);
            }
        }
        measureChildren(i, i2);
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        int measuredHeight2;
        int measuredHeight3;
        Rect rect;
        int measuredHeight4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, this.h);
        List<Rect> list = this.i;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Rect rect2 = (Rect) obj;
            if (rect2.left >= 0 && rect2.right <= getMeasuredWidth() && rect2.top >= 0 && rect2.bottom <= getMeasuredHeight()) {
                arrayList.add(obj);
            }
        }
        this.i = arrayList;
        int measuredHeight5 = this.f.getMeasuredHeight() + this.g.getMeasuredHeight();
        if (((Rect) CollectionsKt___CollectionsKt.last((List) this.i)).bottom + this.d + measuredHeight5 < getMeasuredHeight()) {
            this.g.setRotation(0.0f);
            measuredHeight2 = ((Rect) CollectionsKt___CollectionsKt.last((List) this.i)).bottom + this.d;
            measuredHeight = this.g.getMeasuredHeight() + measuredHeight2;
            measuredHeight4 = this.f.getMeasuredHeight() + measuredHeight;
            rect = (Rect) CollectionsKt___CollectionsKt.last((List) this.i);
            measuredHeight3 = measuredHeight;
        } else {
            if ((((Rect) CollectionsKt___CollectionsKt.first((List) this.i)).top - this.e) - measuredHeight5 > 0) {
                this.g.setRotation(180.0f);
                measuredHeight = (int) (((Rect) CollectionsKt___CollectionsKt.first((List) this.i)).top - this.e);
                measuredHeight2 = measuredHeight - this.g.getMeasuredHeight();
                measuredHeight3 = measuredHeight2 - this.f.getMeasuredHeight();
                rect = (Rect) CollectionsKt___CollectionsKt.first((List) this.i);
            } else {
                this.g.setRotation(180.0f);
                measuredHeight = (int) (((Rect) CollectionsKt___CollectionsKt.last((List) this.i)).top - this.e);
                measuredHeight2 = measuredHeight - this.g.getMeasuredHeight();
                measuredHeight3 = measuredHeight2 - this.f.getMeasuredHeight();
                rect = (Rect) CollectionsKt___CollectionsKt.last((List) this.i);
            }
            measuredHeight4 = measuredHeight2;
        }
        int iCenterX = (int) (rect.centerX() - (this.f.getMeasuredWidth() / 2.0f));
        int measuredWidth = this.f.getMeasuredWidth() + iCenterX;
        int i5 = this.c - iCenterX;
        if (i5 > 0) {
            iCenterX += i5;
            measuredWidth += i5;
        }
        int measuredWidth2 = measuredWidth - (getMeasuredWidth() - this.c);
        if (measuredWidth2 > 0) {
            iCenterX -= measuredWidth2;
            measuredWidth -= measuredWidth2;
        }
        int iCenterX2 = (int) (rect.centerX() - (this.g.getMeasuredWidth() / 2.0f));
        int measuredWidth3 = this.g.getMeasuredWidth() + iCenterX2;
        ImageView imageView = this.g;
        int[] iArr = this.h;
        int i6 = iArr[0];
        int i7 = iArr[1];
        imageView.layout(iCenterX2 - i6, measuredHeight2 - i7, measuredWidth3 - i6, measuredHeight - i7);
        TextView textView = this.f;
        int[] iArr2 = this.h;
        int i8 = iArr2[0];
        int i9 = iArr2[1];
        textView.layout(iCenterX - i8, measuredHeight3 - i9, measuredWidth - i8, measuredHeight4 - i9);
    }
}
