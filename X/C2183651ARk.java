package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ARk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2183651ARk extends C2184361AUd {
    public int c;
    public int d;
    public final Point e;
    public InterfaceC2183671ARm f;
    public InterfaceC2183661ARl g;

    public final InterfaceC2183661ARl getOnDrawListener() {
        return this.g;
    }

    public final InterfaceC2183671ARm getOnLayoutListener() {
        return this.f;
    }

    public final void setOnDrawListener(InterfaceC2183661ARl interfaceC2183661ARl) {
        this.g = interfaceC2183661ARl;
    }

    public final void setOnLayoutListener(InterfaceC2183671ARm interfaceC2183671ARm) {
        this.f = interfaceC2183671ARm;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        InterfaceC2183661ARl interfaceC2183661ARl = this.g;
        if (interfaceC2183661ARl != null) {
            interfaceC2183661ARl.LIZ(canvas);
        }
        super.dispatchDraw(canvas);
    }

    public final void LJIJJLI(int i) {
        int itemCount;
        RecyclerView.LayoutManager layoutManager;
        View viewFindViewByPosition;
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        if (itemCount >= i && (layoutManager = getLayoutManager()) != null && (viewFindViewByPosition = layoutManager.findViewByPosition(i)) != null) {
            LJJ(viewFindViewByPosition);
        }
    }

    @Override // X.C2184361AUd, androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.clo4.com28.AvatarComposeRecyclerView", "com_ss_android_ugc_aweme_interaction_clonex_compose_AvatarComposeRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final int LJJ(View child) {
        boolean z;
        int height;
        int iRound;
        Intrinsics.checkNotNullParameter(child, "child");
        Point pointLIZ = C2184331AUa.LIZ(child);
        int i = pointLIZ.x;
        int i2 = pointLIZ.y;
        int iAbs = Math.abs(i);
        int iAbs2 = Math.abs(i2);
        if (iAbs > iAbs2) {
            z = true;
        } else {
            z = false;
        }
        int iSqrt = (int) Math.sqrt(0);
        int iSqrt2 = (int) Math.sqrt((i * i) + (i2 * i2));
        if (z) {
            height = getWidth();
        } else {
            height = getHeight();
        }
        int i3 = height / 2;
        float f = iSqrt2 * 1.0f;
        float f2 = height;
        float fSin = (i3 + i3) * ((float) Math.sin((Math.min(1.0f, f / f2) - 0.5f) * 0.47123894f));
        if (iSqrt > 0) {
            iRound = Math.round(1000 * Math.abs(fSin / iSqrt)) * 4;
        } else {
            if (!z) {
                iAbs = iAbs2;
            }
            iRound = (int) (((iAbs / f2) + 1) * 300);
        }
        int iMin = Math.min(iRound, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        smoothScrollBy(pointLIZ.x - this.c, pointLIZ.y - this.d, null, iMin);
        return iMin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2183651ARk(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        new Paint(5);
        this.e = new Point();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c = getMeasuredWidth() / 2;
        this.d = getMeasuredHeight() / 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = (i3 - i) / 2;
        int i6 = (i4 - i2) / 2;
        Point point = this.e;
        if (point.x != i5 || point.y != i6) {
            point.set(i5, i6);
            InterfaceC2183671ARm interfaceC2183671ARm = this.f;
            if (interfaceC2183671ARm != null) {
                Point point2 = this.e;
                Intrinsics.checkNotNullParameter(point2, "<this>");
                interfaceC2183671ARm.LIZ(new Point(point2));
            }
        }
    }
}
