package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchHistoryLast;
import com.ss.android.ugc.aweme.teen.search.viewmodel.TeenSearchViewModel;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BKK, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BKK extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public final TeenSearchViewModel a;
    public final MutableLiveData<Pair<List<C0BKJ>, TeenSearchHistoryLast>> b;
    public final MutableLiveData c;
    public TeenSearchHistoryLast d;

    public C0BKK(TeenSearchViewModel teenSearchViewModel) {
        Intrinsics.checkNotNullParameter(teenSearchViewModel, "teenSearchViewModel");
        this.a = teenSearchViewModel;
        MutableLiveData<Pair<List<C0BKJ>, TeenSearchHistoryLast>> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        this.c = mutableLiveData;
        this.d = TeenSearchHistoryLast.TYPE_NULL;
    }
}
