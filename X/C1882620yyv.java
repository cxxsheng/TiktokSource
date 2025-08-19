package X;

import com.ss.android.ugc.gamora.editor.sticker.read.streamtts.TTSHttpFetchImpl;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0yyv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882620yyv {
    public static final Map<Integer, InterfaceC1882700yz3> LIZ = new LinkedHashMap();

    public static InterfaceC1882700yz3 LIZ(int i) {
        Map<Integer, InterfaceC1882700yz3> map = LIZ;
        InterfaceC1882700yz3 interfaceC1882700yz3 = (InterfaceC1882700yz3) ((LinkedHashMap) map).get(Integer.valueOf(i));
        if (interfaceC1882700yz3 != null) {
            return interfaceC1882700yz3;
        }
        if (i == 0) {
            TTSHttpFetchImpl tTSHttpFetchImpl = new TTSHttpFetchImpl();
            map.put(Integer.valueOf(i), tTSHttpFetchImpl);
            return tTSHttpFetchImpl;
        }
        if (i == 1) {
            C1882650yyy c1882650yyy = new C1882650yyy();
            map.put(Integer.valueOf(i), c1882650yyy);
            return c1882650yyy;
        }
        TTSHttpFetchImpl tTSHttpFetchImpl2 = new TTSHttpFetchImpl();
        map.put(Integer.valueOf(i), tTSHttpFetchImpl2);
        return tTSHttpFetchImpl2;
    }
}
