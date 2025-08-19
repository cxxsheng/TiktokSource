package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ykg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887310Ykg extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final NextLiveData<List<String>> a = new NextLiveData<>();

    public final void Zk1(Observer<List<String>> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.removeObserver(observer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.lifecycle.LifecycleOwner] */
    public final void Yk1(FragmentActivity owner, Observer observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        NextLiveData<List<String>> nextLiveData = this.a;
        ?? lifecycleOwnerCompat = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).singleCreationService().getLifecycleOwnerCompat(owner);
        if (lifecycleOwnerCompat != 0) {
            owner = lifecycleOwnerCompat;
        }
        nextLiveData.observe(owner, observer, true);
    }
}
