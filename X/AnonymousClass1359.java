package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;

/* renamed from: X.1359, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1359 {
    public static String LIZ = GeckoXAdapter.INVALID_BUCKET_ID;
    public static String LIZIZ = GeckoXAdapter.INVALID_BUCKET_ID;
    public static String LIZJ = GeckoXAdapter.INVALID_BUCKET_ID;
    public static String LIZLLL = GeckoXAdapter.INVALID_BUCKET_ID;
    public static String LJ = GeckoXAdapter.INVALID_BUCKET_ID;
    public static long LJFF;
    public static long LJI;
    public static long LJII;

    public static String LIZJ() {
        boolean z = C20011013Bh.LIZ;
        return LJ;
    }

    public static int LJ() {
        return C135E.LIZIZ() ? 1 : 0;
    }

    public static String LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJII > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            ArrayList<InterfaceC20018113Ea> arrayList = C135E.LIZ;
            LIZLLL = C199926134f.LJI("xiaoyi_click_report_store_key", "");
            LJII = jCurrentTimeMillis;
        }
        boolean z = C20011013Bh.LIZ;
        return LIZLLL;
    }

    public static String LIZIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJFF > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            ArrayList<InterfaceC20018113Ea> arrayList = C135E.LIZ;
            LIZ = C199926134f.LJI("xiaoyi_donation_info_store_key", "");
            LJFF = jCurrentTimeMillis;
        }
        boolean z = C20011013Bh.LIZ;
        return LIZ;
    }

    public static String LIZLLL() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJI > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            ArrayList<InterfaceC20018113Ea> arrayList = C135E.LIZ;
            LIZIZ = C199926134f.LJI("xiaoyi_show_report_store_key", "");
            LJI = jCurrentTimeMillis;
        }
        boolean z = C20011013Bh.LIZ;
        return LIZIZ;
    }
}
