package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.hotspot_ai.HotSpotDynamicTab;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h3T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193520h3T extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public final NextLiveData<Boolean> a;
    public HotSpotDynamicTab b;
    public final NextLiveData<Boolean> c;
    public final NextLiveData<String> d;

    public C1193520h3T(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        this.a = new NextLiveData<>(Boolean.TRUE);
        this.c = new NextLiveData<>(Boolean.FALSE);
        this.d = new NextLiveData<>();
    }
}
