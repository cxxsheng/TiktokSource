package X;

import com.ss.android.ugc.aweme.juggle.ability.cloudpile.OcrPileAvoidAB;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.13px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20174213px implements InterfaceC20279714Gq {
    public static final C20174213px LIZ = new C20174213px();
    public static final List<String> LIZIZ;

    @Override // X.InterfaceC20279714Gq
    public final int getActionType() {
        return 2;
    }

    static {
        List<String> bottomBarWhiteList = OcrPileAvoidAB.LIZ().getBottomBarWhiteList();
        if (bottomBarWhiteList == null) {
            bottomBarWhiteList = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZIZ = bottomBarWhiteList;
    }
}
