package X;

import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECCommentNewUploadParams;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECCommentNewUploadParamsSetting;
import com.ss.bduploader.BDImageXInfo;
import com.ss.bduploader.BDImageXUploader;
import com.ss.bduploader.BDImageXUploaderListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* renamed from: X.0KlG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C530950KlG {
    public IECSendJsEventCallBack LIZIZ;
    public long LJIIIIZZ;
    public boolean LJIIIZ;
    public List<C530930KlE> LIZ = new ArrayList();
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "";

    public static String LIZIZ() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        String deviceId = DeviceRegisterManager.getDeviceId();
        String strValueOf = String.valueOf(AppContextManager.INSTANCE.getAppId());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appid=");
        sb.append(strValueOf);
        sb.append("&did=");
        sb.append(deviceId);
        sb.append("&uid=");
        sb.append(curUserId);
        sb.append("&Region=cn&StoreRegion=cn");
        return StringBuilderCache.release(sb);
    }

    public final BDImageXUploader LIZ(final boolean z, final Function4<? super Integer, ? super Long, ? super BDImageXInfo, ? super BDImageXUploader, Unit> function4) {
        try {
            ECCommentNewUploadParams eCCommentNewUploadParams = (ECCommentNewUploadParams) ECCommentNewUploadParamsSetting.LIZIZ.getValue();
            final BDImageXUploader bDImageXUploader = new BDImageXUploader();
            bDImageXUploader.setTopAccessKey(this.LIZJ);
            bDImageXUploader.setTopSecretKey(this.LIZLLL);
            bDImageXUploader.setTopSessionToken(this.LJ);
            bDImageXUploader.setServiceID(this.LJFF);
            bDImageXUploader.setUploadDomain("imagex.bytedanceapi.com");
            bDImageXUploader.setEnableSkipMeta(true);
            bDImageXUploader.setMaxFailTime(eCCommentNewUploadParams.getMaxFailRetryTime());
            bDImageXUploader.setSliceThreshold(eCCommentNewUploadParams.getSliceThreshold());
            bDImageXUploader.setSliceSize(eCCommentNewUploadParams.getSliceSize());
            bDImageXUploader.setSocketNum(eCCommentNewUploadParams.getSliceSocketNum());
            bDImageXUploader.setNetworkType(403, 1);
            bDImageXUploader.setNetworkType(404, 0);
            bDImageXUploader.setServerParameter(LIZIZ());
            bDImageXUploader.setEnableCommitUpload(0);
            bDImageXUploader.setListener(new BDImageXUploaderListener() { // from class: X.0KlH
                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final int imageXUploadCheckNetState(int i, int i2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getImageXUploader-imageXUploadCheckNetState, errorCode: ");
                    sb.append(i);
                    sb.append(", tryCount: ");
                    sb.append(i2);
                    sb.append(", isPreHeat: ");
                    sb.append(z);
                    ALog.i("ImageXUploadTask", StringBuilderCache.release(sb));
                    return 0;
                }

                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final void onNotify(int i, long j, BDImageXInfo bDImageXInfo) {
                    function4.invoke(Integer.valueOf(i), Long.valueOf(j), bDImageXInfo, bDImageXUploader);
                }

                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final void onLog(int i, int i2, String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getImageXUploader-onLog, what: ");
                    sb.append(i);
                    sb.append(", code: ");
                    sb.append(i2);
                    sb.append(", info: ");
                    sb.append(str);
                    sb.append(", isPreHeat: ");
                    sb.append(z);
                    ALog.i("ImageXUploadTask", StringBuilderCache.release(sb));
                }
            });
            return bDImageXUploader;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.ima11", "gimxupl", "java/lang/Exception", ProfileManager.VERSION);
            ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
            ALog.e("ImageXUploadTask", e);
            return null;
        }
    }
}
