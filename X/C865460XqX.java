package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;

/* renamed from: X.0XqX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C865460XqX extends QViewModel {
    public final MutableLiveData<Long> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();

    public final void Yk1(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[VM#setCurrentPosition] position:");
        sb.append(j);
        sb.append(' ');
        C1181130gjU.LIZ("IaaPaidCoverPresenter", StringBuilderCache.release(sb));
        this.a.setValue(Long.valueOf(j));
    }
}
