package X;

import com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider;
import com.bytedance.android.live.base.IService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.Gson;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0nAV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1428520nAV extends IService, InterfaceC1610706Cg {
    void P(DataCenter dataCenter);

    void t1(Gson gson, DataCenter dataCenter, Function1<? super BaseDataObsProvider<?>, ? extends Disposable> function1);

    void x0(Gson gson, Function1<? super BaseDataObsProvider<?>, ? extends Disposable> function1);
}
