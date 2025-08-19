package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.plugin.common.service.IPluginEntrance;
import com.ss.android.ugc.aweme.plugin.v2.prepare.PluginEntrance;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1FjM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319091FjM {
    public static final /* synthetic */ C2319091FjM LIZ = new C2319091FjM();

    @JvmStatic
    public static IPluginEntrance LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPluginEntrance.class, false);
        if (serviceFromMap != null) {
            return (IPluginEntrance) serviceFromMap;
        }
        return PluginEntrance.LIZJ();
    }
}
