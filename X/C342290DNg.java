package X;

import android.net.Uri;
import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.ECUrlBuilderV3;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DNg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342290DNg {
    public static final ECUrlBuilderV3 LIZJ(ECUrlBuilderV3 eCUrlBuilderV3, BtmItemBuilder btmItemBuilder) {
        Intrinsics.checkNotNullParameter(eCUrlBuilderV3, "<this>");
        if (btmItemBuilder == null) {
            return eCUrlBuilderV3;
        }
        LIZLLL(eCUrlBuilderV3, LJIIIIZZ(btmItemBuilder, null));
        return eCUrlBuilderV3;
    }

    public static final ECUrlBuilderV3 LIZLLL(ECUrlBuilderV3 eCUrlBuilderV3, String str) {
        Intrinsics.checkNotNullParameter(eCUrlBuilderV3, "<this>");
        if (str != null && str.length() != 0) {
            eCUrlBuilderV3.addWeakParam("source_btm_token", str);
            return eCUrlBuilderV3;
        }
        return eCUrlBuilderV3;
    }

    public static final Uri LJ(Uri uri, BtmItemBuilder btmItemBuilder) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (btmItemBuilder != null) {
            return LJFF(uri, LJIIIIZZ(btmItemBuilder, null));
        }
        return uri;
    }

    public static final void LIZIZ(Map map, BtmItemBuilder btmItemBuilder) {
        PageFinder pageFinder;
        Map<String, Object> mapCreateReportParams;
        BtmItem btmItemBuild;
        Intrinsics.checkNotNullParameter(map, "<this>");
        String btm = null;
        if (btmItemBuilder != null) {
            BtmItemBuilder btmItemBuilderCopy = btmItemBuilder.copy();
            if (btmItemBuilderCopy != null && (btmItemBuild = btmItemBuilderCopy.build()) != null) {
                btm = btmItemBuild.getBtm();
            } else {
                if (btmItemBuilder == null) {
                    pageFinder = null;
                }
                if (btm == null && pageFinder != null && (mapCreateReportParams = BtmSDK.INSTANCE.createReportParams(btm, pageFinder)) != null) {
                    map.putAll(mapCreateReportParams);
                    return;
                }
                return;
            }
            pageFinder = btmItemBuilder.getPageFinder();
            if (btm == null) {
            }
        }
    }

    public static final Uri LJFF(Uri uri, String str) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (str != null && str.length() != 0) {
            Uri uriBuild = uri.buildUpon().appendQueryParameter("source_btm_token", str).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            return uriBuild;
        }
        return uri;
    }

    public static final BtmModel LJI(BtmItemBuilder btmItemBuilder, BcmParams bcmParams) {
        String btm;
        PageFinder pageFinder;
        BtmItem btmItemBuild;
        if (btmItemBuilder == null) {
            return null;
        }
        BtmItemBuilder btmItemBuilderCopy = btmItemBuilder.copy();
        if (btmItemBuilderCopy != null && (btmItemBuild = btmItemBuilderCopy.build()) != null) {
            btm = btmItemBuild.getBtm();
        } else {
            btm = null;
            if (btmItemBuilder == null) {
                pageFinder = null;
            }
            if (btm == null && pageFinder != null) {
                BtmModel btmModel = new BtmModel();
                btmModel.setBtm(btm);
                btmModel.setPageFinder(pageFinder);
                btmModel.setBcm(bcmParams);
                return btmModel;
            }
        }
        pageFinder = btmItemBuilder.getPageFinder();
        return btm == null ? null : null;
    }

    public static final String LJIIIIZZ(BtmItemBuilder btmItemBuilder, BcmParams bcmParams) {
        String btm;
        PageFinder pageFinder;
        BtmItem btmItemBuild;
        if (btmItemBuilder == null) {
            return null;
        }
        BtmItemBuilder btmItemBuilderCopy = btmItemBuilder.copy();
        if (btmItemBuilderCopy != null && (btmItemBuild = btmItemBuilderCopy.build()) != null) {
            btm = btmItemBuild.getBtm();
        } else {
            btm = null;
            if (btmItemBuilder == null) {
                pageFinder = null;
            }
            if (btm == null && pageFinder != null) {
                return BtmSDK.INSTANCE.createJumpSourceBtmToken(btm, pageFinder, bcmParams);
            }
        }
        pageFinder = btmItemBuilder.getPageFinder();
        return btm == null ? null : null;
    }

    public static final void LIZ(View view, String str, Map map) {
        Map<String, Object> mapCreateReportParams;
        Intrinsics.checkNotNullParameter(map, "<this>");
        PageFinder pageFinderVia = PageFinder.via(view);
        if (str != null && pageFinderVia != null && (mapCreateReportParams = BtmSDK.INSTANCE.createReportParams(str, pageFinderVia)) != null) {
            map.putAll(mapCreateReportParams);
        }
    }

    public static final String LJII(View view, BcmParams bcmParams, String str) {
        PageFinder pageFinderVia = PageFinder.via(view);
        if (str != null && pageFinderVia != null) {
            return BtmSDK.INSTANCE.createJumpSourceBtmToken(str, pageFinderVia, bcmParams);
        }
        return null;
    }
}
