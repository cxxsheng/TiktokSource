package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21135317ga extends AbstractC667680Q0t<C21136417gl, Unit> {
    public Disposable a;
    public final /* synthetic */ InterfaceC21135417gb<Object, Object> b;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public C21135317ga(InterfaceC21135417gb<Object, Object> interfaceC21135417gb) {
        this.b = interfaceC21135417gb;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C21136417gl params = (C21136417gl) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive message");
        sb.append(params);
        ALogger.e("RpcJsBridgeImpl", StringBuilderCache.release(sb));
        this.a = this.b.invoke(params).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, params, 99), 906), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 540), 909));
    }
}
