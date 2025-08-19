package X;

import android.content.Context;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import java.util.HashMap;

/* renamed from: X.0JI1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JI1 {
    public static final /* synthetic */ int LIZ = 0;

    public static BdpNetResponse LIZ(Context context, String str) {
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(str, BdpFromSource.merge);
        builder.addHostCommonParams(true);
        builder.setHeaders(map);
        builder.get();
        return BdpNetworkManager.Companion.with(context).newCall(builder.build()).execute();
    }
}
