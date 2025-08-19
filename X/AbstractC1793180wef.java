package X;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.media.RecorderService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.AudioRecorderConfig;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0wef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1793180wef extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(final ApiInvokeInfo apiInvokeInfo) {
        C1793190weg c1793190weg = new C1793190weg(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1793190weg.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C1793240wel c1793240wel = (C1793240wel) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        RecorderService recorderService = (RecorderService) c1793240wel.LIZ.getService(RecorderService.class);
        recorderService.registerRecorderCallback(new RecorderService.Callback() { // from class: X.0wee
            @Override // com.bytedance.bdp.appbase.service.protocol.media.RecorderService.Callback
            public final void onFrameRecorded(byte[] bArr, boolean z) {
                IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
                ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
                IApiRuntimeBase currentApiRuntime = c1793240wel.getCurrentApiRuntime();
                C1793280wep c1793280wep = new C1793280wep();
                c1793280wep.LIZ.put("state", "frameRecorded");
                c1793280wep.LIZ.put("frameBuffer", Base64.encodeToString(bArr, 0));
                c1793280wep.LIZ.put("isLastFrame", Boolean.valueOf(z));
                apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onRecorderStateChange", new BdpCpApiInvokeParam(c1793280wep.LIZ)).build());
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.media.RecorderService.Callback
            public final void onRecorderStateChange(String state, String args) {
                String strValueOf;
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(args, "args");
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(c1793240wel.LIZIZ, "onRecorderStateChange state = ", state, " , args = ", args);
                }
                C1793240wel c1793240wel2 = c1793240wel;
                ApiInvokeInfo apiInvokeInfo2 = apiInvokeInfo;
                c1793240wel2.getClass();
                C1793280wep c1793280wep = new C1793280wep();
                c1793280wep.LIZ.put("state", state);
                if (Intrinsics.areEqual(state, "stop")) {
                    JSONObject jSONObject = new JSONObject(args);
                    String filePath = jSONObject.optString("successFile");
                    long jOptLong = jSONObject.optLong("duration");
                    long jOptLong2 = jSONObject.optLong("fileSize");
                    PathService pathService = (PathService) c1793240wel2.LIZ.getService(PathService.class);
                    Intrinsics.checkNotNullExpressionValue(filePath, "filePath");
                    c1793280wep.LIZ.put("tempFilePath", pathService.toSchemePath(filePath));
                    c1793280wep.LIZ.put("duration", Long.valueOf(jOptLong));
                    c1793280wep.LIZ.put("fileSize", Long.valueOf(jOptLong2));
                } else if (Intrinsics.areEqual(state, "error")) {
                    if (TextUtils.isEmpty(args)) {
                        strValueOf = "";
                    } else {
                        strValueOf = String.valueOf(args);
                    }
                    c1793280wep.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, strValueOf);
                }
                BdpCpApiInvokeParam bdpCpApiInvokeParam = new BdpCpApiInvokeParam(c1793280wep.LIZ);
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(c1793240wel2.LIZIZ, "setState ", bdpCpApiInvokeParam);
                }
                apiInvokeInfo2.getApiRuntime().handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(c1793240wel2.getCurrentApiRuntime(), "onRecorderStateChange", bdpCpApiInvokeParam).build());
            }
        });
        try {
            if (Intrinsics.areEqual("start", c1793190weg.LIZIZ)) {
                long jIntValue = c1793190weg.LIZJ.intValue();
                Integer num = c1793190weg.LIZLLL;
                Intrinsics.checkNotNullExpressionValue(num, "paramParser.sampleRate");
                int iIntValue = num.intValue();
                Integer num2 = c1793190weg.LJ;
                Intrinsics.checkNotNullExpressionValue(num2, "paramParser.encodeBitRate");
                int iIntValue2 = num2.intValue();
                short sIntValue = (short) c1793190weg.LJFF.intValue();
                String str = c1793190weg.LJI;
                if (str == null) {
                    str = "aac";
                }
                Integer num3 = c1793190weg.LJII;
                Intrinsics.checkNotNullExpressionValue(num3, "paramParser.frameSize");
                recorderService.operateRecorder(RecorderService.Companion.getCOMMAND_START(), new AudioRecorderConfig(jIntValue, iIntValue, iIntValue2, sIntValue, str, num3.intValue()));
            } else {
                String str2 = c1793190weg.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.operationType");
                if (StringsKt__StringsJVMKt.endsWith$default(str2, "pause", false, 2, null)) {
                    recorderService.operateRecorder(RecorderService.Companion.getCOMMAND_PAUSE(), null);
                } else {
                    String str3 = c1793190weg.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(str3, "paramParser.operationType");
                    if (StringsKt__StringsJVMKt.endsWith$default(str3, "resume", false, 2, null)) {
                        recorderService.operateRecorder(RecorderService.Companion.getCOMMAND_RESUME(), null);
                    } else {
                        String str4 = c1793190weg.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(str4, "paramParser.operationType");
                        if (StringsKt__StringsJVMKt.endsWith$default(str4, "stop", false, 2, null)) {
                            recorderService.operateRecorder(RecorderService.Companion.getCOMMAND_STOP(), null);
                        } else {
                            c1793240wel.callbackData(ApiCallbackData.Builder.createFail(c1793240wel.getApiName(), "Unknown command", 20000, 99, "D").build());
                            return;
                        }
                    }
                }
            }
            c1793240wel.callbackOk();
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.med.rec1.ope133", "hapi", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            c1793240wel.callbackNativeException(e);
        }
    }

    public AbstractC1793180wef(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
