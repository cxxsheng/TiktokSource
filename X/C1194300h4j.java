package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.search.common.ab.MallState;

/* renamed from: X.0h4j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194300h4j extends ViewModel {
    public final MutableLiveData<MallState> a;
    public final MutableLiveData b;
    public int c;

    public final boolean Yk1() {
        if (this.b.getValue() == MallState.DEFAULT) {
            return true;
        }
        return false;
    }

    public C1194300h4j() {
        MutableLiveData<MallState> mutableLiveData = new MutableLiveData<>(MallState.DEFAULT);
        this.a = mutableLiveData;
        this.b = mutableLiveData;
        this.c = 4;
    }
}
