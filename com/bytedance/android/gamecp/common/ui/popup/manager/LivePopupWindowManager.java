package com.bytedance.android.gamecp.common.ui.popup.manager;

import X.AnonymousClass1208;
import X.C1FXM;
import X.C1FXZ;
import X.InterfaceC2312511FXa;
import Y.AComparatorS72S0000000_19;
import Y.AConsumerS137S0100000_50;
import com.bytedance.android.gamecp.common.ui.popup.manager.LivePopupInfo;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LivePopupWindowManager {
    public static final Lazy<LivePopupWindowManager> LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS348S0000000_50.get$arr$(227));
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public final PriorityQueue<LivePopupInfo> LIZIZ = new PriorityQueue<>(11, new AComparatorS72S0000000_19(2));
    public final List<C1FXZ> LIZJ = new ArrayList();

    public final void LIZIZ() {
        LivePopupInfo livePopupInfoPeek = this.LIZIZ.peek();
        if (livePopupInfoPeek != null && livePopupInfoPeek.LIZLLL.c == LivePopupInfo.State.WAITING) {
            List<C1FXZ> list = this.LIZJ;
            if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    if (!((C1FXZ) it.next()).LIZJ()) {
                        return;
                    }
                }
            }
            livePopupInfoPeek.LIZ(LivePopupInfo.State.SHOWING);
        }
    }

    public final LivePopupInfo LIZ(C1FXM popup, InterfaceC2312511FXa showParams) {
        Intrinsics.checkNotNullParameter(popup, "popup");
        Intrinsics.checkNotNullParameter(showParams, "showParams");
        LivePopupInfo livePopupInfo = new LivePopupInfo(popup, showParams);
        if (popup.LIZIZ == 10) {
            LivePopupInfo livePopupInfoPeek = this.LIZIZ.peek();
            if (livePopupInfoPeek != null) {
                livePopupInfoPeek.LIZ(LivePopupInfo.State.DISMISSED);
            }
            AnonymousClass1208.LIZ(livePopupInfo.LIZLLL.subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS522S0200000_50(livePopupInfo, this, 11), 1)), this.LIZ);
            livePopupInfo.LIZ(LivePopupInfo.State.SHOWING);
            return livePopupInfo;
        }
        this.LIZIZ.add(livePopupInfo);
        AnonymousClass1208.LIZ(livePopupInfo.LIZLLL.subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS522S0200000_50(livePopupInfo, this, 11), 1)), this.LIZ);
        LIZIZ();
        return livePopupInfo;
    }
}
