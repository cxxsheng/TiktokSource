package X;

import android.view.View;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0E62, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0E62 {
    public static final C0E63 LIZIZ = new C0E63();
    public String LIZ;

    public abstract void LIZ(Boolean bool, Boolean bool2, boolean z);

    public abstract void LIZIZ(String str, Function0<? extends Object> function0);

    @Deprecated(message = "废弃, 历史老逻辑，不要用，很容易出错")
    public abstract void LIZJ(Object obj, String str);

    public abstract C0E62 LIZLLL();

    public abstract Map<String, Object> LJ();

    public abstract String LJFF();

    public abstract String LJI();

    public abstract String LJII();

    public abstract Map<String, Object> LJIIIIZZ();

    public abstract String LJIIIZ();

    public abstract Object LJIIJ(String str);

    public abstract YataProtocol LJIIJJI();

    public abstract C0E66 LJIIL();

    public abstract IYaTaInstance LJIILIIL();

    @Deprecated(message = "废弃, 历史老逻辑，不要用，很容易出错", replaceWith = @ReplaceWith(expression = "getBizTriggerParams()", imports = {}))
    public abstract Object LJIILJJIL();

    public abstract String LJIILL();

    public abstract Map<String, Object> LJIILLIIL();

    public abstract String LJIJ();

    public abstract String LJIJJ();

    public abstract View LJIJJLI();

    public abstract C1F1Y LJIL();

    public abstract long LJJ();

    public abstract C363060E5d LJJI();

    public abstract Map<String, Object> LJJII();

    public abstract void LJJIIJ(Map<String, ? extends Object> map);

    public abstract void LJJIIJZLJL(Map<String, ? extends Object> map);

    public abstract void LJJIIZ();

    public abstract void LJJIIZI(Map<String, ? extends Object> map);

    public abstract void LJJIJ(Map<String, ? extends Object> map);

    public abstract void LJJIJIIJI(C0E66 c0e66);

    public abstract void LJJIJIIJIL(C363060E5d c363060E5d);

    public final String LJJIII() {
        C363060E5d c363060E5dLJJI = LJJI();
        if (c363060E5dLJJI != null) {
            return c363060E5dLJJI.LJIIJ();
        }
        return null;
    }

    public final String LJIIZILJ() {
        Object objLJJIFFI = LJJIFFI("operator_type", Reflection.getOrCreateKotlinClass(String.class));
        if (!(objLJJIFFI instanceof String)) {
            objLJJIFFI = null;
        }
        return (String) objLJJIFFI;
    }

    public final C0E6Y LJIJI() {
        String strLJIJJ = LJIJJ();
        if (strLJIJJ != null && strLJIJJ.length() != 0) {
            return LJIILIIL().LJIIZILJ(strLJIJJ);
        }
        return null;
    }

    @Deprecated(message = "SDK内部调用，业务不可以调用", replaceWith = @ReplaceWith(expression = "getYataEventField<T>(key)", imports = {}))
    public final Object LJJIFFI(String str, KClass kClass) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
            Map<String, Object> mapLJJII = LJJII();
            if (mapLJJII != null && (obj4 = mapLJJII.get(str)) != null) {
                return C02GR.LIZLLL(obj4);
            }
            return null;
        }
        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            Map<String, Object> mapLJJII2 = LJJII();
            if (mapLJJII2 != null && (obj3 = mapLJJII2.get(str)) != null) {
                return C02GR.LJ(obj3);
            }
            return null;
        }
        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            Map<String, Object> mapLJJII3 = LJJII();
            if (mapLJJII3 != null && (obj2 = mapLJJII3.get(str)) != null) {
                return C02GR.LIZ(obj2);
            }
            return null;
        }
        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
            Map<String, Object> mapLJJII4 = LJJII();
            if (mapLJJII4 != null && (obj = mapLJJII4.get(str)) != null) {
                return C02GR.LIZJ(obj);
            }
            return null;
        }
        Map<String, Object> mapLJJII5 = LJJII();
        if (mapLJJII5 != null) {
            return mapLJJII5.get(str);
        }
        return null;
    }
}
