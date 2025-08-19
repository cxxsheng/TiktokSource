package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04AA, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04AA extends View {
    public final Paint a;
    public final PorterDuffXfermode b;
    public final Bitmap c;
    public List<? extends View> d;

    public final List<View> getTargetViews() {
        return this.d;
    }

    public final void setTargetViews(List<? extends View> list) {
        this.d = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04AA(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Paint();
        this.b = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.c = BitmapFactory.decodeResource(context.getResources(), R.drawable.__res_0x7f085228);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.RedPacketPublishLayerView", "com_ss_android_ugc_aweme_shortvideo_widget_RedPacketPublishLayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static Rect LIZ(View view) {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
        Rect rect = new Rect(iArr[0], iArr[1], view.getWidth() + iArr[0], view.getHeight() + iArr[1]);
        rect.left -= view.getPaddingLeft();
        rect.top -= view.getPaddingTop();
        rect.right = rect.left + view.getWidth();
        rect.bottom = rect.top + view.getHeight();
        return rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        List<? extends View> list;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        List<? extends View> list2 = this.d;
        if (list2 != null && !list2.isEmpty()) {
            List<? extends View> list3 = this.d;
            Intrinsics.checkNotNull(list3);
            if (list3.get(0).getHeight() != 0) {
                int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
                this.a.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061718));
                this.a.setXfermode(null);
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a);
                List<? extends View> list4 = this.d;
                if (list4 != null && !list4.isEmpty() && (list = this.d) != null) {
                    this.a.setColor(-1);
                    this.a.setXfermode(this.b);
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        canvas.drawRect(LIZ((View) it.next()), this.a);
                    }
                    Rect rectLIZ = LIZ(list.get(0));
                    this.a.setAntiAlias(true);
                    this.a.setXfermode(null);
                    canvas.drawBitmap(this.c, (getWidth() - this.c.getWidth()) / 2, rectLIZ.bottom - this.c.getHeight(), this.a);
                    View view = (View) CollectionsKt___CollectionsKt.last((List) list);
                    this.a.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061be7));
                    float fDip2Px = UIUtils.dip2Px(getContext(), 20.0f);
                    float fDip2Px2 = UIUtils.dip2Px(getContext(), 108.0f);
                    float f = 2;
                    RectF rectF = new RectF((getWidth() - fDip2Px2) / f, LIZ(view).bottom + UIUtils.dip2Px(getContext(), 24.0f), (getWidth() + fDip2Px2) / f, LIZ(view).bottom + UIUtils.dip2Px(getContext(), 24.0f) + (fDip2Px * f));
                    canvas.drawRoundRect(rectF, fDip2Px, fDip2Px, this.a);
                    Paint paint = this.a;
                    paint.setColor(-1);
                    paint.setTextSize(C04AB.LIZIZ(getContext(), 15.0f));
                    paint.setStyle(Paint.Style.FILL);
                    this.a.setTextAlign(Paint.Align.CENTER);
                    Paint.FontMetrics fontMetrics = this.a.getFontMetrics();
                    canvas.drawText(C739390Ssg.LIZJ(R.string.__res_0x7f1187f0), rectF.centerX(), rectF.centerY() - ((fontMetrics.top + fontMetrics.bottom) / f), this.a);
                    canvas.restoreToCount(iSaveLayer);
                }
            }
        }
    }
}
