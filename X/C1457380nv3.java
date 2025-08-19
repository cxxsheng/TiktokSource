package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.annie.bridge.UploadFileResultModel;
import com.bytedance.android.annie.log.LogLevel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0nv3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457380nv3 extends AbstractC1411070miM<C1295600ji7, UploadFileResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0nv5] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        boolean z;
        boolean z2;
        boolean z3;
        final C1295600ji7 params = (C1295600ji7) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context.context");
        C0KWB c0kwb = C0KWB.LIZ;
        String strLIZ = params.LIZ();
        c0kwb.getClass();
        if (!C0KWB.LJI(context2, strLIZ)) {
            UploadFileResultModel uploadFileResultModel = new UploadFileResultModel();
            uploadFileResultModel.LIZIZ(UploadFileResultModel.Code.Failed);
            uploadFileResultModel.LIZLLL("File not exists");
            finishWithResult(uploadFileResultModel);
            return;
        }
        if (C0KWB.LJ(context2, params.LIZ())) {
            final ?? r3 = new InterfaceC1457410nv6() { // from class: X.0nv5
                @Override // X.InterfaceC1457410nv6
                public final void LIZ(UploadFileResultModel result, String msg) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C1457380nv3 c1457380nv3 = this.LIZ;
                    result.LIZIZ(UploadFileResultModel.Code.Success);
                    result.LIZLLL(msg);
                    c1457380nv3.finishWithResult(result);
                }

                @Override // X.InterfaceC1457410nv6
                public final void LIZIZ(UploadFileResultModel.Code code, String msg, UploadFileResultModel uploadFileResultModel2) {
                    Intrinsics.checkNotNullParameter(code, "code");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C1457380nv3 c1457380nv3 = this.LIZ;
                    if (uploadFileResultModel2 == null) {
                        uploadFileResultModel2 = new UploadFileResultModel();
                    }
                    uploadFileResultModel2.LIZIZ(code);
                    uploadFileResultModel2.LIZLLL(msg);
                    c1457380nv3.finishWithResult(uploadFileResultModel2);
                }
            };
            if (params.LIZ().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                String strLIZ2 = params.LIZ();
                if (strLIZ2 != null && strLIZ2.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    UploadFileResultModel.Code code = UploadFileResultModel.Code.InvalidParam;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("The file path should not be empty.The key is ");
                    sb.append("filePath");
                    r3.LIZIZ(code, StringBuilderCache.release(sb), null);
                    return;
                }
                String strLIZIZ = C0KWB.LIZIZ(context2, strLIZ2);
                if (strLIZIZ != null && strLIZIZ.length() != 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    UploadFileResultModel.Code code2 = UploadFileResultModel.Code.Failed;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("File is not exist.The key is ");
                    sb2.append("filePath");
                    r3.LIZIZ(code2, StringBuilderCache.release(sb2), null);
                    return;
                }
                File file = new File(strLIZIZ);
                if (!file.exists()) {
                    UploadFileResultModel.Code code3 = UploadFileResultModel.Code.Failed;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("File is not exist.The key is ");
                    sb3.append("filePath");
                    r3.LIZIZ(code3, StringBuilderCache.release(sb3), null);
                    return;
                }
                if (!file.isFile()) {
                    UploadFileResultModel.Code code4 = UploadFileResultModel.Code.Failed;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("File is not file.The key is ");
                    sb4.append("filePath");
                    r3.LIZIZ(code4, StringBuilderCache.release(sb4), null);
                    return;
                }
                final LinkedHashMap linkedHashMapLinkedMapOf = MapsKt__MapsKt.linkedMapOf(TuplesKt.to("file", file));
                if (linkedHashMapLinkedMapOf == null) {
                    return;
                }
                TTExecutors.getNormalExecutor().execute(new Runnable() { // from class: X.0ji5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean zBooleanValue;
                        C1295520jhz c1295520jhz = C1295520jhz.LIZ;
                        Map<String, Object> mapLIZIZ = params.LIZIZ();
                        c1295520jhz.getClass();
                        LinkedHashMap linkedHashMapLIZIZ = C1295520jhz.LIZIZ(mapLIZIZ);
                        Map mapLIZ = C1295520jhz.LIZ(params.LIZLLL());
                        final InterfaceC1457410nv6 interfaceC1457410nv6 = r3;
                        C08DI c08di = new C08DI() { // from class: X.0nv4
                            @Override // X.C08DI
                            public final void LIZJ(int i, Integer num, Throwable throwable) {
                                UploadFileResultModel.Code code5;
                                Integer num2;
                                Intrinsics.checkNotNullParameter(throwable, "throwable");
                                if (throwable instanceof NetworkNotAvailabeException) {
                                    code5 = UploadFileResultModel.Code.NetworkUnreachable;
                                } else {
                                    code5 = UploadFileResultModel.Code.Failed;
                                }
                                InterfaceC1457410nv6 interfaceC1457410nv62 = interfaceC1457410nv6;
                                String message = throwable.getMessage();
                                if (message == null) {
                                    message = "";
                                }
                                UploadFileResultModel uploadFileResultModel2 = new UploadFileResultModel();
                                int iIntValue = -408;
                                if (num != null) {
                                    num2 = num;
                                } else {
                                    num2 = -408;
                                }
                                uploadFileResultModel2.LIZJ(num2);
                                uploadFileResultModel2.LIZ(Integer.valueOf(i));
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                if (num != null) {
                                    iIntValue = num.intValue();
                                }
                                linkedHashMap.put("errCode", Integer.valueOf(iIntValue));
                                String message2 = throwable.getMessage();
                                if (message2 == null) {
                                    message2 = "";
                                }
                                linkedHashMap.put("message", message2);
                                linkedHashMap.put("prompts", "");
                                uploadFileResultModel2.LJ(linkedHashMap);
                                interfaceC1457410nv62.LIZIZ(code5, message, uploadFileResultModel2);
                            }

                            @Override // X.C08DI
                            public final void LIZ(JSONObject body, LinkedHashMap<String, String> responseHeader, Integer num, int i) {
                                int iIntValue;
                                List<String> arrayList;
                                String str;
                                Intrinsics.checkNotNullParameter(body, "body");
                                Intrinsics.checkNotNullParameter(responseHeader, "responseHeader");
                                if (num == null) {
                                    iIntValue = -1;
                                } else {
                                    try {
                                        iIntValue = num.intValue();
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.ann.br.met.UploadFileMethod$handleUploadFile$1$responseCallback$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                                        interfaceC1457410nv6.LIZIZ(UploadFileResultModel.Code.Failed, "parse post response body failed", null);
                                        List<C18N8> list = C18N3.LIZ;
                                        C18N3.LIZ(new C18N5("[ReportALogMethod]", LogLevel.ERROR, th, "parse post response body failed"), true);
                                        return;
                                    }
                                }
                                GsonUtil gsonUtil = GsonUtil.LIZ;
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(body);
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "body.toString()");
                                gsonUtil.getClass();
                                C409030Fu6 c409030Fu6LIZ = ((C409040Fu7) GsonUtil.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C409040Fu7.class)).LIZ();
                                if (c409030Fu6LIZ == null || (arrayList = c409030Fu6LIZ.LIZ()) == null) {
                                    arrayList = new ArrayList<>();
                                }
                                InterfaceC1457410nv6 interfaceC1457410nv62 = interfaceC1457410nv6;
                                UploadFileResultModel uploadFileResultModel2 = new UploadFileResultModel();
                                if (!(!arrayList.isEmpty())) {
                                    str = "";
                                } else {
                                    str = arrayList.get(0);
                                }
                                uploadFileResultModel2.LJFF(str);
                                uploadFileResultModel2.LIZJ(Integer.valueOf(iIntValue));
                                uploadFileResultModel2.LIZ(Integer.valueOf(i));
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                Iterator<String> itKeys = body.keys();
                                Intrinsics.checkNotNullExpressionValue(itKeys, "body.keys()");
                                while (itKeys.hasNext()) {
                                    String key = itKeys.next();
                                    Intrinsics.checkNotNullExpressionValue(key, "key");
                                    Object obj2 = body.get(key);
                                    Intrinsics.checkNotNullExpressionValue(obj2, "body.get(key)");
                                    linkedHashMap.put(key, obj2);
                                }
                                uploadFileResultModel2.LJ(linkedHashMap);
                                interfaceC1457410nv62.LIZ(uploadFileResultModel2, "");
                            }

                            @Override // X.C08DI
                            public final void LIZIZ(JSONObject body, LinkedHashMap responseHeader, String rawResponse, Throwable throwable, Integer num, int i) {
                                Intrinsics.checkNotNullParameter(body, "body");
                                Intrinsics.checkNotNullParameter(responseHeader, "responseHeader");
                                Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
                                Intrinsics.checkNotNullParameter(throwable, "throwable");
                            }
                        };
                        String strLJ = params.LJ();
                        LinkedHashMap<String, File> linkedHashMap = linkedHashMapLinkedMapOf;
                        this.getClass();
                        C1295570ji4 c1295570ji4 = new C1295570ji4();
                        Boolean boolLIZJ = params.LIZJ();
                        if (boolLIZJ != null) {
                            zBooleanValue = boolLIZJ.booleanValue();
                        } else {
                            zBooleanValue = true;
                        }
                        C1295520jhz.LIZLLL(strLJ, linkedHashMapLIZIZ, linkedHashMap, mapLIZ, c08di, c1295570ji4, zBooleanValue);
                    }
                });
                return;
            }
            r3.LIZIZ(UploadFileResultModel.Code.InvalidParam, "filePath can not be null.", null);
            return;
        }
        UploadFileResultModel uploadFileResultModel2 = new UploadFileResultModel();
        uploadFileResultModel2.LIZIZ(UploadFileResultModel.Code.Failed);
        uploadFileResultModel2.LIZLLL("has no permission for file");
        finishWithResult(uploadFileResultModel2);
    }
}
