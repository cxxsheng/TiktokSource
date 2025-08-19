package Y;

import X.C1339120kqJ;
import X.C1832960xgp;
import X.C1G59;
import X.C690180QvV;
import X.C703670RcA;
import X.C703680RcB;
import X.C703880RcV;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupEntryLimitMultiSelectFragment;
import com.ss.android.vesdk.VEInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AObjectS824S0100000_16 implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public AObjectS824S0100000_16(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS824S0100000_16 aObjectS824S0100000_16, Object obj, Object obj2, Object obj3) {
        C1832960xgp menuGroup = (C1832960xgp) obj;
        Function0<Unit> successCallback = (Function0) obj3;
        Intrinsics.checkNotNullParameter(menuGroup, "menuGroup");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        ((GroupEntryLimitMultiSelectFragment) aObjectS824S0100000_16.l0).update(menuGroup.LJ(), (String) obj2, successCallback, null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS824S0100000_16 aObjectS824S0100000_16, Object obj, Object obj2, Object obj3) {
        C703670RcA c703670RcA = (C703670RcA) aObjectS824S0100000_16.l0;
        c703670RcA.getClass();
        if (((Integer) obj).intValue() == 1002 && !TextUtils.isEmpty(c703670RcA.t4)) {
            c703670RcA.v2.getEffectController().setRenderCacheString("CreationID", c703670RcA.t4);
            return null;
        }
        return null;
    }

    public static final Object invoke$4(AObjectS824S0100000_16 aObjectS824S0100000_16, Object obj, Object obj2, Object obj3) {
        C703680RcB c703680RcB = (C703680RcB) aObjectS824S0100000_16.l0;
        Integer num = (Integer) obj;
        c703680RcB.getClass();
        if (num.intValue() != 2 && num.intValue() != 1) {
            if (num.intValue() == 0) {
                c703680RcB.B4.LJI(Unit.INSTANCE);
                return null;
            }
            return null;
        }
        c703680RcB.y4.LJI(Unit.INSTANCE);
        return null;
    }

    public static final Object invoke$5(AObjectS824S0100000_16 aObjectS824S0100000_16, Object obj, Object obj2, Object obj3) {
        C703680RcB c703680RcB = (C703680RcB) aObjectS824S0100000_16.l0;
        c703680RcB.getClass();
        if (((Integer) obj).intValue() == 1002 && !TextUtils.isEmpty(c703680RcB.q4)) {
            c703680RcB.v2.getEffectController().setRenderCacheString("CreationID", c703680RcB.q4);
            return null;
        }
        return null;
    }

    public static final Object invoke$1(AObjectS824S0100000_16 aObjectS824S0100000_16, Object obj, Object obj2, Object obj3) {
        C703880RcV c703880RcV = (C703880RcV) aObjectS824S0100000_16.l0;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        String str = (String) obj3;
        c703880RcV.getClass();
        if (num.intValue() == 1050) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c703880RcV.o.LJFF(Long.valueOf(jCurrentTimeMillis));
            MutableLiveData<C690180QvV> mutableLiveData = c703880RcV.k;
            long j = c703880RcV.L0;
            long j2 = c703880RcV.P0;
            mutableLiveData.postValue(new C690180QvV(j, jCurrentTimeMillis, j2, j2));
        }
        if (c703880RcV.a1()) {
            if (VEInfo.TE_INFO_PREVIEW_FIRST_FRAME_SCREEN == num.intValue()) {
                c703880RcV.s1(num2.intValue(), str);
            } else if (VEInfo.TE_INFO_EFFECT_INIT == num.intValue()) {
                c703880RcV.p.LJFF(Long.valueOf(System.currentTimeMillis()));
                c703880RcV.q.postValue(Boolean.TRUE);
            }
        }
        c703880RcV.F.LJFF(new Tuple3<>(num, num2, str));
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS824S0100000_16 aObjectS824S0100000_16, Object obj, Object obj2, Object obj3) {
        C703670RcA c703670RcA = (C703670RcA) aObjectS824S0100000_16.l0;
        Integer num = (Integer) obj;
        c703670RcA.getClass();
        if (num.intValue() != 2 && num.intValue() != 1) {
            if (num.intValue() == 0) {
                c703670RcA.K4.setValue(Unit.INSTANCE);
                return null;
            }
            if (num.intValue() != 109) {
                return null;
            }
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleCameraSwitch:");
            sb.append(c703670RcA.y4);
            C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
            return null;
        }
        c703670RcA.G4.LJI(Unit.INSTANCE);
        return null;
    }
}
