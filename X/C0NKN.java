package X;

import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0NKN, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NKN extends BaseViewModel {
    public final LinkedHashSet<Function1<ECHybridListVO, Unit>> a;

    @Override // com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.clear();
    }

    public C0NKN() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        new LinkedHashMap();
        this.a = new LinkedHashSet<>();
    }
}
