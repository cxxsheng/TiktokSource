package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Tzg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769210Tzg extends View {
    public List<C769190Tze> a;
    public float b;
    public int c;
    public float d;
    public long e;
    public final Rect f;
    public final Rect g;
    public final Path h;
    public Bitmap i;
    public InterfaceC769200Tzf j;
    public int k;
    public final RectF l;

    /* renamed from: m, reason: collision with root package name */
    public final float[] f2303m;
    public final float[] n;

    public final InterfaceC769200Tzf getFrameFetcher() {
        return this.j;
    }

    public final int getFrameWidth() {
        return this.c;
    }

    public final float getPxPerMs() {
        return this.d;
    }

    public final long getTotalDuration() {
        return this.e;
    }

    public final void setFrameFetcher(InterfaceC769200Tzf interfaceC769200Tzf) {
        this.j = interfaceC769200Tzf;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.selectframe.tra8.v.VideoFrameView", "com_ss_android_ugc_aweme_tools_infini_selectframe_tracker_view_VideoFrameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C769210Tzg(Context context) {
        super(context);
        this.a = CollectionsKt__CollectionsKt.emptyList();
        this.b = 1000.0f;
        int iLIZ = C0SW1.LIZ(48.0f);
        this.c = iLIZ;
        this.d = iLIZ / this.b;
        this.f = new Rect();
        this.g = new Rect();
        this.h = new Path();
        this.l = new RectF();
        float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.f2303m = new float[]{fRoundToInt, fRoundToInt, 0.0f, 0.0f, 0.0f, 0.0f, fRoundToInt, fRoundToInt};
        this.n = new float[]{0.0f, 0.0f, fRoundToInt, fRoundToInt, fRoundToInt, fRoundToInt, 0.0f, 0.0f};
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0091  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r13) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C769210Tzg.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size;
        int size2;
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            size = View.MeasureSpec.getSize(i);
            float f = size / this.e;
            this.d = f;
            this.b = this.c * f;
        } else {
            size = this.k * this.c;
            this.d = size / this.e;
        }
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            size2 = View.MeasureSpec.getSize(i2);
        } else {
            size2 = this.c;
        }
        setMeasuredDimension(size, size2);
    }
}
