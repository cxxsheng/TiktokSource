package X;

import android.content.Context;
import android.graphics.Paint;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08bw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2194108bw extends AbstractC2194208bx {
    public long i;
    public final Paint j;
    public float k;
    public final Paint l;

    /* renamed from: m, reason: collision with root package name */
    public final float f1287m;
    public final float n;
    public final LinkedList<Object> o;
    public final LinkedList<Float> p;
    public final HashMap<Integer, Float> q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final LinkedList<Integer> f1288t;
    public int u;
    public float v;

    @Override // X.AbstractC2194208bx
    public final float LIZ() {
        return this.n;
    }

    public final int getXOffset() {
        return (int) (-this.f1287m);
    }

    @Override // X.AbstractC2194208bx
    public final float LIZIZ() {
        return ((this.i * 1.0f) / getScaleRuler()) + (this.f1287m * 2);
    }

    @Override // X.AbstractC2194208bx
    public final void LIZJ() {
        super.LIZJ();
        this.u = (int) Math.ceil((getHopeWidth() - (2 * this.f1287m)) / getParentWidth());
        LIZLLL(true);
    }

    public final void setSortAnimF(float f) {
        this.v = f;
        invalidate();
    }

    public final void setTotalProgress(long j) {
        this.i = j;
        invalidate();
    }

    @Override // X.AbstractC2194208bx, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.nlehelper.ti.plu1.TimeRulerView", "com_ss_android_ugc_aweme_shortvideo_edit_nlehelper_timeline_plug_TimeRulerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(boolean z) {
        int iFloor = (int) Math.floor(((getParentWidth() / 2) - getXOnScreen()) / getParentWidth());
        if (this.s != iFloor || z) {
            this.s = iFloor;
            this.f1288t.clear();
            int i = this.s;
            if (i - 1 >= 0) {
                this.f1288t.add(Integer.valueOf(i - 1));
            }
            this.f1288t.add(Integer.valueOf(this.s));
            int i2 = this.s;
            if (i2 + 1 < this.u && i2 + 1 >= 0) {
                this.f1288t.add(Integer.valueOf(i2 + 1));
            }
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r22) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2194108bw.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension((int) getHopeWidth(), (int) getHopeHeight());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2194108bw(Context context, InterfaceC2286641EVn interfaceC2286641EVn) {
        super(context, interfaceC2286641EVn);
        Intrinsics.checkNotNull(interfaceC2286641EVn);
        this.i = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        Paint paint = new Paint();
        this.j = paint;
        Paint paint2 = new Paint();
        this.l = paint2;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.f1287m = C08H5.LIZ(20.0f, context2);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.n = C08H5.LIZ(16.0f, context3);
        this.o = new LinkedList<>();
        this.p = new LinkedList<>();
        this.q = new HashMap<>();
        this.r = true;
        this.s = -9999;
        this.f1288t = new LinkedList<>();
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setAntiAlias(true);
        paint.setTextSize(TypedValue.applyDimension(2, 10.0f, getContext().getResources().getDisplayMetrics()));
        paint2.setAntiAlias(true);
        paint2.setColor(ViewCompat.MEASURED_STATE_MASK);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        paint2.setStrokeWidth(C08H5.LIZ(2.0f, context4));
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setAlpha(NitaOptAB.OPEN_ALL);
    }
}
