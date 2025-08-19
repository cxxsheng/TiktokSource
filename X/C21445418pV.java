package X;

import android.text.TextUtils;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18pV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21445418pV {
    public static String LIZ = "";
    public static final CopyOnWriteArrayList<String> LIZIZ = new CopyOnWriteArrayList<>();
    public static String LIZJ = "";

    public static String LIZIZ() {
        String str;
        String str2;
        if (!TextUtils.isEmpty(LIZ)) {
            String str3 = LIZJ;
            String strLIZ = C0FQE.LIZ();
            strLIZ.toString();
            if (Intrinsics.areEqual(str3, strLIZ)) {
                return LIZ;
            }
        }
        LIZ("appid", String.valueOf(C1740710vI2.LIZ()));
        String deviceId = DeviceRegisterManager.getDeviceId();
        if (deviceId == null || deviceId.length() == 0) {
            deviceId = "0";
        }
        LIZ("did", deviceId);
        String strLIZ2 = C0FQE.LIZ();
        strLIZ2.toString();
        LIZJ = strLIZ2;
        LIZ("uid", strLIZ2);
        LIZ("version_code", String.valueOf(C1740710vI2.LJII()));
        LIZ("update_version_code", String.valueOf(C1740710vI2.LJI()));
        NetworkUtils.NetworkType networkTypeFast = NetworkUtils.getNetworkTypeFast(C1740710vI2.LIZIZ());
        Intrinsics.checkNotNullExpressionValue(networkTypeFast, "getNetworkTypeFast(...)");
        switch (C1A2Y.LIZ[networkTypeFast.ordinal()]) {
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
        LIZ("net_type", str);
        LIZ("Region", "CN");
        CopyOnWriteArrayList<String> copyOnWriteArrayList = LIZIZ;
        if (copyOnWriteArrayList.isEmpty()) {
            str2 = "";
        } else {
            Iterator<String> it = copyOnWriteArrayList.iterator();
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
                str2 = next;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("UploaderServerParam: ");
                sb2.append(str2);
                IMLog.LIZ(StringBuilderCache.release(sb2));
                Intrinsics.checkNotNullExpressionValue(next, "also(...)");
            } else {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
        }
        LIZ = str2;
        return str2;
    }

    public static void LIZ(String str, String str2) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('=');
        sb.append(str2);
        copyOnWriteArrayList.add(StringBuilderCache.release(sb));
    }
}
