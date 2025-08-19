package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YZa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C880430YZa extends ViewModel {
    public MutableLiveData<C1175280ga3> a;

    public final MutableLiveData<C1175280ga3> Yk1() {
        if (this.a == null) {
            this.a = new MutableLiveData<>();
        }
        MutableLiveData<C1175280ga3> mutableLiveData = this.a;
        Intrinsics.checkNotNull(mutableLiveData, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.framework.tabfeed.TabFeedConfig>");
        return mutableLiveData;
    }
}
