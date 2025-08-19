package Y;

import X.C11UZ;
import X.C1295930jie;
import X.C19857512fy;
import X.C19857612fz;
import X.C19876712j4;
import X.C813700VpF;
import X.C898540Z6r;
import X.C997103oM;
import X.InterfaceC1167540gNZ;
import X.InterfaceC1201120hFj;
import X.InterfaceC1331780keT;
import X.InterfaceC19877412jB;
import android.os.SystemClock;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.ttnet.TTMultiNetwork;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.ugc.aweme.api.ICJApiService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.cjpay.CJApiServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.SwitchNetTask;
import com.ss.android.ugc.aweme.qrcode.presenter.ScanSuccessObj;
import com.ss.android.ugc.aweme.sdk.bean.WalletResponse;
import com.ss.android.ugc.aweme.setting.ab.SwitchNetPreciseExp;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AContinuationS684S0100000_39 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task<SsResponse> task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            default:
                return null;
        }
    }

    public AContinuationS684S0100000_39(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$3(AContinuationS684S0100000_39 aContinuationS684S0100000_39, Task task) {
        if (!task.isFaulted() && !task.isCancelled()) {
            WalletResponse walletResponse = (WalletResponse) task.getResult();
            C19857612fz c19857612fz = (C19857612fz) aContinuationS684S0100000_39.l0;
            C19857512fy c19857512fy = walletResponse.a;
            c19857612fz.LIZ = c19857512fy;
            return Long.valueOf(c19857512fy.LIZIZ);
        }
        return -1L;
    }

    public static final Object then$1(AContinuationS684S0100000_39 aContinuationS684S0100000_39, Task task) throws InterruptedException {
        long jLongValue = ((Number) SwitchNetPreciseExp.LIZ.getValue()).longValue() - (SystemClock.uptimeMillis() - C997103oM.LIZ.LJJIFFI);
        if (jLongValue > 0) {
            Thread.sleep(jLongValue);
        }
        SwitchNetTask switchNetTask = (SwitchNetTask) aContinuationS684S0100000_39.l0;
        switchNetTask.getClass();
        if (SwitchNetTask.d == -1) {
            TTMultiNetwork.notifySwitchToMultiNetwork(true);
        }
        TTMultiNetwork.triggerSwitchingToCellular();
        switchNetTask.a = System.currentTimeMillis();
        SwitchNetTask.e = true;
        ((SwitchNetTask) aContinuationS684S0100000_39.l0).b.set(false);
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS684S0100000_39 aContinuationS684S0100000_39, Task task) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ScanSuccessObj scanSuccessObj = (ScanSuccessObj) aContinuationS684S0100000_39.l0;
        try {
            String str = scanSuccessObj.LJFF;
            if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
                jSONObject.put("scan_from", str);
            }
            String str2 = scanSuccessObj.LJ;
            if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
                jSONObject.put("scan_enter_from", str2);
            }
            jSONObject.put("scan_time", System.currentTimeMillis() / 1000);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.pre.QRCodeScanPresenterV2$onScanSuccess$6", "the2", "java/lang/Exception", ProfileManager.VERSION);
        }
        ICJApiService iCJApiServiceLJIIJ = CJApiServiceImpl.LJIIJ();
        ScanSuccessObj scanSuccessObj2 = (ScanSuccessObj) aContinuationS684S0100000_39.l0;
        iCJApiServiceLJIIJ.receiveQrCodeScanImg(scanSuccessObj2.LJIIIIZZ, scanSuccessObj2.LJIIIZ, jSONObject);
        return Unit.INSTANCE;
    }

    public static final Object then$4(AContinuationS684S0100000_39 aContinuationS684S0100000_39, Task task) throws JSONException {
        if (!task.isFaulted() && !task.isCancelled() && task.getResult() != null) {
            List<NativeDownloadModel> list = (List) task.getResult();
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            int i = 0;
            for (NativeDownloadModel nativeDownloadModel : list) {
                if (nativeDownloadModel != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", nativeDownloadModel.getId());
                    jSONObject2.put("log_extra", nativeDownloadModel.getLogExtra());
                    jSONObject2.put("open_url", nativeDownloadModel.getOpenUrl());
                    jSONObject2.put("download_url", nativeDownloadModel.getDownloadUrl());
                    jSONObject2.put(Constants.PACKAGE_NAME, nativeDownloadModel.getPackageName());
                    jSONObject2.put("app_name", nativeDownloadModel.getAppName());
                    jSONObject2.put("app_icon", nativeDownloadModel.getAppIcon());
                    jSONObject2.put("auto_open", nativeDownloadModel.getLinkMode());
                    jSONArray.put(jSONObject2);
                    i++;
                }
            }
            jSONObject.put("code", 1);
            jSONObject.put("count", i);
            jSONObject.put("data", jSONArray);
            C11UZ c11uz = (C11UZ) aContinuationS684S0100000_39.l0;
            if (c11uz != null) {
                c11uz.onRawSuccess(jSONObject);
                return null;
            }
            return null;
        }
        C11UZ c11uz2 = (C11UZ) aContinuationS684S0100000_39.l0;
        if (c11uz2 != null) {
            c11uz2.onFailed();
            return null;
        }
        return null;
    }

    public static final Object then$0(AContinuationS684S0100000_39 aContinuationS684S0100000_39, Task task) throws Exception {
        Response responseRaw;
        Response responseRaw2;
        if (!task.isCancelled()) {
            if (!task.isFaulted()) {
                SsResponse ssResponse = (SsResponse) task.getResult();
                if (!SettingsManager.getInstance().getBooleanValue("unify_retrofit_adapter_pre_processors_downgrade", false)) {
                    C19876712j4.LIZIZ(ssResponse);
                    return ssResponse.body();
                }
                Object objBody = ((SsResponse) task.getResult()).body();
                if (objBody instanceof BaseResponse) {
                    BaseResponse baseResponse = (BaseResponse) objBody;
                    if (ssResponse.raw() != null) {
                        C1295930jie.LIZ(baseResponse.status_code, ssResponse.raw().getUrl(), baseResponse.toString());
                    }
                }
                if (objBody instanceof InterfaceC1167540gNZ) {
                    Response responseRaw3 = ssResponse.raw();
                    if (responseRaw3 != null) {
                        Object extraInfo = responseRaw3.getExtraInfo();
                        if (extraInfo instanceof BaseHttpRequestInfo) {
                            ((InterfaceC1167540gNZ) objBody).setRequestInfo((BaseHttpRequestInfo) extraInfo);
                        }
                    }
                } else if ((objBody instanceof ChunkDataStream) && (responseRaw = ssResponse.raw()) != null) {
                    final Object extraInfo2 = responseRaw.getExtraInfo();
                    if (extraInfo2 instanceof BaseHttpRequestInfo) {
                        ((ChunkDataStream) objBody).LIZ(InterfaceC1167540gNZ.class, new InterfaceC1201120hFj() { // from class: X.12j8
                            @Override // X.InterfaceC1201120hFj
                            public final void LIZ(Object obj) {
                                ((InterfaceC1167540gNZ) obj).setRequestInfo((BaseHttpRequestInfo) extraInfo2);
                            }
                        });
                    }
                }
                if (objBody instanceof InterfaceC1331780keT) {
                    ((InterfaceC1331780keT) objBody).setRequestId(((C813700VpF) aContinuationS684S0100000_39.l0).LIZ(ssResponse.headers()));
                } else if (objBody instanceof ChunkDataStream) {
                    final String strLIZ = ((C813700VpF) aContinuationS684S0100000_39.l0).LIZ(ssResponse.headers());
                    ((ChunkDataStream) objBody).LIZ(InterfaceC1331780keT.class, new InterfaceC1201120hFj() { // from class: X.12jA
                        @Override // X.InterfaceC1201120hFj
                        public final void LIZ(Object obj) {
                            ((InterfaceC1331780keT) obj).setRequestId(strLIZ);
                        }
                    });
                }
                if (objBody instanceof InterfaceC19877412jB) {
                    Response responseRaw4 = ssResponse.raw();
                    if (responseRaw4 != null) {
                        ((InterfaceC19877412jB) objBody).LJIJJLI(new C898540Z6r(responseRaw4.getUrl(), RetrofitUtils.getHeaderValueIgnoreCase(responseRaw4.getHeaders(), "X-TT-LOGID")));
                    }
                } else if ((objBody instanceof ChunkDataStream) && (responseRaw2 = ssResponse.raw()) != null) {
                    final C898540Z6r c898540Z6r = new C898540Z6r(responseRaw2.getUrl(), RetrofitUtils.getHeaderValueIgnoreCase(responseRaw2.getHeaders(), "X-TT-LOGID"));
                    ChunkDataStream chunkDataStream = (ChunkDataStream) objBody;
                    chunkDataStream.LIZ(InterfaceC19877412jB.class, new InterfaceC1201120hFj() { // from class: X.12j9
                        @Override // X.InterfaceC1201120hFj
                        public final void LIZ(Object obj) {
                            ((InterfaceC19877412jB) obj).LJIJJLI(c898540Z6r);
                        }
                    });
                    chunkDataStream.LIZLLL.LIZ = ssResponse;
                    return objBody;
                }
                return objBody;
            }
            throw task.getError();
        }
        throw new CancellationException();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$5(Y.AContinuationS684S0100000_39 r12, bolts.Task r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS684S0100000_39.then$5(Y.AContinuationS684S0100000_39, bolts.Task):java.lang.Object");
    }
}
