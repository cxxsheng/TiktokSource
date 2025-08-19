package X;

import android.view.View;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0DkQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public interface InterfaceC352070DkQ {
    Map<String, Object> getEventFields(C0E62 c0e62);

    Map<String, Object> getFieldsFromNode(C0E6Y c0e6y);

    Map<String, Object> getNodeFields(C0E62 c0e62);

    String getNodeId(C0E62 c0e62);

    List<C0E6Y> getNodeListFilterFields(Function1<? super C0E6Y, Boolean> function1);

    View getPopupView(String str);

    Map<String, Object> getTriggerFields(C0E62 c0e62);

    View getTriggerView(C0E62 c0e62);

    View getViewByCode(String str);

    void triggerEvent(View view, String str, String str2, Map<String, ? extends Object> map);
}
