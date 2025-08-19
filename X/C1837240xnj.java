package X;

import Y.AContinuationS681S0100000_36;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupCheckInfo;
import java.util.Map;

/* renamed from: X.0xnj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837240xnj extends ViewModel {
    public static final /* synthetic */ int i = 0;
    public String a;
    public int b;
    public Map<String, String> c;
    public GroupCheckInfo f;
    public String d = "";
    public int e = 1;
    public final MutableLiveData<Integer> g = new MutableLiveData<>(1);
    public final MutableLiveData<Boolean> h = new MutableLiveData<>();

    public final void Yk1() {
        if (this.a != null) {
            this.g.setValue(5);
            String str = this.a;
            int i2 = this.b;
            C1836790xn0.LIZ.groupCheckVerification(str, i2).continueWith(new AContinuationS681S0100000_36(this, 33), Task.UI_THREAD_EXECUTOR);
        }
    }
}
