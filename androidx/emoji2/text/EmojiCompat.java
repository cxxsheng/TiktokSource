package androidx.emoji2.text;

import X.C0FJB;
import X.C1A2A;
import X.C1A2C;
import X.C1A2H;
import X.C1A2K;
import X.C1A2L;
import X.C1A2M;
import X.C1A2O;
import androidx.collection.RenamedArraySet;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes41.dex */
public final class EmojiCompat {
    public static final Object LJIIIZ = new Object();
    public static volatile EmojiCompat LJIIJ;
    public final ReadWriteLock LIZ;
    public final RenamedArraySet LIZIZ;
    public volatile int LIZJ;
    public final TransmitHandler LIZLLL;
    public final C1A2M LJ;
    public final C1A2C LJFF;
    public final C1A2O LJI;
    public final int LJII;
    public final C1A2H LJIIIIZZ;

    public static EmojiCompat LIZ() {
        EmojiCompat emojiCompat;
        boolean z;
        synchronized (LJIIIZ) {
            emojiCompat = LJIIJ;
            if (emojiCompat != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
            }
        }
        return emojiCompat;
    }

    public final int LIZIZ() {
        this.LIZ.readLock().lock();
        try {
            return this.LIZJ;
        } finally {
            this.LIZ.readLock().unlock();
        }
    }

    public final void LIZJ() {
        if (this.LJII == 1) {
            if (LIZIZ() == 1) {
                return;
            }
            ((ReentrantReadWriteLock) this.LIZ).writeLock().lock();
            try {
                if (this.LIZJ == 0) {
                    return;
                }
                this.LIZJ = 0;
                ((ReentrantReadWriteLock) this.LIZ).writeLock().unlock();
                C1A2M c1a2m = this.LJ;
                c1a2m.getClass();
                try {
                    c1a2m.LIZ.LJFF.LIZ(new C1A2L(c1a2m));
                    return;
                } catch (Throwable th) {
                    c1a2m.LIZ.LIZLLL(th);
                    return;
                }
            } finally {
                ((ReentrantReadWriteLock) this.LIZ).writeLock().unlock();
            }
        }
        throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
    }

    public final void LJ() {
        ArrayList arrayList = new ArrayList();
        ((ReentrantReadWriteLock) this.LIZ).writeLock().lock();
        try {
            this.LIZJ = 1;
            arrayList.addAll(this.LIZIZ);
            this.LIZIZ.clear();
            ((ReentrantReadWriteLock) this.LIZ).writeLock().unlock();
            this.LIZLLL.post(new C1A2K(arrayList, this.LIZJ, null));
        } catch (Throwable th) {
            ((ReentrantReadWriteLock) this.LIZ).writeLock().unlock();
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1A2O] */
    public EmojiCompat(C1A2A c1a2a) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.LIZ = reentrantReadWriteLock;
        this.LIZJ = 3;
        C1A2C c1a2c = c1a2a.LIZ;
        this.LJFF = c1a2c;
        int i = c1a2a.LIZIZ;
        this.LJII = i;
        this.LJIIIIZZ = c1a2a.LIZJ;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "EmojiCompat_<init>_mMainHandler");
        this.LIZLLL = transmitHandler;
        this.LIZIZ = new RenamedArraySet();
        this.LJI = new C0FJB() { // from class: X.1A2O
        };
        C1A2M c1a2m = new C1A2M(this);
        this.LJ = c1a2m;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.LIZJ = 0;
            } catch (Throwable th) {
                ((ReentrantReadWriteLock) this.LIZ).writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (LIZIZ() == 0) {
            try {
                c1a2c.LIZ(new C1A2L(c1a2m));
            } catch (Throwable th2) {
                c1a2m.LIZ.LIZLLL(th2);
            }
        }
    }

    public final void LIZLLL(Throwable th) {
        ArrayList arrayList = new ArrayList();
        ((ReentrantReadWriteLock) this.LIZ).writeLock().lock();
        try {
            this.LIZJ = 2;
            arrayList.addAll(this.LIZIZ);
            this.LIZIZ.clear();
            ((ReentrantReadWriteLock) this.LIZ).writeLock().unlock();
            this.LIZLLL.post(new C1A2K(arrayList, this.LIZJ, th));
        } catch (Throwable th2) {
            ((ReentrantReadWriteLock) this.LIZ).writeLock().unlock();
            throw th2;
        }
    }
}
