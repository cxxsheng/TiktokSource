package X;

import Y.ARunnableS351S0100000_15;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.hihonor.android.magicx.media.audio.interfaces.HnAdvancedRecordClient;
import com.hihonor.android.magicx.media.audio.interfaces.HnAudioClient;
import com.hihonor.android.magicx.media.audio.interfaces.IAudioServiceCallback;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.avframework.utils.AVLog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0P8Q, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P8Q implements C0P8B, IAudioServiceCallback {
    public HnAudioClient LIZ;
    public HnAdvancedRecordClient LIZIZ;
    public final Context LIZJ;
    public volatile boolean LIZLLL;
    public volatile boolean LJ;
    public volatile boolean LJFF;
    public volatile boolean LJI;
    public final TransmitHandler LJII;

    public C0P8Q(Context context) {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "HNAudioSupportImpl_<init>_handler");
        this.LJII = transmitHandler;
        this.LIZJ = context;
    }

    public final void LIZ(boolean z) {
        this.LJI = z;
        if (this.LIZLLL && this.LJ) {
            HnAdvancedRecordClient hnAdvancedRecordClient = this.LIZIZ;
            if (hnAdvancedRecordClient == null) {
                AVLog.iow("HNAudioSupportImpl", "advancedRecordClient create failed");
                return;
            }
            if (z) {
                if (hnAdvancedRecordClient.enableAdvancedRecord(this.LIZJ)) {
                    this.LJFF = true;
                    AVLog.ioi("HNAudioSupportImpl", "call enableAdvanceRecording success");
                } else {
                    AVLog.iow("HNAudioSupportImpl", "call enableAdvanceRecording failed");
                }
            } else if (hnAdvancedRecordClient.disableAdvancedRecord(this.LIZJ)) {
                this.LJFF = false;
                AVLog.ioi("HNAudioSupportImpl", "call disableAdvancedRecord success");
            } else {
                AVLog.iow("HNAudioSupportImpl", "call disableAdvancedRecord failed");
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("vendor", C0P8Q.class.getSimpleName());
                jSONObject.put("enable", this.LJFF);
                AVLog.onLiveCoreAPI("enableAdvanceRecording", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.au.ven.HNAudioSupportImpl", "enableAdvanceRecording", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        AVLog.iow("HNAudioSupportImpl", "isAudiokitBindSuccess or isSupportAdvanceRecording is false");
    }

    @Override // com.hihonor.android.magicx.media.audio.interfaces.IAudioServiceCallback
    public final void onResult(int i) {
        List<Integer> supportedServices;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResult: ");
        sb.append(i);
        AVLog.ioi("HNAudioSupportImpl", StringBuilderCache.release(sb));
        if (i != -2) {
            if (i != 0) {
                if (i != 2) {
                    switch (i) {
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            break;
                        default:
                            switch (i) {
                                case Constants.ASSEMBLE_PUSH_RETRY_INTERVAL /* 2000 */:
                                    this.LJ = true;
                                    this.LJII.postDelayed(new ARunnableS351S0100000_15(this, 14), 1000L);
                                    break;
                                case 2001:
                                case 2002:
                                    this.LJ = false;
                                    break;
                            }
                    }
                    return;
                }
            } else {
                this.LIZLLL = true;
                HnAudioClient hnAudioClient = this.LIZ;
                if (hnAudioClient != null && (supportedServices = hnAudioClient.getSupportedServices()) != null && !supportedServices.isEmpty()) {
                    Iterator<Integer> it = supportedServices.iterator();
                    while (it.hasNext() && it.next().intValue() != HnAudioClient.ServiceType.HNAUDIO_SERVICE_ADVANCEDRECORD.getServiceType()) {
                    }
                }
                HnAudioClient hnAudioClient2 = this.LIZ;
                if (hnAudioClient2 == null || this.LIZIZ != null) {
                    return;
                }
                this.LIZIZ = (HnAdvancedRecordClient) hnAudioClient2.createService(HnAudioClient.ServiceType.HNAUDIO_SERVICE_ADVANCEDRECORD);
                return;
            }
        }
        this.LIZLLL = false;
        this.LJ = false;
    }
}
