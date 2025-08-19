package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0FyH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411620FyH extends AbstractC1023460cdB<Aweme, List<Aweme>> implements C0LMX {
    public List<Aweme> a;

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
    }

    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        return this.a;
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return new ArrayList();
    }

    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        this.a = list;
    }
}
