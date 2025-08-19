package X;

import com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.Gson;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nBB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428940nBB {
    public final Function2<C1428940nBB, BaseDataObsProvider<?>, Disposable> LIZ;
    public final Map<String, Disposable> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1428940nBB(Gson gson, DataCenter dataCenter, Function2<? super C1428940nBB, ? super BaseDataObsProvider<?>, ? extends Disposable> register) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(register, "register");
        this.LIZ = register;
        this.LIZIZ = new LinkedHashMap();
    }
}
