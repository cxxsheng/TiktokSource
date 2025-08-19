package X;

import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.school.detail.data.model.SchoolDetailFlowParam;

/* renamed from: X.0e3n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078400e3n extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public SchoolDetailFlowParam b;
    public C1016000cR9 c;
    public final MutableLiveData<Integer> a = new MutableLiveData<>();
    public String d = "";
    public String e = "";
    public long f = SystemClock.elapsedRealtime();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.b = null;
        this.c = null;
        this.d = "";
        this.e = "";
        this.f = SystemClock.elapsedRealtime();
    }
}
