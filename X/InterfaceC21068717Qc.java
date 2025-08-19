package X;

import android.content.Context;
import android.view.View;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.lynx.tasm.behavior.Behavior;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.17Qc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21068717Qc extends InterfaceC926170a6G {
    void EP(C21184317oU c21184317oU);

    void Kq0(Object obj, String str);

    List<C17ZU> Rm();

    C17RU XH(Context context);

    List<Behavior> getLynxBehaviors();

    void qH0(View view, String str);

    void registerMethod(String str, BaseStatefulMethod.Provider provider);

    Observable<Pair<String, View>> z50(Context context, C17NM c17nm);
}
