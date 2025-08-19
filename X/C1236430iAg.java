package X;

import Y.ACallableS414S0100000_27;
import com.bytedance.squirtle.security.jump.engine.CloudSubEngine;
import com.bytedance.squirtle.security.jump.engine.RulerSubEngine;
import com.bytedance.squirtle.security.jump.engine.TraditionalSubEngine;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.bytedance.squirtle.security.sfw.SFWManager;
import com.bytedance.squirtle.security.sfw.SFWModuleName;

/* renamed from: X.0iAg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236430iAg {
    public static final C1236430iAg LJ = new C1236430iAg();
    public static final CloudSubEngine LIZ = new CloudSubEngine();
    public static final TraditionalSubEngine LIZIZ = new TraditionalSubEngine();
    public static final RulerSubEngine LIZJ = new RulerSubEngine();
    public static final C1235340i8v LIZLLL = new InterfaceC1236470iAk() { // from class: X.0i8v
        @Override // X.InterfaceC1236470iAk
        public final void LIZ(C1236490iAm c1236490iAm) {
        }

        @Override // X.InterfaceC1236470iAk
        public final int getType() {
            return 8;
        }

        @Override // X.InterfaceC1236470iAk
        public final C1236200iAJ LIZIZ(C1236380iAb c1236380iAb) {
            C1233800i6R c1233800i6R = SFWManager.LIZ;
            ACallableS414S0100000_27 aCallableS414S0100000_27LJII = SFWManager.LJII(SFWModuleName.APP_JUMP);
            if (aCallableS414S0100000_27LJII != null) {
                c1236380iAb.LJJI = ThreadUtils.LJ.submit(aCallableS414S0100000_27LJII);
            }
            return new C1236200iAJ(0, null, null, null, 30);
        }
    };
}
