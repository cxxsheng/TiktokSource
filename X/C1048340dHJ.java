package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/* renamed from: X.0dHJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048340dHJ extends ViewModel {
    public static final /* synthetic */ int f = 0;
    public final MutableLiveData<String> a = new MutableLiveData<>();
    public final MutableLiveData<Integer> b = new MutableLiveData<>();
    public int c;
    public boolean d;
    public boolean e;

    public final String Yk1() {
        int i = this.c;
        if (i != 0 && i != 1) {
            if (i != 5) {
                return null;
            }
            return "review_tab";
        }
        return "comment_tab";
    }
}
