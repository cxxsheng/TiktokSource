package X;

import com.ss.android.ugc.aweme.commercialize.pitaya.ab.FeedFetchCountStrategy;
import com.ss.android.ugc.aweme.commercialize.rank.PitayaRearRefreshBugfixAB;
import com.ss.android.ugc.aweme.feed.experiment.FeedLoadLatestFixSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.Map;

/* renamed from: X.0im7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259640im7 implements InterfaceC1232480i4J {
    public static final C1259640im7 LIZ = new C1259640im7();
    public static int LIZIZ;
    public static long LIZJ;

    @Override // X.InterfaceC1232480i4J
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1232480i4J
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1232480i4J
    public final void LJFF(Map<String, String> map) {
    }

    @Override // X.InterfaceC1232480i4J
    public final void LJII(Aweme aweme, int i, C13F5 c13f5) {
    }

    @Override // X.InterfaceC1232480i4J
    public final void onCompletedPlay(String str) {
    }

    @Override // X.InterfaceC1232480i4J
    public final void LIZ(Integer num, List list) {
        if (((Number) FeedFetchCountStrategy.LIZ.getValue()).intValue() == 2 && num != null) {
            if (num.intValue() != 0 && num.intValue() != 1 && num.intValue() != 4 && num.intValue() != 2) {
                if (num.intValue() == 3 && FeedLoadLatestFixSettings.LIZ()) {
                    LIZIZ++;
                    return;
                }
                return;
            }
            LIZIZ++;
        }
    }

    @Override // X.InterfaceC1232480i4J
    public final void LJI(int i, int i2, int i3, boolean z) {
        if (LIZJ == 0) {
            LIZJ = System.currentTimeMillis();
        }
        if ((LIZJ == 0 || i2 == 0 || i2 == 1 || (i2 != 3 ? i2 == 4 : FeedLoadLatestFixSettings.LIZ())) && (i != 8 || !PitayaRearRefreshBugfixAB.LIZ())) {
            LIZJ = System.currentTimeMillis();
        }
        if (((Number) FeedFetchCountStrategy.LIZ.getValue()).intValue() == 1) {
            if (i2 != 1 && i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        return;
                    }
                } else {
                    if (!FeedLoadLatestFixSettings.LIZ()) {
                        return;
                    }
                    LIZIZ++;
                    return;
                }
            }
            LIZIZ++;
        }
    }
}
