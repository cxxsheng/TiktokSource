package X;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Comparator;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0roM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1606990roM implements InterfaceC1602100rgT {
    public final TransmitHandler LIZJ;
    public final int LIZLLL = 5;
    public final long LJ = PageSessionHandleDelay.DEFAULT;
    public final TreeSet<Bitmap> LIZ = new TreeSet<>(new Comparator<Bitmap>() { // from class: X.0LJL
        @Override // java.util.Comparator
        public final int compare(Bitmap bitmap, Bitmap bitmap2) {
            Bitmap o1 = bitmap;
            Bitmap o2 = bitmap2;
            if (Intrinsics.areEqual(o1, o2)) {
                return 0;
            }
            Intrinsics.checkExpressionValueIsNotNull(o1, "o1");
            int byteCount = o1.getByteCount();
            Intrinsics.checkExpressionValueIsNotNull(o2, "o2");
            int byteCount2 = byteCount - o2.getByteCount();
            if (byteCount2 != 0) {
                return byteCount2;
            }
            return -1;
        }
    });
    public final ReentrantLock LIZIZ = new ReentrantLock();

    public C1606990roM() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.0roN
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LIZ();
                    StackCarrier.restore();
                    return true;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }

            public final void LIZ() {
                C1606990roM c1606990roM = this.a;
                ReentrantLock reentrantLock = c1606990roM.LIZIZ;
                reentrantLock.lock();
                try {
                    Iterator<Bitmap> itDescendingIterator = c1606990roM.LIZ.descendingIterator();
                    if (itDescendingIterator.hasNext()) {
                        itDescendingIterator.next().recycle();
                        itDescendingIterator.remove();
                    }
                    reentrantLock.unlock();
                    this.a.LIZJ();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "CachedBitmapProvider_<init>_mainThreadHandler");
        this.LIZJ = transmitHandler;
    }

    public final void LIZJ() {
        ReentrantLock reentrantLock = this.LIZIZ;
        reentrantLock.lock();
        try {
            QmiHandler.removeMessages2(this.LIZJ, 1);
            if (this.LIZ.isEmpty()) {
                return;
            }
            this.LIZJ.sendEmptyMessageDelayed(1, this.LJ);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // X.InterfaceC1602100rgT
    public final void LIZIZ(Bitmap bitmap) {
        ReentrantLock reentrantLock = this.LIZIZ;
        reentrantLock.lock();
        try {
            this.LIZ.add(bitmap);
            if (this.LIZ.size() > this.LIZLLL) {
                Iterator<Bitmap> it = this.LIZ.iterator();
                it.next().recycle();
                it.remove();
            }
            LIZJ();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // X.InterfaceC1602100rgT
    public final Bitmap LIZ(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapLIZ;
        boolean z;
        ReentrantLock reentrantLock = this.LIZIZ;
        reentrantLock.lock();
        try {
            Iterator<Bitmap> it = this.LIZ.iterator();
            Intrinsics.checkExpressionValueIsNotNull(it, "pool.iterator()");
            while (true) {
                if (it.hasNext()) {
                    Bitmap next = it.next();
                    Intrinsics.checkExpressionValueIsNotNull(next, "iterator.next()");
                    bitmapLIZ = next;
                    if (bitmapLIZ.getWidth() >= i && bitmapLIZ.getHeight() >= i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z && bitmapLIZ.getConfig() == config) {
                        it.remove();
                        bitmapLIZ.eraseColor(0);
                        break;
                    }
                } else {
                    bitmapLIZ = null;
                    break;
                }
            }
            if (bitmapLIZ == null) {
                bitmapLIZ = C1607010roO.LIZIZ.LIZ(i, i2, config);
            }
            return bitmapLIZ;
        } finally {
            reentrantLock.unlock();
        }
    }
}
