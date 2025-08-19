package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.qrcode.data.HandleSuccessEvent;
import com.ss.android.ugc.aweme.qrcode.handler.ScanFrom;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.15ux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20714815ux extends AbstractC2360531HLs {
    public final boolean LIZ;
    public final String LIZIZ = "LoginFromAlbumStrategy";

    @Override // X.C1HM1
    public final String LIZ() {
        return this.LIZIZ;
    }

    public C20714815ux(boolean z) {
        this.LIZ = z;
    }

    @Override // X.AbstractC2360531HLs
    public final void LIZIZ(C20714915uy data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (LIZJ(data.LIZ, data.LIZIZ, data.LIZJ)) {
            data.LJFF = true;
            data.LJ = "LoginFromAlbumStrategy";
            EventBus.getDefault().post(new HandleSuccessEvent(1, 0, null, 6, null));
        }
    }

    public final boolean LIZJ(String str, int i, ScanFrom scanFrom) {
        Intrinsics.checkNotNullParameter(scanFrom, "scanFrom");
        if (str != null && str.length() != 0 && (!false) && str != null) {
            try {
                String path = Uri.parse(str).getPath();
                if (path == null) {
                    path = "";
                }
                if (scanFrom == ScanFrom.SCAN_ALBUM || scanFrom == ScanFrom.SCAN_COLD_START) {
                    String[] strArr = C3279018w.LIZ;
                    try {
                        String[] strArr2 = (String[]) SettingsManager.getInstance().getValueSafely("scan_to_login_block_path_list", String[].class, strArr);
                        if (strArr2 != null) {
                            strArr = strArr2;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.ab.log52", "gva", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    for (String str2 : strArr) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) str2, false, 2, (Object) null)) {
                            if (!this.LIZ) {
                                C2077007y9.LIZ(0L, AFLambdaS300S0000000_4.get$arr$(852));
                            }
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_method", scanFrom.getSourceType());
                            eventMapBuilderNewBuilder.appendParam("qr_code_type", i);
                            eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, "album_login_prohibited");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("qr_code_scan_rejected", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.qrcode.preprocess.LoginFromAlbumStrategy", "com.ss.android.ugc.aweme.qrcode.preprocess.LoginFromAlbumStrategy", "isIntercept", "(Ljava/lang/String;ILcom/ss/android/ugc/aweme/qrcode/handler/ScanFrom;I)Z", "0");
                            return true;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.pre14.log57", "isint", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }
}
