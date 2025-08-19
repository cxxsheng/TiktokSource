package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0MEN, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MEN extends ViewModel {
    public boolean e;
    public boolean f;
    public final NextLiveData<Lifecycle.Event> a = new NextLiveData<>();
    public final NextLiveData<Lifecycle.Event> b = new NextLiveData<>();
    public final NextLiveData<Boolean> c = new NextLiveData<>();
    public final NextLiveData<Boolean> d = new NextLiveData<>();
    public List<? extends Aweme> g = CollectionsKt__CollectionsKt.emptyList();
}
