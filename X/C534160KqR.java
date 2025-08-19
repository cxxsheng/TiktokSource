package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.tools.external.forward.jsb.StudioPreloadResourceMethod$handle$1;
import defpackage.r1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0KqR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534160KqR extends r1 {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC534170KqS params = (InterfaceC534170KqS) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        if (params.getUrl().length() == 0 || params.getCacheKey().length() == 0) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new StudioPreloadResourceMethod$handle$1(params, callback, this, null), 2, null);
        }
    }

    public static void LIZJ(int i, int i2, int i3, String str, String str2, String str3, String str4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_success", i);
        eventMapBuilderNewBuilder.appendParam("uri", str4);
        eventMapBuilderNewBuilder.appendParam("error_code", str);
        eventMapBuilderNewBuilder.appendParam("duration", i2);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("shoot_way", str2);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        eventMapBuilderNewBuilder.appendParam("has_cache", i3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("acc_composer_preload_resource", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tools.external.forward.jsb.StudioPreloadResourceMethod", "com.ss.android.ugc.aweme.tools.external.forward.jsb.StudioPreloadResourceMethod", "mobDownload", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }
}
