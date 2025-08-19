package X;

import X.AbstractC1261590ipG;
import com.bytedance.jarvis.experiencemap.config.SwitchConfig;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;

/* renamed from: X.0ip3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1261460ip3<T extends AbstractC1261590ipG, E extends SwitchConfig> implements InterfaceC1094870eUM {
    public T LIZ;
    public long LIZIZ;
    public volatile E LIZJ;

    public abstract C1261580ipF LIZ(T t2);

    public List<C1261580ipF> LIZIZ(T t2) {
        return null;
    }

    public abstract List<String> LIZLLL();

    public abstract T LJ(long j);

    public void LJFF() {
    }

    public final T LIZJ(boolean z) {
        int minIntervalTime;
        long jCurrentTimeMillis = System.currentTimeMillis();
        E e = this.LIZJ;
        if ((e != null && e.isOpen()) || z) {
            long j = jCurrentTimeMillis - this.LIZIZ;
            E e2 = this.LIZJ;
            if (e2 != null) {
                minIntervalTime = e2.getMinIntervalTime();
            } else {
                minIntervalTime = UserPublishActiveness.INVALID_VALUE;
            }
            if (j < minIntervalTime) {
                return this.LIZ;
            }
            T t2 = (T) LJ(jCurrentTimeMillis);
            if (t2 != null) {
                if (this instanceof C1282080jMJ) {
                    List<C1261580ipF> listLIZIZ = LIZIZ(t2);
                    if (listLIZIZ != null) {
                        for (C1261580ipF c1261580ipF : listLIZIZ) {
                            if (c1261580ipF != null) {
                                C1261340ior.LJIIJ.getClass();
                                C1261340ior.LJFF(c1261580ipF, false);
                            }
                        }
                    }
                } else {
                    C1261580ipF c1261580ipFLIZ = LIZ(t2);
                    if (c1261580ipFLIZ != null) {
                        C1261340ior.LJIIJ.getClass();
                        C1261340ior.LJFF(c1261580ipFLIZ, false);
                    }
                }
                this.LIZ = t2;
            }
            this.LIZIZ = jCurrentTimeMillis;
            return t2;
        }
        return null;
    }
}
