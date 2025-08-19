package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.autoplay.SearchAutoPlayModule;
import com.ss.android.ugc.aweme.search.ICachalotModuleRegistry;
import com.ss.android.ugc.aweme.search.ecommerce.SearchEcommercePageProvider;
import com.ss.android.ugc.aweme.search.ecommerce.api.ISearchEcommercePageProvider;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZFm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C900830ZFm implements ICachalotModuleRegistry {
    public static final Map<String, Class<? extends C0ZHN>> LIZ;

    static {
        ISearchEcommercePageProvider iSearchEcommercePageProviderLIZIZ;
        C900830ZFm c900830ZFm = new C900830ZFm();
        LIZ = new LinkedHashMap();
        LIZIZ("enable_auto_play", SearchAutoPlayModule.class);
        LIZIZ("status_view", C0ZHS.class);
        LIZIZ("load_bullet_resource", C897960Z4l.class);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchEcommercePageProvider.class, false);
        if (serviceFromMap != null) {
            iSearchEcommercePageProviderLIZIZ = (ISearchEcommercePageProvider) serviceFromMap;
        } else {
            iSearchEcommercePageProviderLIZIZ = SearchEcommercePageProvider.LIZIZ();
        }
        if (iSearchEcommercePageProviderLIZIZ != null) {
            iSearchEcommercePageProviderLIZIZ.registerModule(c900830ZFm);
        }
    }

    public static C0ZHN LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Class cls = (Class) ((LinkedHashMap) LIZ).get(name);
        if (cls != null) {
            try {
                return (C0ZHN) cls.newInstance();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.ass2.reg1.cac11", "g", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ICachalotModuleRegistry
    public final void registerModule(String name, Class<?> clazz) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        LIZIZ(name, clazz);
    }

    public static void LIZIZ(String name, Class clazz) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            LIZ.put(name, clazz);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.ass2.reg1.cac11", "reg", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
