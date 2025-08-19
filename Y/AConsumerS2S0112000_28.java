package Y;

import X.C1343630kxa;
import X.C1343640kxb;
import X.C1343650kxc;
import X.C1343670kxe;
import android.text.TextUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class AConsumerS2S0112000_28 implements Consumer {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public boolean z1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public AConsumerS2S0112000_28(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void accept$0(AConsumerS2S0112000_28 aConsumerS2S0112000_28, Object obj) {
        int i;
        C1343670kxe progressResult = (C1343670kxe) obj;
        Intrinsics.checkNotNullParameter(progressResult, "progressResult");
        int i2 = progressResult.LIZ;
        int i3 = progressResult.LIZIZ;
        Effect effect = progressResult.LIZJ;
        long j = progressResult.LIZLLL;
        if (i3 == -102) {
            if (!aConsumerS2S0112000_28.z1) {
                aConsumerS2S0112000_28.z1 = true;
                C1343650kxc c1343650kxc = ((C1343630kxa) aConsumerS2S0112000_28.l0).LJIIIIZZ;
                if (c1343650kxc != null) {
                    c1343650kxc.onStart(effect);
                    return;
                }
                return;
            }
            return;
        }
        if (-100 == i2) {
            aConsumerS2S0112000_28.i2 = i3;
        } else if (-101 == i2) {
            aConsumerS2S0112000_28.i3 = i3;
        }
        C1343630kxa c1343630kxa = (C1343630kxa) aConsumerS2S0112000_28.l0;
        C1343650kxc c1343650kxc2 = c1343630kxa.LJIIIIZZ;
        if (c1343650kxc2 == null) {
            return;
        }
        if (c1343630kxa.LIZJ == null) {
            i = aConsumerS2S0112000_28.i3;
        } else {
            i = (aConsumerS2S0112000_28.i2 + aConsumerS2S0112000_28.i3) / 2;
        }
        c1343650kxc2.LIZ(i, effect, Long.valueOf(j));
    }

    public static final void accept$1(AConsumerS2S0112000_28 aConsumerS2S0112000_28, Object obj) {
        int i;
        C1343670kxe progressResult = (C1343670kxe) obj;
        Intrinsics.checkNotNullParameter(progressResult, "progressResult");
        int i2 = progressResult.LIZ;
        int i3 = progressResult.LIZIZ;
        Effect effect = progressResult.LIZJ;
        long j = progressResult.LIZLLL;
        if (i3 == -102) {
            if (!aConsumerS2S0112000_28.z1) {
                aConsumerS2S0112000_28.z1 = true;
                C1343650kxc c1343650kxc = ((C1343640kxb) aConsumerS2S0112000_28.l0).LJIIIIZZ;
                if (c1343650kxc != null) {
                    c1343650kxc.onStart(effect);
                    return;
                }
                return;
            }
            return;
        }
        if (-100 == i2) {
            aConsumerS2S0112000_28.i2 = i3;
        } else if (-101 == i2) {
            aConsumerS2S0112000_28.i3 = i3;
        }
        if (TextUtils.isEmpty(((C1343640kxb) aConsumerS2S0112000_28.l0).LIZIZ)) {
            i = aConsumerS2S0112000_28.i2;
        } else {
            i = (aConsumerS2S0112000_28.i2 + aConsumerS2S0112000_28.i3) / 2;
        }
        C1343650kxc c1343650kxc2 = ((C1343640kxb) aConsumerS2S0112000_28.l0).LJIIIIZZ;
        if (c1343650kxc2 == null) {
            return;
        }
        c1343650kxc2.LIZ(i, effect, Long.valueOf(j));
    }
}
