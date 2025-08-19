package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.search.common.viewmodel.Status;

/* renamed from: X.0gaS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175530gaS extends C1183440gnD {
    public final MutableLiveData<Status> b;

    public C1175530gaS() {
        super(0);
        this.b = new MutableLiveData<>(Status.COLLAPSED);
    }

    public final Status Yk1() {
        return this.b.getValue();
    }
}
