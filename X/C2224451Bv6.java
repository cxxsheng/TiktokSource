package X;

import android.util.Log;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsTwinApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.file.FileService;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ReadFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ReadFileEntity$Result;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1Bv6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2224451Bv6 extends AbstractC2224441Bv5 {
    public final ApiCallbackData LIZ(ReadFileEntity$Result readFileEntity$Result) throws JSONException {
        Object data = readFileEntity$Result.getData();
        if (data instanceof String) {
            C2224461Bv7 c2224461Bv7 = new C2224461Bv7();
            c2224461Bv7.LIZ.put("data", data);
            return buildOkResult(c2224461Bv7.LIZ);
        }
        if (data instanceof byte[]) {
            C2224461Bv7 c2224461Bv72 = new C2224461Bv7();
            c2224461Bv72.LIZ.put("__nativeBuffers__", ArrayBufferUtil.fillDataInArrayBuffer((byte[]) data));
            return buildOkResult(c2224461Bv72.LIZ);
        }
        throw new RuntimeException("unsupported result data type");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2224451Bv6(final IApiRuntime sandboxAppApiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsTwinApiHandler(sandboxAppApiRuntime, apiInfoEntity) { // from class: X.1Bv5
            public final BdpAppContext LIZ;

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
            public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
                ApiCallbackData apiCallbackDataBuildInternalError;
                C2224431Bv4 c2224431Bv4 = new C2224431Bv4(apiInvokeInfo);
                ApiCallbackData apiCallbackData = c2224431Bv4.LIZ;
                if (apiCallbackData != null) {
                    return apiCallbackData;
                }
                C2224451Bv6 c2224451Bv6 = (C2224451Bv6) this;
                Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
                try {
                    FileService fileService = (FileService) c2224451Bv6.LIZ.getService(FileService.class);
                    String str = c2224431Bv4.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
                    String str2 = c2224431Bv4.LIZJ;
                    Integer num = c2224431Bv4.LIZLLL;
                    Intrinsics.checkNotNullExpressionValue(num, "paramParser.position");
                    ReadFileEntity$Result file = fileService.readFile(new ReadFileEntity$Request(str, str2, num.intValue(), c2224431Bv4.LJ));
                    int i = C2224281Bup.LIZ[file.type.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        Throwable throwable = file.getThrowable();
                                        if (throwable == null || (apiCallbackDataBuildInternalError = c2224451Bv6.buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                            return c2224451Bv6.buildInternalError("operation fail");
                                        }
                                        return apiCallbackDataBuildInternalError;
                                    }
                                    ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(c2224451Bv6.getApiName(), String.format("the value of '%s' is out of range", file.getErrParam()), 20000, 99, "D").build();
                                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "{\n                    bu…rParam)\n                }");
                                    return apiCallbackDataBuild;
                                }
                                ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(c2224451Bv6.getApiName(), String.format("operation not permitted, %s%s", c2224451Bv6.getApiName(), C400180Ffp.LIZ(c2224431Bv4.LIZIZ)), 21102, 2, "D").build();
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "{\n                    bu…ePath))\n                }");
                                return apiCallbackDataBuild2;
                            }
                            ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(c2224451Bv6.getApiName(), String.format("no such file or directory, %s%s", c2224451Bv6.getApiName(), C400180Ffp.LIZ(c2224431Bv4.LIZIZ)), 21103, 3, "D").build();
                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "{\n                    bu…ePath))\n                }");
                            return apiCallbackDataBuild3;
                        }
                        ApiCallbackData apiCallbackDataBuild4 = ApiCallbackData.Builder.createFail(c2224451Bv6.getApiName(), String.format("permission denied, %s%s", c2224451Bv6.getApiName(), C400180Ffp.LIZ(c2224431Bv4.LIZIZ)), 21101, 1, "D").build();
                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild4, "{\n                    bu…ePath))\n                }");
                        return apiCallbackDataBuild4;
                    }
                    return c2224451Bv6.LIZ(file);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.cp.im.ha.fil.fil20.rea40", "hapi", "java/lang/Throwable", ProfileManager.VERSION);
                    ApiCallbackData apiCallbackDataBuild5 = ApiCallbackData.Builder.createFail(c2224451Bv6.getApiName(), String.format("oom, error = '%s'", Log.getStackTraceString(th)), 21104, 4, "U").build();
                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild5, "buildOom(Log.getStackTraceString(e))");
                    return apiCallbackDataBuild5;
                }
            }

            {
                super(sandboxAppApiRuntime, apiInfoEntity);
                this.LIZ = sandboxAppApiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
