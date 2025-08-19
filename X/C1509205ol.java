package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import kotlin.Pair;

/* renamed from: X.05ol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1509205ol extends ViewModel {
    public final NextLiveData<Pair<Boolean, Integer>> a = new NextLiveData<>();
    public final NextLiveData<Boolean> b = new NextLiveData<>();
    public final HashMap<Aweme, Boolean> c = new HashMap<>();
}
