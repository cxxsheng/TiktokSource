package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.edu.onetex.latex.graphic.Graphics2D;
import com.edu.onetex.latex.icon.LaTeXIcon;
import defpackage.v2;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bo2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220071Bo2 extends View {
    public static final Triple<Integer, Integer, Float> d = new Triple<>(0, 0, Float.valueOf(1.0f));
    public final Graphics2D a;
    public C192220101v b;
    public final Paint c;

    private final Bitmap getBitmap() {
        LaTeXIcon laTeXIcon;
        C192220101v c192220101v = this.b;
        if (c192220101v != null && (laTeXIcon = c192220101v.LIZ) != null) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(laTeXIcon.getWidth(), laTeXIcon.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            this.a.setCanvas(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
            laTeXIcon.setForeground(laTeXIcon.getLatexParam().getForegroundColor());
            laTeXIcon.paintIcon(this.a, 0, 0);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2220071Bo2(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Graphics2D(context, null);
        this.c = new Paint();
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Triple<Integer, Integer, Float> triple;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C192220101v c192220101v = this.b;
        if (c192220101v != null && c192220101v.LIZ != null) {
            canvas.save();
            C192220101v c192220101v2 = this.b;
            if (c192220101v2 == null || (triple = c192220101v2.LIZIZ) == null) {
                triple = d;
            }
            float fFloatValue = triple.getThird().floatValue();
            if (Float.compare(fFloatValue, 1.0f) != 0) {
                canvas.scale(fFloatValue, fFloatValue);
            }
            Bitmap bitmap = getBitmap();
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.c);
            }
            canvas.restore();
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.lat5.SearchLatexView", "com_ss_android_ugc_aweme_xsearch_latex_SearchLatexView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        Triple<Integer, Integer, Float> triple;
        C192220101v c192220101v = this.b;
        if (c192220101v == null || (triple = c192220101v.LIZIZ) == null) {
            triple = d;
        }
        setMeasuredDimension(triple.getFirst().intValue(), triple.getSecond().intValue());
    }
}
