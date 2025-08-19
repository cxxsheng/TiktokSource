package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0u40, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693570u40 extends QViewModel {
    public final CopyOnWriteArrayList<String> a = new CopyOnWriteArrayList<>();

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.clear();
    }

    public final void Yk1(Aweme aweme) {
        String aid;
        if (aweme != null && C1692800u2l.LIZLLL(aweme)) {
            return;
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.a;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (copyOnWriteArrayList.contains(aid)) {
            return;
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList2 = this.a;
        if (aweme != null) {
            aid2 = aweme.getAid();
        }
        copyOnWriteArrayList2.add(aid2);
    }
}
