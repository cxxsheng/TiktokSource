package X;

import com.ss.android.ugc.aweme.homepage.api.IHomeDataService;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BP7, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BP7 extends C1022360cbP {
    public static final C1BP7 LIZLLL = new C1BP7();

    public C1BP7() {
        super("home_tab_data");
    }

    public static Map LJIILJJIL(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IHomeDataService.LIZ.getClass();
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, C1BP5.LIZIZ(reason));
        linkedHashMap.put("has_edit_cache", Boolean.valueOf(z));
        return linkedHashMap;
    }
}
