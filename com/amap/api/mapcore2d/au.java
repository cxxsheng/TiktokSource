package com.amap.api.mapcore2d;

import X.C0XNL;
import android.content.Context;
import android.graphics.Point;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import com.GlobalProxyLancet;
import com.amap.api.maps2d.model.LatLng;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* loaded from: classes41.dex */
public class au extends ViewGroup {
    public y a;

    public boolean com_amap_api_mapcore2d_au__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_amap_api_mapcore2d_au_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void a() {
        onLayout(false, 0, 0, 0, 0);
    }

    public static class a extends ViewGroup.LayoutParams {
        public int a;
        public LatLng b;
        public int c;
        public int d;
        public int e;

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = 1;
            this.e = 51;
        }

        public a(int i, int i2, LatLng latLng, int i3, int i4, int i5) {
            super(i, i2);
            this.a = 0;
            this.b = latLng;
            this.c = i3;
            this.d = i4;
            this.e = i5;
        }
    }

    public au(Context context, y yVar) {
        super(context);
        this.a = yVar;
        setWillNotDraw(false);
    }

    private void a(View view, a aVar) {
        int[] iArr = new int[2];
        a(view, ((ViewGroup.LayoutParams) aVar).width, ((ViewGroup.LayoutParams) aVar).height, iArr);
        a(view, iArr[0], iArr[1], aVar.c, aVar.d, aVar.e);
    }

    public static boolean com_amap_api_mapcore2d_au_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(au auVar, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(auVar.com_amap_api_mapcore2d_au__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, auVar);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private void b(View view, a aVar) {
        int[] iArr = new int[2];
        a(view, ((ViewGroup.LayoutParams) aVar).width, ((ViewGroup.LayoutParams) aVar).height, iArr);
        if (view instanceof ce) {
            a((ce) view, iArr, aVar.e);
            return;
        }
        if (view instanceof ap) {
            a(view, iArr[0], iArr[1], getWidth() - iArr[0], iArr[1], aVar.e);
            return;
        }
        if (view instanceof p) {
            a(view, iArr[0], iArr[1], 0, 0, aVar.e);
            return;
        }
        LatLng latLng = aVar.b;
        if (latLng == null) {
            return;
        }
        try {
            Point pointA = this.a.d().a(new w((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d)), (Point) null);
            if (pointA != null) {
                int i = pointA.x + aVar.c;
                pointA.x = i;
                int i2 = pointA.y + aVar.d;
                pointA.y = i2;
                a(view, iArr[0], iArr[1], i, i2, aVar.e);
            }
        } catch (RemoteException e) {
            cm.a(e, "MapOverlayViewGroup", "layoutMap");
        }
    }

    private void a(ce ceVar, int[] iArr, int i) {
        int iB = ceVar.b();
        if (iB == 1) {
            a(ceVar, iArr[0], iArr[1], getWidth() - iArr[0], (getHeight() + iArr[1]) / 2, i);
        } else {
            if (iB != 0) {
                return;
            }
            a(ceVar, iArr[0], iArr[1], getWidth() - iArr[0], getHeight(), i);
        }
    }

    private void a(View view, int i, int i2, int[] iArr) {
        View view2;
        if ((view instanceof ListView) && (view2 = (View) view.getParent()) != null) {
            iArr[0] = view2.getWidth();
            iArr[1] = view2.getHeight();
        }
        if (i <= 0 || i2 <= 0) {
            view.measure(0, 0);
        }
        if (i == -2) {
            iArr[0] = view.getMeasuredWidth();
        } else if (i == -1) {
            iArr[0] = getMeasuredWidth();
        } else {
            iArr[0] = i;
        }
        if (i2 == -2) {
            iArr[1] = view.getMeasuredHeight();
        } else if (i2 == -1) {
            iArr[1] = getMeasuredHeight();
        } else {
            iArr[1] = i2;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        try {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams() instanceof a) {
                        a aVar = (a) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                        if (aVar.a == 0) {
                            b(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, aVar);
                        } else {
                            a(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, aVar);
                        }
                    } else {
                        a(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, new a(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams()));
                    }
                }
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private void a(View view, int i, int i2, int i3, int i4, int i5) {
        int i6 = i5 & 7;
        int i7 = i5 & 112;
        if (i6 == 5) {
            i3 -= i;
        } else if (i6 == 1) {
            i3 -= i / 2;
        }
        if (i7 == 80) {
            i4 -= i2;
        } else if (i7 == 16) {
            i4 -= i2 / 2;
        }
        view.layout(i3, i4, i + i3, i2 + i4);
    }
}
