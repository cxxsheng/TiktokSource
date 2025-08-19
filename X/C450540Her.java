package X;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Observable;
import java.util.Observer;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* renamed from: X.0Her, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450540Her implements Observer, Handler.Callback {
    public final TransmitHandler a;
    public final InterfaceC450610Hey b;
    public final InterfaceC450600Hex c;
    public boolean d;
    public boolean e;
    public C450570Heu f;
    public long g;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZ(message);
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0102 A[PHI: r1
      0x0102: PHI (r1v7 long) = (r1v4 long), (r1v12 long) binds: [B:24:0x00f0, B:12:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C450540Her.LIZJ():void");
    }

    public final void LIZIZ(boolean z) {
        final boolean z2;
        this.f.LIZJ = ToolUtils.LJFF();
        this.f.LIZLLL = SystemClock.elapsedRealtime();
        final C450570Heu c450570Heu = this.f;
        InterfaceC450600Hex interfaceC450600Hex = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save: aliveTs = ");
        sb.append(c450570Heu);
        sb.append(", duration = ");
        sb.append(c450570Heu.LIZLLL - c450570Heu.LIZ);
        interfaceC450600Hex.d(StringBuilderCache.release(sb));
        InterfaceC450610Hey interfaceC450610Hey = this.b;
        if (z && this.e) {
            z2 = true;
        } else {
            z2 = false;
        }
        final C450550Hes c450550Hes = (C450550Hes) interfaceC450610Hey;
        c450550Hes.getClass();
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0Het
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean c = true;

            /* JADX WARN: Removed duplicated region for block: B:31:0x010d  */
            /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 277
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC450560Het.run():void");
            }
        });
    }

    public final void LIZ(Message message) {
        if (message == null) {
        }
        switch (message.what) {
            case 10085:
                this.c.d("onStart");
                this.g = SystemClock.elapsedRealtime();
                ActivityLifecycleObserver.getIns().addObserver(this);
                long jLJFF = ToolUtils.LJFF();
                Calendar calendar = Calendar.getInstance();
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.add(5, 1);
                long timeInMillis = calendar.getTimeInMillis();
                if (this.c.debug()) {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    Date date = new Date(timeInMillis);
                    InterfaceC450600Hex interfaceC450600Hex = this.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("next zone time = ");
                    sb.append(simpleDateFormat.format(date));
                    interfaceC450600Hex.d(StringBuilderCache.release(sb));
                }
                this.a.sendEmptyMessageDelayed(10088, ((timeInMillis - jLJFF) - TimeUnit.MINUTES.toMillis(15L)) + new Random().nextInt((int) r4.toMillis(5L)));
                LIZJ();
                break;
            case 10086:
                this.c.d("APP_STATS_CHANGED");
                LIZIZ(false);
                LIZJ();
                break;
            case 10087:
                this.c.d("POLL");
                LIZIZ(false);
                LIZJ();
                break;
            case 10088:
                this.c.d("ZONE_TIME");
                LIZIZ(true);
                LIZJ();
                break;
            case 10089:
                this.c.d("UPLOAD_LAST");
                this.e = true;
                final C450550Hes c450550Hes = (C450550Hes) this.b;
                c450550Hes.getClass();
                ThreadPlus.submitRunnable(new Runnable() { // from class: X.0Hew
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ boolean a = false;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        c450550Hes.LJ(this.a);
                    }
                });
                break;
        }
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        if (obj instanceof Boolean) {
            this.a.sendEmptyMessage(10086);
        }
    }

    public C450540Her(C450550Hes c450550Hes, C447270HZa c447270HZa) {
        this.b = c450550Hes;
        this.c = c447270HZa;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(transmitHandler, "ProcessStatsCalculator_<init>_mHandler");
        this.a = transmitHandler;
    }
}
