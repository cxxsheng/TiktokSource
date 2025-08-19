package X;

import android.content.Context;
import com.bytedance.android.ad.data.base.model.extra.CommonExtraParamsBundle;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel;
import com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel;

/* renamed from: X.0qI8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1548570qI8 extends C1548550qI6 {
    public final Context LIZLLL() {
        Context context = this.LIZ;
        if (context == null) {
            IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
            if (iHostContextDepend != null) {
                return iHostContextDepend.getApplicationContext();
            }
            return null;
        }
        return context;
    }

    public C1548570qI8(Context context, CommonExtraParamsBundle commonExtraParamsBundle, BDXWebKitModel bDXWebKitModel, BDXLynxKitModel bDXLynxKitModel) {
        super(context, commonExtraParamsBundle, bDXWebKitModel, bDXLynxKitModel);
    }
}
