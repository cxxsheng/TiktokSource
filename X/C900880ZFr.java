package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZFr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C900880ZFr extends ViewModel {
    public final MutableLiveData<C900900ZFt> a = new MutableLiveData<>();
    public final MutableLiveData<FilterOption> b = new MutableLiveData<>();
    public final MutableLiveData<C900890ZFs> c = new MutableLiveData<>();
    public final NextLiveData<SearchResultParam> d = new NextLiveData<>();

    public final void Zk1(String originalKeyword, String searchLable) {
        Intrinsics.checkNotNullParameter(originalKeyword, "originalKeyword");
        Intrinsics.checkNotNullParameter(searchLable, "searchLable");
        this.a.setValue(new C900900ZFt(originalKeyword, searchLable));
    }

    public static void Yk1(C900880ZFr c900880ZFr, String textWord, int i) {
        boolean z;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        c900880ZFr.getClass();
        Intrinsics.checkNotNullParameter(textWord, "textWord");
        c900880ZFr.c.setValue(new C900890ZFs(textWord, z, null));
    }
}
