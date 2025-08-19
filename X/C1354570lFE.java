package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;

/* renamed from: X.0lFE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354570lFE extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public boolean a;
    public boolean b;
    public String c = "";
    public final NextLiveData<Integer> d;

    public C1354570lFE() {
        NextLiveData<Integer> nextLiveData = new NextLiveData<>();
        nextLiveData.postValue(0);
        this.d = nextLiveData;
    }
}
