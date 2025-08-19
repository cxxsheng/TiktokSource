package X;

import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.shopping.base.event.EventActionImpl;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CoD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C328940CoD extends QViewModel implements InterfaceC325100Ci1, InterfaceC328930CoC {
    public final C328270Cn8 a;
    public final InterfaceC328930CoC b;

    public C328940CoD() {
        this(0);
    }

    @Override // X.InterfaceC328930CoC
    public final void X91(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.b.X91(value);
    }

    @Override // X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    @Override // X.InterfaceC328930CoC
    public final void doEventAction(String actionName, Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.b.doEventAction(actionName, params);
    }

    @Override // X.InterfaceC328930CoC
    public final Map<String, Object> getEventParams() {
        return this.b.getEventParams();
    }

    @Override // X.InterfaceC328930CoC
    public final void initEventContext(Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.b.initEventContext(params);
    }

    @Override // X.InterfaceC328930CoC
    public final void nk0(PageFinder pageFinder, String actionName, Map params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.b.nk0(pageFinder, actionName, params);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.LIZ();
    }

    public C328940CoD(int i) {
        C328270Cn8 c328270Cn8 = new C328270Cn8();
        EventActionImpl eventActionImpl = new EventActionImpl();
        this.a = c328270Cn8;
        this.b = eventActionImpl;
    }
}
