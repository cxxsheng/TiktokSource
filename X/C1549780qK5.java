package X;

import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.ss.android.ugc.aweme.ad.container.business.PreRenderRifleBusiness;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qK5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1549780qK5 {
    @JvmStatic
    public static PreRenderRifleBusiness LIZ(C1550180qKj rifleBusiness) {
        C1543400q9n c1543400q9n;
        Intrinsics.checkNotNullParameter(rifleBusiness, "rifleBusiness");
        ISchemaModel iSchemaModel = rifleBusiness.LIZJ;
        if (!(iSchemaModel instanceof C1545410qD2) || (c1543400q9n = (C1543400q9n) iSchemaModel) == null || c1543400q9n.LIZIZ() != 7) {
            return null;
        }
        return (PreRenderRifleBusiness) rifleBusiness.get(PreRenderRifleBusiness.class);
    }
}
