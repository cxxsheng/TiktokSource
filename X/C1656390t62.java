package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.Pair;
import kotlin.Triple;

/* renamed from: X.0t62, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656390t62 extends ViewModel {
    public boolean e;
    public boolean f;
    public final NextLiveData<Triple<String, String, Float>> a = new NextLiveData<>();
    public final NextLiveData<Pair<Boolean, Float>> b = new NextLiveData<>();
    public final NextLiveData<Boolean> c = new NextLiveData<>();
    public final NextLiveData<Boolean> d = new NextLiveData<>();
    public final NextLiveData<C1990007k7> g = new NextLiveData<>(new C1990007k7("", 0));

    public final NextLiveData<Triple<String, String, Float>> Yk1() {
        return this.a;
    }
}
