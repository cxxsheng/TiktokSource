package X;

import X.C1311930k8S;
import X.InterfaceC533980Kq9;
import Y.AConsumerS99S0100000_12;
import android.app.Activity;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.ForegroundActivityMonitor;
import com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0k8S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311930k8S extends AbstractC533990KqA implements StatefulMethod {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
        final boolean z;
        InterfaceC534000KqB params = (InterfaceC534000KqB) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        final String uid = params.getUid();
        final String secUid = params.getSecUid();
        if (params.getMinorSubscribeStatus().intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        Activity activityLIZIZ = ForegroundActivityMonitor.LIZIZ();
        if (activityLIZIZ != null) {
            String str = params.getExtra().get("enter_from");
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = params.getExtra().get("enter_method");
            if (str3 == null) {
                str3 = "";
            }
            String str4 = params.getExtra().get("request_id");
            if (str4 != null) {
                str2 = str4;
            }
            final HashMap map = new HashMap(params.getExtra());
            C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
            if (c1305620jyH.hasLogin()) {
                LIZJ(uid, secUid, z, map, callback);
                return;
            }
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("impr_id", str2);
            c0vss.LIZ.putString("log_pb", C1972707hK.LIZ.LJFF(str2));
            c1305620jyH.showLogin(activityLIZIZ, str, str3, c0vss.LIZ, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.teen.xbridge.bridge.TeenSubscribeUserBridge$handle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C1311930k8S c1311930k8S = this.this$0;
                    String str5 = uid;
                    String str6 = secUid;
                    boolean z2 = z;
                    HashMap<String, String> map2 = map;
                    CompletionBlock<InterfaceC533980Kq9> completionBlock = callback;
                    c1311930k8S.getClass();
                    C1311930k8S.LIZJ(str5, str6, z2, map2, completionBlock);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static void LIZJ(String str, String str2, boolean z, HashMap map, CompletionBlock completionBlock) {
        ITeenProfileService iTeenProfileService = (ITeenProfileService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenProfileService.class));
        if (iTeenProfileService != null) {
            iTeenProfileService.LJ(str, str2, z, map, new AConsumerS99S0100000_12(completionBlock, 103), new AConsumerS99S0100000_12(completionBlock, 104));
        }
    }
}
