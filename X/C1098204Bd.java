package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Bd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1098204Bd extends FrameLayout {
    public Function0<Unit> a;

    public final void setIconUpdateListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1098204Bd(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.map.marker.PoiGuideMarkerView", "com_ss_android_ugc_aweme_poi_ui_map_marker_PoiGuideMarkerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static Bitmap LIZ(Context context, Bitmap source) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        if (source.isRecycled()) {
            return null;
        }
        float fDip2Px = UIUtils.dip2Px(context, 44.0f);
        float fDip2Px2 = UIUtils.dip2Px(context, 44.0f);
        float width = source.getWidth();
        float height = source.getHeight();
        float f3 = width / height;
        float f4 = fDip2Px / fDip2Px2;
        Matrix matrix = new Matrix();
        float f5 = 0.0f;
        if (f3 > f4) {
            f = fDip2Px2 / height;
            f2 = (fDip2Px - (width * f)) * 0.5f;
        } else {
            f = fDip2Px / width;
            f5 = (fDip2Px2 - (height * f)) * 0.5f;
            f2 = 0.0f;
        }
        matrix.setScale(f, f);
        matrix.postTranslate(f2, f5);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) fDip2Px, (int) fDip2Px2, source.getConfig());
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).drawBitmap(source, matrix, null);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
