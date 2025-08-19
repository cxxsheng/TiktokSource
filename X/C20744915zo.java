package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;

/* renamed from: X.15zo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20744915zo {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(PoiBundle poiBundle) {
        String str;
        if (!HostServiceUtilsKt.LJJIIZI().LIZLLL()) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
        if (poiBundle != null) {
            str = poiBundle.cityCode;
        } else {
            str = null;
        }
        if (interfaceC207658167pLJIILL.LIZ(str)) {
            return ProfileManager.VERSION;
        }
        return "0";
    }
}
