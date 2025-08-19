package com.bytedance.android.livesdk.commerce.coupon;

import X.C04DJ;
import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class LiveAlignTextView extends View {
    public List<C04DJ> a;
    public final Paint b;
    public List<Rect> c;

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
                CatcherTrace.reportThrowable(e, "c.b.a.li.com2.cou.LiveAlignTextView", "com_bytedance_android_livesdk_commerce_coupon_LiveAlignTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        if (this.a != null && this.c != null) {
            int iWidth = 0;
            for (int i = 0; i < this.a.size(); i++) {
                C04DJ c04dj = this.a.get(i);
                Rect rect = (Rect) ((ArrayList) this.c).get(i);
                Paint paint = this.b;
                if (c04dj != null && paint != null) {
                    paint.setTextSize(c04dj.LIZIZ);
                    paint.setColor(c04dj.LIZJ);
                    paint.setTypeface(c04dj.LJ);
                }
                int i2 = iWidth + c04dj.LIZLLL;
                canvas.drawText(c04dj.LIZ, i2 - rect.left, height - rect.bottom, this.b);
                iWidth = i2 + rect.width();
            }
        }
    }

    public void setTextList(List<C04DJ> list) {
        List<C04DJ> list2;
        if (list == null) {
            list2 = null;
        } else {
            Iterator<C04DJ> it = list.iterator();
            while (it.hasNext()) {
                C04DJ next = it.next();
                if (next == null || TextUtils.isEmpty(next.LIZ)) {
                    it.remove();
                }
            }
            list2 = list;
        }
        this.a = list2;
        if (list2 != null && !list2.isEmpty()) {
            this.c = new ArrayList();
            for (C04DJ c04dj : list) {
                Rect rect = new Rect();
                Paint paint = this.b;
                if (c04dj != null && paint != null) {
                    paint.setTextSize(c04dj.LIZIZ);
                    paint.setColor(c04dj.LIZJ);
                    paint.setTypeface(c04dj.LJ);
                }
                String str = c04dj.LIZ;
                this.b.getTextBounds(str, 0, str.length(), rect);
                ((ArrayList) this.c).add(rect);
            }
            return;
        }
        this.c = null;
    }

    public LiveAlignTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Paint();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int defaultSize = View.getDefaultSize(getMinimumWidth(), i);
        int iMin = 0;
        if (mode != 1073741824) {
            if (this.a != null && this.c != null) {
                int iWidth = 0;
                for (int i3 = 0; i3 < this.a.size(); i3++) {
                    iWidth = iWidth + this.a.get(i3).LIZLLL + ((Rect) ((ArrayList) this.c).get(i3)).width();
                }
                if (defaultSize == 0) {
                    defaultSize = iWidth;
                } else {
                    defaultSize = Math.min(iWidth, defaultSize);
                }
            } else {
                defaultSize = 0;
            }
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int defaultSize2 = View.getDefaultSize(getMinimumHeight(), i2);
        if (mode2 == 1073741824) {
            iMin = defaultSize2;
        } else {
            List<Rect> list = this.c;
            if (list != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    Rect rect = (Rect) it.next();
                    if (rect.height() > iMin) {
                        iMin = rect.height();
                    }
                }
                if (defaultSize2 != 0) {
                    iMin = Math.min(iMin, defaultSize2);
                }
            }
        }
        setMeasuredDimension(defaultSize, iMin);
    }
}
