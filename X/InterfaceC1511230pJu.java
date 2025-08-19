package X;

import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0pJu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1511230pJu {
    Map<String, Object> LIZ(String str, HashMap<String, Object> map);

    void LIZIZ(HashMap map, String str, Function1 function1);

    C2343681Ghv LIZJ();

    void LIZLLL(String str, long j, String str2, InterfaceC2340831GdK interfaceC2340831GdK, String str3, String str4);

    void LJ(Object obj);

    void LJFF(Object obj);

    InterfaceC1618660s7B getLiveGoodsDetailDialogFragment(String str, boolean z, String str2);

    void hideLiveFloatWindow();

    JsonObject postMsg(String str, JsonObject jsonObject, JsonObject jsonObject2, Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> function3);

    int registerLiveLifeMsgCenter(String str, JsonObject jsonObject, Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> function3);

    int unRegisterLiveLifeMsgCenter(String str, JsonObject jsonObject, Function3<? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, Unit> function3);
}
