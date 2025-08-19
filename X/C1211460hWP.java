package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* renamed from: X.0hWP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211460hWP {
    public static LinkDefaultSharePackage LIZ(C1211450hWO c1211450hWO, ChannelKey channelKey) {
        String strLIZJ;
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("web");
        if (c1211450hWO != null) {
            String strLJIIJ = c1211450hWO.LJIIJ();
            if (strLJIIJ != null) {
                builder.getClass();
                builder.LIZJ = strLJIIJ;
            }
            String strLIZIZ = c1211450hWO.LIZIZ();
            if (strLIZIZ != null) {
                builder.getClass();
                builder.LIZLLL = strLIZIZ;
            }
            String strLJIIIIZZ = c1211450hWO.LJIIIIZZ();
            if (strLJIIIIZZ != null) {
                builder.getClass();
                builder.LJ = strLJIIIIZZ;
            }
            String strLJII = c1211450hWO.LJII();
            if (strLJII != null) {
                builder.LIZIZ = strLJII;
            }
        }
        LinkDefaultSharePackage linkDefaultSharePackage = new LinkDefaultSharePackage(builder);
        if (channelKey == ChannelKey.chat_merge && c1211450hWO != null && (strLIZJ = c1211450hWO.LIZJ()) != null) {
            linkDefaultSharePackage.getExtras().putString("im_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("msgType", 110), TuplesKt.to("msgContent", StringExt_androidKt.toJSONObjectOrNull(strLIZJ))))));
        }
        return linkDefaultSharePackage;
    }
}
