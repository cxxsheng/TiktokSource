package X;

import android.content.Context;
import com.bytedance.bdinstall.Api;
import com.bytedance.bdinstall.oaid.Oaid;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0HjZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453460HjZ {
    public static void LIZ(Context context, C466050I9g c466050I9g, StringBuilder sb) {
        String[] strArrLJFF;
        if (!c466050I9g.LJIJJ) {
            Api.LIZIZ(sb, "build_serial", C453410HjU.LIZLLL(context, c466050I9g));
            if (c466050I9g.LJJIIJZLJL && (strArrLJFF = C453410HjU.LJFF(context, c466050I9g)) != null && strArrLJFF.length > 0) {
                String strRelease = strArrLJFF[0];
                for (int i = 1; i < strArrLJFF.length; i++) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb2.append(strArrLJFF[i]);
                    strRelease = StringBuilderCache.release(sb2);
                }
                Api.LIZIZ(sb, "sim_serial_number", strRelease);
            }
        }
        Oaid.instance(context).getOaidId();
    }
}
