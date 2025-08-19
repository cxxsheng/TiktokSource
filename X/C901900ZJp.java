package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityAdapter;
import com.ss.android.ugc.aweme.settings.CommodityLynxGoodsReuseInRefreshSettings;
import com.ss.android.ugc.aweme.settings.PreloadViewHolderConfig;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZJp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901900ZJp {
    public static void LIZ(int i, SearchGridCommodityAdapter searchGridCommodityAdapter, RecyclerView.RecycledViewPool recycledViewPool) {
        C1211390hWI.LIZ(new C0ZEQ(i, recycledViewPool, searchGridCommodityAdapter), null);
    }

    @JvmStatic
    public static final void LIZIZ(SearchGridCommodityAdapter searchGridCommodityAdapter, RecyclerView.RecycledViewPool recycledViewPool, String str, boolean z, C1183030gmY preloadCallback) {
        Intrinsics.checkNotNullParameter(preloadCallback, "preloadCallback");
        if (searchGridCommodityAdapter != null && recycledViewPool != null && !C1211390hWI.LIZJ && C219600mF.LIZ) {
            if (!Intrinsics.areEqual(str, "goods") || !C21052086l.LIZ) {
                LIZ(9999, searchGridCommodityAdapter, recycledViewPool);
            }
            LIZ(979, searchGridCommodityAdapter, recycledViewPool);
            SettingsManager settingsManager = SettingsManager.getInstance();
            C319670CYg c319670CYg = C320420CaT.LIZ;
            C319670CYg c319670CYg2 = (C319670CYg) settingsManager.getValueSafely("search_commodity_preload_lynx_viewholder", C319670CYg.class, c319670CYg);
            if (c319670CYg2 == null) {
                c319670CYg2 = c319670CYg;
            }
            if (c319670CYg2.LIZ() && Intrinsics.areEqual(str, "goods")) {
                if ((!z || !((Boolean) CommodityLynxGoodsReuseInRefreshSettings.LIZ.getValue()).booleanValue()) && !C333401Az.LIZ()) {
                    C319670CYg c319670CYg3 = (C319670CYg) SettingsManager.getInstance().getValueSafely("search_commodity_preload_lynx_viewholder", C319670CYg.class, c319670CYg);
                    if (c319670CYg3 != null) {
                        c319670CYg = c319670CYg3;
                    }
                    Set<PreloadViewHolderConfig> setLIZIZ = c319670CYg.LIZIZ();
                    if (setLIZIZ != null) {
                        for (PreloadViewHolderConfig preloadViewHolderConfig : setLIZIZ) {
                            String schema = preloadViewHolderConfig.getSchema();
                            if (schema != null) {
                                int iLIZIZ = searchGridCommodityAdapter.R.LIZIZ(schema, preloadViewHolderConfig.isDouble());
                                int number = preloadViewHolderConfig.getNumber();
                                if (number >= 5) {
                                    recycledViewPool.setMaxRecycledViews(iLIZIZ, number + 1);
                                } else if (1 <= number) {
                                }
                                int i = 1;
                                while (true) {
                                    LIZ(iLIZIZ, searchGridCommodityAdapter, recycledViewPool);
                                    if (i != number) {
                                        i++;
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                int i2 = 1;
                do {
                    LIZ(903, searchGridCommodityAdapter, recycledViewPool);
                    LIZ(906, searchGridCommodityAdapter, recycledViewPool);
                    LIZ(907, searchGridCommodityAdapter, recycledViewPool);
                    i2++;
                } while (i2 < 5);
                LIZ(936, searchGridCommodityAdapter, recycledViewPool);
                LIZ(934, searchGridCommodityAdapter, recycledViewPool);
                LIZ(935, searchGridCommodityAdapter, recycledViewPool);
            }
            if (ABManager.getInstance().getIntValue(true, "ecom_search_vh_preload_slim", 31744, 0) != 1) {
                LIZ(922, searchGridCommodityAdapter, recycledViewPool);
                LIZ(921, searchGridCommodityAdapter, recycledViewPool);
            }
            LIZ(958, searchGridCommodityAdapter, recycledViewPool);
            LIZ(920, searchGridCommodityAdapter, recycledViewPool);
            LIZ(910, searchGridCommodityAdapter, recycledViewPool);
            LIZ(957, searchGridCommodityAdapter, recycledViewPool);
            C1211390hWI.LIZLLL = preloadCallback;
            C1211390hWI.LIZIZ();
        }
    }
}
