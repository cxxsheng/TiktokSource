package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;

/* renamed from: X.1HpN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373781HpN {
    public final C2373841HpT LIZ;
    public final InterfaceC2373301Hob LIZIZ;

    public final void LIZJ() {
        throw null;
    }

    public static int LIZIZ(AbstractC2372861Hnt abstractC2372861Hnt) {
        if (abstractC2372861Hnt instanceof C2374071Hpq) {
            return 0;
        }
        if (abstractC2372861Hnt instanceof C2374061Hpp) {
            return 2;
        }
        if (abstractC2372861Hnt instanceof C2374081Hpr) {
            return 3;
        }
        if (abstractC2372861Hnt instanceof C2374331HqG) {
            return 4;
        }
        if (abstractC2372861Hnt instanceof C2374341HqH) {
            return 6;
        }
        if (abstractC2372861Hnt instanceof C2374051Hpo) {
            return 16;
        }
        if (abstractC2372861Hnt instanceof C2374321HqF) {
            return 17;
        }
        if (abstractC2372861Hnt instanceof C2372701Hnd) {
            return 21;
        }
        if (abstractC2372861Hnt instanceof C2374511HqY) {
            return 22;
        }
        if (abstractC2372861Hnt instanceof C2372681Hnb) {
            return 23;
        }
        if (abstractC2372861Hnt instanceof C2372771Hnk) {
            return 24;
        }
        if (abstractC2372861Hnt instanceof C2372821Hnp) {
            return 25;
        }
        if (abstractC2372861Hnt instanceof C2373061HoD) {
            return 26;
        }
        if (abstractC2372861Hnt instanceof C2372831Hnq) {
            return 27;
        }
        if (abstractC2372861Hnt instanceof C2373011Ho8) {
            return 28;
        }
        if (abstractC2372861Hnt instanceof C2374661Hqn) {
            return 29;
        }
        if (abstractC2372861Hnt instanceof C2374611Hqi) {
            return 30;
        }
        if (abstractC2372861Hnt instanceof C2374531Hqa) {
            return 31;
        }
        throw new RuntimeException("Shouldn't happen");
    }

    public final void LJ(AbstractC2372861Hnt abstractC2372861Hnt) {
        int iLIZIZ = LIZIZ(abstractC2372861Hnt);
        if (iLIZIZ != 0 && iLIZIZ != 6 && iLIZIZ != 2) {
            if (iLIZIZ != 3) {
                if (iLIZIZ != 4) {
                    if (iLIZIZ != 16) {
                        if (iLIZIZ == 17) {
                            C2374571Hqe.LIZ(this.LIZIZ, iLIZIZ, ((AbstractC2374651Hqm) abstractC2372861Hnt).a);
                            return;
                        }
                        switch (iLIZIZ) {
                            case 21:
                                C2374571Hqe.LIZIZ(this.LIZIZ, iLIZIZ, this.LIZ.LJII.LJIIJJI(null));
                                return;
                            case MotionEventCompat.AXIS_GAS /* 22 */:
                                C2374571Hqe.LIZIZ(this.LIZIZ, iLIZIZ, this.LIZ.LJIILIIL.LJFF.get(abstractC2372861Hnt).LJFF());
                                return;
                            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                C2374571Hqe.LIZIZ(this.LIZIZ, iLIZIZ, this.LIZ.LJFF.LJIIJJI((C2372681Hnb) abstractC2372861Hnt));
                                return;
                            case 24:
                                C2374571Hqe.LIZIZ(this.LIZIZ, iLIZIZ, this.LIZ.LJI.LJIIJJI((C2372771Hnk) abstractC2372861Hnt));
                                return;
                            case MotionEventCompat.AXIS_TILT /* 25 */:
                                C2374571Hqe.LIZIZ(this.LIZIZ, iLIZIZ, this.LIZ.LJIIIIZZ.LJIIJJI((C2372821Hnp) abstractC2372861Hnt));
                                return;
                            case 26:
                                C2374571Hqe.LIZIZ(this.LIZIZ, iLIZIZ, this.LIZ.LJIIIZ.LJIIJJI((AbstractC2372791Hnm) abstractC2372861Hnt));
                                return;
                            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                                C2374571Hqe.LIZIZ(this.LIZIZ, iLIZIZ, this.LIZ.LJIIIIZZ.LJIIJJI(((C2372831Hnq) abstractC2372861Hnt).LJFF()));
                                return;
                            case 28:
                                ((C2373391Hok) this.LIZIZ).LJIIIZ(iLIZIZ);
                                LIZLLL((C2373011Ho8) abstractC2372861Hnt, false);
                                return;
                            case 29:
                                ((C2373391Hok) this.LIZIZ).LJIIIZ(iLIZIZ);
                                LIZJ();
                                throw null;
                            case 30:
                                ((C2373391Hok) this.LIZIZ).LJIIIZ(iLIZIZ);
                                return;
                            case 31:
                                ((C2373391Hok) this.LIZIZ).LJIIIZ((((AbstractC2374641Hql) abstractC2372861Hnt).a << 5) | 31);
                                return;
                            default:
                                throw new RuntimeException("Shouldn't happen");
                        }
                    }
                    C2374571Hqe.LIZ(this.LIZIZ, iLIZIZ, ((AbstractC2374641Hql) abstractC2372861Hnt).a << 32);
                    return;
                }
            } else {
                C2374571Hqe.LIZIZ(this.LIZIZ, iLIZIZ, ((AbstractC2374621Hqj) abstractC2372861Hnt).LJII());
                return;
            }
        }
        long jLJII = ((AbstractC2374621Hqj) abstractC2372861Hnt).LJII();
        InterfaceC2373301Hob interfaceC2373301Hob = this.LIZIZ;
        int iNumberOfLeadingZeros = ((65 - Long.numberOfLeadingZeros((jLJII >> 63) ^ jLJII)) + 7) >> 3;
        C2373391Hok c2373391Hok = (C2373391Hok) interfaceC2373301Hob;
        c2373391Hok.LJIIIZ(iLIZIZ | ((iNumberOfLeadingZeros - 1) << 5));
        while (iNumberOfLeadingZeros > 0) {
            c2373391Hok.LJIIIZ((byte) jLJII);
            jLJII >>= 8;
            iNumberOfLeadingZeros--;
        }
    }

    public C2373781HpN(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok) {
        if (c2373841HpT != null) {
            this.LIZ = c2373841HpT;
            this.LIZIZ = c2373391Hok;
            return;
        }
        throw new NullPointerException("file == null");
    }

    public static void LIZ(C2373841HpT c2373841HpT, AbstractC2372861Hnt abstractC2372861Hnt) {
        if (!(abstractC2372861Hnt instanceof C2374661Hqn)) {
            if (abstractC2372861Hnt instanceof C2373011Ho8) {
                C2373021Ho9 c2373021Ho9 = ((C2373011Ho8) abstractC2372861Hnt).a;
                int length = c2373021Ho9.b.length;
                for (int i = 0; i < length; i++) {
                    LIZ(c2373841HpT, (AbstractC2372861Hnt) c2373021Ho9.LIZLLL(i));
                }
                return;
            }
            c2373841HpT.LIZ(abstractC2372861Hnt);
            return;
        }
        abstractC2372861Hnt.getClass();
        throw null;
    }

    public final void LIZLLL(C2373011Ho8 c2373011Ho8, boolean z) {
        boolean z2;
        String str;
        if (z && ((C2373391Hok) this.LIZIZ).LIZLLL()) {
            z2 = true;
        } else {
            z2 = false;
        }
        C2373021Ho9 c2373021Ho9 = c2373011Ho8.a;
        int length = c2373021Ho9.b.length;
        if (z2) {
            InterfaceC2373301Hob interfaceC2373301Hob = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("  size: ");
            sb.append(C2374501HqX.LJ(length));
            ((C2373391Hok) interfaceC2373301Hob).LIZJ(StringBuilderCache.release(sb));
        }
        ((C2373391Hok) this.LIZIZ).LJIILIIL(length);
        for (int i = 0; i < length; i++) {
            AbstractC2372861Hnt abstractC2372861Hnt = (AbstractC2372861Hnt) c2373021Ho9.LIZLLL(i);
            if (z2) {
                InterfaceC2373301Hob interfaceC2373301Hob2 = this.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("  [");
                sb2.append(Integer.toHexString(i));
                sb2.append("] ");
                if (LIZIZ(abstractC2372861Hnt) == 30) {
                    str = "null";
                } else {
                    str = abstractC2372861Hnt.LJ() + ' ' + abstractC2372861Hnt.toHuman();
                }
                sb2.append(str);
                ((C2373391Hok) interfaceC2373301Hob2).LIZJ(StringBuilderCache.release(sb2));
            }
            LJ(abstractC2372861Hnt);
        }
        if (z2) {
            ((C2373391Hok) this.LIZIZ).LJ();
        }
    }
}
