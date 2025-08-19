package X;

import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.util.HashMap;
import kotlin.Pair;

/* renamed from: X.0t2E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1654030t2E extends QViewModel {
    public static boolean g;
    public static final HashMap<String, Boolean> h = new HashMap<>();
    public final QLiveData<String> a = new QLiveData<>();
    public final NextLiveData<String> b = new NextLiveData<>();
    public final QLiveData<String> c = new QLiveData<>();
    public final NextLiveData<Boolean> d = new NextLiveData<>();
    public final NextLiveData<Pair<Boolean, Integer>> e = new NextLiveData<>();
    public final NextLiveData<Aweme> f = new NextLiveData<>();

    public C1654030t2E() {
        new NextLiveData();
    }
}
