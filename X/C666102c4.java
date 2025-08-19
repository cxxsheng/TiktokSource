package X;

import com.bytedance.common.utility.Logger;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.02c4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C666102c4 extends C0HHJ {
    public static volatile C666102c4 LIZLLL;
    public final AtomicBoolean LIZJ;

    public C666102c4() {
        super(0);
        this.LIZJ = new AtomicBoolean(false);
    }

    @Override // X.C0HHJ
    public final void LIZ() {
        this.LIZJ.set(true);
        Logger.debug();
    }

    @Override // X.C0HHJ
    public final void LIZIZ() {
        this.LIZJ.set(false);
        Logger.debug();
    }

    public static C666102c4 LIZJ() {
        if (LIZLLL == null) {
            synchronized (C666102c4.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C666102c4();
                }
            }
        }
        return LIZLLL;
    }
}
