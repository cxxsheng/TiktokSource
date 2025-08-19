package X;

import android.view.View;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Dpz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public interface InterfaceC355520Dpz {
    View findSliceView(Map<String, ?> map);

    Map<String, Integer> getBoundingRect(View view);

    Pair<Integer, String> getSliceMetaInfo(Map<String, ?> map);

    View getViewByCode(String str);

    void scrollToComponent(View view, View view2, Integer num, Map<String, ?> map, String str, Function0<Unit> function0);

    void setStatusBar(String str);

    void showToast(String str);
}
