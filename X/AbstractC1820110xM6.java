package X;

import Y.ACListenerS40S0100000_2;
import Y.ATListenerS642S0100000_36;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xM6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1820110xM6 extends NotificationWidget implements Comparable<AbstractC1820110xM6> {
    public final Long g;
    public final long[] h;
    public boolean i;
    public Long j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArrayList<InterfaceC1820120xM7> f3762m;
    public final GestureDetector n;

    public abstract int LJIILJJIL();

    public abstract String LJIILL();

    public abstract void LJIILLIIL();

    public void LJIJ() {
    }

    public abstract void LJIJI();

    public void LJIJJLI(boolean z) {
    }

    public void LJIL() {
    }

    public abstract boolean LJJ();

    public void LJJI(int i) {
    }

    public void LJIIZILJ() {
        LIZIZ(true);
    }

    public final synchronized void LJIIL() {
        this.f3762m.clear();
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public void LJIIIIZZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZJ(), new ACListenerS40S0100000_2(this, 994));
        if (LJJ()) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LIZJ(), new ATListenerS642S0100000_36(this, 0));
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public synchronized void LJIIIZ() {
        if (this.j != null && !LJFF() && LIZLLL() != -1) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Long l = this.j;
            Intrinsics.checkNotNull(l);
            long jLIZLLL = LIZLLL() - (jElapsedRealtime - l.longValue());
            if (jLIZLLL >= 1000) {
                LJIIJ(jLIZLLL);
            } else {
                this.k = false;
            }
        }
        Iterator<InterfaceC1820120xM7> it = this.f3762m.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LIZ(this);
        }
        LJIIL();
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public synchronized void onShow() {
        if (!LJFF() && LIZLLL() != -1) {
            this.j = Long.valueOf(SystemClock.elapsedRealtime());
        }
        Iterator<InterfaceC1820120xM7> it = this.f3762m.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onShow();
        }
        if (this.l) {
            this.l = false;
            LJIJI();
        }
    }

    public final synchronized void LJIJJ(InterfaceC1820120xM7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f3762m.remove(listener);
    }

    public final synchronized void LJIIJJI(InterfaceC1820120xM7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.f3762m.contains(listener)) {
            return;
        }
        this.f3762m.add(listener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1820110xM6(String token) {
        super(token);
        Intrinsics.checkNotNullParameter(token, "token");
        this.h = new long[4];
        this.k = true;
        this.l = true;
        this.f3762m = new CopyOnWriteArrayList<>();
        this.n = new GestureDetector(XQContext.INSTANCE.getContextSecurity(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0xPy
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null) {
                    return super.onFling(motionEvent, e2, f, f2);
                }
                float x = motionEvent.getX() - e2.getX();
                if (motionEvent.getY() > e2.getY()) {
                    float y = motionEvent.getY() - e2.getY();
                    if (x == 0.0f) {
                        x = 1.0f;
                    }
                    if (y / Math.abs(x) > 0.65f) {
                        this.a.LJIIZILJ();
                        return true;
                    }
                }
                return super.onFling(motionEvent, e2, f, f2);
            }
        });
        this.g = Long.valueOf(XrUserManager.LIZJ());
    }

    @Override // java.lang.Comparable
    /* renamed from: LJIILIIL, reason: merged with bridge method [inline-methods] */
    public final int compareTo(AbstractC1820110xM6 other) {
        Intrinsics.checkNotNullParameter(other, "other");
        LJIILLIIL();
        other.LJIILLIIL();
        int i = 0;
        do {
            long j = this.h[i];
            long j2 = other.h[i];
            if (j > j2) {
                return 1;
            }
            if (j < j2) {
                return -1;
            }
            i++;
        } while (i < 4);
        return 0;
    }
}
