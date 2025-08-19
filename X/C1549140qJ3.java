package X;

import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.ss.android.ugc.aweme.bullet.business.PreRenderWebViewBusiness;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0qJ3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1549140qJ3 {
    @JvmStatic
    public static String LIZIZ(int i) {
        String str = PreRenderWebViewBusiness.LIZLLL.get(Integer.valueOf(i));
        if (str == null) {
            return "others";
        }
        return str;
    }

    @JvmStatic
    public static PreRenderWebViewBusiness LIZ(IBulletBusiness iBulletBusiness) {
        ISchemaModel kitModel;
        C1548470qHy c1548470qHy;
        if (iBulletBusiness != null) {
            kitModel = iBulletBusiness.getKitModel();
        } else {
            kitModel = null;
        }
        if (!(kitModel instanceof C1549160qJ5) || (c1548470qHy = (C1548470qHy) kitModel) == null || c1548470qHy.LJI() != 7) {
            return null;
        }
        return (PreRenderWebViewBusiness) iBulletBusiness.get(PreRenderWebViewBusiness.class);
    }
}
