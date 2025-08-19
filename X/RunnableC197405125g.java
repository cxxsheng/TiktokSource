package X;

import Y.AConsumerS126S0100000_39;
import Y.AFunctionS471S0100000_39;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.gamecp.cloudgame_impl.api.BootConfigResponse;
import com.bytedance.gamecp.cloudgame_impl.api.CgUserTypeV2;
import com.bytedance.gamecp.cloudgame_impl.api.LiveCloudGameApi;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.PerConfigProvider;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.utils.CloudGameContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.125g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class RunnableC197405125g implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PerConfigProvider a;

    public RunnableC197405125g(PerConfigProvider perConfigProvider) {
        this.a = perConfigProvider;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strLJIIIZ;
        String strLJJJJZI;
        String strSubstringAfter$default;
        String str;
        String initLogId;
        String value;
        CGRuntimeProvider cGRuntimeProvider;
        CloudGameInternalDataProvider cloudGameInternalDataProvider;
        BootConfigResponse bootConfigResponse;
        CGCoreProvider cGCoreProvider;
        IXPlayApiForLive iXPlayApiForLive;
        IXPlayApiForLive.CloudGameState cloudGameState;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        CGCoreProvider cGCoreProvider2;
        IXPlayApiForLive iXPlayApiForLive2;
        PerConfigProvider perConfigProvider = this.a;
        C19758012Bz c19758012Bz = perConfigProvider.a;
        String str2 = null;
        if (c19758012Bz != null && (cGCoreProvider2 = (CGCoreProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive2 = cGCoreProvider2.c) != null) {
            strLJIIIZ = iXPlayApiForLive2.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        C19758012Bz c19758012Bz2 = perConfigProvider.a;
        if (c19758012Bz2 != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz2.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null) {
            strLJJJJZI = cGRuntimeContextProvider.LJJJJZI();
        } else {
            strLJJJJZI = null;
        }
        String strLIZLLL = CloudGameContext.LIZLLL(strLJJJJZI);
        if (strLJJJJZI == null || (strSubstringAfter$default = StringsKt__StringsKt.substringAfter$default(strLJJJJZI, "###", (String) null, 2, (Object) null)) == null) {
            strSubstringAfter$default = "";
        }
        String deviceId = HostProxy.getHostService().getHostContext().getDeviceId();
        C19758012Bz c19758012Bz3 = perConfigProvider.a;
        if (c19758012Bz3 != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz3.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive = cGCoreProvider.c) != null && (cloudGameState = iXPlayApiForLive.getCloudGameState()) != null) {
            str2 = cloudGameState.LJIIIIZZ;
            str = cloudGameState.LJII;
            initLogId = cloudGameState.getInitLogId();
        } else {
            str = null;
            initLogId = null;
        }
        C19758012Bz c19758012Bz4 = perConfigProvider.a;
        if (c19758012Bz4 == null || (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz4.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) == null || (cloudGameInternalDataProvider = (CloudGameInternalDataProvider) AnonymousClass1263.LIZ(cGRuntimeProvider.LJJIJL(), CloudGameInternalDataProvider.class)) == null || (bootConfigResponse = cloudGameInternalDataProvider.c) == null || (value = bootConfigResponse.s) == null) {
            value = CgUserTypeV2.NORMAL.getValue();
        }
        Observable<R> map = ((LiveCloudGameApi) C12CK.LIZ().LIZIZ(LiveCloudGameApi.class)).getPeakStatus("https://cgp.snssdk.com/queue/peak/query", strLJIIIZ, strLIZLLL, strSubstringAfter$default, deviceId, perConfigProvider.e, str2, str, value, initLogId).map(new AFunctionS471S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(176), 16));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        AnonymousClass1208.LIZ(AnonymousClass1208.LIZIZ(map).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(perConfigProvider, 416), 113), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(perConfigProvider, 417), 113)), perConfigProvider.b);
    }
}
