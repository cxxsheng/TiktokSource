package com.amap.api.mapcore2d;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* loaded from: classes41.dex */
public class bk extends View {
    public String a;
    public int b;
    public b c;
    public Paint d;
    public Paint e;
    public Rect f;

    public boolean com_amap_api_mapcore2d_bk__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_amap_api_mapcore2d_bk_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void a() {
        this.d = null;
        this.e = null;
        this.f = null;
        this.a = null;
    }

    public void a(int i) {
        this.b = i;
    }

    public void a(String str) {
        this.a = str;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        int iWidth;
        try {
            if (!this.c.c().isScaleControlsEnabled()) {
                return;
            }
        } catch (RemoteException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (!this.a.equals("") && (width = this.b) != 0) {
            try {
                if (width > this.c.getWidth() / 5) {
                    width = this.c.getWidth() / 5;
                }
            } catch (Exception e2) {
                cm.a(e2, "ScaleView", "onDraw");
            }
            Point pointF = this.c.f();
            Paint paint = this.e;
            String str = this.a;
            paint.getTextBounds(str, 0, str.length(), this.f);
            if (pointF.x + width > this.c.getWidth() - 10) {
                iWidth = (this.c.getWidth() - 10) - ((this.f.width() + width) / 2);
            } else {
                iWidth = pointF.x + ((width - this.f.width()) / 2);
            }
            int iHeight = (pointF.y - this.f.height()) + 5;
            canvas.drawText(this.a, iWidth, iHeight, this.e);
            int iWidth2 = iWidth - ((width - this.f.width()) / 2);
            int iHeight2 = iHeight + (this.f.height() - 5);
            float f = iWidth2;
            float f2 = iHeight2 - 2;
            float f3 = iHeight2 + 2;
            canvas.drawLine(f, f2, f, f3, this.d);
            float f4 = iHeight2;
            float f5 = iWidth2 + width;
            canvas.drawLine(f, f4, f5, f4, this.d);
            canvas.drawLine(f5, f2, f5, f3, this.d);
        }
    }

    public static boolean com_amap_api_mapcore2d_bk_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(bk bkVar, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(bkVar.com_amap_api_mapcore2d_bk__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, bkVar);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public bk(Context context, b bVar) {
        super(context);
        this.a = "";
        this.c = bVar;
        this.d = new Paint();
        this.f = new Rect();
        this.d.setAntiAlias(true);
        this.d.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.d.setStrokeWidth(q.a * 2.0f);
        this.d.setStyle(Paint.Style.STROKE);
        Paint paint = new Paint();
        this.e = paint;
        paint.setAntiAlias(true);
        this.e.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.e.setTextSize(q.a * 20.0f);
    }
}
