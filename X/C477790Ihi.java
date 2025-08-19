package X;

import com.bytedance.bdp.app.miniapp.business.regulus.IRegulusApiService;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ihi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477790Ihi extends AbsAsyncApiHandler {
    public final String LIZ;

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("param ");
        sb.append(str);
        sb.append(" is required");
        callbackFail(StringBuilderCache.release(sb), 20000, 99, "D");
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Object param = apiInvokeInfo.getParam("mpId", String.class);
        if (param instanceof String) {
            String str = (String) param;
            Object param2 = apiInvokeInfo.getParam("pageUrl", String.class);
            if (param2 instanceof String) {
                String str2 = (String) param2;
                Object param3 = apiInvokeInfo.getParam("maxQuality", Float.TYPE);
                if (param3 instanceof Float) {
                    Float f = (Float) param3;
                    if (!Intrinsics.areEqual(f, 360.0f) && !Intrinsics.areEqual(f, 480.0f)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("invalid param ");
                        sb.append("maxQuality");
                        sb.append(' ');
                        sb.append("must be 360 or 480");
                        callbackFail(StringBuilderCache.release(sb), 21100, 1, "D");
                        return;
                    }
                    ((IRegulusApiService) BdpManager.getInst().getService(IRegulusApiService.class)).getSnapshot(str, str2, ((Number) param3).floatValue(), new InterfaceC475130IdQ<String>() { // from class: X.0Ihj
                        @Override // X.InterfaceC475130IdQ
                        public final void LIZ(Object obj, String str3, boolean z) {
                            String str4 = (String) obj;
                            String str5 = this.LIZ.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("getSnapshot ");
                            sb2.append(z);
                            sb2.append(", result: ");
                            sb2.append(str4);
                            sb2.append(", error: ");
                            sb2.append(str3);
                            BdpLogger.d(str5, StringBuilderCache.release(sb2));
                            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                            sandboxJsonObject.put("imagePath", str4);
                            sandboxJsonObject.put("success", Boolean.valueOf(z));
                            sandboxJsonObject.put("error", str3);
                            this.LIZ.callbackOk(sandboxJsonObject);
                        }
                    });
                    return;
                }
                LIZ("maxQuality");
                return;
            }
            LIZ("pageUrl");
            return;
        }
        LIZ("mpId");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C477790Ihi(IApiRuntimeBase sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZ = "RegulusAPI-GetSnapshotApiHandler";
    }
}
