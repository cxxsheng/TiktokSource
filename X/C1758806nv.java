package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;

/* renamed from: X.06nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1758806nv {
    public static String LIZ(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 5 ? i != 6 ? "not_download" : "network_error" : "download_done" : "network_linking" : "download_pause" : "download_ing";
    }

    public static void LIZJ(String str, Map<String, String> map) {
        C1721806hx.LIZIZ.LIZLLL(str, map, new Object[0]);
    }

    public static void LIZIZ(DataCenter dataCenter, String str, Map<String, String> map) {
        if (dataCenter != null) {
            C1721806hx.LIZ(dataCenter).LIZLLL(str, map, new Object[0]);
        }
    }
}
