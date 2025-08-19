package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.setting.v2.update.SettingIncStrategy;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.strategy.StrategyConvertHelper;
import java.lang.reflect.Type;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zkm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912850Zkm {
    public static final Boolean LIZ;
    public static final ConcurrentHashMap<String, Pair<Object, Type>> LIZIZ;
    public static final C908450Zdg<Object> LIZJ;
    public static final Boolean LIZLLL;
    public static volatile IStrategyService LJ;

    static {
        Class cls = Boolean.TYPE;
        LIZ = (Boolean) C937180aO1.LJ("ultra_setting_cache_enable", cls, Boolean.FALSE, false);
        LIZIZ = new ConcurrentHashMap<>();
        LIZJ = new C908450Zdg<>();
        LIZLLL = (Boolean) C937180aO1.LJ("ultra_setting_strategy_enable", cls, Boolean.TRUE, true);
        SettingIncStrategy.LIZ(new InterfaceC937890aPA() { // from class: X.0Zkn
            @Override // X.InterfaceC937890aPA
            public final void onSuccess() {
                C912850Zkm.LIZIZ.clear();
            }
        });
    }

    public static Object LIZ(String name, Object obj, Type type, boolean z) {
        LiveData factor;
        Object value;
        Pair<Object, Type> pair;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Boolean bool = LIZ;
        if (bool.booleanValue() && (pair = LIZIZ.get(name)) != null && Intrinsics.areEqual(pair.getSecond(), type)) {
            return pair.getFirst();
        }
        Object objLJ = C937180aO1.LJ(name, type, obj, z);
        if (LIZLLL.booleanValue() && !z && ServiceManager.LJFF(IStrategyService.class)) {
            if (LJ == null) {
                LJ = (IStrategyService) ServiceManager.getService(IStrategyService.class);
            }
            IStrategyService iStrategyService = LJ;
            if (iStrategyService != null && iStrategyService.isStrategyFactor(name)) {
                if (!(objLJ instanceof Boolean) && !(objLJ instanceof Integer) && !(objLJ instanceof String) && !(objLJ instanceof Float) && !(objLJ instanceof Double)) {
                    value = StrategyConvertHelper.getObjectStrategyValue(name, objLJ, true, true);
                } else {
                    IStrategyService iStrategyService2 = LJ;
                    if (iStrategyService2 != null && (factor = iStrategyService2.getFactor(name, (String) objLJ, true, true)) != null) {
                        value = factor.getValue();
                    }
                }
                if (value != null && value != LIZJ.getValue()) {
                    objLJ = value;
                }
            }
        }
        if (bool.booleanValue() && objLJ != null) {
            LIZIZ.put(name, TuplesKt.to(objLJ, type));
        }
        return objLJ;
    }
}
