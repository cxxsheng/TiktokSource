package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LfP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552800LfP extends View {
    public final Paint a;
    public float b;
    public int c;
    public final int d;
    public int e;
    public int f;
    public int g;
    public final List<Bitmap> h;
    public final Lazy i;

    private final Bitmap get_placeholderBitmap() {
        return (Bitmap) this.i.getValue();
    }

    public final void LIZ() {
        Iterator it = ((ArrayList) this.h).iterator();
        while (it.hasNext()) {
            Bitmap bitmap = (Bitmap) it.next();
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
        ((ArrayList) this.h).clear();
        int i = this.f;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 == 0) {
                ((ArrayList) this.h).add(C1D32.LIZIZ(get_placeholderBitmap(), 0, this.c, 0, 0));
            } else {
                ((ArrayList) this.h).add(C1D32.LIZIZ(get_placeholderBitmap(), 1, this.c, this.g, this.e));
            }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec2.ui.FamiliarRecommendMultiClipAvatarView", "com_ss_android_ugc_aweme_feed_recommend_ui_FamiliarRecommendMultiClipAvatarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C552800LfP(Context ctx) {
        super(ctx, null, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.a = paint;
        float fDp2px = UnitUtils.dp2px(10.0d);
        this.b = fDp2px;
        this.c = (int) (fDp2px * 2);
        this.d = R.drawable.__res_0x7f0805f9;
        this.e = 1;
        this.f = 2;
        this.h = new ArrayList();
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 264));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int i = this.e;
        int i2 = 0;
        if (i != 0) {
            if (i == 1) {
                int size = ((ArrayList) this.h).size();
                while (i2 < size) {
                    if (i2 == 0) {
                        canvas.drawBitmap((Bitmap) ((ArrayList) this.h).get(i2), 0.0f, 0.0f, this.a);
                    } else {
                        canvas.drawBitmap((Bitmap) ((ArrayList) this.h).get(i2), (this.c - this.g) * i2, 0.0f, this.a);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        int size2 = ((ArrayList) this.h).size();
        while (i2 < size2) {
            if (i2 == 0) {
                canvas.drawBitmap((Bitmap) ((ArrayList) this.h).get(i2), 0.0f, this.b - 1, this.a);
            } else {
                canvas.drawBitmap((Bitmap) ((ArrayList) this.h).get(i2), this.b - 1, 0.0f, this.a);
            }
            i2++;
        }
    }

    public final void LIZIZ(double d, int i) {
        float fDp2px = UnitUtils.dp2px(d);
        this.b = fDp2px;
        this.c = (int) (fDp2px * 2);
        this.f = i;
        this.e = 1;
        this.g = UnitUtils.dp2px(6.0d);
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0LfQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ();
                this.a.invalidate();
            }
        });
    }

    public final void LIZJ(Bitmap bitmap, Integer num) {
        if (bitmap == null || num == null || num.intValue() > ((ArrayList) this.h).size() - 1) {
            return;
        }
        if (!((Bitmap) ((ArrayList) this.h).get(num.intValue())).isRecycled()) {
            ((Bitmap) ((ArrayList) this.h).get(num.intValue())).recycle();
        }
        if (num.intValue() == 0) {
            ((ArrayList) this.h).set(num.intValue(), C1D32.LIZIZ(bitmap, 0, this.c, 0, 0));
        } else {
            ((ArrayList) this.h).set(num.intValue(), C1D32.LIZIZ(bitmap, 1, this.c, this.g, this.e));
        }
        invalidate();
    }
}
