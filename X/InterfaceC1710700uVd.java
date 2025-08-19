package X;

import X.C05I4;
import com.ss.android.ugc.aweme.rips.DI;
import java.util.List;

/* renamed from: X.0uVd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1710700uVd<S extends C05I4> extends InterfaceC1710710uVe, DI {
    void asyncUpdateState();

    C581680Mkt<S> getStateReference();

    void onCreate();

    void onDestroy();

    void syncUpdateEnqueued(int i, C0MXW c0mxw, List<Object> list);
}
