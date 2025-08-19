package com.bytedance.android.livesdk.dislike.preload.loader.watchlater;

import X.AbstractC1891307Me;
import X.C07MS;
import X.C07NA;
import X.InterfaceC1892007Ml;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.dislike.ItemType;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LLPanelWatchLaterLoader extends AbstractC1891307Me {
    public final String LIZLLL;
    public final List<C07MS> LJ;
    public final CompositeDisposable LJFF;

    @Override // X.AbstractC1891307Me
    public final void LIZJ() {
        this.LJFF.dispose();
    }

    @Override // X.AbstractC1891307Me
    public final boolean LIZ() {
        return C07NA.LIZ.getValue().LIZ();
    }

    @Override // X.AbstractC1891307Me
    public final void LIZIZ() {
        RxUtilKt.LIZIZ(this.LIZ.LIZ().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 761), 499)), this.LJFF);
    }

    @Override // X.AbstractC1891307Me
    public final List<C07MS> LIZLLL() {
        List<C07MS> list = this.LJ;
        ArrayList arrayList = new ArrayList();
        for (C07MS c07ms : list) {
            if (c07ms.LIZ == ItemType.WATCH_LATER) {
                arrayList.add(c07ms);
            }
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LLPanelWatchLaterLoader(InterfaceC1892007Ml session) {
        super(session);
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZLLL = "LLPanelWatchLaterLoader";
        this.LJ = new ArrayList();
        this.LJFF = new CompositeDisposable();
    }
}
