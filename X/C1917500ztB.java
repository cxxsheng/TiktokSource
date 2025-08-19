package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.host.ui.LoadingShowStyle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingMode;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingShowStyle;
import com.ss.android.ugc.aweme.poi.ui.PoiSkinMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ztB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917500ztB implements InterfaceC1007180cCv {
    public static final C1917500ztB LIZ = new C1917500ztB();

    public final void LJFF(View view) {
        HostServiceUtilsKt.LJJJJ().LJ(view);
    }

    public final Drawable LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return HostServiceUtilsKt.LJ().LIZIZ(context);
    }

    public final boolean LJ(View view) {
        return HostServiceUtilsKt.LJJJJ().LIZJ(view);
    }

    public final LoadingShowStyle LIZJ(View view) {
        PoiLoadingShowStyle poiLoadingShowStyleLIZLLL = HostServiceUtilsKt.LJJJJ().LIZLLL(view);
        if (poiLoadingShowStyleLIZLLL != null) {
            int i = C1917510ztC.LIZJ[poiLoadingShowStyleLIZLLL.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return LoadingShowStyle.LOCAL_LIFE_WITH_DOUBLE_BALL;
                    }
                    return null;
                }
                return LoadingShowStyle.LOCAL_LIFE;
            }
            return LoadingShowStyle.DOUBLE_BALL;
        }
        return null;
    }

    public final Integer LIZLLL(String str) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1685625856:
                if (!str.equals("X_ICON")) {
                    return null;
                }
                return Integer.valueOf(R.drawable.__res_0x7f0817ad);
            case -1273654023:
                if (!str.equals("SHARE_ICON")) {
                    return null;
                }
                return Integer.valueOf(R.drawable.__res_0x7f0817ac);
            case -1215268081:
                if (!str.equals("ARROW_ICON")) {
                    return null;
                }
                return Integer.valueOf(R.drawable.__res_0x7f0817a9);
            case -733163150:
                if (!str.equals("NAVI_ICON")) {
                    return null;
                }
                return Integer.valueOf(R.drawable.__res_0x7f0817ab);
            case 334268195:
                if (!str.equals("MORE_ICON")) {
                    return null;
                }
                return Integer.valueOf(R.drawable.__res_0x7f0817aa);
            default:
                return null;
        }
    }

    public final View LIZIZ(Context context, C1917530ztE loadingOptions) {
        PoiLoadingMode poiLoadingMode;
        PoiSkinMode poiSkinMode;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loadingOptions, "loadingOptions");
        int i = C1917510ztC.LIZ[loadingOptions.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    poiLoadingMode = PoiLoadingMode.FORCE_DOUBLE_BALL;
                } else {
                    poiLoadingMode = PoiLoadingMode.LOCAL_LIFE_LOAD_MORE;
                }
            } else {
                poiLoadingMode = PoiLoadingMode.LOCAL_LIFE_FULL_SCREEN;
            }
        } else {
            poiLoadingMode = PoiLoadingMode.FORCE_DOUBLE_BALL;
        }
        int i2 = C1917510ztC.LIZIZ[loadingOptions.LIZIZ.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    poiSkinMode = PoiSkinMode.AUTO_SKIN;
                } else {
                    poiSkinMode = PoiSkinMode.FORCE_NIGHT;
                }
            } else {
                poiSkinMode = PoiSkinMode.FORCE_WHITE;
            }
        } else {
            poiSkinMode = PoiSkinMode.AUTO_SKIN;
        }
        return HostServiceUtilsKt.LJJJJ().LIZIZ(context, poiLoadingMode, poiSkinMode);
    }
}
