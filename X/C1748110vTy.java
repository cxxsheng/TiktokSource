package X;

import com.ss.android.ugc.aweme.im.abtest.IMSetBubblePreloadBGSetting;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0vTy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748110vTy {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final C1225960htn<String> LIZIZ;
    public static final C1225960htn<String> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        C1225960htn<String> c1225960htn = new C1225960htn<>(((C959160axT) IMSetBubblePreloadBGSetting.LIZIZ.getValue()).LIZLLL());
        Iterator it = LIZ(true).iterator();
        while (it.hasNext()) {
            c1225960htn.LIZ(it.next());
        }
        LIZIZ = c1225960htn;
        C1225960htn<String> c1225960htn2 = new C1225960htn<>(((C959160axT) IMSetBubblePreloadBGSetting.LIZIZ.getValue()).LIZJ());
        Iterator it2 = LIZ(false).iterator();
        while (it2.hasNext()) {
            c1225960htn2.LIZ(it2.next());
        }
        LIZJ = c1225960htn2;
    }

    public static Set LIZ(boolean z) {
        Set<String> stringSet = C1748120vTz.LIZ.getStringSet(C1748120vTz.LIZJ("", C1748120vTz.LIZIZ(z), "bubble_id_cache"), SetsKt__SetsKt.emptySet());
        if (stringSet == null) {
            return SetsKt__SetsKt.emptySet();
        }
        return stringSet;
    }
}
