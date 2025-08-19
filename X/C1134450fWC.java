package X;

import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.feed_vv_style.FeedVVType;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fWC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134450fWC extends AbstractC1127360fKl implements InterfaceC1132430fSw {
    public final Map<String, C778720UZv> c;
    public float d;
    public FeedVVType e;
    public boolean f;
    public String g;

    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        return "feed_vv_style";
    }

    @Override // X.InterfaceC1132430fSw
    public final boolean LLIIJLIL() {
        return this.f;
    }

    @Override // X.InterfaceC1132430fSw
    public final FeedVVType LLIZLLLIL() {
        return this.e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1134450fWC(C1126400fJD ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.c = new LinkedHashMap();
        this.d = 1.0f;
        this.e = FeedVVType.NONE;
    }

    public static void LLZ(float f) {
        IVideoPendant iVideoPendantLIZIZ;
        C1129430fO6 pendantPipelineConfig;
        InterfaceC1129440fO7 interfaceC1129440fO7;
        IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
        if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null && (pendantPipelineConfig = iVideoPendantLIZIZ.getPendantPipelineConfig()) != null && (interfaceC1129440fO7 = pendantPipelineConfig.LIZJ) != null) {
            interfaceC1129440fO7.LJIIJ(f, "default");
        }
    }

    @Override // X.InterfaceC1132430fSw
    public final void LLIIIL(float f) {
        this.d = f;
        if (!this.c.containsKey(this.e.getType())) {
            LLZ(f);
        }
    }

    @Override // X.AbstractC1133610fUq
    public final void LLJJIII(C1133650fUu c1133650fUu) {
        List<C778720UZv> listLIZIZ;
        String strLJIIIZ;
        C1132990fTq c1132990fTqLJIJI;
        C1132970fTo c1132970fToLJFF;
        C1132990fTq c1132990fTqLJIJI2;
        NormalizedExtendData normalizedExtendDataLJI = null;
        if (c1133650fUu != null && (c1132990fTqLJIJI2 = c1133650fUu.LJIJI()) != null) {
            listLIZIZ = c1132990fTqLJIJI2.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        LLLLLL(listLIZIZ);
        if (c1133650fUu != null && (c1132990fTqLJIJI = c1133650fUu.LJIJI()) != null && (c1132970fToLJFF = c1132990fTqLJIJI.LJFF()) != null) {
            strLJIIIZ = c1132970fToLJFF.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        if (Intrinsics.areEqual(strLJIIIZ, "playlet")) {
            boolean z = C1134510fWI.LIZ;
            C1132990fTq c1132990fTqLJIJI3 = c1133650fUu.LJIJI();
            if (c1132990fTqLJIJI3 != null) {
                normalizedExtendDataLJI = C1132830fTa.LJI(c1132990fTqLJIJI3, null, true);
            }
            C1134510fWI.LJII = normalizedExtendDataLJI;
        }
    }

    public final void LLLLLL(List<C778720UZv> list) {
        ((LinkedHashMap) this.c).clear();
        if (list != null) {
            for (C778720UZv c778720UZv : list) {
                String strLIZLLL = c778720UZv.LIZLLL();
                if (strLIZLLL != null && strLIZLLL.length() != 0) {
                    this.c.put(strLIZLLL, c778720UZv);
                }
            }
        }
    }

    @Override // X.AbstractC1133610fUq
    public final void LJLLJ(C1133640fUt c1133640fUt) {
        List<Float> listLIZJ;
        List<C778720UZv> listLIZIZ;
        C1132990fTq c1132990fTqLJIILIIL;
        String strLJIIIZ;
        NormalizedExtendData normalizedExtendDataLJI;
        C1132990fTq c1132990fTqLJIILIIL2;
        C1132970fTo c1132970fToLJFF;
        C1134430fWA.LIZ.getClass();
        List<Float> listLIZJ2 = null;
        if (!C1134430fWA.LJIILLIIL.get()) {
            C778720UZv c778720UZv = (C778720UZv) ((LinkedHashMap) this.c).get(FeedVVType.PLAYLET.getType());
            if (c778720UZv != null) {
                listLIZJ = c778720UZv.LIZJ();
            } else {
                listLIZJ = null;
            }
            if (listLIZJ == null || listLIZJ.isEmpty()) {
                if (c1133640fUt != null && (c1132990fTqLJIILIIL = c1133640fUt.LJIILIIL()) != null) {
                    listLIZIZ = c1132990fTqLJIILIIL.LIZIZ();
                } else {
                    listLIZIZ = null;
                }
                LLLLLL(listLIZIZ);
            }
            if (c1133640fUt != null && (c1132990fTqLJIILIIL2 = c1133640fUt.LJIILIIL()) != null && (c1132970fToLJFF = c1132990fTqLJIILIIL2.LJFF()) != null) {
                strLJIIIZ = c1132970fToLJFF.LJIIIZ();
            } else {
                strLJIIIZ = null;
            }
            if (Intrinsics.areEqual(strLJIIIZ, "playlet")) {
                boolean z = C1134510fWI.LIZ;
                C1132990fTq c1132990fTqLJIILIIL3 = c1133640fUt.LJIILIIL();
                if (c1132990fTqLJIILIIL3 != null) {
                    normalizedExtendDataLJI = C1132830fTa.LJI(c1132990fTqLJIILIIL3, null, true);
                } else {
                    normalizedExtendDataLJI = null;
                }
                C1134510fWI.LJII = normalizedExtendDataLJI;
            }
        }
        String str = this.g;
        if (str != null) {
            boolean z2 = C1134510fWI.LIZ;
            C778720UZv c778720UZv2 = (C778720UZv) ((LinkedHashMap) this.c).get(FeedVVType.PLAYLET.getType());
            if (c778720UZv2 != null) {
                listLIZJ2 = c778720UZv2.LIZJ();
            }
            Float fLIZ = C1134510fWI.LIZ(str, listLIZJ2);
            if (fLIZ != null) {
                LLZ(fLIZ.floatValue());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x019e  */
    @Override // X.InterfaceC1132430fSw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLIIL(com.ss.android.ugc.pendant.feed_vv_style.FeedVVType r19, java.lang.String r20, boolean r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 701
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1134450fWC.LLLLIIL(com.ss.android.ugc.pendant.feed_vv_style.FeedVVType, java.lang.String, boolean, boolean):void");
    }
}
