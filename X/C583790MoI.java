package X;

import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECListItemConfigDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MoI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C583790MoI {
    public static boolean LIZ(HomePageDTO dto) {
        ECHybridListDTO feed;
        List<ECHybridListSectionDTO> sections;
        Map<String, ECListItemConfigDTO> itemConfigs;
        Intrinsics.checkNotNullParameter(dto, "dto");
        HomePageBffDTO bff = dto.getBff();
        if (bff != null) {
            feed = bff.getFeed();
        } else {
            feed = null;
        }
        if (feed == null || (sections = feed.getSections()) == null || sections.isEmpty() || (itemConfigs = feed.getItemConfigs()) == null || itemConfigs.isEmpty()) {
            return false;
        }
        return true;
    }
}
