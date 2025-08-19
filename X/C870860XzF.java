package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.0XzF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C870860XzF extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final Set<Object> a = new HashSet();
    public volatile boolean b;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.b = true;
        super.onCleared();
        Iterator<Object> it = this.a.iterator();
        while (it.hasNext()) {
            EventBusWrapper.unregister(it.next());
        }
        ((HashSet) this.a).clear();
    }
}
