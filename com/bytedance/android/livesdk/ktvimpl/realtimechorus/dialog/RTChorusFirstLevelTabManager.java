package com.bytedance.android.livesdk.ktvimpl.realtimechorus.dialog;

import X.C654810PfY;
import X.C654850Pfc;
import X.C655000Pfr;
import X.C655200PgB;
import X.C668970Q5s;
import X.InterfaceC271390Ada;
import X.InterfaceC655010Pfs;
import X.InterfaceC655600Pgp;
import X.InterfaceC659110PmU;
import android.content.Context;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseFirstLevelTabManager;
import com.bytedance.android.livesdkapi.model.ModeType;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS1002S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class RTChorusFirstLevelTabManager extends BaseFirstLevelTabManager {
    public static final /* synthetic */ int q = 0;
    public final C654810PfY o;
    public Function0<Unit> p;

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseFirstLevelTabManager
    public final C654810PfY LJIIL() {
        return this.o;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseFirstLevelTabManager, X.InterfaceC654830Pfa
    public final C654850Pfc LIZIZ(Function0<Unit> function0) {
        this.p = function0;
        return new C654850Pfc(new C655000Pfr(this.d, LJII(), LJIIIIZZ(), LJFF()), new C655200PgB(LJIIZILJ(), LJIJJLI(), LJIJJ(), LJJI(), LJIIIZ(), LJJ(), LJIILL(), null, false, null, new ALambdaS1002S0100000_15(this, 17), null, null, null, null, 63360));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RTChorusFirstLevelTabManager(Integer num, String str, Context context, InterfaceC271390Ada interfaceC271390Ada, InterfaceC655600Pgp interfaceC655600Pgp, InterfaceC655010Pfs interfaceC655010Pfs, InterfaceC659110PmU interfaceC659110PmU) {
        super(num, str, context, interfaceC271390Ada, interfaceC655600Pgp, interfaceC655010Pfs, interfaceC659110PmU);
        List<C654810PfY> listLIZ = C668970Q5s.LJIIL().LIZ();
        C654810PfY c654810PfY = null;
        if (listLIZ != null) {
            Iterator<T> it = listLIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C654810PfY) next).LIZIZ(), ModeType.KTV_MODE.getValue())) {
                    c654810PfY = next;
                    break;
                }
            }
            c654810PfY = c654810PfY;
        }
        this.o = c654810PfY;
        this.p = AFLambdaS312S0000000_15.get$arr$(192);
    }
}
