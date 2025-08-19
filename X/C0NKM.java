package X;

import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.event.EventActionImpl;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0NKM, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NKM extends BaseViewModel {
    public final LinkedHashMap<Integer, C0NPE> a;
    public final LinkedHashSet<Function1<Map<Integer, ? extends C0NPE>, Unit>> b;

    @Override // com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.b.clear();
    }

    public C0NKM() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        this.a = new LinkedHashMap<>();
        this.b = new LinkedHashSet<>();
    }

    public final void Yk1() {
        Iterator<Function1<Map<Integer, ? extends C0NPE>, Unit>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().invoke(this.a);
        }
    }
}
