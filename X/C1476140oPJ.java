package X;

import com.bytedance.android.livehostapi.platform.depend.IPropertyCache;
import com.bytedance.android.livehostapi.platform.depend.Properties;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;

/* renamed from: X.0oPJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1476140oPJ implements IPropertyCache {
    public final Map<String, Object> b = new HashMap();
    public final SharedPrefHelper a = SharedPrefHelper.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), "live-app-core-sdk");

    public C1476140oPJ() {
        Lazy lazy = ServiceCache.LIZ;
        ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).registerService(IPropertyCache.class, this);
    }

    public final void LIZJ(Properties properties) {
        if (properties.type() == IPropertyCache.PropertyType.Boolean) {
            ((HashMap) this.b).put(properties.key(), Boolean.TRUE);
            if (properties.supportPersist()) {
                this.a.LIZ.edit().putBoolean(properties.key(), true).apply();
                return;
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    public final boolean LIZIZ(Properties properties) {
        if (properties.type() == IPropertyCache.PropertyType.Boolean) {
            Boolean boolValueOf = (Boolean) ((HashMap) this.b).get(properties.key());
            if (boolValueOf == null) {
                if (properties.supportPersist()) {
                    boolValueOf = Boolean.valueOf(this.a.LJ(properties.key(), ((Boolean) properties.defValue()).booleanValue()));
                } else {
                    boolValueOf = (Boolean) properties.defValue();
                }
                ((HashMap) this.b).put(properties.key(), boolValueOf);
            }
            return boolValueOf.booleanValue();
        }
        throw new IllegalArgumentException();
    }
}
