package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u8s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1696590u8s extends QViewModel implements InterfaceC1696700u93 {
    public final NextLiveData<C1696450u8e> a = new NextLiveData<>();
    public final NextLiveData<C1351710lAc> b = new NextLiveData<>();
    public final Map<String, JsEventSubscriber> c;

    public C1696590u8s() {
        new MutableLiveData();
        new HashMap();
        this.c = new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        for (Map.Entry entry : ((LinkedHashMap) this.c).entrySet()) {
            EventCenter.unregisterJsEventSubscriber((String) entry.getKey(), (JsEventSubscriber) entry.getValue());
        }
        super.onCleared();
    }

    @Override // X.InterfaceC1696700u93
    public final void ky(C1696450u8e result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.a.setValue(result);
    }
}
