package X;

import android.app.Activity;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.util.Pair;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.panel.digg.DoubleClickIntervalRecord;
import com.ss.android.ugc.aweme.feed.settings.SplashAdClickEventSettings;
import kotlin.Lazy;

/* renamed from: X.0tUD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class ViewOnTouchListenerC1671380tUD implements View.OnTouchListener {
    public float a;
    public float b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public MotionEvent i;
    public MotionEvent j;
    public final /* synthetic */ GestureDetector k;
    public final /* synthetic */ InterfaceC1671390tUE l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Handler f3612m;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.k;
        if (gestureDetector != null) {
            gestureDetector.onTouchEvent(motionEvent);
        }
        this.l.LIZ();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    int x = (int) (motionEvent.getX() - this.a);
                    int y = (int) (motionEvent.getY() - this.b);
                    int i = (x * x) + (y * y);
                    if (i > this.d || Math.abs(x) >= this.c) {
                        this.g = false;
                        QmiHandler.removeMessages2(this.f3612m, 0);
                    }
                    if (i > this.e) {
                        this.f = false;
                    }
                }
            } else if (this.g) {
                if (!this.h && this.i != null) {
                    long jLIZ = C415410GAm.LIZ();
                    if (!C415410GAm.LIZIZ) {
                        jLIZ = (jLIZ - motionEvent.getEventTime()) + this.i.getEventTime();
                    }
                    Handler handler = this.f3612m;
                    handler.sendMessageDelayed(handler.obtainMessage(0, new Pair(Float.valueOf(this.a), Float.valueOf(this.b))), jLIZ);
                }
                this.l.LIZJ(this.i, motionEvent);
                MotionEvent motionEvent2 = this.j;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.j = MotionEvent.obtain(motionEvent);
                return false;
            }
            return false;
        }
        if (QmiHandler.hasMessages2(this.f3612m, 0)) {
            QmiHandler.removeMessages2(this.f3612m, 0);
        }
        this.h = false;
        MotionEvent motionEvent3 = this.i;
        MotionEvent motionEvent4 = this.j;
        if (motionEvent3 != null && motionEvent4 != null && this.f) {
            int iLIZ = C415410GAm.LIZ();
            long eventTime = motionEvent.getEventTime() - motionEvent4.getEventTime();
            if (eventTime <= ViewConfiguration.getDoubleTapTimeout()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("x: ");
                sb.append(iLIZ);
                ALog.i("DoubleClickIntervalAb", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("y: ");
                sb2.append(eventTime);
                ALog.i("DoubleClickIntervalAb", StringBuilderCache.release(sb2));
                if (eventTime >= iLIZ) {
                    int i2 = (int) eventTime;
                    if (DoubleClickIntervalRecord.LIZ().getInt("double_click_store_times", 0) < C415410GAm.LIZJ) {
                        DoubleClickIntervalRecord.LIZ().storeInt("double_click_interval", Math.max(DoubleClickIntervalRecord.LIZ().getInt("double_click_interval", 0), i2));
                    }
                }
                DoubleClickIntervalRecord.LIZ().storeInt("double_click_store_times", DoubleClickIntervalRecord.LIZ().getInt("double_click_store_times", 0) + 1);
            }
            if (eventTime <= iLIZ && eventTime >= 40) {
                int x2 = ((int) motionEvent3.getX()) - ((int) motionEvent.getX());
                int y2 = ((int) motionEvent3.getY()) - ((int) motionEvent.getY());
                if ((x2 * x2) + (y2 * y2) < this.e) {
                    MotionEvent motionEvent5 = this.i;
                    MotionEvent motionEvent6 = this.j;
                    Lazy lazy = DoubleClickIntervalRecord.LIZ;
                    if (motionEvent5 != null && motionEvent6 != null) {
                        long eventTime2 = motionEvent.getEventTime() - motionEvent6.getEventTime();
                        if (eventTime2 >= 0) {
                            DoubleClickIntervalRecord.LIZIZ = eventTime2;
                        }
                    }
                    this.h = true;
                    if (SplashAdClickEventSettings.LIZ()) {
                        SplashAdServices.LIZ().LIZIZ();
                    }
                    this.l.LIZLLL(this.i, this.j, motionEvent);
                }
            }
        }
        MotionEvent motionEvent7 = this.i;
        if (motionEvent7 != null) {
            motionEvent7.recycle();
        }
        this.i = MotionEvent.obtain(motionEvent);
        this.g = true;
        this.f = true;
        this.a = motionEvent.getX();
        this.b = motionEvent.getY();
        return false;
    }

    public ViewOnTouchListenerC1671380tUD(Activity activity, GestureDetector gestureDetector, InterfaceC1671390tUE interfaceC1671390tUE, WeakHandler weakHandler) {
        this.k = gestureDetector;
        this.l = interfaceC1671390tUE;
        this.f3612m = weakHandler;
        int scaledDoubleTapSlop = ViewConfiguration.get(activity).getScaledDoubleTapSlop();
        int scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop() * 3;
        this.c = scaledTouchSlop;
        this.d = scaledTouchSlop * scaledTouchSlop;
        this.e = scaledDoubleTapSlop * scaledDoubleTapSlop;
    }
}
