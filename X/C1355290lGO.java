package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lGO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355290lGO extends QViewModel {
    public static final /* synthetic */ int d = 0;
    public final MutableLiveData<C1355560lGp> a = new MutableLiveData<>();
    public final MutableLiveData<String> b = new MutableLiveData<>();
    public final MutableLiveData<String> c = new MutableLiveData<>();

    public final void Yk1(String title, String subTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        this.a.postValue(new C1355560lGp(title, subTitle));
    }
}
