package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import bolts.Task;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiment.CommonInteractiveTouchMobExp;
import com.ss.android.ugc.aweme.feed.ui.C2LongClickFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1BML, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BML implements View.OnTouchListener {
    public final Context a;
    public final View b;
    public final C1BMJ c;
    public final String d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final C1BMM h;
    public final C1BMN i;
    public boolean j;
    public boolean k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f4603m;
    public long n;

    public final float LIZ() {
        return ((Number) this.f.getValue()).floatValue();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent event) {
        InterfaceC1690580tzB interfaceC1690580tzB;
        C471080ISp eventInfo;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(event, "event");
        float x = event.getX();
        float y = event.getY();
        boolean zIsClickable = this.b.isClickable();
        boolean zIsLongClickable = this.b.isLongClickable();
        boolean z3 = false;
        if (!zIsClickable && !zIsLongClickable) {
            return false;
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        TimonTransmit.android_view_View_removeCallbacks(this.b, this.h);
                        this.j = false;
                        this.k = false;
                    }
                } else {
                    float rawX = event.getRawX();
                    float rawY = event.getRawY();
                    float fLIZ = LIZ();
                    float f = -fLIZ;
                    if (x < f || y < f || x >= (this.b.getRight() - this.b.getLeft()) + fLIZ || y >= (this.b.getBottom() - this.b.getTop()) + fLIZ) {
                        this.k = true;
                        Log.d(this.d, "out of view, removeLongPressCallBack");
                        TimonTransmit.android_view_View_removeCallbacks(this.b, this.h);
                    }
                    float fAbs = Math.abs(rawX - this.l);
                    float fAbs2 = Math.abs(rawY - this.f4603m);
                    String str = this.d;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkIfMoved  distance: ");
                    float f2 = fAbs * fAbs;
                    sb.append(f2 + fAbs2 + fAbs2);
                    sb.append(", touchSlop^2 : ");
                    sb.append(LIZ() * LIZ());
                    Log.d(str, StringBuilderCache.release(sb));
                    if (f2 + (fAbs2 * fAbs2) > LIZ() * LIZ()) {
                        Log.d(this.d, "moved");
                        this.k = true;
                        if (!this.c.LIZLLL) {
                            Log.d(this.d, "disable LongClickInMove");
                            TimonTransmit.android_view_View_removeCallbacks(this.b, this.h);
                        } else {
                            Log.d(this.d, "enable LongClickInMove");
                            return false;
                        }
                    }
                    return false;
                }
            } else if (!this.j) {
                TimonTransmit.android_view_View_removeCallbacks(this.b, this.h);
                long jCurrentTimeMillis = System.currentTimeMillis() - this.n;
                int i = this.c.LIZ;
                if (i > 0 && jCurrentTimeMillis > i) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                String str2 = this.d;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("singleTap : ");
                sb2.append(z2);
                sb2.append(", moved: ");
                sb2.append(this.k);
                sb2.append(" , touch time: ");
                sb2.append(System.currentTimeMillis() - this.n);
                Log.d(str2, StringBuilderCache.release(sb2));
                if (zIsClickable && z2) {
                    if (this.c.LIZJ) {
                        Log.d(this.d, "enable move, performClick");
                        if (!TimonTransmit.android_view_View_post(this.b, this.i)) {
                            this.b.performClick();
                        }
                    } else if (!this.k) {
                        Log.d(this.d, "disable move ,but not moved, performClick");
                        if (!TimonTransmit.android_view_View_post(this.b, this.i)) {
                            this.b.performClick();
                        }
                    } else {
                        Log.d(this.d, "moved, do not performClick");
                        LIZIZ(jCurrentTimeMillis, z3, this.k);
                        return true;
                    }
                    z3 = true;
                    LIZIZ(jCurrentTimeMillis, z3, this.k);
                    return true;
                }
                LIZIZ(0L, false, false);
                return true;
            }
            return true;
        }
        C18DX c18dx = this.c.LJ;
        if (c18dx.LIZ && c18dx.LIZIZ != null && (interfaceC1690580tzB = c18dx.LIZIZ) != null && (eventInfo = interfaceC1690580tzB.getEventInfo()) != null) {
            int iLIZ = C415410GAm.LIZ();
            long eventTime = event.getEventTime() - eventInfo.LIZLLL;
            if (eventTime <= iLIZ && eventTime >= 40) {
                int rawX2 = ((int) eventInfo.LIZ) - ((int) event.getRawX());
                int rawY2 = ((int) eventInfo.LIZIZ) - ((int) event.getRawY());
                if ((rawX2 * rawX2) + (rawY2 * rawY2) < ((Number) this.g.getValue()).intValue()) {
                    z = true;
                } else {
                    z = false;
                }
                String str3 = this.d;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("in area : ");
                sb3.append(z);
                Log.d(str3, StringBuilderCache.release(sb3));
                if (z) {
                    Log.d(this.d, "ignoreTouchDownByDoubleClick");
                    return false;
                }
            } else {
                Log.d(this.d, "do not ignore cause time");
            }
        }
        this.l = event.getRawX();
        this.f4603m = event.getRawY();
        this.k = false;
        this.n = System.currentTimeMillis();
        Log.d(this.d, "action down");
        if (zIsLongClickable) {
            Log.d(this.d, "longClickable");
            TimonTransmit.android_view_View_removeCallbacks(this.b, this.h);
            this.j = false;
            C1BMM c1bmm = this.h;
            c1bmm.a = x;
            c1bmm.b = y;
            TimonTransmit.android_view_View_postDelayed(this.b, c1bmm, this.c.LIZIZ);
        }
        return true;
    }

    public final void LIZIZ(final long j, final boolean z, final boolean z2) {
        Lazy lazy = CommonInteractiveTouchMobExp.LIZ;
        if (!((Boolean) CommonInteractiveTouchMobExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        Task.callInBackground(new Callable() { // from class: X.1BMK
            @Override // java.util.concurrent.Callable
            public final Object call() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("clicked", z ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam("moved", z2 ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam("click_time", j);
                eventMapBuilderNewBuilder.appendParam("click_time_limit", this.c.LIZ);
                eventMapBuilderNewBuilder.appendParam("long_click_delay", this.c.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("enable_click_in_move", this.c.LIZJ ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam("enable_long_click_in_move", this.c.LIZLLL ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam("enable_adapt_double_click_like", this.c.LJ.LIZ ? 1 : 0);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("common_interactive_view_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.CommonInteractiveTouchListener", "com.ss.android.ugc.aweme.feed.ui.CommonInteractiveTouchListener$mobClickActionStatus$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.1BMN] */
    public C1BML(Context context, C2LongClickFrameLayout mView, C1BMJ touchConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mView, "mView");
        Intrinsics.checkNotNullParameter(touchConfig, "touchConfig");
        this.a = context;
        this.b = mView;
        this.c = touchConfig;
        this.d = "CommonInteractiveTouchListener";
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 463));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 465));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 464));
        this.h = new C1BMM(this);
        this.i = new Runnable() { // from class: X.1BMN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.b.performClick();
            }
        };
        this.n = -1L;
    }
}
