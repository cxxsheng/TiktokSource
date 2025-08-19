package X;

import com.bytedance.android.livesdk.link.model.IBattleDataScore;
import com.bytedance.android.livesdk.link.model.IBattleMessageScore;

/* renamed from: X.16hB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20884216hB {
    public static final String LIZ(InterfaceC20899116ja interfaceC20899116ja) {
        if (interfaceC20899116ja instanceof IBattleDataScore) {
            return ((IBattleDataScore) interfaceC20899116ja).getUserId();
        }
        if (interfaceC20899116ja instanceof IBattleMessageScore) {
            return ((IBattleMessageScore) interfaceC20899116ja).getUserId();
        }
        return null;
    }

    public static final long LIZIZ(InterfaceC20899116ja interfaceC20899116ja) {
        if (interfaceC20899116ja instanceof IBattleDataScore) {
            return ((IBattleDataScore) interfaceC20899116ja).getScore();
        }
        if (interfaceC20899116ja instanceof IBattleMessageScore) {
            return ((IBattleMessageScore) interfaceC20899116ja).getScore();
        }
        return 0L;
    }
}
