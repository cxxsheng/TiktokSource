package X;

import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0wOG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783010wOG extends QViewModel {
    public static C1783010wOG e;
    public PthreadTimer c;
    public int d;
    public final List<Integer> b = new ArrayList();
    public final QArchLiveData<List<Integer>> a = new QArchLiveData<>();

    public static C1783010wOG Yk1() {
        if (e == null) {
            e = new C1783010wOG();
        }
        return e;
    }
}
