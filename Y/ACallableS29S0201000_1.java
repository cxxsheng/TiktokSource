package Y;

import X.C03UO;
import X.C03UP;
import X.C03UQ;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public class ACallableS29S0201000_1 implements Callable {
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
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS29S0201000_1 aCallableS29S0201000_1) {
        List list = (List) aCallableS29S0201000_1.l0;
        int i = aCallableS29S0201000_1.i2;
        C03UQ c03uq = (C03UQ) aCallableS29S0201000_1.l1;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            GenericEffectPanelModel genericEffectPanelModel = (GenericEffectPanelModel) obj;
            int i4 = i2 + i;
            if (genericEffectPanelModel != null) {
                String effectId = genericEffectPanelModel.getEffectId();
                if (effectId != null && effectId.length() != 0) {
                    c03uq.LIZ.put(effectId, Integer.valueOf(i4));
                }
                String str = genericEffectPanelModel.LIZJ;
                if (str != null && str.length() != 0) {
                    c03uq.LIZIZ.put(str, Integer.valueOf(i4));
                }
            }
            i2 = i3;
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS29S0201000_1 aCallableS29S0201000_1) {
        List list = (List) aCallableS29S0201000_1.l0;
        int i = aCallableS29S0201000_1.i2;
        C03UO c03uo = (C03UO) aCallableS29S0201000_1.l1;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Effect effect = (Effect) obj;
            int i4 = i2 + i;
            if (effect != null) {
                String effectId = effect.getEffectId();
                if (!TextUtils.isEmpty(effectId)) {
                    c03uo.LIZ.put(effectId, Integer.valueOf(i4));
                }
                String resourceId = effect.getResourceId();
                if (!TextUtils.isEmpty(resourceId)) {
                    c03uo.LIZIZ.put(resourceId, Integer.valueOf(i4));
                }
            }
            i2 = i3;
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS29S0201000_1 aCallableS29S0201000_1) {
        List list = (List) aCallableS29S0201000_1.l0;
        int i = aCallableS29S0201000_1.i2;
        C03UP c03up = (C03UP) aCallableS29S0201000_1.l1;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Effect effect = (Effect) obj;
            int i4 = i2 + i;
            if (effect != null) {
                String effectId = effect.getEffectId();
                if (!TextUtils.isEmpty(effectId)) {
                    c03up.LIZ.put(effectId, Integer.valueOf(i4));
                }
                String resourceId = effect.getResourceId();
                if (!TextUtils.isEmpty(resourceId)) {
                    c03up.LIZIZ.put(resourceId, Integer.valueOf(i4));
                }
            }
            i2 = i3;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS29S0201000_1(Object obj, List<? extends GenericEffectPanelModel> list, int i, C03UQ c03uq) {
        this.$t = c03uq;
        this.l0 = obj;
        this.i2 = list;
        this.l1 = i;
    }
}
