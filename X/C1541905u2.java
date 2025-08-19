package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05u2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1541905u2 implements C06OH {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C06VN LIZ;
    public InterfaceC1541405tx LIZIZ;
    public final GestureDetector LIZJ;

    @Override // X.C06OH
    public final C06OM getConfig() {
        return this.LIZ;
    }

    @Override // X.C06OH
    public final boolean LIZLLL(ViewGroup gestureDetectLayout) {
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        return false;
    }

    public C1541905u2(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.LIZ = C06VN.LIZJ;
        this.LIZJ = new GestureDetector(ctx, new GestureDetector.SimpleOnGestureListener() { // from class: X.05u0
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (this.a.LIZIZ == null) {
                    ALogger.d("AdvanceCSClickGestureBehavior", "callback is null");
                }
                InterfaceC1541405tx interfaceC1541405tx = this.a.LIZIZ;
                if (interfaceC1541405tx == null || !interfaceC1541405tx.onSingleTapUp(e)) {
                    return false;
                }
                return true;
            }
        });
    }

    @Override // X.C06OH
    public final boolean LIZJ(MotionEvent motionEvent, ViewGroup viewGroup) {
        C1542005u3.LIZ(viewGroup, motionEvent);
        return false;
    }

    @Override // X.C06OH
    public final boolean LIZ(MotionEvent ev, ViewGroup gestureDetectLayout) {
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        Intrinsics.checkNotNullParameter(ev, "ev");
        return false;
    }

    @Override // X.C06OH
    public final boolean LIZIZ(MotionEvent ev, ViewGroup gestureDetectLayout) {
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zOnTouchEvent = this.LIZJ.onTouchEvent(ev);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTouchEvent, consume=");
        sb.append(zOnTouchEvent);
        sb.append(", ev=");
        sb.append(ev);
        ALogger.d("AdvanceCSClickGestureBehavior", StringBuilderCache.release(sb));
        return zOnTouchEvent;
    }
}
