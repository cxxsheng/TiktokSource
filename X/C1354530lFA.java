package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lFA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354530lFA extends QViewModel {
    public static final /* synthetic */ int b = 0;
    public final MutableLiveData<C1355570lGq> a = new MutableLiveData<>();

    public final void Yk1(C1355570lGq data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.postValue(data);
    }
}
