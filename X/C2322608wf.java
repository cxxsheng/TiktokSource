package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.08wf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2322608wf extends QViewModel {
    public static final /* synthetic */ int d = 0;
    public final CoroutineScope a;
    public final HashMap<Aweme, Aweme> b;
    public final QLiveData<Aweme> c;

    public final void onPlayTimeEvent(Aweme aweme, long j) {
    }

    public C2322608wf() {
        new ArrayList();
        this.a = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        this.b = new HashMap<>();
        this.c = new QLiveData<>();
    }
}
