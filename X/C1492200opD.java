package X;

import Y.AConsumerS118S0100000_31;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.im.share.bullet.IIMBulletApi;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS254S0300000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0opD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1492200opD extends AbstractC1492170opA implements StatefulMethod {
    public long d;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC1492190opC params = (InterfaceC1492190opC) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        this.d = System.currentTimeMillis();
        int iIntValue = params.getMsgType().intValue();
        int iIntValue2 = params.getAweType().intValue();
        IIMBulletApi.LIZ.getClass();
        IIMBulletApi.Companion.LIZIZ.getValue().fetchBulletContent(new C967160bAN(iIntValue, iIntValue2, params.getParams())).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS118S0100000_31((Function1) new ALambdaS254S0300000_31(callback, (CompletionBlock<InterfaceC1491710ooQ>) this, (C1492200opD) params, (InterfaceC1492190opC) 29), 21), new AConsumerS118S0100000_31((Function1) new ALambdaS254S0300000_31(callback, (CompletionBlock<InterfaceC1491710ooQ>) this, (C1492200opD) params, (InterfaceC1492190opC) 30), 21));
    }
}
