package Y;

import X.C0SK0;
import X.C723430SJe;
import X.C723440SJf;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes10.dex */
public class ACallableS18S0301000_17 implements Callable {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS18S0301000_17 aCallableS18S0301000_17) {
        List<Effect> list = ((C723430SJe) aCallableS18S0301000_17.l0).a;
        if (list != null) {
            int i = aCallableS18S0301000_17.i3 - 1;
            Effect effect = (Effect) aCallableS18S0301000_17.l1;
            if (effect == null) {
                effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            }
            list.set(i, effect);
        }
        ((C723430SJe) aCallableS18S0301000_17.l0).LLLLIL(aCallableS18S0301000_17.i3, 1);
        ((C723430SJe) aCallableS18S0301000_17.l0).LLLLLIL(aCallableS18S0301000_17.i3);
        C0SK0 c0sk0 = ((C723430SJe) aCallableS18S0301000_17.l0).j;
        if (c0sk0 != null) {
            c0sk0.LLJJIII((Effect) aCallableS18S0301000_17.l2);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$1(ACallableS18S0301000_17 aCallableS18S0301000_17) {
        List<Effect> list = ((C723440SJf) aCallableS18S0301000_17.l0).a;
        if (list != null) {
            int i = aCallableS18S0301000_17.i3 - 1;
            Effect effect = (Effect) aCallableS18S0301000_17.l1;
            if (effect == null) {
                effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            }
            list.set(i, effect);
        }
        ((C723440SJf) aCallableS18S0301000_17.l0).LLLLIL(aCallableS18S0301000_17.i3, 1);
        ((C723440SJf) aCallableS18S0301000_17.l0).LLLLLIL(aCallableS18S0301000_17.i3);
        C0SK0 c0sk0 = ((C723440SJf) aCallableS18S0301000_17.l0).i;
        if (c0sk0 != null) {
            c0sk0.LLJJIII((Effect) aCallableS18S0301000_17.l2);
            return Unit.INSTANCE;
        }
        return null;
    }

    public ACallableS18S0301000_17(Object obj, int i, Object obj2, Object obj3, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i3 = i;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
