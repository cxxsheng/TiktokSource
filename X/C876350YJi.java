package X;

import android.content.Context;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0YJi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C876350YJi {
    @JvmStatic
    public static final Integer LIZ(Context context) {
        SearchEnterParam searchEnterParamLJJJZ;
        ISearchBusinessService iSearchBusinessService = (ISearchBusinessService) ServiceManagerExt.getOrNull(ISearchBusinessService.class);
        if (iSearchBusinessService != null && (searchEnterParamLJJJZ = iSearchBusinessService.LJJJZ(context)) != null && searchEnterParamLJJJZ.isHalfScreenPhotoSearch() && TiktokSkinHelper.isNightMode()) {
            return 16;
        }
        return null;
    }
}
