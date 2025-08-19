package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.player.player.PageContext;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0lTQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1363370lTQ extends ViewModel {
    public final ArrayList<Disposable> a = new ArrayList<>();
    public PageContext b;

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Iterator<Disposable> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        this.a.clear();
    }
}
