package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.xrtc.XrtcMainProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Crm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247871Crm<T> implements Observer {
    public static final C2247871Crm<T> a = new C2247871Crm<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Integer num = (Integer) obj;
        XrtcMainProxy xrtcMainProxy = XrtcMainProxy.LIZ;
        int i = XrtcMainProxy.LJI;
        if (num == null || num.intValue() != i) {
            Intrinsics.checkNotNull(num);
            XrtcMainProxy.LJI = num.intValue();
            Function1<? super Aweme, Unit> function1 = XrtcMainProxy.LIZIZ;
            if (function1 != null) {
                function1.invoke(XrtcMainProxy.LIZ());
            }
        }
    }
}
