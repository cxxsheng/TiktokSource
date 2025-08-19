package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster_api.ability.GoldService;
import com.ss.android.ugc.pendant.business_priority.PendantBusinessType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fSZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132200fSZ extends AbstractC1133610fUq implements InterfaceC1132030fSI {
    public static final /* synthetic */ int c = 0;

    static {
        C1132490fT2 c1132490fT2 = PendantBusinessType.Companion;
    }

    @Override // X.InterfaceC1132030fSI
    public final void LJJJJIZL() {
        PendantBusinessType style = C1132450fSy.LIZ();
        Intrinsics.checkNotNullParameter(style, "style");
        C1132450fSy.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update pendant style:");
        sb.append(style);
        ALog.i("PendantHandleConflict", StringBuilderCache.release(sb));
        InterfaceC1132220fSb interfaceC1132220fSb = (InterfaceC1132220fSb) GoldService.INSTANCE.query(InterfaceC1132220fSb.class);
        if (interfaceC1132220fSb != null) {
            interfaceC1132220fSb.LIZ(style.getPriority());
        }
        int[] iArr = C1132460fSz.LIZ;
        int i = iArr[style.ordinal()];
        if (i != 1) {
            if (i != 2) {
                InterfaceC1132210fSa interfaceC1132210fSa = (InterfaceC1132210fSa) this.a.query(InterfaceC1132210fSa.class);
                if (interfaceC1132210fSa != null) {
                    interfaceC1132210fSa.LLLZ(false);
                }
            } else {
                InterfaceC1132210fSa interfaceC1132210fSa2 = (InterfaceC1132210fSa) this.a.query(InterfaceC1132210fSa.class);
                if (interfaceC1132210fSa2 != null) {
                    interfaceC1132210fSa2.LLLZ(true);
                }
            }
        } else {
            InterfaceC1132210fSa interfaceC1132210fSa3 = (InterfaceC1132210fSa) this.a.query(InterfaceC1132210fSa.class);
            if (interfaceC1132210fSa3 != null) {
                interfaceC1132210fSa3.LLLLLLZZ();
            }
        }
        if (iArr[style.ordinal()] == 3) {
            InterfaceC1132150fSU interfaceC1132150fSU = (InterfaceC1132150fSU) this.a.query(InterfaceC1132150fSU.class);
            if (interfaceC1132150fSU != null) {
                interfaceC1132150fSU.enable();
            }
        } else {
            InterfaceC1132150fSU interfaceC1132150fSU2 = (InterfaceC1132150fSU) this.a.query(InterfaceC1132150fSU.class);
            if (interfaceC1132150fSU2 != null) {
                interfaceC1132150fSU2.LIZ();
            }
        }
        PendantBusinessType.Companion.getClass();
        if (C1132490fT2.LIZ(style)) {
            InterfaceC1133180fU9 interfaceC1133180fU9 = (InterfaceC1133180fU9) this.a.query(InterfaceC1133180fU9.class);
            if (interfaceC1133180fU9 != null) {
                interfaceC1133180fU9.enable();
            }
        } else {
            InterfaceC1133180fU9 interfaceC1133180fU92 = (InterfaceC1133180fU9) this.a.query(InterfaceC1133180fU9.class);
            if (interfaceC1133180fU92 != null) {
                interfaceC1133180fU92.LIZ();
            }
        }
        if (iArr[style.ordinal()] == 2) {
            InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) this.a.query(InterfaceC1132230fSc.class);
            if (interfaceC1132230fSc != null) {
                interfaceC1132230fSc.enable();
                return;
            }
            return;
        }
        InterfaceC1132230fSc interfaceC1132230fSc2 = (InterfaceC1132230fSc) this.a.query(InterfaceC1132230fSc.class);
        if (interfaceC1132230fSc2 == null) {
            return;
        }
        interfaceC1132230fSc2.LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1132200fSZ(C1126400fJD pContext_) {
        super(pContext_);
        Intrinsics.checkNotNullParameter(pContext_, "pContext_");
    }
}
