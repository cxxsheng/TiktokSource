package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZCB, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZCB extends ViewModel {
    public final NextLiveData<Map<String, Boolean>> a;

    public C0ZCB() {
        NextLiveData<Map<String, Boolean>> nextLiveData = new NextLiveData<>();
        this.a = nextLiveData;
        nextLiveData.setValue(new LinkedHashMap());
    }

    public final boolean Yk1(String tabType) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Map<String, Boolean> value = this.a.getValue();
        if (value != null && (bool = value.get(tabType)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void Zk1(String str, boolean z) {
        Map<String, Boolean> value;
        if (str == null) {
            return;
        }
        Map<String, Boolean> value2 = this.a.getValue();
        if ((value2 == null || !Intrinsics.areEqual(value2.get(str), Boolean.valueOf(z))) && (value = this.a.getValue()) != null) {
            value.put(str, Boolean.valueOf(z));
        }
    }
}
