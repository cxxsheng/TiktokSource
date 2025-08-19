package X;

import Y.AConsumerS91S0100000_3;
import android.app.Activity;
import android.os.IBinder;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05to, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1540505to extends GestureDetector.SimpleOnGestureListener {
    public int a = -1;
    public final /* synthetic */ GestureWidget b;

    public C1540505to(GestureWidget gestureWidget) {
        this.b = gestureWidget;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.b.Rh(e);
        return LIZ(e);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        boolean z;
        Intrinsics.checkNotNullParameter(e, "e");
        GestureWidget gestureWidget = this.b;
        if (e.getActionIndex() == this.a) {
            z = true;
        } else {
            z = false;
        }
        return gestureWidget.Qh(e, z);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        Disposable disposable = this.b.f6357t;
        if (disposable != null) {
            disposable.dispose();
        }
        C1542205u5 c1542205u5 = this.b.i;
        if (c1542205u5 != null) {
            c1542205u5.LIZ = true;
            HandlerC1545805uf handlerC1545805uf = c1542205u5.LIZLLL;
            if (handlerC1545805uf != null) {
                QmiHandler.removeCallbacks2(handlerC1545805uf, c1542205u5.LJ);
            }
            HandlerC1545805uf handlerC1545805uf2 = c1542205u5.LIZLLL;
            if (handlerC1545805uf2 != null) {
                handlerC1545805uf2.postDelayed(c1542205u5.LJ, c1542205u5.LIZIZ.LIZJ());
            }
        }
        if (!this.b.isHideInteractLayout()) {
            return this.b.C8(e);
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        super.onLongPress(e);
        Room room = this.b.getRoom();
        if (room == null) {
            return;
        }
        RxBus.LIZJ().LIZ(new LiveEvent(26, room));
        C1823206yJ.LIZ(null, "press", room);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent e) {
        Activity activityUh;
        View viewXh;
        IBinder windowToken;
        Intrinsics.checkNotNullParameter(e, "e");
        GestureWidget gestureWidget = this.b;
        if (gestureWidget.isViewValid() && (activityUh = gestureWidget.uh()) != null && (viewXh = gestureWidget.xh()) != null && (windowToken = viewXh.getWindowToken()) != null) {
            Object systemService = activityUh.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            try {
                ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 0);
                return true;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.ui.fra1.w.ges.GestureWidget", "hikey", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return true;
            }
        }
        return true;
    }

    public final boolean LIZ(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!this.b.isHideInteractLayout()) {
            Room room = this.b.getRoom();
            if (room != null && room.getRoomAuthStatus() != null && !room.getRoomAuthStatus().enableDigg) {
                this.b.Xh(e);
                return false;
            }
            boolean zC8 = this.b.C8(e);
            if (!zC8) {
                GestureWidget gestureWidget = this.b;
                Disposable disposable = gestureWidget.f6357t;
                if (disposable != null) {
                    disposable.dispose();
                }
                gestureWidget.f6357t = Observable.timer(((Number) ClearScreenHelper.LIZLLL.getValue()).longValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(gestureWidget, e, 68), 301));
                this.a = e.getActionIndex();
                return zC8;
            }
            Disposable disposable2 = this.b.f6357t;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.a = -1;
            return zC8;
        }
        this.b.Xh(e);
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        return this.b.Nh(motionEvent, e2, f, f2);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        if (motionEvent == null) {
            return false;
        }
        return this.b.Oh(motionEvent, e2, f, f2);
    }
}
