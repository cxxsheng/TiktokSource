package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gyk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1190590gyk extends ViewModel {
    public final List<SearchData> a = new ArrayList();
    public final NextLiveData<Integer> b = new NextLiveData<>(-1);
    public final NextLiveData<Integer> c = new NextLiveData<>(-1);

    public final void Yk1(SearchData searchData) {
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        searchData.setPosition(((ArrayList) this.a).size());
        searchData.setPageUuid(String.valueOf(searchData.getPosition()));
        ((ArrayList) this.a).add(searchData);
    }
}
