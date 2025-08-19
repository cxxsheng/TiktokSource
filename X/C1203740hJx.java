package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiPageStateV2;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.PageSwitchAction;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hJx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203740hJx extends ViewModel {
    public static final /* synthetic */ int k = 0;
    public long a;
    public C1203310hJG b;
    public final NextLiveData<C1203850hK8> c = new NextLiveData<>();
    public final MutableLiveData<C1203820hK5> d = new MutableLiveData<>();
    public final NextLiveData<C1203440hJT> e = new NextLiveData<>();
    public final NextLiveData<Long> f = new NextLiveData<>();
    public final NextLiveData<Boolean> g = new NextLiveData<>();
    public final List<AiPageStateV2> h = new ArrayList();
    public final NextLiveData<AiPageStateV2> i = new NextLiveData<>();
    public final NextLiveData<Boolean> j = new NextLiveData<>();

    public final void Yk1() {
        CollectionsKt__MutableCollectionsKt.removeLastOrNull(this.h);
        this.i.setValue(CollectionsKt___CollectionsKt.lastOrNull((List) this.h));
    }

    public final void Zk1(AiPageStateV2 page) {
        Intrinsics.checkNotNullParameter(page, "page");
        ((ArrayList) this.h).add(page);
        this.i.setValue(page);
    }

    public final void bl1(C1203820hK5 c1203820hK5) {
        C1203820hK5 value;
        String str;
        if (c1203820hK5 == null) {
            return;
        }
        if (this.d.getValue() != null && (value = this.d.getValue()) != null && value.LJ == c1203820hK5.LJ) {
            C1203820hK5 value2 = this.d.getValue();
            String str2 = null;
            if (value2 != null) {
                str = value2.LIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, c1203820hK5.LIZ)) {
                C1203820hK5 value3 = this.d.getValue();
                if (value3 != null) {
                    str2 = value3.LIZIZ;
                }
                if (Intrinsics.areEqual(str2, c1203820hK5.LIZIZ)) {
                    return;
                }
            }
        }
        this.d.setValue(c1203820hK5);
    }

    public final void al1(PageSwitchAction action, AiPageStateV2 aiPageStateV2, C1203820hK5 c1203820hK5) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.c.setValue(new C1203850hK8(action, aiPageStateV2, c1203820hK5, false, 8));
    }
}
