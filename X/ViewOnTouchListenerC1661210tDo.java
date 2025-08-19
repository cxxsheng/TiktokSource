package X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tDo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class ViewOnTouchListenerC1661210tDo implements View.OnTouchListener {
    public final FragmentActivity a;
    public final String b;
    public final C1659030tAI c;
    public boolean d;
    public int e;
    public final int f;
    public final GestureDetector g;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        int i;
        GestureDetector gestureDetector = this.g;
        Intrinsics.checkNotNull(motionEvent);
        gestureDetector.onTouchEvent(motionEvent);
        if (this.d) {
            this.d = false;
            if (this.c.getCurIndex() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.c.getCurIndex() == this.c.getItemCount() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(this.a, this.b);
            if ((!C1655760t51.LIZIZ.LIZIZ(this.c.getCurrentAweme()) || pinchViewModel == null || !pinchViewModel.Sf0()) && ((i = this.e) != 3 ? !(i != 4 || !z2) : z)) {
                IPinchViewModel pinchViewModel2 = feedPinchService.getPinchViewModel(this.a, this.b);
                if (pinchViewModel2 != null && !pinchViewModel2.XA0()) {
                    pinchViewModel2.nE(Boolean.TRUE);
                }
                return true;
            }
        }
        return false;
    }

    public ViewOnTouchListenerC1661210tDo(FragmentActivity activity, String str, C1659030tAI panel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.a = activity;
        this.b = str;
        this.c = panel;
        this.f = ViewConfiguration.get(activity).getScaledTouchSlop();
        this.g = new GestureDetector(activity, new GestureDetector.SimpleOnGestureListener() { // from class: X.0tDp
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                int i;
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null) {
                    return false;
                }
                float x = e2.getX() - motionEvent.getX();
                float y = e2.getY() - motionEvent.getY();
                int i2 = 2;
                if (Math.abs(x) > this.a.f && Math.abs(x) / 2 > Math.abs(y)) {
                    ViewOnTouchListenerC1661210tDo viewOnTouchListenerC1661210tDo = this.a;
                    if (x >= 0.0f) {
                        i2 = 1;
                    }
                    viewOnTouchListenerC1661210tDo.e = i2;
                } else if (Math.abs(y) > this.a.f && Math.abs(y) / 2 > Math.abs(x)) {
                    ViewOnTouchListenerC1661210tDo viewOnTouchListenerC1661210tDo2 = this.a;
                    if (y < 0.0f) {
                        i = 4;
                    } else {
                        i = 3;
                    }
                    viewOnTouchListenerC1661210tDo2.e = i;
                }
                this.a.d = true;
                return false;
            }
        });
    }
}
