package X;

import X.InterfaceC938280aPn;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.0aPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC938200aPf<T extends InterfaceC938280aPn> {
    void LIZ(String str);

    Map<String, JSONObject> LIZIZ();

    void LIZJ(int i, String str, Function1 function1);

    void LIZLLL(Function1<? super JSONObject, Unit> function1);

    void LJ(String str, Function1<? super JSONObject, Unit> function1);

    void onFeedFetchData(List<? extends T> list);
}
