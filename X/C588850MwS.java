package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.ListEngineOptConfig;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import org.json.JSONException;

/* renamed from: X.0MwS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588850MwS {
    public final /* synthetic */ ECMallFeed LIZ;

    public C588850MwS(ECMallFeed eCMallFeed) {
        this.LIZ = eCMallFeed;
    }

    public final Pair LIZ(int i, ViewGroup viewGroup, String str) throws JSONException {
        Set<String> set;
        Object objRemove;
        ListEngineOptConfig listEngineOptConfig = this.LIZ.LIZJ.LJJI;
        if (listEngineOptConfig != null && (set = listEngineOptConfig.LJIIIIZZ) != null && set.contains(str)) {
            synchronized (C589040Mwl.LIZIZ) {
                List list = (List) ((LinkedHashMap) C589040Mwl.LIZ).get(Integer.valueOf(i));
                objRemove = null;
                if (list != null) {
                    if (!list.isEmpty()) {
                        objRemove = list.remove(0);
                    }
                    objRemove = (View) objRemove;
                }
            }
            if (objRemove != null) {
                C588860MwT c588860MwTLIZ = C588870MwU.LIZ(this.LIZ.LJIILLIIL());
                c588860MwTLIZ.LIZ(c588860MwTLIZ.LIZIZ, 1);
                return TuplesKt.to(objRemove, Boolean.TRUE);
            }
            C588860MwT c588860MwTLIZ2 = C588870MwU.LIZ(this.LIZ.LJIILLIIL());
            c588860MwTLIZ2.LIZ(c588860MwTLIZ2.LIZIZ, 0);
        }
        return TuplesKt.to(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), i, viewGroup, false), Boolean.FALSE);
    }
}
