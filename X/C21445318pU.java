package X;

import android.os.Build;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.shortvideo.UploadVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.upload.BDUploaderAddDeviceInfoSwitch;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18pU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21445318pU {
    public final List<String> LIZ = new ArrayList();

    public final String LIZLLL() {
        if (((ArrayList) this.LIZ).isEmpty()) {
            return "";
        }
        Iterator<String> it = this.LIZ.iterator();
        if (it.hasNext()) {
            String next = it.next();
            while (it.hasNext()) {
                String next2 = it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(next);
                sb.append('&');
                sb.append(next2);
                next = StringBuilderCache.release(sb);
            }
            String str = next;
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("UploaderServerParam: ");
            sb2.append(str);
            C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb2));
            return str;
        }
        throw new UnsupportedOperationException("Empty collection can't be reduced.");
    }

    public final void LIZIZ() {
        String str;
        LIZJ("appid", String.valueOf(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ()));
        String deviceId = DeviceRegisterManager.getDeviceId();
        if (deviceId == null || deviceId.length() == 0) {
            deviceId = "0";
        }
        LIZJ("did", deviceId);
        LIZJ("uid", C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        LIZJ("version_code", String.valueOf(C765500Tth.LJ()));
        LIZJ("update_version_code", String.valueOf(C765500Tth.LIZLLL()));
        NetworkUtils.NetworkType networkTypeFast = NetworkUtils.getNetworkTypeFast(C2268221DjV.LIZIZ());
        Intrinsics.checkNotNullExpressionValue(networkTypeFast, "getNetworkTypeFast(...)");
        switch (C1A2X.LIZ[networkTypeFast.ordinal()]) {
            case 1:
            case 2:
                str = "null";
                break;
            case 3:
                str = "mobile";
                break;
            case 4:
                str = "2G";
                break;
            case 5:
            case 6:
            case 7:
                str = "3G";
                break;
            case 8:
                str = "4G";
                break;
            case 9:
                str = "5G";
                break;
            case 10:
            case 11:
            case 12:
                str = "wifi";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        LIZJ("net_type", str);
        if (((Boolean) BDUploaderAddDeviceInfoSwitch.LIZ.getValue()).booleanValue()) {
            String channel = DeviceRegisterManager.getChannel(C765500Tth.LIZIZ());
            Intrinsics.checkNotNullExpressionValue(channel, "getChannel(...)");
            LIZJ("channel", channel);
            String MODEL = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            LIZJ("device_type", MODEL);
        }
    }

    public final void LIZ(UploadVideoConfig videoConfig) {
        Intrinsics.checkNotNullParameter(videoConfig, "videoConfig");
        String strLJ = videoConfig.e;
        if (strLJ == null || strLJ.length() == 0) {
            strLJ = C1GAI.LJ(11);
        }
        LIZJ("Region", strLJ);
        String str = videoConfig.f;
        if (str != null && str.length() != 0) {
            LIZJ("StoreRegion", str);
        }
    }

    public final void LIZJ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        List<String> list = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append('=');
        sb.append(value);
        ((ArrayList) list).add(StringBuilderCache.release(sb));
    }
}
