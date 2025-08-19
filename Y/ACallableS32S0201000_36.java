package Y;

import X.C1723450uqC;
import X.C1825700xV7;
import X.C1855460yH7;
import X.C1860220yOn;
import X.C20433414qf;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.BusinessSessionInteract;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ACallableS32S0201000_36 implements Callable {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS32S0201000_36 aCallableS32S0201000_36) {
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        List<String> list = (List) aCallableS32S0201000_36.l0;
        c20433414qfLIZ.LJIJJLI(list, new C1855460yH7(aCallableS32S0201000_36.i2, list, (Function0) aCallableS32S0201000_36.l1));
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS32S0201000_36 aCallableS32S0201000_36) {
        BaseCellModel.ILifecycle lifecycle;
        BaseCellModel.ABSItemObserver observer = ((BusinessSessionInteract) aCallableS32S0201000_36.l0).h.getObserver();
        if (observer != null && (lifecycle = observer.getLifecycle()) != null) {
            lifecycle.onStatusChanged(new BaseCellModel.LifecycleModel(((C1860220yOn) aCallableS32S0201000_36.l1).LIZIZ, Integer.valueOf(aCallableS32S0201000_36.i2), 24), 1);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$2(ACallableS32S0201000_36 aCallableS32S0201000_36) {
        BaseCellModel.ILifecycle lifecycle;
        BaseCellModel.ABSItemObserver observer = ((BusinessSessionInteract) aCallableS32S0201000_36.l0).h.getObserver();
        if (observer != null && (lifecycle = observer.getLifecycle()) != null) {
            lifecycle.onStatusChanged(new BaseCellModel.LifecycleModel(((C1860220yOn) aCallableS32S0201000_36.l1).LIZIZ, Integer.valueOf(aCallableS32S0201000_36.i2), 24), 2);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$3(ACallableS32S0201000_36 aCallableS32S0201000_36) {
        List list = (List) aCallableS32S0201000_36.l0;
        int i = aCallableS32S0201000_36.i2;
        C1825700xV7 c1825700xV7 = (C1825700xV7) aCallableS32S0201000_36.l1;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            GenericEffectPanelModel genericEffectPanelModel = (GenericEffectPanelModel) obj;
            String effectId = genericEffectPanelModel.getEffectId();
            int i4 = i2 + i;
            if (effectId != null && effectId.length() != 0) {
                if (Intrinsics.areEqual(genericEffectPanelModel.LJII, "used")) {
                    c1825700xV7.LIZ.put(effectId, Integer.valueOf(i4));
                } else if (Intrinsics.areEqual(genericEffectPanelModel.LJII, "favorite")) {
                    c1825700xV7.LIZIZ.put(effectId, Integer.valueOf(i4));
                } else {
                    c1825700xV7.LIZ.put(effectId, Integer.valueOf(i4));
                    c1825700xV7.LIZIZ.put(effectId, Integer.valueOf(i4));
                }
            }
            String str = genericEffectPanelModel.LIZJ;
            if (!TextUtils.isEmpty(str)) {
                c1825700xV7.LIZJ.put(str, Integer.valueOf(i4));
            }
            i2 = i3;
        }
        return Unit.INSTANCE;
    }

    public ACallableS32S0201000_36(int i, Object obj, Object obj2, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i2 = i;
        this.l1 = obj2;
    }
}
