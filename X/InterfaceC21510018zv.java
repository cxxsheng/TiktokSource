package X;

import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.18zv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21510018zv {
    boolean LIZ();

    boolean LIZIZ();

    void LIZJ();

    boolean LIZLLL(String str);

    void LJ(Function2<? super Boolean, ? super String, Unit> function2);

    void LJFF(Function2<? super Boolean, ? super String, Unit> function2);

    boolean LJI(Integer num);

    boolean LJII();

    boolean LJIIIIZZ();

    LokiComponentData LJIIIZ();

    IComponentView LJIIJ();

    void LJIIJJI();

    void destroy();

    C1574080qxH getComponentConfig();

    <T> void onEvent(AbstractC1574710qyI<T> abstractC1574710qyI);

    void render();

    void setGlobalProps(Map<String, ? extends Object> map);

    void updateData(String str, Map<String, Object> map);
}
