package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0AYl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268760AYl extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final NextLiveData<Map<String, Boolean>> a;

    public C268760AYl() {
        NextLiveData<Map<String, Boolean>> nextLiveData = new NextLiveData<>();
        this.a = nextLiveData;
        nextLiveData.setValue(new LinkedHashMap());
    }
}
