package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.bdinstall.BaseWorker;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0I9X, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I9X implements Handler.Callback, C0I9J {
    public static final C442470HGo n = new AbstractC442510HGs<C438210H0e>() { // from class: X.0HGo
        @Override // X.AbstractC442510HGs
        public final C438210H0e LIZ(Object[] objArr) {
            return new C438210H0e((Context) objArr[0]);
        }
    };
    public final C466050I9g a;
    public final C0I9B b;
    public final TransmitHandler c;
    public final InterfaceC466560IBf d;
    public C0IBU e;
    public final AtomicBoolean f;
    public C0I9Y g;
    public C0I9Z h;
    public long i;
    public C0IBH j;
    public C465990I9a k;
    public C466000I9b l;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f1602m;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZJ(message);
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public final void LIZ(C0I9Z c0i9z) {
        C0I9Q.LIZ("dispatcher#activeImmediately");
        this.f.set(true);
        C0I9Z c0i9z2 = this.h;
        if (c0i9z2 != null) {
            c0i9z2.LJFF = true;
            QmiHandler.removeMessages2(this.c, 1235, c0i9z2);
        }
        this.h = c0i9z;
        LJII(c0i9z, false);
    }

    public final void LJI(BaseWorker baseWorker) {
        C442550HGw.LJFF(new RunnableC466090I9k(this, baseWorker), String.valueOf(this.a.LIZ));
    }

    public final void LIZJ(Message message) {
        int i = message.what;
        if (i != 1234) {
            if (i == 1235) {
                BaseWorker baseWorker = (BaseWorker) message.obj;
                if (this.a.LJJIIJ && !((C466290IAe) this.d).b) {
                    TransmitHandler transmitHandler = this.c;
                    Message messageObtainMessage = transmitHandler.obtainMessage(1235, baseWorker);
                    baseWorker.getClass();
                    transmitHandler.sendMessageDelayed(messageObtainMessage, 60000L);
                    return;
                }
                if (baseWorker.LJFF) {
                    return;
                }
                LJI(baseWorker);
                return;
            }
            return;
        }
        LJFF(this.e, ((Boolean) message.obj).booleanValue());
    }

    public static void LIZLLL(C0IBE c0ibe, BaseWorker baseWorker) {
        if (baseWorker != null) {
            if (c0ibe.LIZ) {
                baseWorker.LJIIIIZZ(c0ibe.LIZLLL);
                baseWorker.LJII(c0ibe.LIZ);
                baseWorker.LIZ();
            } else {
                if (c0ibe.LIZIZ != 4) {
                    return;
                }
                baseWorker.LJIIIIZZ(c0ibe.LIZLLL);
                baseWorker.LJII(c0ibe.LIZ);
                baseWorker.LIZ();
            }
        }
    }

    public final void LJII(BaseWorker baseWorker, boolean z) {
        TransmitHandler transmitHandler = this.c;
        if (transmitHandler != null) {
            QmiHandler.removeMessages2(transmitHandler, 1235, baseWorker);
            TransmitHandler transmitHandler2 = this.c;
            baseWorker.LIZLLL = 0L;
            Message messageObtainMessage = transmitHandler2.obtainMessage(1235, baseWorker);
            if (z && Looper.myLooper() == this.c.getLooper()) {
                handleMessage(messageObtainMessage);
            } else {
                this.c.sendMessage(messageObtainMessage);
            }
        }
    }

    public final boolean LIZIZ(C0IBU c0ibu, boolean z) {
        if (this.e.equals(c0ibu)) {
            return false;
        }
        this.e = c0ibu;
        C0I9B c0i9b = this.b;
        c0i9b.LIZLLL = c0ibu;
        c0i9b.LJIIIZ = c0i9b.LIZ(c0i9b.LJ, c0ibu);
        C465800I8h.LIZ(c0i9b.LJ, c0ibu, c0i9b.LJFF);
        synchronized (c0i9b.LIZ) {
            c0i9b.LIZ.put(C0I98.class, new C0I98(c0i9b.LJFF, c0ibu));
            c0i9b.LIZ.put(C465770I8e.class, new C465770I8e(c0ibu, c0i9b.LJFF));
            c0i9b.LIZ.put(C466070I9i.class, new C466070I9i(c0i9b.LJFF));
            c0i9b.LIZ.put(C454780Hlh.class, new C454780Hlh(c0i9b.LJFF));
        }
        SharedPreferences sharedPreferencesLIZ = c0ibu.LIZ(c0i9b.LJFF);
        if (sharedPreferencesLIZ != null) {
            sharedPreferencesLIZ.edit().putLong("register_time", 0L).apply();
        }
        if (z) {
            c0i9b.LJI();
            C0IBH c0ibh = c0i9b.LJIILIIL;
            if (c0ibh != null) {
                c0ibh.LIZ(new C0IBM(c0i9b.LJIIIIZZ));
            }
            c0i9b.LJIIIZ();
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.C0IBU r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0I9X.LJFF(X.0IBU, boolean):void");
    }

    public C0I9X(C0IBU c0ibu, C466050I9g c466050I9g, C0I9B c0i9b) {
        C466290IAe c466290IAe = C0IAF.LIZ;
        this.f = new AtomicBoolean(false);
        this.f1602m = new AtomicBoolean(false);
        this.a = c466050I9g;
        this.b = c0i9b;
        this.d = c466290IAe;
        TransmitHandler transmitHandler = new TransmitHandler(C442550HGw.LIZLLL(c466050I9g.LIZ()), this);
        QmiHandler.setName2(transmitHandler, "InstallDispatcher_<init>_mHandler");
        this.c = transmitHandler;
        this.e = c0ibu;
    }

    public final void LJ(C0IBU c0ibu, boolean z, boolean z2) {
        if (!LIZIZ(c0ibu, z2) && !z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the env is the same with before,ignore.");
            sb.append(c0ibu);
            C0I9Q.LIZIZ(StringBuilderCache.release(sb));
            return;
        }
        QmiHandler.removeMessages2(this.c, 1235);
        if (QmiHandler.hasMessages2(this.c, 1234)) {
            QmiHandler.removeMessages2(this.c, 1234);
            TransmitHandler transmitHandler = this.c;
            transmitHandler.sendMessage(transmitHandler.obtainMessage(1234, Boolean.TRUE));
            return;
        }
        C0I9Y c0i9y = new C0I9Y(c0ibu, this.a, this.d, this.b);
        LJII(c0i9y, false);
        this.g = c0i9y;
        if (!this.a.LJIILL || !this.f.get()) {
            return;
        }
        LIZ(new C0I9Z(this.a, c0ibu));
    }
}
