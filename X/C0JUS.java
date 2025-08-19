package X;

import android.app.Activity;
import com.bytedance.bdp.appbase.base.event.BdpAppEventHelper;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.cpapi.impl.helper.HandleMediaApiHelper;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapp.process.bdpipc.BdpHostSupportService;
import com.tt.miniapphost.EventHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS632S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JUS, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0JUS extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) throws JSONException {
        int iIntValue;
        int iIntValue2;
        int i;
        final C0JUU c0juu = new C0JUU(apiInvokeInfo);
        final C0JUT c0jut = (C0JUT) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (!((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).supportAwemeCamera()) {
            c0jut.callbackFeatureNotSupport();
            return;
        }
        Activity currentActivity = c0jut.LIZ.getCurrentActivity();
        if (currentActivity == null) {
            c0jut.callbackInternalError("activity is null");
            return;
        }
        EventHelper.mpVideoEffectShootStart(c0jut.LIZ);
        BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
        String appId = c0jut.LIZ.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        HashMap<String, String> map = new HashMap<>();
        C0JUT.LIZ(map, BdpAppEventHelper.getCommonParamsJSON(c0jut.LIZ.getAppInfo()));
        C0JUT.LIZ(map, BdpAppEventHelper.getNetworkCommonParams());
        BdpAwemeService.AwemeCameraRequest awemeCameraRequest = new BdpAwemeService.AwemeCameraRequest();
        Integer num = c0juu.LJ;
        if (num == null) {
            iIntValue = awemeCameraRequest.maxVideoDuration;
        } else {
            iIntValue = num.intValue();
        }
        awemeCameraRequest.maxVideoDuration = iIntValue;
        Integer num2 = c0juu.LJFF;
        if (num2 == null) {
            iIntValue2 = awemeCameraRequest.minVideoDuration;
        } else {
            iIntValue2 = num2.intValue();
        }
        awemeCameraRequest.minVideoDuration = iIntValue2;
        JSONArray jSONArray = c0juu.LIZJ;
        if (jSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                Object obj = jSONArray.get(i2);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                arrayList.add(obj);
            }
            awemeCameraRequest.enableImage = arrayList.contains("image");
            awemeCameraRequest.enableVideo = arrayList.contains(UGCMonitor.TYPE_VIDEO);
        }
        String str = c0juu.LIZ;
        if (str == null) {
            str = awemeCameraRequest.cameraPosition;
        }
        awemeCameraRequest.cameraPosition = str;
        String strSubstring = c0juu.LIZIZ;
        if (strSubstring == null) {
            strSubstring = awemeCameraRequest.finishButtonText;
        }
        Intrinsics.checkNotNullExpressionValue(strSubstring, "paramParser.finishButtonText ?: finishButtonText");
        if (strSubstring.length() > 10) {
            char[] charArray = strSubstring.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            int length2 = charArray.length;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                int i6 = i4 + 1;
                if (CharacterUtils.isChinese(charArray[i3])) {
                    i = 2;
                } else {
                    i = 1;
                }
                i5 += i;
                if (i5 > 20) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("the given text is too long. use sub string of 0 to ");
                    sb.append(i4);
                    BdpLogger.i("InvokeAwemeCameraContainerApiHandler", StringBuilderCache.release(sb));
                    strSubstring = strSubstring.substring(0, i4 - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    break;
                }
                i3++;
                i4 = i6;
            }
        }
        awemeCameraRequest.finishButtonText = strSubstring;
        bdpAwemeService.openAwemeCamera(currentActivity, appId, map, awemeCameraRequest, new BdpAwemeService.AwemeCameraCallback() { // from class: X.0JUQ
            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService.AwemeCameraCallback
            public final void onCancel() {
                BdpLogger.i("InvokeAwemeCameraContainerApiHandler", "onCancel");
                EventHelper.mpVideoEffectShootResult(c0jut.LIZ, "cancel");
                C0JUT c0jut2 = c0jut;
                c0jut2.callbackData(ApiCallbackData.Builder.createFail(c0jut2.getApiName(), "user cancel", 10502, 95, "U").build());
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService.AwemeCameraCallback
            public final void onError(String msg, int i7) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onError: msg: ");
                sb2.append(msg);
                sb2.append(", code: ");
                sb2.append(i7);
                BdpLogger.i("InvokeAwemeCameraContainerApiHandler", StringBuilderCache.release(sb2));
                EventHelper.mpVideoEffectShootResult(c0jut.LIZ, "fail");
                C0JUT c0jut2 = c0jut;
                c0jut2.callbackData(ApiCallbackData.Builder.createFail(c0jut2.getApiName(), String.format("custom error, msg: %s, code: %s", msg, String.valueOf(i7)), 0, 3, "F").build());
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService.AwemeCameraCallback
            public final void onSuccess(String filePath, Boolean bool) throws JSONException {
                boolean zBooleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onSuccess, filePath: ");
                sb2.append(filePath);
                sb2.append(", isImage: ");
                sb2.append(zBooleanValue);
                BdpLogger.i("InvokeAwemeCameraContainerApiHandler", StringBuilderCache.release(sb2));
                EventHelper.mpVideoEffectShootResult(c0jut.LIZ, "success");
                File file = new File(filePath);
                if (!file.exists()) {
                    BdpLogger.e("InvokeAwemeCameraContainerApiHandler", "capture success but file not exists");
                    c0jut.callbackInternalError("file not exists");
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                PathService pathService = (PathService) c0jut.LIZ.getService(PathService.class);
                File currentContextTempDir = pathService.getCurrentContextTempDir();
                if (zBooleanValue) {
                    HandleMediaApiHelper.Companion companion = HandleMediaApiHelper.Companion;
                    BdpAppContext context = c0jut.LIZ;
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    boolean zAreEqual = Intrinsics.areEqual(c0juu.LIZLLL, "original");
                    companion.getClass();
                    File fileLIZIZ = HandleMediaApiHelper.Companion.LIZIZ(context, file, currentContextTempDir, zAreEqual);
                    String path = fileLIZIZ.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "toFile.path");
                    jSONObject.put("tempFilePath", pathService.toSchemePath(path));
                    jSONObject.put("size", IOUtils.getFileSize(fileLIZIZ));
                    jSONObject.put("mediaType", "image");
                } else {
                    HandleMediaApiHelper.Companion companion2 = HandleMediaApiHelper.Companion;
                    ALambdaS632S0200000_11 aLambdaS632S0200000_11 = new ALambdaS632S0200000_11(jSONObject, pathService, 3);
                    companion2.getClass();
                    HandleMediaApiHelper.Companion.LIZLLL(filePath, currentContextTempDir, aLambdaS632S0200000_11);
                }
                C0JUT c0jut2 = c0jut;
                C0JUR c0jur = new C0JUR();
                c0jur.LIZ.put("tempFile", jSONObject);
                c0jut2.callbackOk(c0jur.LIZ);
            }
        });
    }

    public C0JUS(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
