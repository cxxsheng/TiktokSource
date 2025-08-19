package X;

import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.locallife.ability.model.AbilityInfo;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0cW7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019080cW7 {
    public static final ConcurrentHashMap<String, AbilityInfo> LIZ = new ConcurrentHashMap<>();
    public static String LIZIZ = "";
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    public static void LIZ(InterfaceC1019070cW6 interfaceC1019070cW6) {
        List<String> listLJI;
        if (interfaceC1019070cW6 != null && (listLJI = interfaceC1019070cW6.LJI()) != null) {
            for (String str : listLJI) {
                if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str)) {
                    LIZ.put(str, new AbilityInfo(1));
                }
            }
        }
    }
}
