package X;

import com.baichuan.nb_trade.model.ConfigDO;

/* renamed from: X.19nr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21690019nr {
    public static volatile C21690019nr LIZJ;
    public C21690419nv LIZ;
    public ConfigDO LIZIZ;

    public static synchronized C21690019nr LIZIZ() {
        if (LIZJ == null) {
            LIZJ = new C21690019nr();
        }
        return LIZJ;
    }

    public final ConfigDO LIZ() {
        if (this.LIZIZ == null) {
            C21691019o1.LIZ().getClass();
            this.LIZIZ = (ConfigDO) C21691019o1.LIZIZ();
        }
        return this.LIZIZ;
    }
}
