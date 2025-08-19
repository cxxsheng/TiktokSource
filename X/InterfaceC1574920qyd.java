package X;

import android.view.View;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import java.util.List;

/* renamed from: X.0qyd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1574920qyd {
    void LIZIZ();

    List<String> LIZJ(String str);

    void clearLayoutChangeListener();

    C1574080qxH getComponentConfig();

    LokiLayoutParams getLokiLayoutParams();

    View realView();

    void refreshLayout();

    void saveLayoutChangeListener(View view, View.OnLayoutChangeListener onLayoutChangeListener);
}
