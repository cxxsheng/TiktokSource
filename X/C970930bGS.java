package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.kmp.live.klivedataflow.KLiveDataLifeCycleValue;
import io.reactivex.subjects.CompletableSubject;

/* renamed from: X.0bGS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C970930bGS extends ViewModel {
    public final CompletableSubject a = new CompletableSubject();
    public final C969060bDR b = new C969060bDR();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        if (this.a.LIZIZ()) {
            return;
        }
        C969060bDR c969060bDR = this.b;
        c969060bDR.getClass();
        c969060bDR.LIZ.LIZLLL(KLiveDataLifeCycleValue.Destroy);
        this.a.onComplete();
    }
}
