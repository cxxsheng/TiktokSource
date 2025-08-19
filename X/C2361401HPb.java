package X;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1HPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361401HPb {
    public static volatile C2361401HPb LJIILIIL;
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final HashSet<String> LIZIZ = new HashSet<>();
    public final HashSet<String> LIZJ = new HashSet<>();
    public long LIZLLL = 0;
    public long LJ = 0;
    public long LJFF = 0;
    public long LJI = 0;
    public long LJII = 0;
    public long LJIIIIZZ = 0;
    public final HashSet<Pair<String, String>> LJIIIZ = new HashSet<>();
    public final HashSet<String> LJIIJ = new HashSet<>();
    public int LJIIJJI = 0;
    public final LiveTracingMonitor.EventModule LJIIL = LiveTracingMonitor.EventModule.TEXT_MESSAGE;

    public static C2361401HPb LIZ() {
        if (LJIILIIL == null) {
            synchronized (C2361401HPb.class) {
                if (LJIILIIL == null) {
                    LJIILIIL = new C2361401HPb();
                }
            }
        }
        return LJIILIIL;
    }

    public final void LIZJ(String str, String str2) {
        if (!this.LIZ.compareAndSet(false, true)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            this.LIZLLL++;
        } else {
            this.LJ++;
            if (this.LIZJ.size() < 30) {
                this.LIZJ.add(str2);
            }
        }
        if (TextUtils.isEmpty(str)) {
            this.LJFF++;
        } else {
            this.LJI++;
            if (this.LIZIZ.size() < 30) {
                this.LIZIZ.add(str);
            }
        }
        this.LIZ.set(false);
    }

    public final void LIZIZ(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !this.LIZ.compareAndSet(false, true)) {
            return;
        }
        if (this.LJIIIZ.size() < 30) {
            this.LJIIIZ.add(new Pair<>(str, str2));
            if (!TextUtils.isEmpty(str3) && this.LJIIJ.size() < 30) {
                this.LJIIJ.add(str3);
            }
        } else {
            this.LJIIJJI++;
        }
        this.LIZ.set(false);
    }
}
