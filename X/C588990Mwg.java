package X;

import android.net.Uri;
import android.view.View;
import com.bytedance.android.ec.hybrid.list.entity.ECExposureDataVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECTrackDataVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.shopping.mall.homepage.card.common.ECLynxCardMonitorHolder;
import com.bytedance.android.shopping.mall.homepage.card.flexible.ECMallFlexibleNativeCard;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mwg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588990Mwg {
    public static final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"show_product", "show_product_bst", "click_product", "click_product_bst"});

    public static final boolean LIZ(View bindView) {
        Intrinsics.checkNotNullParameter(bindView, "bindView");
        if (Intrinsics.areEqual(bindView.getTag(R.id.x_5), "bst_mark")) {
            return true;
        }
        Object parent = bindView.getParent();
        if (parent != null && (parent instanceof View)) {
            return LIZ((View) parent);
        }
        return false;
    }

    public static final String LIZJ(BaseViewHolder baseViewHolder) {
        ECLynxCardMonitorHolder eCLynxCardMonitorHolder;
        ECHybridListItemVO itemData;
        ECTrackDataVO trackData;
        List<ECExposureDataVO> exposureData;
        String queryParameter;
        Object obj;
        String str;
        ECTrackDataVO trackData2;
        List<ECExposureDataVO> exposureData2;
        Object obj2;
        String str2;
        if (baseViewHolder instanceof ECMallFlexibleNativeCard) {
            ECHybridListItemVO itemData2 = baseViewHolder.getItemData();
            if (itemData2 != null && (trackData2 = itemData2.getTrackData()) != null && (exposureData2 = trackData2.getExposureData()) != null) {
                for (ECExposureDataVO eCExposureDataVO : exposureData2) {
                    if (Intrinsics.areEqual(eCExposureDataVO.getEventName(), "show_product")) {
                        Map<String, Object> extra = eCExposureDataVO.getExtra();
                        if (extra != null) {
                            obj2 = extra.get("btm");
                        } else {
                            obj2 = null;
                        }
                        if ((obj2 instanceof String) && (str2 = (String) obj2) != null && str2.length() != 0) {
                            return str2;
                        }
                    }
                }
            }
        } else if ((baseViewHolder instanceof ECLynxCardMonitorHolder) && (itemData = (eCLynxCardMonitorHolder = (ECLynxCardMonitorHolder) baseViewHolder).getItemData()) != null && (trackData = itemData.getTrackData()) != null && (exposureData = trackData.getExposureData()) != null) {
            for (ECExposureDataVO eCExposureDataVO2 : exposureData) {
                if (Intrinsics.areEqual(eCExposureDataVO2.getEventName(), "show_product")) {
                    String str3 = eCLynxCardMonitorHolder.V0;
                    if (str3 != null) {
                        queryParameter = Uri.parse(str3).getQueryParameter("bst_group_type");
                    } else {
                        queryParameter = null;
                    }
                    if (Intrinsics.areEqual(queryParameter, "product")) {
                        Map<String, Object> extra2 = eCExposureDataVO2.getExtra();
                        if (extra2 != null) {
                            obj = extra2.get("btm");
                        } else {
                            obj = null;
                        }
                        if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
                            return str;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    public static final void LIZIZ(BaseViewHolder baseViewHolder, String str, View view) {
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        View view2 = baseViewHolder.itemView;
        if (view2 == null) {
            view2 = baseViewHolder.itemView;
        }
        view2.setTag(R.id.x_5, null);
        if ((str != null || (str = LIZJ(baseViewHolder)) != null) && str.length() != 0) {
            if (view == null) {
                view = baseViewHolder.itemView;
            }
            view.setTag(R.id.x_5, "bst_mark");
        }
    }
}
