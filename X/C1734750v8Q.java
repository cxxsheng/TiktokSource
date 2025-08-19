package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@ABKey("im_chatroom_keyboard_mob")
/* renamed from: X.0v8Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734750v8Q {
    public static final C1734740v8P LIZ;
    public static final long LIZIZ;
    public static final List<String> LIZJ;
    public static final List<String> LIZLLL;

    static {
        C1734740v8P c1734740v8P = new C1734740v8P(false, false, 5, 5, 1000L, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"before", "after", "on", "refresh", "saveDraft"}));
        C1734740v8P c1734740v8P2 = (C1734740v8P) ABManager.getInstance().getValueSafely(true, "im_chatroom_keyboard_mob", 31744, C1734740v8P.class, c1734740v8P);
        if (c1734740v8P2 != null) {
            c1734740v8P = c1734740v8P2;
        }
        LIZ = c1734740v8P;
        LIZIZ = c1734740v8P.LIZIZ();
        List<String> listLJFF = c1734740v8P.LJFF();
        if (listLJFF == null) {
            listLJFF = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZJ = listLJFF;
        List<String> listLJI = c1734740v8P.LJI();
        if (listLJI == null) {
            listLJI = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZLLL = listLJI;
    }
}
