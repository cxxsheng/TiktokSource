package X;

import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.0Z4H, reason: invalid class name */
/* loaded from: classes15.dex */
public interface C0Z4H<T> {
    void E(InterfaceC1184650gpA interfaceC1184650gpA);

    void LJJIIZI(LifecycleOwner lifecycleOwner, Observer<C0Z16> observer);

    void LJJJJJ(LifecycleOwner lifecycleOwner, Observer<C1184720gpH<T>> observer);

    void LJJLIIIJL(C1172020gUn c1172020gUn, Map map);

    void LJLJJL(C0Z4L c0z4l);

    boolean LLJJIJIL();

    void LLLLZLLIL(C1172020gUn c1172020gUn, Map map);

    Pair<Task<?>, C1894850zIe> LLLZLZ(RequestType requestType, Map<String, Object> map, C1172020gUn c1172020gUn);

    void cancelAll();

    boolean isRefreshing();
}
