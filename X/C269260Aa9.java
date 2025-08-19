package X;

import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0Aa9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269260Aa9 {
    public static final List<Pair<Fragment, String>> LIZ = new ArrayList();
    public static final List<Pair<Fragment, String>> LIZIZ = new ArrayList();

    public static String LIZ(boolean z) {
        String str;
        Pair pair = (Pair) CollectionsKt___CollectionsKt.lastOrNull((List) LIZIZ);
        if (pair != null && (str = (String) pair.getSecond()) != null) {
            if (z) {
                return str;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_share_ext", str))));
        }
        return null;
    }
}
