package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ozw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1498850ozw extends AbstractC1498870ozy {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC1498860ozx params = (InterfaceC1498860ozx) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!params.getAllow()) {
            Context context = (Context) provideContext(Context.class);
            XBridgeMethodHelper.INSTANCE.getClass();
            Activity activityLIZ = XBridgeMethodHelper.LIZ(context);
            if (activityLIZ == null) {
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context can not convert to activity", null, 4, null);
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(activityLIZ.getWindow(), 8192);
        }
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1498880ozz.class)), null, 2, null);
    }
}
