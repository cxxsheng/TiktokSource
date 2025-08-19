package X;

import Y.AComparatorS94S0000000_44;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.experiment.FeedDetailAdSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19cw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21622319cw {
    public static long LJI;
    public final Map<Aweme, Pair<Integer, Integer>> LIZ = null;
    public final List<C21622619cz> LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public List<Aweme> LJ;
    public Function0<Unit> LJFF;

    public C21622319cw(int i) {
        List<C21622619cz> listLIZ = FeedDetailAdSetting.LIZ().LIZ();
        this.LIZIZ = listLIZ;
        QmiHandler.setName2(new TransmitHandler(), "FeedDetailAdGapHandler_<init>_handler");
        if (listLIZ != null) {
            Collections.sort(listLIZ, new AComparatorS94S0000000_44(0));
        }
    }

    public final void LIZ(Aweme aweme) {
        List<Aweme> list;
        int i;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        List<C21622619cz> list2 = this.LIZIZ;
        if (list2 != null && (list = this.LJ) != null && this.LIZJ - 1 >= 0 && i < list2.size()) {
            int iLIZ = list2.get(i).LIZ();
            int iIndexOf = list.indexOf(aweme);
            if (iIndexOf < 0) {
                return;
            }
            int size = list.size();
            int i2 = iIndexOf;
            while (true) {
                if (i2 < size) {
                    if (list.get(i2).isAd()) {
                        if (i2 != 0) {
                            int i3 = 0;
                            for (int i4 = 0; i4 < iIndexOf; i4++) {
                                int i5 = (iIndexOf - 1) - i4;
                                if (list.get(i5).isAd()) {
                                    i3 = i5;
                                }
                            }
                            int i6 = i3 + iLIZ + 1;
                            if (i6 - iIndexOf > 2 && i6 < i2) {
                                Aweme awemeRemove = list.remove(i2);
                                list.add(i6, awemeRemove);
                                awemeRemove.awemePosition = i6;
                                Function0<Unit> function0 = this.LJFF;
                                if (function0 != null) {
                                    function0.invoke();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    i2++;
                } else {
                    return;
                }
            }
        }
    }
}
