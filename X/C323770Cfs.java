package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cfs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323770Cfs {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(LongContentLabelComponentView view, ViewGroup parent) {
        C283870Axi c283870Axi;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (BusinessSample.getIESEC_NEW_GOODS_DETAIL_VIEW_CACHE() && view.isLynxView()) {
            C283880Axj c283880AxjLIZ = C283950Axq.LIZIZ.LIZ(C323820Cfx.LIZ(parent));
            String schema = view.getSchema();
            if (schema != null && schema.length() > 0 && c283880AxjLIZ != null && (c283870Axi = c283880AxjLIZ.LIZIZ) != null) {
                c283870Axi.LIZ(view, schema);
            }
        }
    }

    public static LongContentLabelComponentView LIZIZ(ViewGroup parent, String str) {
        C283880Axj c283880AxjLIZ;
        View viewLIZIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (!BusinessSample.getIESEC_NEW_GOODS_DETAIL_VIEW_CACHE() || str == null || (c283880AxjLIZ = C283950Axq.LIZIZ.LIZ(C323820Cfx.LIZ(parent))) == null) {
            return null;
        }
        C283870Axi c283870Axi = c283880AxjLIZ.LIZIZ;
        if (c283870Axi != null) {
            viewLIZIZ = c283870Axi.LIZIZ(str);
        } else {
            viewLIZIZ = null;
        }
        if (!(viewLIZIZ instanceof LongContentLabelComponentView)) {
            return null;
        }
        return (LongContentLabelComponentView) viewLIZIZ;
    }
}
